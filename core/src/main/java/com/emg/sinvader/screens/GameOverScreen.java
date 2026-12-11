package com.emg.sinvader.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.emg.sinvader.SpaceInvader;
import com.emg.sinvader.background.BackgroundHelper;
import com.emg.sinvader.sounds.SoundHelper;

/**
 * Écran de fin de partie : "GAME OVER", bouton RESTART (nouvelle partie)
 * et bouton MENU (retour à l'écran d'accueil).
 */
public class GameOverScreen implements Screen {

    private final SpaceInvader game;
    private final Stage stage;
    private final SpriteBatch batch;
    private final BackgroundHelper backgroundHelper;
    private final BitmapFont font;
    private final Label title;
    private final ImageButton restartBtn;
    private final ImageButton menuBtn;

    public GameOverScreen(SpaceInvader game) {

        this.game = game;
        this.stage = game.getStage();
        this.batch = game.getSpriteBatch();
        this.backgroundHelper = new BackgroundHelper(game);
        TextureAtlas atlas = game.getAssetManager().get("game.atlas", TextureAtlas.class);

        // Titre "GAME OVER" avec la police par défaut de libGDX
        font = new BitmapFont();
        font.getData().setScale(4f);
        title = new Label("GAME OVER", new Label.LabelStyle(font, Color.RED));

        // Bouton RESTART : relance une partie
        restartBtn = createButton(atlas, "RestartBtn");
        restartBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                restart();
            }
        });

        // Bouton MENU : retour à l'écran d'accueil
        menuBtn = createButton(atlas, "MenuBtn");
        menuBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                goToMenu();
            }
        });
    }

    /** Crée un bouton à partir de deux images de l'atlas : "Nom" et "NomDown" */
    private ImageButton createButton(TextureAtlas atlas, String name) {
        return new ImageButton(
                new TextureRegionDrawable(atlas.findRegion(name)),
                new TextureRegionDrawable(atlas.findRegion(name + "Down")));
    }

    private void restart() {
        SoundHelper.getInstance().playSwitch();
        game.setGameScreen();
    }

    private void goToMenu() {
        SoundHelper.getInstance().playSwitch();
        game.setHomeScreen();
    }

    @Override
    public void show() {

        stage.clear();

        // Redonne le contrôle des entrées au Stage pour que les boutons soient cliquables
        Gdx.input.setInputProcessor(game.getInputMuliplexer());

        // Mise en page centrée : titre, puis les deux boutons
        Table table = new Table();
        table.setFillParent(true);
        table.add(title).padBottom(40).row();
        table.add(restartBtn).padBottom(20).row();
        table.add(menuBtn);
        stage.addActor(table);
    }

    @Override
    public void render(float delta) {

        // Fond + étoiles
        game.getViewport().apply(true);
        batch.setProjectionMatrix(game.getCamera().combined);
        batch.begin();
        batch.draw(game.getBackgroundTexture(), 0, 0, game.getWorldWidth(), game.getWorldHeight());
        backgroundHelper.render(delta);
        batch.end();

        // Titre et boutons
        stage.getViewport().apply(true);
        stage.act(delta);
        stage.draw();

        // Raccourcis clavier
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) restart();
        else if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) goToMenu();
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        font.dispose();
    }
}