package com.linkmon.model.items.actions;

import com.linkmon.helpers.CompleteMessage;
import com.linkmon.helpers.CompleteMessageFactory;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class ReviveItemAction implements IItemAction {
    @Override // com.linkmon.model.items.actions.IItemAction
    public CompleteMessage use(GameObject item, GameObject linkmon, World world) {
        if (!((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isDead()) {
            return CompleteMessageFactory.getMessageFromId(3);
        }
        ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().setDead(false);
        return new CompleteMessage(true, null, null);
    }
}
