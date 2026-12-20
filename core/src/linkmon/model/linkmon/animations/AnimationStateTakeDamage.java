package com.linkmon.model.linkmon.animations;

import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateTakeDamage extends BaseAnimationState {
    public AnimationStateTakeDamage(IAnimationComponent animComp) {
        super(animComp);
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (animationComp.isCurrentAnimationEnded()) {
            if (((OneVOneBattleComponent) object.getExtraComponents()).getStatus().isAsleep()) {
                if (!(animationComp.getState() instanceof AnimationStateSleeping)) {
                    animationComp.setState(new AnimationStateSleeping(animationComp));
                    return;
                }
                return;
            }
            animationComp.setState(new AnimationStateIdle(animationComp));
        }
    }
}
