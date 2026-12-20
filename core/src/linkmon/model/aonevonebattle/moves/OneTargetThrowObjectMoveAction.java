package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateCast;

/* JADX INFO: loaded from: classes.dex */
public class OneTargetThrowObjectMoveAction implements IMoveAction {
    private boolean running = false;
    private GameObject throwObject;
    private Timer timer;
    private Timer timer2;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (!(animComp.getState() instanceof AnimationStateCast)) {
                animComp.setState(new AnimationStateCast(animComp));
            }
            if (this.throwObject.getX() == ((int) (target.getX() + (target.getWidth() / 2.0f))) && this.throwObject.getY() == ((int) (target.getY() + (target.getHeight() / 2.0f))) && this.timer.stopped) {
                this.timer.start();
            }
            if (this.timer.checkTimer()) {
                this.timer2.start();
                ((OneVOneBattleComponent) target.getExtraComponents()).updateHealth();
                player.getWorld().geteManager().notify(new ModelEvent(100, 109, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                player.getWorld().geteManager().notify(new ModelEvent(100, 3, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                player.getWorld().removeObjectFromWorld(this.throwObject);
                this.throwObject = null;
                this.running = false;
            }
        } else if (this.timer2.checkTimer()) {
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
        this.timer = new Timer(4L, false);
        this.timer2 = new Timer(2L, false);
        return false;
    }

    private void createParticleAttack(GameObject player, GameObject target) {
        this.throwObject = new GameObject(3, 0, new MoveRenderingComponent(), null, new OneVBattlePhysicsComponent(), null);
        this.throwObject.direction = player.direction;
        this.throwObject.setPosition(player.getX() + player.getHalfWidth(), player.getY() + player.getHalfHeight());
        ((OneVBattlePhysicsComponent) this.throwObject.getPhysicsComponent()).dashTo((int) (target.getX() + target.getHalfWidth()), (int) (target.getY() + target.getHalfHeight()), this.throwObject, 5);
        ((MoveRenderingComponent) this.throwObject.getRenderer()).setParticleEffect(((OneVOneBattleComponent) player.getExtraComponents()).getCurrentMove().getParticleId(), this.throwObject.getX() + (this.throwObject.getWidth() / 2.0f), this.throwObject.getY() + (this.throwObject.getHeight() / 2.0f));
        player.getWorld().addObjectToWorld(this.throwObject);
    }
}
