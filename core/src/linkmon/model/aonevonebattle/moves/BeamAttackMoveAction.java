package com.linkmon.model.aonevonebattle.moves;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEmitter;
import com.badlogic.gdx.math.Vector2;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateCast;

/* JADX INFO: loaded from: classes.dex */
public class BeamAttackMoveAction implements IMoveAction {
    GameObject particleObject;
    private boolean running = false;
    Timer timer;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (((MoveRenderingComponent) this.particleObject.getRenderer()).getEffect().isComplete()) {
                ((OneVOneBattleComponent) target.getExtraComponents()).updateHealth();
                this.running = false;
                Gdx.app.log("Move", "running = false");
                ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                player.getWorld().removeObjectFromWorld(this.particleObject);
                player.getWorld().geteManager().notify(new ModelEvent(100, 109, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                this.particleObject = null;
                this.timer.start();
            }
        } else if (this.timer.checkTimer()) {
            ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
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
        this.timer = new Timer(1L, false);
        if (!(animComp.getState() instanceof AnimationStateCast)) {
            animComp.setState(new AnimationStateCast(animComp));
        }
        return false;
    }

    private void createParticleAttack(GameObject player, GameObject target) {
        this.particleObject = new GameObject(1, 0, new MoveRenderingComponent(), null, new OneVBattlePhysicsComponent(), null);
        this.particleObject.direction = player.direction;
        this.particleObject.setPosition(player.getX() + player.getHalfWidth() + (player.getHalfWidth() * player.direction), player.getY() + player.getHalfHeight());
        ((OneVBattlePhysicsComponent) this.particleObject.getPhysicsComponent()).setAngle(target.getX() + ((target.direction * target.getWidth()) / 2.0f), target.getY() + target.getHalfHeight(), this.particleObject);
        float pad = player.getWidth();
        if (player.direction == -1) {
            pad = 0.0f;
        }
        ((MoveRenderingComponent) this.particleObject.getRenderer()).setParticleEffect(((OneVOneBattleComponent) player.getExtraComponents()).getCurrentMove().getParticleId(), player.getX() + pad, player.getY() + player.getHalfHeight());
        ParticleEffect eff = ((MoveRenderingComponent) this.particleObject.getRenderer()).getEffect();
        float angle = ((OneVBattlePhysicsComponent) this.particleObject.getPhysicsComponent()).getAngle();
        for (ParticleEmitter emitter : eff.getEmitters()) {
            emitter.getAngle().setHigh((-angle) - 45.0f);
            emitter.getAngle().setHighMax((-angle) + 45.0f);
            emitter.getAngle().setLow(-angle);
            emitter.getRotation().setLow((-angle) + 90.0f);
            float distance = Vector2.dst(this.particleObject.getX(), this.particleObject.getY(), target.getX() + target.getHalfWidth(), target.getY());
            int duration = (int) ((distance / 600.0f) * 1000.0f);
            Gdx.app.log("BeamAttack", "Duration: " + duration + "ms");
            emitter.getDuration().setLow(duration);
            emitter.getLife().setLow(0.0f);
            if (emitter.getLife().getHighMin() == 1000.0f || emitter.getLife().getHighMax() == 1000.0f) {
                emitter.getLife().setHigh(duration, duration);
            }
        }
        eff.start();
        player.getWorld().addObjectToWorld(this.particleObject);
    }
}
