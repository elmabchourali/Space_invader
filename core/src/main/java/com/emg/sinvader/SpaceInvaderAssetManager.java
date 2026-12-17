package com.emg.sinvader;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

/**
 * SpaceInvaderAssetManager
 */
public class SpaceInvaderAssetManager extends AssetManager {

    private Music backgroundMusic;

    public SpaceInvaderAssetManager() {

        super();
        loadDefaultAssets();
    }

    private void loadDefaultAssets() {

        // TextureAtlas
        load("game.atlas", TextureAtlas.class);
        load("sounds/ThroughSpace.mp3", Music.class);
    }
    public void playBackgroundMusic() {
        if (backgroundMusic == null) {
            backgroundMusic = get("sounds/ThroughSpace.mp3", Music.class);
            backgroundMusic.setLooping(true);  
        }
        if (!backgroundMusic.isPlaying()) {
            backgroundMusic.play();
        }
    }
}