package com.linkmon.model.aonevonebattle.moves;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateWalk;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;

/* JADX INFO: loaded from: classes.dex */
public class PhysicalMoveAction implements IMoveAction {
    private boolean running = false;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (player.getX() == ((OneVBattlePhysicsComponent) player.getPhysicsComponent()).getDashToX()) {
                if (!(animComp.getState() instanceof AnimationStateAttack)) {
                    animComp.setState(new AnimationStateAttack(animComp));
                }
                if (animComp.isCurrentAnimationEnded()) {
                    ((OneVOneBattleComponent) target.getExtraComponents()).updateHealth();
                    animComp.setState(new AnimationStateWalk(animComp));
                    OneVBattlePhysicsComponent physicsComponent = (OneVBattlePhysicsComponent) player.getPhysicsComponent();
                    physicsComponent.dashTo(physicsComponent.getHomeX(), (int) player.getY(), player, 20);
                    Gdx.app.log("Move", "running = false");
                    this.running = false;
                    ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                    player.getWorld().geteManager().notify(new ModelEvent(100, 109, target.getX() + (target.getWidth() / 2.0f), target.getY() + (target.getHeight() / 2.0f)));
                    return false;
                }
            }
        } else if (!this.running && player.getX() == ((OneVBattlePhysicsComponent) player.getPhysicsComponent()).getDashToX()) {
            Gdx.app.log("Move", "player turn = false");
            ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
        }
        return true;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public void setRunning(boolean value) {
        this.running = value;
    }

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean start(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp) {
        ((OneVBattlePhysicsComponent) player.getPhysicsComponent()).dashTo((int) (target.getX() + (target.getWidth() * target.direction)), (int) player.getY(), player, 20);
        LinkmonAnimationComponent animComp2 = (LinkmonAnimationComponent) ((LibgdxRenderingComponent) player.getRenderer()).getAnimationComponent();
        animComp2.setState(new AnimationStateWalk(animComp2));
        this.running = true;
        return false;
    }
}
