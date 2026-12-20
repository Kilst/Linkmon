package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVBattleRenderingComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;

/* JADX INFO: loaded from: classes.dex */
public class ItemMoveAction implements IMoveAction {
    private Timer timer;
    private boolean running = false;
    private boolean timerEnded = false;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) throws Throwable {
        if (this.running) {
            if (!(animComp.getState() instanceof AnimationStateAttack)) {
                animComp.setState(new AnimationStateAttack(animComp));
                player.getWorld().addObjectToWorld(move.getObject());
                move.getObject().setPosition(640.0f, 360.0f);
                this.timer.start();
            }
            if (this.timer.checkTimer() && !this.timerEnded) {
                OneVBattlePhysicsComponent m = new OneVBattlePhysicsComponent();
                move.getObject().setPhysicsComponent(m);
                m.dashTo((int) player.getX(), (int) player.getY(), move.getObject(), 20);
                this.timerEnded = true;
            }
            if (move.getObject().getX() == player.getX() && move.getObject().getY() == player.getY()) {
                player.getWorld().removeObjectFromWorld(move.getObject());
                if (animComp.isCurrentAnimationEnded()) {
                    this.running = false;
                    ((OneVBattleRenderingComponent) player.getRenderer()).setParticleEffect(105, player.getX() + (player.getWidth() / 2.0f), player.getY());
                    if (move.getId() == 1) {
                        ((OneVOneBattleComponent) player.getExtraComponents()).setHealing(move.getDamage());
                        ((OneVOneBattleComponent) player.getExtraComponents()).updateHealing();
                    } else if (move.getId() == 2) {
                        ((OneVOneBattleComponent) player.getExtraComponents()).addEnergy(move.getDamage());
                    }
                    ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
                }
            }
        }
        return false;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public void setRunning(boolean value) {
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean start(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp) {
        this.running = true;
        this.timer = new Timer(1L, false);
        return false;
    }
}
