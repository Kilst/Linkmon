package com.linkmon.model.minigames;

import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IMiniGame {
    GameObject getPlayer();

    World getWorld();

    void movePlayer(float f, float f2);

    void restart();

    void update();
}
