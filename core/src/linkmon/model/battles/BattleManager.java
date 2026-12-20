package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.World;
import com.linkmon.model.WorldRenderingComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BattleManager {
    private IBattle battle;
    private boolean battleEnded;
    World battleWorld;
    GameObject currentLinkmon;
    private EventManager eManager;
    GameObject[] linkmons;
    int turnCounter = 0;
    private boolean playRound = false;
    List<GameObject> linkmonsSorted = new ArrayList();

    public BattleManager(IBattle battle, EventManager eManager) {
        this.battleEnded = false;
        this.eManager = eManager;
        this.battle = battle;
        this.linkmons = battle.getLinkmonArray();
        this.battleEnded = false;
        this.battleWorld = new BattleWorld(eManager, 1280.0f, 720.0f);
        this.battleWorld.addRenderer(new WorldRenderingComponent(this.battleWorld, "battleBackground"));
        ((WorldRenderingComponent) this.battleWorld.getRenderer()).setBackground();
        this.battleWorld.addObjectToWorld(this.linkmons[0]);
        this.battleWorld.addObjectToWorld(this.linkmons[1]);
        this.battleWorld.addObjectToWorld(this.linkmons[2]);
        this.battleWorld.addObjectToWorld(this.linkmons[3]);
        this.battleWorld.addObjectToWorld(this.linkmons[4]);
        this.battleWorld.addObjectToWorld(this.linkmons[5]);
        this.battleWorld.update();
        Gdx.app.log("LocalBattle", "Objects: " + this.battleWorld.getObjects().size());
        for (int i = 0; i < this.battleWorld.getObjects().size(); i++) {
            ((LinkmonAnimationComponent) ((LibgdxRenderingComponent) this.linkmons[i].getRenderer()).getAnimationComponent()).setState(new AnimationStateIdle((LinkmonAnimationComponent) ((LibgdxRenderingComponent) this.linkmons[i].getRenderer()).getAnimationComponent()));
            this.linkmonsSorted.add(this.linkmons[i]);
        }
        Collections.sort(this.linkmonsSorted, new SpeedComparator());
    }

    public void playRound() {
        this.turnCounter = 0;
        this.currentLinkmon = this.linkmonsSorted.get(this.turnCounter);
        this.playRound = true;
        playTurn();
    }

    public void playTurn() {
        if (this.turnCounter <= 5) {
            Gdx.app.log("LocalBattle", "TURN: " + this.turnCounter);
            ((BattleExtraComponent) this.currentLinkmon.getExtraComponents()).playTurn();
        }
    }

    private void checkWin() {
        if (((BattleExtraComponent) this.linkmons[0].getExtraComponents()).isDead() && ((BattleExtraComponent) this.linkmons[1].getExtraComponents()).isDead() && ((BattleExtraComponent) this.linkmons[2].getExtraComponents()).isDead()) {
            this.turnCounter = 0;
            this.playRound = false;
            this.battleEnded = true;
            this.currentLinkmon = null;
            this.eManager.notify(new ModelEvent(41, 0));
            return;
        }
        if (((BattleExtraComponent) this.linkmons[3].getExtraComponents()).isDead() && ((BattleExtraComponent) this.linkmons[4].getExtraComponents()).isDead() && ((BattleExtraComponent) this.linkmons[5].getExtraComponents()).isDead()) {
            this.turnCounter = 0;
            this.playRound = false;
            this.battleEnded = true;
            this.currentLinkmon = null;
            this.eManager.notify(new ModelEvent(41, 1));
        }
    }

    private void battleChecks() {
        if (this.currentLinkmon != null && !((BattleExtraComponent) this.currentLinkmon.getExtraComponents()).isPlayingTurn() && this.playRound) {
            this.eManager.notify(new ModelEvent(42));
            checkWin();
            if (this.turnCounter >= 5) {
                this.turnCounter = 0;
                this.playRound = false;
            } else {
                this.turnCounter++;
                this.currentLinkmon = this.linkmonsSorted.get(this.turnCounter);
                ((BattleExtraComponent) this.currentLinkmon.getExtraComponents()).setPlayingTurn(true);
                playTurn();
            }
        }
        if (!this.playRound) {
            this.eManager.notify(new ModelEvent(43));
        }
    }

    public void update() {
        this.battleWorld.update();
        if (!this.battleEnded) {
            battleChecks();
        }
    }

    public void setPlayerMove(int playerMove) {
        this.battle.setPlayerMove(playerMove);
    }

    public void setPlayerTarget(int playerTarget) {
        this.battle.setPlayerTarget(playerTarget);
    }

    public void setOpponentMove(int opponentMove) {
    }

    public void setOpponentTarget(int opponentTarget) {
    }

    public World getWorld() {
        return this.battleWorld;
    }

    public GameObject[] getLinkmons() {
        return this.linkmons;
    }

    public boolean isPlaying() {
        return this.playRound;
    }
}
