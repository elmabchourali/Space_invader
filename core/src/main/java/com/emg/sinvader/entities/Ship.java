package com.emg.sinvader.entities;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Animation.PlayMode;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.utils.Pool.Poolable;
import com.emg.sinvader.Constants;
import com.emg.sinvader.sounds.SoundHelper;

/**
 * Vaisseau du joueur : une Entity qui se déplace vers une cible (tx, ty) et tire des balles.
 */
public class Ship extends Entity {

    private static final float HITBOX_SCALE = 0.45f;

    private final GameWorld world;
    private float tx, ty;   // position cible
    private int HP = Constants.SHIP_HP_MAX;

    /** Pool de balles : on recycle les balles au lieu d'en recréer */
    private final Pool<Bullet> bpool = new Pool<>() {
        @Override
        protected Bullet newObject() {
            return new Bullet();
        }
    };
    private final Array<Bullet> bulletList = new Array<>();
    private final Rectangle bulletBound = new Rectangle();
    private final AtlasRegion bulletTex;
    
    public Ship(GameWorld world, TextureAtlas atlas) {
        super(new Animation<>(1 / 6f, atlas.findRegions("Spaceship"), PlayMode.LOOP), Constants.SHIP_SIZE);
        this.world = world;
        bulletTex = atlas.findRegion("Bullet");
        bulletBound.setSize(1);
    }

    @Override
    protected void update(float delta) {
        // Le vaisseau glisse vers sa position cible
        x += (tx - x) * delta * Constants.SHIP_SPEED;
        y += (ty - y) * delta * Constants.SHIP_SPEED;

        // Les balles montent, et retournent au pool quand elles sortent de l'écran
        for (int i = bulletList.size; --i >= 0;) {
            Bullet bullet = bulletList.get(i);
            bullet.y += Constants.BULLET_SPEED * delta;
            if (bullet.y > Constants.WORLD_HEIGHT) {
                bulletList.removeIndex(i);
                bpool.free(bullet);
            }
        }
    }

    /** On garde le rendu de la classe mère, et on ajoute les balles par-dessus. */
    @Override
    public void render(SpriteBatch batch, float delta) {
        super.render(batch, delta);
        for (int i = 0; i < bulletList.size; i++) {
            Bullet bullet = bulletList.get(i);
            batch.draw(bulletTex,
                    bullet.x - Constants.BULLET_SIZE * 0.5f,
                    bullet.y - Constants.BULLET_SIZE * 0.5f,
                    Constants.BULLET_SIZE, Constants.BULLET_SIZE);
        }
    }

    @Override
    protected float getHitboxScale() {
        return HITBOX_SCALE;
    }

    public void shoot() {
        Bullet bullet = bpool.obtain();
        bullet.x = x;
        bullet.y = y;
        bulletList.add(bullet);
        SoundHelper.getInstance().playShoot();
    }

    /** Teste si une balle touche la cible ; si oui, la balle retourne au pool. */
    public boolean bulletHit(Entity target) {
        for (int i = bulletList.size; --i >= 0;) {
            Bullet bullet = bulletList.get(i);
            bulletBound.setPosition(bullet.x - Constants.BULLET_SIZE * 0.5f, bullet.y - Constants.BULLET_SIZE * 0.5f);
            if (bulletBound.overlaps(target.getBound())) {
                bulletList.removeIndex(i);
                bpool.free(bullet);
                return true;
            }
        }
        return false;
    }
    
    public int getHP() {
        return HP;
    }

    public void takeDamage(int damage) {
        HP -= damage;
        if (HP < 0) HP = 0;
    }

    public boolean isDead() {
        return HP <= 0;
    }

    public void moveLeft() {
        tx -= 1;
        if (tx < size * 0.5f) tx = size * 0.5f;
    }

    public void moveRight() {
        tx += 1;
        if (tx > Constants.WORLD_WIDTH - size * 0.5f) tx = Constants.WORLD_WIDTH - size * 0.5f;
    }

    public void moveUp() {
        ty += 1;
        if (ty > Constants.WORLD_HEIGHT - size * 0.5f) ty = Constants.WORLD_HEIGHT - size * 0.5f;
    }

    public void moveDown() {
        ty -= 1;
        if (ty < size * 0.5f) ty = size * 0.5f;
    }

    @Override
    public void reset() {
        etime = 0;
        bpool.freeAll(bulletList);
        bulletList.clear();
        // Position de départ : en bas, au centre
        x = Constants.WORLD_WIDTH * 0.5f;
        y = 1;
        tx = x;
        ty = y;
        HP = Constants.SHIP_HP_MAX;
        updateBound();
    }

    /** Balle : classe imbriquée statique, elle n'a pas besoin d'accéder au Ship. */
    static class Bullet implements Poolable {

        float x, y;

        @Override
        public void reset() {
            x = 0;
            y = 0;
        }
    }
}
