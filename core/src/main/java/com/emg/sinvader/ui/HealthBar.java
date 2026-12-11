package com.emg.sinvader.ui;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.emg.sinvader.Constants;

/**
 * Affiche les HP du vaisseau sous forme de cœurs, en haut à gauche.
 */
public class HealthBar {  

    private final TextureRegion fullHeart;
    private final TextureRegion emptyHeart;

    public HealthBar(TextureAtlas atlas) {
        fullHeart = atlas.findRegion("Heart");
        emptyHeart = atlas.findRegion("HeartEmpty");
    }

    public void render(SpriteBatch batch, int hp, int maxHp) {
        float y = Constants.WORLD_HEIGHT - Constants.HEART_BAR_MARGIN - Constants.HEART_SIZE;
        for (int i = 0; i < maxHp; i++) {
            float x = Constants.HEART_BAR_MARGIN + i * (Constants.HEART_SIZE + Constants.HEART_SPACING);
            TextureRegion heart = (i < hp) ? fullHeart : emptyHeart;
            batch.draw(heart, x, y, Constants.HEART_SIZE, Constants.HEART_SIZE);
        }
    }
}
