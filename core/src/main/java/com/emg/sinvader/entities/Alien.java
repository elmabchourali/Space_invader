package com.emg.sinvader.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.math.MathUtils;
import com.emg.sinvader.Constants;
import com.emg.sinvader.sounds.SoundHelper;

/**
 * Alien : une Entity qui descend en zigzag, rétrécit quand on la touche, et réapparaît en haut.
 */
public class Alien extends Entity {

    private float ox;       // position X d'origine, centre du zigzag
    private float speed;    // vitesse de descente
    private int dir;        // sens du zigzag : 1 ou -1
    private Color color;

    /** L'animation est partagée par tous les aliens (une seule en mémoire). */
    public Alien(Animation<AtlasRegion> animation) {
        super(animation, Constants.ALIEN_SIZE);
    }

    @Override
    protected void update(float delta) {
        if (x > ox + size || x < ox - size) dir = -dir;
        x += dir * delta;
        y -= speed * delta;
        if (y <= 0) reset();
    }

    @Override
    protected Color getTint() {
        return color;
    }

    @Override
    public void reset() {
        etime = 0;
        color = Constants.ALIEN_COLORS.random();
        dir = 1;
        speed = MathUtils.random(Constants.ALIEN_SPEED * 0.5f, Constants.ALIEN_SPEED * 1.5f);
        size = MathUtils.random(Constants.ALIEN_SIZE * 0.5f, Constants.ALIEN_SIZE * 1.5f);
        x = MathUtils.random(Constants.ALIEN_SIZE * 0.5f, Constants.WORLD_WIDTH - Constants.ALIEN_SIZE * 0.5f);
        y = MathUtils.random(Constants.WORLD_HEIGHT, Constants.WORLD_HEIGHT * 1.5f);
        ox = x;
        updateBound();
    }

    /** L'alien rétrécit à chaque impact ; la hitbox suit automatiquement (updateBound). */
    public void getHit() {
        SoundHelper.getInstance().playHit();
        size -= Constants.ALIENT_HIT_SIZE_DECREMENT;
        if (size <= 0) {
            size = 0;
            SoundHelper.getInstance().playDisappear();
        }
    }

    public boolean isDead() {
        return size <= 0;
    }

    public Color getColor() {
        return color;
    }
}
