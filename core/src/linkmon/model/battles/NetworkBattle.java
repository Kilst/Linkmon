package com.linkmon.model.battles;

import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class NetworkBattle implements IBattle {
    @Override // com.linkmon.model.battles.IBattle
    public int calculateDamage(BattleExtraComponent battleComponent) {
        return 0;
    }

    @Override // com.linkmon.model.battles.IBattle
    public void play() {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setup(LocalBattleLinkmon[] myTeam, LocalBattleLinkmon[] oppTeam) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public GameObject[] getLinkmonArray() {
        return null;
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setPlayerTarget(int target) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setOpponentTarget(int move) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setPlayerMove(int target) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void setOpponentMove(int move) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateEnergy(BattleExtraComponent battleComponent) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateStatus(BattleExtraComponent battleComponent) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updatePoison(BattleExtraComponent battleComponent) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void getTarget(LocalBattleLinkmon linkmon) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void playTurn(LocalBattleLinkmon battleLinkmon) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateDamage(BattleExtraComponent battleComponent) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void updateHealing(BattleExtraComponent battleComponent) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public void addManager(BattleManager battle) {
    }

    @Override // com.linkmon.model.battles.IBattle
    public BattleManager getBattleManager() {
        return null;
    }
}
