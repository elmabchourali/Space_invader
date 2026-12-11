package com.emg.sinvader;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Array;

/**
 * Constants
 * @author raizensoft.com
 */
public class Constants {

    // World and colors
    public static final Color BACKGROUND_COLOR = Color.valueOf("#01103b");
    public static final Color CLEAR_COLOR = Color.valueOf("#3c373e");
    public static final int WORLD_WIDTH = 9;
    public static final int WORLD_HEIGHT = 12;

    // ship settings
    public static final float SHIP_SIZE = 1f;
    public static final float SHIP_SPEED = 10f;
    public static final int SHIP_HP_MAX = 5;

    // bullet speed
    public static final float BULLET_SPEED = 25f;
    public static final float BULLET_SIZE = 0.5f;

    // alien 
    public static final float ALIEN_SIZE = 1f;
    public static final float ALIEN_SPEED = 3f;
    public static final int ALIEN_COUNT = 5;
    public static final float ALIENT_HIT_SIZE_DECREMENT = 0.25f;
    public static final Array<Color> ALIEN_COLORS = Array.with(Color.WHITE, Color.YELLOW, Color.GREEN, Color.MAGENTA);

    // explosion particles 
    public static final int PARTICLE_COUNT = 25;
    public static final float PARTICLE_RADIUS = 5f;
    public static final float PARTICLE_SPEED = 2f;
    public static final float PARTICLE_SIZE = 0.4f;

    // health bar
    public static final float HEART_SIZE = 0.5f;   // taille d'un cœur (unités du monde)
    public static final float HEART_SPACING = 0.1f;      // espace entre deux cœurs
    public static final float HEART_BAR_MARGIN = 0.2f;
}