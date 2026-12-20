package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IUsableComponent {
    void update(GameObject gameObject);

    void use(GameObject gameObject);
}
