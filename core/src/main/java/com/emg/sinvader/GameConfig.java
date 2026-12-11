package com.emg.sinvader;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;


/**
 * GameConfig contains configurable game data such as stage level data and gameplay parameters
 */
public class GameConfig {

    public int totalLevels;

    public GameConfig(String path) {
        parseConfig(path);
    }

    public void parseConfig(String path) {

        String configString = Gdx.files.internal(path).readString();
        JsonValue root = new JsonReader().parse(configString);
    }
}
