package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface ITimerComponent {
    boolean isRunning();

    void startAll();

    void stopAll();

    void update(GameObject gameObject);
}
