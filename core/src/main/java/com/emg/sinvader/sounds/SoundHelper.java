package com.emg.sinvader.sounds;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

/**
 * SoundHelper
 * @author raizensoft.com
 */
public class SoundHelper {

    private static SoundHelper instance;
    private final Sound switchSound;
    private final Sound shootSound;
    private final Sound hitSound;
    private final Sound explosionSound;
    private final Sound disappearSound;
    public boolean isMuted;
    // Sound and music ids
    private long switchId;

    private SoundHelper() {

        switchSound = Gdx.audio.newSound(Gdx.files.internal("sounds/Switch.mp3"));
        shootSound = Gdx.audio.newSound(Gdx.files.internal("sounds/Shoot.mp3"));
        hitSound = Gdx.audio.newSound(Gdx.files.internal("sounds/Hit.mp3"));
        explosionSound = Gdx.audio.newSound(Gdx.files.internal("sounds/Explosion.mp3"));
        disappearSound = Gdx.audio.newSound(Gdx.files.internal("sounds/Disappear.mp3"));
        isMuted = false;
    }

    public static SoundHelper getInstance() {
        if (instance == null)
            instance = new SoundHelper();
        return instance;
    }

    /**
     * Dispose all sounds
     */
    public void dispose() {
        switchSound.dispose();
    }

    public void playSwitch() {
        switchId = switchSound.play();
    }
    public void playShoot() {
        shootSound.play();
    }
    public void playHit() {
        hitSound.play();
    }
    public void playExplosion() {
        explosionSound.play();
    }
    public void playDisappear() {
        disappearSound.play();
    }
}
