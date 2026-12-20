package com.linkmon.model.minigames.ringgrab;

import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class GameObjectPool {
    private boolean isFreed = true;
    private GameObject object;

    public GameObjectPool(GameObject object) {
        this.object = object;
    }

    public void reset() {
        ((RingGrabItemPhysicsComponent) this.object.getPhysicsComponent()).reset();
    }

    public boolean isFreed() {
        return this.isFreed;
    }

    public void setFreed(boolean isFreed) {
        this.isFreed = isFreed;
    }
}
