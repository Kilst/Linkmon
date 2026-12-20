package com.linkmon.model.linkmon.animations.battle;

import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;
import com.linkmon.model.linkmon.animations.BaseAnimationState;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateDefend extends BaseAnimationState {
    public AnimationStateDefend(IAnimationComponent animComp) {
        super(animComp);
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (animationComp.isCurrentAnimationEnded()) {
            ((BattleExtraComponent) object.getExtraComponents()).getBattle().updatePoison((BattleExtraComponent) object.getExtraComponents());
            ((BattleExtraComponent) object.getExtraComponents()).updatePoisonDamage();
            animationComp.setState(new AnimationStateIdle(animationComp));
            ((BattleExtraComponent) object.getExtraComponents()).setPlayingTurn(false);
        }
    }
}
