package com.linkmon.model.items.actions;

import com.linkmon.helpers.CompleteMessage;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IItemAction {
    CompleteMessage use(GameObject gameObject, GameObject gameObject2, World world);
}
