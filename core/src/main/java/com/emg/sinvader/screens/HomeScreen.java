package com.emg.sinvader.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.emg.sinvader.SpaceInvader;
import com.emg.sinvader.background.BackgroundHelper;
import com.emg.sinvader.sounds.SoundHelper;

/**
 * HomeScreen
 */
public class HomeScreen implements Screen {

    private final SpaceInvader game;
    private final Stage stage;
    private final TextureAtlas atlas;
    private final SpriteBatch batch;
    private final BackgroundHelper backgroundHelper;
    private Image gameTitle;
    private ImageButton playBtn;
    //    private final AtlasRegion backgroundTex;
    private float titleWidth;
    private float titleHeight;
    private Texture bgtex;

    public HomeScreen(SpaceInvader game) {

        this.game = game;
        this.stage = game.getStage();
        this.batch = game.getSpriteBatch();
        this.atlas = game.getAssetManager().get("game.atlas", TextureAtlas.class);
        
        // Add background helper
        this.backgroundHelper = new BackgroundHelper(game);
        buildUi();
    }

    private void buildUi() {

        // Game title
        gameTitle = new Image(new Texture(Gdx.files.internal("GameTitle.png")));
        titleWidth = game.getViewport().getScreenWidth() * 0.95f;
        titleHeight = titleWidth * gameTitle.getHeight() / gameTitle.getWidth();
        gameTitle.setSize(titleWidth, titleHeight);
        gameTitle.setOrigin(Align.center);

        // Button
        playBtn = new ImageButton(
            new TextureRegionDrawable(atlas.findRegion("PlayBtn")),
            new TextureRegionDrawable(atlas.findRegion("PlayBtnDown")));

        float playBtnRatio = playBtn.getWidth() / playBtn.getHeight();
        float playBtnWidth = titleWidth * 0.5f;
        float playBtnHeight = playBtnWidth / playBtnRatio;
        playBtn.getImageCell().width(playBtnWidth).height(playBtnHeight);

        playBtn.addListener(new ClickListener() {

            @Override
            public void clicked(InputEvent event, float x, float y) {

                super.clicked(event, x, y);
                SoundHelper.getInstance().playSwitch();
                game.setGameScreen();
            }
        });
        bgtex = game.getBackgroundTexture();
    }

    @Override
    public void show() {

        stage.clear();
        Gdx.input.setInputProcessor(game.getInputMuliplexer());

        // Game title
        stage.addActor(gameTitle);
        float graphicsHeight = Gdx.graphics.getHeight();

        gameTitle.setPosition(
            (Gdx.graphics.getWidth() - titleWidth) * 0.5f,
            (graphicsHeight - titleHeight) * 0.5f + titleWidth * 0.25f);
        gameTitle.setScale(0.001f);

        // GameTitle transition
        gameTitle.addAction(
            Actions.delay(0.5f, Actions.scaleTo(1f, 1f, 1.5f, Interpolation.swingOut)));

        // Show Play button with floating animation
        stage.addActor(playBtn);
        playBtn.setPosition(
            (Gdx.graphics.getWidth() - playBtn.getWidth()) * 0.5f,
            (graphicsHeight - titleHeight) * 0.5f - playBtn.getHeight());
        float moveY = titleHeight * 0.1f;
        playBtn.setColor(1, 1, 1, 0);
        playBtn.addAction(Actions.delay(0.75f, Actions.fadeIn(0.35f)));
        playBtn.addAction(
            Actions.forever(
                Actions.sequence(
                    Actions.moveBy(0, moveY, 1f, Interpolation.linear),
                    Actions.moveBy(0, -moveY, 1f, Interpolation.linear)
                )));
    }

    @Override
    public void render(float delta) {

        game.getViewport().apply(true);
        batch.setProjectionMatrix(game.getCamera().combined);
        batch.begin();

        // Render background
        batch.draw(bgtex, 0, 0, game.getWorldWidth(), game.getWorldHeight());
        // Render starfield
        backgroundHelper.render(delta);
        batch.end();

        // Draw stage actors
        stage.getViewport().apply(true);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
    }
}
