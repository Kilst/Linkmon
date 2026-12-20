package com.linkmon.model.components.libgdx;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.IRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxRenderingComponent implements IRenderingComponent {
    protected LibgdxAnimationComponent animation;
    protected boolean flipped;
    protected int id;
    protected boolean isUpdated;
    protected Sprite sprite;

    public void setSprite(GameObject object) {
        this.sprite = new Sprite(ResourceLoader.getRegionFromId(object.getId()));
        object.setWidth(this.sprite.getWidth());
        object.setHeight(this.sprite.getHeight());
        this.sprite.setX(object.getX());
        this.sprite.setY(object.getY());
        this.id = object.getId();
    }

    public void removeSprite() {
        this.sprite = null;
    }

    public void setAnimation(LibgdxAnimationComponent animation, GameObject object) {
        this.animation = animation;
        object.setWidth(animation.getCurrentKeyFrame().getRegionWidth());
        object.setHeight(animation.getCurrentKeyFrame().getRegionHeight());
    }

    public LibgdxAnimationComponent getAnimationComponent() {
        return this.animation;
    }

    @Override // com.linkmon.model.components.IRenderingComponent
    public void update(GameObject object) {
        if (this.sprite != null) {
            updateSprite(object);
        }
        if (this.animation != null) {
            updateAnimation(object);
            this.animation.getCurrentAnimation();
        }
        linkmonCheck(object);
    }

    private void linkmonCheck(GameObject object) {
        if (object.getType() == 1 && ((LibgdxRenderingComponent) object.getRenderer()).isUpdated()) {
            ((LibgdxRenderingComponent) object.getRenderer()).setAnimation(new LinkmonAnimationComponent(object), object);
            ((LibgdxRenderingComponent) object.getRenderer()).setUpdated(false);
            ((LinkmonAnimationComponent) ((LibgdxRenderingComponent) object.getRenderer()).getAnimationComponent()).setState(new AnimationStateIdle((LinkmonAnimationComponent) ((LibgdxRenderingComponent) object.getRenderer()).getAnimationComponent()));
            object.setAABB();
        }
    }

    private void updateAnimation(GameObject object) {
        this.animation.update(object);
        if (object.direction == 1) {
            this.flipped = false;
        } else if (object.direction == -1) {
            this.flipped = true;
        }
        if (object.getId() != this.id) {
            this.animation.updateAnimations(object);
            this.id = object.getId();
        }
    }

    private void updateSprite(GameObject object) {
        if (object.direction == 1) {
            this.sprite.setFlip(false, false);
        } else if (object.direction == -1) {
            this.sprite.setFlip(true, false);
        }
        this.sprite.setX(object.getX());
        this.sprite.setY(object.getY());
        if (object.getId() != this.id) {
            setSprite(object);
            this.id = object.getId();
        }
    }

    public void draw(Batch batch, GameObject object) {
        if (this.sprite != null) {
            this.sprite.draw(batch);
            return;
        }
        if (this.animation != null && this.animation.getCurrentAnimation() != null) {
            if (this.flipped) {
                batch.draw(this.animation.getCurrentKeyFrame(), object.getX(), object.getY(), this.animation.getCurrentKeyFrame().getRegionWidth(), this.animation.getCurrentKeyFrame().getRegionHeight());
                return;
            }
            batch.draw(this.animation.getCurrentKeyFrame(), this.animation.getCurrentKeyFrame().getRegionWidth() + object.getX(), object.getY(), -this.animation.getCurrentKeyFrame().getRegionWidth(), this.animation.getCurrentKeyFrame().getRegionHeight());
        }
    }

    public Sprite getSprite() {
        return this.sprite;
    }

    @Override // com.linkmon.model.components.IRenderingComponent
    public void dispose() {
    }

    public void setUpdated(boolean update) {
        this.isUpdated = update;
    }

    public boolean isUpdated() {
        return this.isUpdated;
    }
}
