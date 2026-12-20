package com.linkmon.model.components.libgdx;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.IAnimationState;

/* JADX INFO: loaded from: classes.dex */
public abstract class LibgdxAnimationComponent implements IAnimationComponent {
    protected Animation currentAnimation;
    protected IAnimationState state;
    protected float elapsedTime = 0.0f;
    protected boolean isPlaying = false;
    protected boolean looping = true;
    protected boolean flipped = false;

    protected abstract void updateCurrentAnimation();

    public Animation getCurrentAnimation() {
        return this.currentAnimation;
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public void update(GameObject object) {
        if (this.state != null) {
            this.state.update(this, object);
        }
        updateCurrentAnimation();
        this.elapsedTime += Gdx.graphics.getDeltaTime();
        if (this.currentAnimation.isAnimationFinished(this.elapsedTime) && this.looping) {
            this.elapsedTime = 0.0f;
        }
        if (object.getWidth() == 0.0f) {
            object.setWidth(this.currentAnimation.getKeyFrames()[0].getRegionWidth());
            object.setHeight(this.currentAnimation.getKeyFrames()[0].getRegionHeight());
        }
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public void setState(IAnimationState state) {
        this.state = state;
    }

    public TextureRegion getCurrentKeyFrame() {
        return this.currentAnimation.getKeyFrame(this.elapsedTime);
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public boolean isCurrentAnimationEnded() {
        return this.currentAnimation.isAnimationFinished(this.elapsedTime);
    }
}
