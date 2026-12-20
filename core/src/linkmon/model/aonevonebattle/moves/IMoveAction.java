package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.model.components.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IMoveAction {
    boolean doAction(GameObject gameObject, GameObject gameObject2, int i, LinkmonAnimationComponent linkmonAnimationComponent, OneVMove oneVMove);

    void setRunning(boolean z);

    boolean start(GameObject gameObject, GameObject gameObject2, int i, LinkmonAnimationComponent linkmonAnimationComponent);
}
