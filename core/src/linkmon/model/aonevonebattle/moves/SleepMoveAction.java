package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateSleeping;

/* JADX INFO: loaded from: classes.dex */
public class SleepMoveAction implements IMoveAction {
    private boolean running = false;
    private Timer timer;

    @Override // com.linkmon.model.aonevonebattle.moves.IMoveAction
    public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
        if (this.running) {
            if (!(animComp.getState() instanceof AnimationStateSleeping)) {
                animComp.setState(new AnimationStateSleeping(animComp));
            }
            if (this.timer.checkTimer()) {
                this.running = false;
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
        this.timer = new Timer(1L, false);
        this.timer.start();
        return false;
    }
}
