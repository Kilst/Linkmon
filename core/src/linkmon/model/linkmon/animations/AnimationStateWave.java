package com.linkmon.model.linkmon.animations;

import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateWave extends BaseAnimationState {
    public AnimationStateWave(IAnimationComponent animComp) {
        super(animComp);
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (animationComp.isCurrentAnimationEnded() || object.isMoving) {
            animationComp.setState(new AnimationStateIdle(animationComp));
        }
    }
}
