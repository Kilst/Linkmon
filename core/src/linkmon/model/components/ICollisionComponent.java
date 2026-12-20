package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ICollisionComponent {
    List<GameObject> getCollisionList();

    void testCollision(GameObject gameObject, List<GameObject> list);
}
