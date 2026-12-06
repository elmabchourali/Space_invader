package com.emg.sinvader.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.emg.sinvader.SpaceInvader;

/**
 * LoadingScreen
 */
public class LoadingScreen implements Screen {

    private final SpaceInvader game;
    private final AssetManager assetManager;

    public LoadingScreen(SpaceInvader game, AssetManager assetManager) {

        this.game = game;
        this.assetManager = assetManager;
    }

    @Override
    public void render(float delta) {

        if (assetManager.update(40)) {

//            System.out.println("Done loading");

            game.setHomeScreen();
        }
    }

    @Override
    public void show() {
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
