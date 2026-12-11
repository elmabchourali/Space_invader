package com.emg.sinvader;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.emg.sinvader.screens.GameScreen;
import com.emg.sinvader.screens.HomeScreen;
import com.emg.sinvader.screens.LoadingScreen;
import com.emg.sinvader.screens.GameOverScreen;

public class SpaceInvader extends Game {

    // Basic Game components
    SpriteBatch batch;
    OrthographicCamera camera;
    Viewport viewport;

    private GameConfig config;
    private SpaceInvaderAssetManager assetManager;
    private Preferences preferences;

    // Screens
    private HomeScreen homeScreen;
    private LoadingScreen loadingScreen;
    private GameScreen gameScreen;
    private InputMultiplexer inputMultiplexer;
    private GameOverScreen gameOverScreen;

    // Scene 2d objects
    private Stage stage;
    private float swratio = 1f;
    private Cursor cursor;
    private Texture bgtex;

    @Override
    public void create() {

        // Init main components
        batch = new SpriteBatch();
        camera = new OrthographicCamera(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT);
        viewport = new FitViewport(Constants.WORLD_WIDTH, Constants.WORLD_HEIGHT, camera);

        // Init custom cursor
        initCursor();

        // Init stage and Scene2d
        stage = new Stage(new ScreenViewport());

        // Load game config
        config = new GameConfig("config.json");

        // Preferences
        preferences = Gdx.app.getPreferences("SpaceInvader");

        // Init Background
        initBackground();

        // Init Screens
        initScreens();

        // Init input
        initInputProcessor();
    }

    private void initCursor() {

        Pixmap pixmap = new Pixmap(Gdx.files.internal("cursor.png"));
        int xHotspot = 16, yHotspot = 6;
        cursor = Gdx.graphics.newCursor(pixmap, xHotspot, yHotspot);
        pixmap.dispose();
        Gdx.graphics.setCursor(cursor);
    }

    private void initInputProcessor() {

        inputMultiplexer = new InputMultiplexer();
        Gdx.input.setInputProcessor(inputMultiplexer);
        inputMultiplexer.addProcessor(stage);
    }

    private void initScreens() {

        // Set up assetManger and default screen
        assetManager = new SpaceInvaderAssetManager();
        loadingScreen = new LoadingScreen(this, assetManager);
        setScreen(loadingScreen);
    }

    private void initBackground() {

        // Create background texture with color
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(Constants.BACKGROUND_COLOR);
        pm.fill();
        bgtex = new Texture(pm);
        pm.dispose();
    }

    @Override
    public void render() {

        ScreenUtils.clear(Constants.CLEAR_COLOR);
        if (screen != null)
            screen.render(Gdx.graphics.getDeltaTime());
    }

    @Override
    public void dispose() {

        batch.dispose();
        stage.dispose();
        assetManager.dispose();
        cursor.dispose();
    }

    @Override
    public void resize(int width, int height) {

        super.resize(width, height);
        viewport.update(width, height, true);
        stage.getViewport().update(width, height, true);
        swratio = (float) Constants.WORLD_WIDTH / viewport.getScreenWidth();
    }

    public GameConfig getConfig() {
        return config;
    }

    public float getWorldWidth() {
        return viewport.getWorldWidth();
    }

    public float getWorldHeight() {
        return viewport.getWorldHeight();
    }

    /**
     * Set current screen to home screen
     */
    public void setHomeScreen() {

        if (homeScreen == null)
            homeScreen = new HomeScreen(this);
        setScreen(homeScreen);
    }

    /**
     * Set the current screen to game screen
     */
    public void setGameScreen() {

        if (gameScreen == null)
            gameScreen = new GameScreen(this);
        setScreen(gameScreen);
    }
        /**
     * Set the current screen to game over screen
     */
    public void setGameOverScreen() {

        if (gameOverScreen == null)
            gameOverScreen = new GameOverScreen(this);
        setScreen(gameOverScreen);
    }
    public SpriteBatch getSpriteBatch() {
        return batch;
    }

    public Stage getStage() {
        return stage;
    }

    public Camera getCamera() {
        return camera;
    }

    public Preferences getPreferences() {
        return preferences;
    }

    public AssetManager getAssetManager() {
        return assetManager;
    }

    public InputMultiplexer getInputMuliplexer() {
        return inputMultiplexer;
    }

    public float getScreenToWorldRatio() {
        return swratio;
    }

    public Viewport getViewport() {
        return viewport;
    }

    public Texture getBackgroundTexture() {
        return bgtex;
    }
}
