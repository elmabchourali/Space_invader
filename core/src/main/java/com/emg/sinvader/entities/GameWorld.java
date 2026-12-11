package com.emg.sinvader.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Animation.PlayMode;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.utils.Timer;
import com.emg.sinvader.Constants;
import com.emg.sinvader.screens.GameScreen;
import com.emg.sinvader.sounds.SoundHelper;

/**
 * Le monde du jeu : il contient le vaisseau, les aliens et les explosions (composition),
 * gère les collisions et le game over.
 */
public class GameWorld {

    private final GameScreen gameScreen;
    private final TextureAtlas atlas;
    private final Ship ship;
    private final Array<Alien> alienList = new Array<>();

    /** Toutes les entités du monde, manipulées sans connaître leur type exact (polymorphisme). */
    private final Array<Entity> entities = new Array<>();

    private final Animation<AtlasRegion> alienAnimation;
    private final Animation<AtlasRegion> particleAnim;
    private final Pool<Explosion> epool = new Pool<>() {
        @Override
        protected Explosion newObject() {
            return new Explosion();
        }
    };
    private final Array<Explosion> elist = new Array<>();
    private boolean isGameOver;


    public GameWorld(GameScreen gameScreen) {

        this.gameScreen = gameScreen;
        this.atlas = gameScreen.atlas;

        // Aliens : ils partagent tous la même animation
        alienAnimation = new Animation<>(1 / 6f, atlas.findRegions("Alien"), PlayMode.LOOP);
        for (int i = 0; i < Constants.ALIEN_COUNT; i++) {
            Alien alien = new Alien(alienAnimation);
            alienList.add(alien);
            entities.add(alien);
        }

        // Vaisseau
        ship = new Ship(this, atlas);
        entities.add(ship);

        // Explosions
        particleAnim = new Animation<>(1 / 3f, atlas.findRegions("Particle"), PlayMode.NORMAL);

    
        reset();
    }

    public Ship getShip() {
        return ship;
    }

    /**
     * Render world
     */
    public void render(SpriteBatch batch, float delta) {

        // Aliens + collisions
        for (int i = alienList.size; --i >= 0;) {

            Alien alien = alienList.get(i);
            alien.render(batch, delta);

            // Une balle touche l'alien
            if (ship.bulletHit(alien)) {
                alien.getHit();
                spawnExplosion(alien.getX(), alien.getY(), alien.getColor());
            }
            if (alien.isDead()) alien.reset();
            
            // Le vaisseau touche l'alien : il perd 1 HP
            if (!isGameOver && ship.collidesWith(alien)) {
                ship.takeDamage(1);
                spawnExplosion(alien.getX(), alien.getY(), alien.getColor());
                alien.reset();                     
                SoundHelper.getInstance().playHit();

                if (ship.isDead()) {
                    spawnExplosion(ship.getX(), ship.getY(), null);
                    gameOver();
                }
            }
        }

        // Vaisseau
        if (!isGameOver) ship.render(batch, delta);

        // Explosions : chacune utilise son propre temps pour l'animation
        for (int i = elist.size; --i >= 0;) {
            Explosion explosion = elist.get(i);
            explosion.render(batch, particleAnim.getKeyFrame(explosion.etime), delta);
            if (explosion.isDone) {
                elist.removeIndex(i);
                epool.free(explosion);
            }
        }
    }

    private void spawnExplosion(float x, float y, Color color) {
        Explosion exp = epool.obtain();
        exp.setPosition(x, y);              // setPosition() appelle reset(), donc avant setColor()
        if (color != null) exp.setColor(color);
        elist.add(exp);
    }

    private void gameOver() {
        isGameOver = true;
        SoundHelper.getInstance().playExplosion();
        // Relance la partie après 1 seconde
        Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                gameScreen.getGame().setGameOverScreen();
            }
        }, 1);
    }

    public void reset() {
        isGameOver = false;

        // Polymorphisme : chaque entité exécute SA version de reset()
        for (int i = 0; i < entities.size; i++) {
            entities.get(i).reset();
        }

        epool.freeAll(elist);
        elist.clear();
    }

    public void enableInput() {

        Gdx.input.setInputProcessor(new InputAdapter() {

            @Override
            public boolean keyDown(int keycode) {

                switch (keycode) {

                    case Input.Keys.SPACE:
                        ship.shoot();
                        break;

                    case Input.Keys.S:
                    case Input.Keys.DOWN:
                        ship.moveDown();
                        break;

                    case Input.Keys.A:
                    case Input.Keys.LEFT:
                        ship.moveLeft();
                        break;

                    case Input.Keys.D:
                    case Input.Keys.RIGHT:
                        ship.moveRight();
                        break;

                    case Input.Keys.W:
                    case Input.Keys.UP:
                        ship.moveUp();
                        break;
                }
                return super.keyDown(keycode);
            }
        });
    }
}
