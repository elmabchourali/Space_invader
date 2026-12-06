package com.emg.sinvader.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.math.Rectangle;

/**
 * Classe mère abstraite de tous les objets du jeu qui ont une position,
 * une taille, une animation et une zone de collision (Ship, Alien).
 *
 * - Abstraction  : on ne peut pas créer une "Entity" seule, seulement un Ship ou un Alien.
 * - Héritage     : Ship et Alien récupèrent position, taille, hitbox, animation et render().
 * - Polymorphisme: update() et reset() sont redéfinies par chaque sous-classe.
 */
public abstract class Entity {

    protected float x, y;      // position du centre, en unités du monde
    protected float size;      // taille en unités du monde
    protected float etime;     // temps écoulé, sert à choisir la frame de l'animation
    protected Animation<AtlasRegion> animation;
    protected final Rectangle bound = new Rectangle();   // zone de collision (hitbox)

    protected Entity(Animation<AtlasRegion> animation, float size) {
        this.animation = animation;
        this.size = size;
    }

    /** Logique propre à chaque entité (déplacement...). Appelée à chaque image. */
    protected abstract void update(float delta);

    /** Remet l'entité dans son état de départ. */
    public abstract void reset();

    /**
     * Méthode "template" : le déroulé est le même pour toutes les entités,
     * seules les étapes update(), getTint() et getHitboxScale() changent.
     */
    public void render(SpriteBatch batch, float delta) {
        etime += delta;
        update(delta);
        updateBound();
        batch.setColor(getTint());
        batch.draw(animation.getKeyFrame(etime), x - size * 0.5f, y - size * 0.5f, size, size);
        batch.setColor(Color.WHITE);
    }

    /** Place la hitbox au centre de l'entité, réduite selon getHitboxScale(). */
    protected void updateBound() {
        float s = size * getHitboxScale();
        bound.set(x - s * 0.5f, y - s * 0.5f, s, s);
    }

    /** Proportion de la taille utilisée pour la hitbox. Redéfinissable. */
    protected float getHitboxScale() {
        return 1f;
    }

    /** Couleur appliquée au sprite. Redéfinissable (les aliens sont colorés). */
    protected Color getTint() {
        return Color.WHITE;
    }

    /** Collision entre deux entités, quel que soit leur type. */
    public boolean collidesWith(Entity other) {
        return bound.overlaps(other.bound);
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getSize() { return size; }
    public Rectangle getBound() { return bound; }
}
