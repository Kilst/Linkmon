package com.linkmon.model.linkmon.animations.battle;

import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.battles.MoveParticleRenderingComponent;
import com.linkmon.model.battles.MovePhysicsComponent;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;
import com.linkmon.model.linkmon.animations.BaseAnimationState;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateWalkTo extends BaseAnimationState {
    float moveToX;
    float moveToY;
    boolean returningHome;

    public AnimationStateWalkTo(IAnimationComponent animComp, float moveToX, float moveToY, boolean returningHome) {
        super(animComp);
        this.moveToX = moveToX;
        this.moveToY = moveToY;
        this.returningHome = returningHome;
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (this.returningHome) {
            ((BattleExtraComponent) object.getExtraComponents()).updateEnergy(((BattleExtraComponent) object.getExtraComponents()).getBattleLinkmon().getEnergy());
        }
        if ((!this.returningHome && object.getX() == this.moveToX && object.getY() == this.moveToY) || ((BattleExtraComponent) object.getExtraComponents()).getStatus().isDefending()) {
            BattleExtraComponent component = (BattleExtraComponent) object.getExtraComponents();
            if (component.getStatus().isAttacking()) {
                animationComp.setState(new AnimationStateAttack(animationComp));
                GameObject move = new GameObject(100, 4, new MoveParticleRenderingComponent(), null, new MovePhysicsComponent(), null);
                move.setPosition(object.getX() + (object.getWidth() / 2.0f), object.getY() + (object.getHeight() / 2.0f));
                ((MoveParticleRenderingComponent) move.getRenderer()).setAngle(component.getTarget().getX() + (component.getTarget().getWidth() / 2.0f), component.getTarget().getY() + (component.getTarget().getHeight() / 2.0f), move);
                ((MoveParticleRenderingComponent) move.getRenderer()).setParticleEffect(component.getCurrentMove().getType(), object.getX() + (object.getWidth() / 2.0f), object.getY() + (object.getHeight() / 2.0f));
                object.getWorld().addObjectToWorld(move);
                return;
            }
            if (component.getStatus().isCasting()) {
                animationComp.setState(new AnimationStateCast(animationComp));
                return;
            } else if (component.getStatus().isDefending()) {
                animationComp.setState(new AnimationStateDefend(animationComp));
                return;
            } else {
                animationComp.setState(new AnimationStateIdle(animationComp));
                return;
            }
        }
        if (this.returningHome && object.getX() == this.moveToX && object.getY() == this.moveToY) {
            animationComp.setState(new AnimationStateIdle(animationComp));
            ((BattleExtraComponent) object.getExtraComponents()).setPlayingTurn(false);
            ((BattleExtraComponent) object.getExtraComponents()).getBattle().updatePoison((BattleExtraComponent) object.getExtraComponents());
            ((BattleExtraComponent) object.getExtraComponents()).updatePoisonDamage();
            object.direction *= -1;
        }
    }
}
