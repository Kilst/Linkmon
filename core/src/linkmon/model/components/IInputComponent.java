package com.linkmon.model.components;

import com.linkmon.eventmanager.input.InputListener;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IInputComponent extends InputListener {
    void update(GameObject gameObject);
}
