package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateCast;

/* JADX INFO: loaded from: classes.dex */
public class TrajectoryMoveAction implements IMoveAction {
    private int objectId;
    private int onHitParticleId;
    private GameObject throwObject;
    private Timer timer;
    private Timer timer2;
    private boolean running = false;
    private boolean useGravity = true;

    public TrajectoryMoveAction(int onHitParticleId, int objectId) {
        this.objectId = -1;
        this.onHitParticleId = onHitParticleId;
        this.objectId = objectId;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (this.timer.ended && this.useGravity && (this.throwObject.getY() <= target.getY() || this.throwObject.getX() == target.getX())) {
                this.timer.start();
                if (this.onHitParticleId != -1) {
                    player.getWorld().geteManager().notify(new ModelEvent(100, this.onHitParticleId, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                }
                ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                player.getWorld().removeObjectFromWorld(this.throwObject);
                this.throwObject = null;
            } else if (this.timer.checkTimer()) {
                ((OneVOneBattleComponent) target.getExtraComponents()).updateHealth();
                player.getWorld().geteManager().notify(new ModelEvent(100, 109, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                player.getWorld().geteManager().notify(new ModelEvent(100, 3, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                this.timer2.start();
                this.running = false;
            }
        }
        if (this.timer2.checkTimer()) {
            ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
            this.throwObject = null;
        }
        return false;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public void setRunning(boolean value) {
        this.running = value;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean start(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp) {
        if (this.throwObject == null) {
            createParticleAttack(player, target);
        }
        this.running = true;
        this.timer = new Timer(1L, false);
        this.timer2 = new Timer(1L, false);
        if (!(animComp.getState() instanceof AnimationStateCast)) {
            animComp.setState(new AnimationStateCast(animComp));
        }
        return false;
    }

    private void createParticleAttack(GameObject player, GameObject target) {
        this.throwObject = new GameObject(this.objectId, 0, new MoveRenderingComponent(), null, new OneVBattlePhysicsComponent(), null);
        this.throwObject.direction = player.direction;
        this.throwObject.setPosition(player.getX(), player.getY() + 1.0f);
        ((MoveRenderingComponent) this.throwObject.getRenderer()).setSprite(this.throwObject);
        ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).setGravity(this.useGravity);
        ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).setTarget(target.getX(), target.getY());
        float distance = target.getX() - this.throwObject.getX();
        if (distance < 0.0f) {
            distance += target.getX() + target.getWidth() + this.throwObject.getWidth();
        }
        ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).applyTrajectory(distance, (this.throwObject.direction * 45) + 270);
        ((MoveRenderingComponent) this.throwObject.getRenderer()).setParticleEffect(((OneVOneBattleComponent) player.getExtraComponents()).getCurrentMove().getParticleId(), this.throwObject.getX() + (this.throwObject.getWidth() / 2.0f), this.throwObject.getY() + (this.throwObject.getHeight() / 2.0f));
        player.getWorld().addObjectToWorld(this.throwObject);
    }
}
