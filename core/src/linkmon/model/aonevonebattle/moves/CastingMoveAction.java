package com.linkmon.model.aonevonebattle.moves;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.battles.MoveParticleRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateCast;

/* JADX INFO: loaded from: classes.dex */
public class CastingMoveAction implements IMoveAction {
    GameObject particleObject;
    private boolean running = false;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (!(animComp.getState() instanceof AnimationStateCast)) {
                animComp.setState(new AnimationStateCast(animComp));
            }
            if (animComp.isCurrentAnimationEnded() && ((MoveParticleRenderingComponent) this.particleObject.getRenderer()).getEffect().isComplete()) {
                ((OneVOneBattleComponent) target.getExtraComponents()).updateHealth();
                this.running = false;
                Gdx.app.log("Move", "running = false");
                ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                ((OneVOneBattleComponent) player.getExtraComponents()).setPlayingTurn(false);
                player.getWorld().removeObjectFromWorld(this.particleObject);
                ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
            }
        }
        return false;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public void setRunning(boolean value) {
        this.running = value;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean start(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp) {
        if (this.particleObject == null) {
            createParticleAttack(player, target);
        }
        this.running = true;
        return false;
    }

    private void createParticleAttack(GameObject player, GameObject target) {
        this.particleObject = new GameObject(1, 0, new MoveParticleRenderingComponent(), null, null, null);
        this.particleObject.direction = player.direction;
        this.particleObject.setPosition(player.getX(), player.getY());
        ((MoveParticleRenderingComponent) this.particleObject.getRenderer()).setAngle(target.getX() + ((target.direction * target.getWidth()) / 2.0f), target.getY(), this.particleObject);
        float pad = player.getWidth();
        if (player.direction == -1) {
            pad = 0.0f;
        }
        ((MoveParticleRenderingComponent) this.particleObject.getRenderer()).setParticleEffect(1, player.getX() + pad, player.getY() + (player.getHeight() / 2.0f));
        player.getWorld().addObjectToWorld(this.particleObject);
    }
}
