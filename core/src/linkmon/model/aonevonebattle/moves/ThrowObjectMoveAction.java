package com.linkmon.model.aonevonebattle.moves;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateCast;

/* JADX INFO: loaded from: classes.dex */
public class ThrowObjectMoveAction implements IMoveAction {
    GameObject throwObject;
    Timer timer;
    private boolean running = false;
    int x1 = Input.Keys.NUMPAD_6;
    int y1 = ParticleIds.BOUNCE;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (this.throwObject.getX() == ((int) (player.getX() + (((player.getWidth() / 2.0f) + this.x1) * player.direction))) && this.throwObject.getY() == ((int) (player.getY() + (player.getHeight() / 2.0f) + this.y1))) {
                ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).dashTo((int) target.getX(), (int) target.getY(), this.throwObject, 20);
            }
            if (this.throwObject.getX() == ((int) target.getX()) && this.throwObject.getY() == ((int) target.getY()) && !this.timer.checkTimer()) {
                ((OneVOneBattleComponent) target.getExtraComponents()).updateHealth();
                player.getWorld().geteManager().notify(new ModelEvent(100, 109, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                player.getWorld().geteManager().notify(new ModelEvent(100, 3, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                player.getWorld().removeObjectFromWorld(this.throwObject);
                this.timer.start();
                this.running = false;
                this.throwObject = null;
            }
        }
        if (this.timer.checkTimer()) {
            ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
            Gdx.app.log("Move1", "running = false");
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
        this.timer = new Timer(2L, false);
        if (!(animComp.getState() instanceof AnimationStateCast)) {
            animComp.setState(new AnimationStateCast(animComp));
        }
        return false;
    }

    private void createParticleAttack(GameObject player, GameObject target) {
        this.throwObject = new GameObject(3, 0, new MoveRenderingComponent(), null, new OneVBattlePhysicsComponent(), null);
        this.throwObject.direction = player.direction;
        this.throwObject.setPosition(player.getX() + ((player.getWidth() / 2.0f) * player.direction), player.getY() + (player.getHeight() / 2.0f));
        player.getWorld().addObjectToWorld(this.throwObject);
        ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).update(this.throwObject, null);
        ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).dashTo((int) (player.getX() + (((player.getWidth() / 2.0f) + this.x1) * player.direction)), (int) (player.getY() + (player.getHeight() / 2.0f) + this.y1), this.throwObject, 20);
        ((MoveRenderingComponent) this.throwObject.getRenderer()).setParticleEffect(((OneVOneBattleComponent) player.getExtraComponents()).getCurrentMove().getParticleId(), this.throwObject.getX() + (this.throwObject.getWidth() / 2.0f), this.throwObject.getY() + (this.throwObject.getHeight() / 2.0f));
    }
}
