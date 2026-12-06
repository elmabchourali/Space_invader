package com.emg.sinvader.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.emg.sinvader.Constants;
import com.badlogic.gdx.utils.Pool.Poolable;



public class Explosion implements Poolable {

    public float etime, x, y, alpha;
    boolean isDone;
    private Array<Particle> plist;
    private Color color;

    public Explosion() {

        plist = new Array<>();
        for (int i = 0; i < Constants.PARTICLE_COUNT; i++)
            plist.add(new Particle());
        // Pick a random color for a new explosion
        color = Constants.ALIEN_COLORS.random();
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        reset();
    }

    /**
     * Draw the list of particles
     */
    public void render(SpriteBatch batch, AtlasRegion frame, float delta) {

        if (isDone) return;
        etime += delta;
        alpha -= delta * 0.75f;
        if (alpha < 0) isDone = true;
        batch.setColor(color.r, color.g, color.b, alpha);
        for (Particle particle : plist) {
            particle.x += (particle.tx - particle.x) * delta * Constants.PARTICLE_SPEED;
            particle.y += (particle.ty - particle.y) * delta * Constants.PARTICLE_SPEED;
            batch.draw(frame, x + particle.x, y + particle.y,
                    Constants.PARTICLE_SIZE * 0.5f, Constants.PARTICLE_SIZE * 0.5f,
                    Constants.PARTICLE_SIZE, Constants.PARTICLE_SIZE, 1, 1, particle.localAngle);
        }
        batch.setColor(1, 1, 1, 1);
    }

    public void setColor(Color color) {
        this.color = color.cpy();
    }

    @Override
    public void reset() {

        etime = 0;
        alpha = 1;
        isDone = false;
        color = Color.WHITE;
        color = Constants.ALIEN_COLORS.random();
        for (Particle particle : plist) particle.reset();
    }

    class Particle {

        public float x, y, tx, ty, size, localAngle;

        /**
         * Reset particle state
         */
        public void reset() {

            float directionAngle = MathUtils.random(0, 360);
            float radius = MathUtils.random(Constants.PARTICLE_RADIUS * 0.5f, Constants.PARTICLE_RADIUS * 1.5f);
            tx = radius * MathUtils.cosDeg(directionAngle);
            ty = radius * MathUtils.sinDeg(directionAngle);
            x = y = 0;
            localAngle = MathUtils.random(0, 360);
        }
    }
}