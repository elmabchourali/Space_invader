package com.emg.sinvader.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.emg.sinvader.background.BackgroundHelper;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.emg.sinvader.entities.GameWorld;
import com.emg.sinvader.SpaceInvader;
import com.emg.sinvader.Constants;
import com.emg.sinvader.SpaceInvaderAssetManager;
import com.emg.sinvader.ui.HealthBar;

/**
 * First screen of the application. Displayed after the application is created.
 */
public class GameScreen implements Screen {

    private final SpaceInvader game;
    private final Stage stage;
    private final SpriteBatch batch;
    private final BackgroundHelper backgroundHelper;
    public TextureAtlas atlas;
    public GameWorld gameworld;
    public HealthBar healthBar;


    public GameScreen(SpaceInvader game) {

        this.game = game;
        stage = game.getStage();
        batch = game.getSpriteBatch();

        // init texture atlas and background helper
        atlas = game.getAssetManager().get("game.atlas", TextureAtlas.class);
        backgroundHelper = new BackgroundHelper(game);

        //init game world
        gameworld = new GameWorld(this);
        healthBar = new HealthBar(atlas);
    }

    public SpaceInvader getGame() {
        return game;
    }

    @Override
    public void show() {

        // Cleanup stage actors from previous screens
        stage.clear();
        // Nouvelle partie à chaque fois qu'on arrive sur cet écran (PLAY ou RESTART)
        gameworld.reset();
        // Le clavier contrôle le vaisseau
        gameworld.enableInput();
        SpaceInvaderAssetManager assetManager = (SpaceInvaderAssetManager) game.getAssetManager();
        assetManager.playBackgroundMusic();
    }

    @Override
    public void render(float delta) {

        // Render game components with SpriteBatch
        game.getViewport().apply(true);
        batch.setProjectionMatrix(game.getCamera().combined);
        batch.begin();
        batch.draw(game.getBackgroundTexture(), 0, 0, Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT);
        // Render floating stars background elements
        backgroundHelper.render(delta);
        // Render game world
        gameworld.render(batch, delta);
        // HUD : barre de HP par-dessus le jeu
        healthBar.render(batch, gameworld.getShip().getHP(), Constants.SHIP_HP_MAX);
        batch.end();

        // Render stage with actors
        stage.getViewport().apply(true);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        // Resize your screen here. The parameters represent the new window size.
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
        // Destroy screen's assets here.
    }
}
