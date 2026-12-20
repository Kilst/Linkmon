package com.linkmon.model.linkmon.animations;

import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateWalk extends BaseAnimationState {
    public AnimationStateWalk(IAnimationComponent animComp) {
        super(animComp);
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        animationComp.setState(this);
        if (!object.isMoving) {
            animationComp.setState(new AnimationStateIdle(animationComp));
        }
    }
}
