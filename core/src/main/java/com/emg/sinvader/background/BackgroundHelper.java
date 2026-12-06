package com.emg.sinvader.background;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.emg.sinvader.SpaceInvader;

/**
 * @author emg.shooter.com
 */

/**
 * Helper class to draw background and its elements: Starfield
 */
public class BackgroundHelper {

    private static final int STAR_COUNT = 60;

    SpaceInvader game;

    private SpriteBatch batch;
    private StarField starField;

    public BackgroundHelper(SpaceInvader game) {

        this.game = game;
        this.batch = game.getSpriteBatch();

        // Init starfield
        starField = new StarField(game, STAR_COUNT);
    }

    /**
     * Render background
     */
    public void render(float delta) {

        // Starfield
        starField.updateDraw(batch, delta);
    }
}