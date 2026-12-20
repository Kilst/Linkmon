package com.linkmon.model.linkmon.animations;

import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateIdle extends BaseAnimationState {
    float time;

    public AnimationStateIdle(IAnimationComponent animComp) {
        super(animComp);
        this.time = 0.0f;
        this.time = System.currentTimeMillis();
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        animationComp.setState(this);
        if (System.currentTimeMillis() - this.time > 45.0f && object.isMoving) {
            animationComp.setState(new AnimationStateWave(animationComp));
        } else if (object.isMoving) {
            animationComp.setState(new AnimationStateWalk(animationComp));
        }
    }
}
