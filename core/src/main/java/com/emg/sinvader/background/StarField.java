package com.emg.sinvader.background;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.emg.sinvader.SpaceInvader;

/**
 * @author emg.shooter.com
 */

/**
 * StarField
 */
public class StarField {

    Array<Star> starList;

    public StarField(SpaceInvader game, int count) {

        // Reference to the Star texture region
        TextureAtlas atlas = game.getAssetManager().get("game.atlas", TextureAtlas.class);
        TextureRegion starTex = atlas.findRegion("Star");

        // Generate the star list
        starList = new Array<>();
        for (int i = 0; i < count; i++) {

            Star s = new Star(starTex, game.getWorldWidth(), game.getWorldHeight());
            starList.add(s);
        }
    }

    /**
     * Update and draw every stars in the list
     */
    public void updateDraw(Batch batch, float delta) {

        for (int i = 0; i < starList.size; i++) {
            Star s = starList.get(i);
            s.updateDraw(batch, delta);
        }
    }

    /**
     * Star sprite
     */
    public class Star extends Sprite {

        private static final float MAX_SPEED = 2f;
        private static final float MIN_SPEED = 0.01f;

        private static final float MAX_ALPHA = 0.2f;
        private static final float MIN_ALPHA = 0.1f;

        private static final float MAX_SCALE = 0.3f;
        private static final float MIN_SCALE = 0.05f;

        private float alpha;
        private float starSpeed;
        private float alphaDir = 1;
        private float worldWidth, worldHeight;

        public Star(TextureRegion tex, float worldWidth, float worldHeight) {

            super(tex);
            this.worldWidth = worldWidth;
            this.worldHeight = worldHeight;

            // Randomly generated states: scale, alpha, rotation, speed
            float scale = MathUtils.random(MIN_SCALE, MAX_SCALE);
            alphaDir = (Math.random() > 0.5f) ? 1 : -1;
            setBounds(0, 0, scale, scale);
            alpha = MathUtils.random(MIN_ALPHA, MAX_ALPHA);
            setPosition(MathUtils.random(worldWidth), MathUtils.random(worldHeight));
            setOriginCenter();
            setRotation(MathUtils.random(360));
            starSpeed = MathUtils.random(MIN_SPEED, MAX_SPEED);
        }

        public void update(float delta) {

            // Update star position
            float y = getY() - delta * starSpeed;

            // Update opacity
            alpha += alphaDir * delta * 0.5f;

            // Reset the star state if it goes off the screen's limit
            if (y < -0.5f) {
                // Move to the top edge
                y = worldHeight;
                // Randomly placed horizontally
                setX(MathUtils.random(worldWidth));
            }
            setY(y);

            // Invert the alpha state if it goes outside the alpha range
            if (alpha > MAX_ALPHA) {
                alphaDir = -1;
                alpha = MAX_ALPHA;
            } else if (alpha < MIN_ALPHA) {
                alphaDir = 1;
                alpha = MIN_ALPHA;
            }
            setAlpha(alpha);
        }

        /**
         * Update and draw sprite
         */
        public void updateDraw(Batch batch, float delta) {

            update(delta);
            draw(batch);
        }
    }
}