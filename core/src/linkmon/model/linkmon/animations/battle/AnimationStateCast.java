package com.linkmon.model.linkmon.animations.battle;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.BaseAnimationState;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateCast extends BaseAnimationState {
    public AnimationStateCast(IAnimationComponent animComp) {
        super(animComp);
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (animationComp.isCurrentAnimationEnded()) {
            if (((BattleExtraComponent) object.getExtraComponents()).getCurrentMove().getId() == 1) {
                ((BattleExtraComponent) object.getExtraComponents()).getBattle().updateHealing((BattleExtraComponent) ((BattleExtraComponent) object.getExtraComponents()).getTarget().getExtraComponents());
                Gdx.app.log("ANIMATIONSTATECAST", "Healing");
            } else {
                ((BattleExtraComponent) ((BattleExtraComponent) object.getExtraComponents()).getTarget().getExtraComponents()).updateDamage();
                Gdx.app.log("ANIMATIONSTATECAST", "Damaging");
            }
            object.getPhysicsComponent().setMoveTo(((BattleExtraComponent) object.getExtraComponents()).getStartX(), ((BattleExtraComponent) object.getExtraComponents()).getStartY());
            animationComp.setState(new AnimationStateWalkTo(animationComp, ((BattleExtraComponent) object.getExtraComponents()).getStartX(), ((BattleExtraComponent) object.getExtraComponents()).getStartY(), true));
        }
    }
}
