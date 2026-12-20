package com.linkmon.model.items.components;

import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface UsableItemComponent {
    void update(GameObject gameObject);

    void use(GameObject gameObject, GameObject gameObject2, World world);
}
