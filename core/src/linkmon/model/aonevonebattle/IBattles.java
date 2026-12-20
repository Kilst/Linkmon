package com.linkmon.model.aonevonebattle;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.World;
import com.linkmon.model.battles.BattleWorld;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IBattles {
    void checkWin();

    BattleWorld getWorld();

    void playRound();

    void setupBattle(GameObject gameObject, GameObject gameObject2, World world, EventManager eventManager);

    void update();
}
