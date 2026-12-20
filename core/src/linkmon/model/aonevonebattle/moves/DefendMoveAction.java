package com.linkmon.model.aonevonebattle.moves;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.aonevonebattle.OneVBattleRenderingComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;

/* JADX INFO: loaded from: classes.dex */
public class DefendMoveAction implements IMoveAction {
    private boolean running = false;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) throws Throwable {
        if (this.running) {
            if (!(animComp.getState() instanceof AnimationStateAttack)) {
                animComp.setState(new AnimationStateAttack(animComp));
                ((OneVBattleRenderingComponent) player.getRenderer()).setParticleEffect(107, player.getX() + (player.getWidth() / 2.0f), player.getY());
            }
            if (animComp.isCurrentAnimationEnded()) {
                this.running = false;
                Gdx.app.log("Move", "running = false");
                ((OneVOneBattleComponent) player.getExtraComponents()).setEnergy(energy);
                ((OneVOneBattleComponent) player.getExtraComponents()).setDefending(true);
                ((OneVOneBattleComponent) player.getExtraComponents()).setMoveEnded(true);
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
        return false;
    }
}
