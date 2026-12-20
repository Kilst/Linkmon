package com.linkmon.model.battles;

import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IBattle {
    void addManager(BattleManager battleManager);

    int calculateDamage(BattleExtraComponent battleExtraComponent);

    BattleManager getBattleManager();

    GameObject[] getLinkmonArray();

    void getTarget(LocalBattleLinkmon localBattleLinkmon);

    void play();

    void playTurn(LocalBattleLinkmon localBattleLinkmon);

    void setOpponentMove(int i);

    void setOpponentTarget(int i);

    void setPlayerMove(int i);

    void setPlayerTarget(int i);

    void setup(LocalBattleLinkmon[] localBattleLinkmonArr, LocalBattleLinkmon[] localBattleLinkmonArr2);

    void updateDamage(BattleExtraComponent battleExtraComponent);

    void updateEnergy(BattleExtraComponent battleExtraComponent);

    void updateHealing(BattleExtraComponent battleExtraComponent);

    void updatePoison(BattleExtraComponent battleExtraComponent);

    void updateStatus(BattleExtraComponent battleExtraComponent);
}
