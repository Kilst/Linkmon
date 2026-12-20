package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.aonevonebattle.DamageFormula;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class SoloBattle implements IBattle {
    private LocalBattleLinkmon[] battleLinkmons;
    private BattleManager battleManager;
    private GameObject[] linkmons;
    private int playerMove;
    private int playerTarget;

    public SoloBattle(LocalBattleLinkmon opp1, LocalBattleLinkmon opp2, LocalBattleLinkmon opp3, LocalBattleLinkmon p1, LocalBattleLinkmon p2, LocalBattleLinkmon p3, EventManager eManager) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void playTurn(LocalBattleLinkmon linkmon) {
        Gdx.app.log("SoloBattle", "Start turn");
        linkmon.startOfTurn();
        if (linkmon.isDead()) {
            Gdx.app.log("SoloBattle", "DEAD");
            return;
        }
        getTarget(linkmon);
        if (linkmon.isPoisoned()) {
            if ((Math.random() * 50.0d) + ((double) (linkmon.getPoisonTick() * 10)) > 80) {
                linkmon.setPoisoned(false);
                linkmon.setPoisonRemoved(true);
                linkmon.setPoisonTick(0);
                Gdx.app.log("SoloBattle", "Poison Removed");
            } else {
                linkmon.setPoisonDamageTaken(DamageFormula.poisonDamage(1, linkmon.getPoisonTick(), 30));
                linkmon.setPoisonTick(linkmon.getPoisonTick() + 1);
            }
        }
        if (linkmon.getCurrentMove().getType() == 0) {
            linkmon.setDefending(true);
        } else if (linkmon.getCurrentMove().getType() == 3) {
            linkmon.getTarget().setPoisoned(true);
        }
        linkmon.setEnergy(linkmon.getEnergy() + linkmon.getCurrentMove().getEnergy());
        if (linkmon.getTarget() != null) {
            Gdx.app.log("SoloBattle", "Target Damage: " + linkmon.getTarget().getDamageTaken());
        }
        Gdx.app.log("SoloBattle", "TURN ENDED");
    }

    @Override // com.linkmon.model.battles.IBattle
    public int calculateDamage(BattleExtraComponent battleComponent) {
        return 1;
    }

    @Override // com.linkmon.model.battles.IBattle
    public void getTarget(LocalBattleLinkmon linkmon) {
        if (linkmon.isPlayerControlled()) {
            if (linkmon.getOwner().contentEquals("player")) {
                linkmon.setCurrentMove(MoveFactory.getMoveFromId(this.playerMove));
                linkmon.setTarget(this.battleLinkmons[this.playerTarget]);
                linkmon.setOpponentTargetId(this.playerTarget);
                Gdx.app.log("SoloBattle", "Player");
                if (((BattleExtraComponent) this.linkmons[this.playerTarget].getExtraComponents()).isDead()) {
                    double dFloor = Math.floor((Math.random() * 3.0d) + ((double) 0));
                    while (true) {
                        int target = (int) dFloor;
                        if (((BattleExtraComponent) this.linkmons[target].getExtraComponents()).isDead()) {
                            dFloor = Math.floor((Math.random() * 3.0d) + ((double) 0));
                        } else {
                            linkmon.setTarget(this.battleLinkmons[target]);
                            linkmon.setOpponentTargetId(target);
                            return;
                        }
                    }
                }
            }
        } else if (linkmon.getOwner().contentEquals("player")) {
            BattleAI.runAI(linkmon, this.battleLinkmons, 0);
            Gdx.app.log("SoloBattle", "PlayerAI");
        } else {
            BattleAI.runAI(linkmon, this.battleLinkmons, 3);
            Gdx.app.log("SoloBattle", "OpponentAI");
        }
    }

    @Override // com.linkmon.model.battles.IBattle
    public void play() {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setup(LocalBattleLinkmon[] myTeam, LocalBattleLinkmon[] oppTeam) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public GameObject[] getLinkmonArray() {
        return this.linkmons;
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setPlayerTarget(int target) {
        if (this.linkmons[this.playerTarget] != null) {
            ((BattleLinkmonRenderingComponent) this.linkmons[this.playerTarget].getRenderer()).setTargeted(false);
        }
        this.playerTarget = target;
        ((BattleLinkmonRenderingComponent) this.linkmons[this.playerTarget].getRenderer()).setTargeted(true);
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setOpponentTarget(int target) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setPlayerMove(int move) {
        this.playerMove = move;
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setOpponentMove(int move) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateEnergy(BattleExtraComponent battleComponent) {
        battleComponent.updateEnergy(battleComponent.getCurrentMove().getEnergy());
    }

    private void checkHealth(BattleExtraComponent battleComponent) {
        if (battleComponent.getStats().getHealth() > battleComponent.getStats().getMaxHealth()) {
            battleComponent.getStats().setHealth(battleComponent.getStats().getMaxHealth());
        } else if (battleComponent.getStats().getHealth() < 0) {
            battleComponent.getStats().setHealth(0);
        }
        if (battleComponent.getBattleLinkmon().getHealth() > battleComponent.getBattleLinkmon().getMaxHealth()) {
            battleComponent.getBattleLinkmon().setHealth(battleComponent.getBattleLinkmon().getMaxHealth());
        } else if (battleComponent.getBattleLinkmon().getHealth() < 1) {
            battleComponent.getBattleLinkmon().setDead(true);
        }
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updatePoison(BattleExtraComponent battleComponent) {
        if (battleComponent.getBattleLinkmon().isPoisoned()) {
            battleComponent.getBattleLinkmon().setHealth(battleComponent.getBattleLinkmon().getHealth() - battleComponent.getPoisonDamageTaken());
        }
        battleComponent.updatePoison();
        checkHealth(battleComponent);
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateHealing(BattleExtraComponent battleComponent) {
        battleComponent.getBattleLinkmon().setHealth(battleComponent.getBattleLinkmon().getHealth() + battleComponent.getBattleLinkmon().getHealingTaken());
        battleComponent.updateHealing();
        checkHealth(battleComponent);
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateDamage(BattleExtraComponent battleComponent) {
        battleComponent.getBattleLinkmon().setHealth(battleComponent.getBattleLinkmon().getHealth() - battleComponent.getBattleLinkmon().getDamageTaken());
        battleComponent.updateDamage();
        checkHealth(battleComponent);
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateStatus(BattleExtraComponent battleComponent) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void addManager(BattleManager battle) {
        this.battleManager = battle;
    }

    @Override // com.linkmon.model.battles.IBattle
    public BattleManager getBattleManager() {
        return this.battleManager;
    }
}
