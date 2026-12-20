package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IPhysicsComponent {
    void move(GameObject gameObject);

    void setMoveTo(float f, float f2);

    void setMoveToX(float f);

    void update(GameObject gameObject, List<GameObject> list);
}
