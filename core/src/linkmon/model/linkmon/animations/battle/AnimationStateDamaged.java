package com.linkmon.model.linkmon.animations.battle;

import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;
import com.linkmon.model.linkmon.animations.BaseAnimationState;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateDamaged extends BaseAnimationState {
    public AnimationStateDamaged(IAnimationComponent animComp) {
        super(animComp);
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (animationComp.isCurrentAnimationEnded()) {
            animationComp.setState(new AnimationStateIdle(animationComp));
        }
    }
}
