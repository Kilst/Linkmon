package com.linkmon.model.items.actions;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.CompleteMessage;
import com.linkmon.helpers.CompleteMessageFactory;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class MedicineItemAction implements IItemAction {
    @Override // com.linkmon.model.items.actions.IItemAction
    public CompleteMessage use(GameObject item, GameObject linkmon, World world) {
        if (!((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isSick()) {
            return CompleteMessageFactory.getMessageFromId(2);
        }
        ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().setSick(false);
        linkmon.getWorld().geteManager().notify(new ModelEvent(100, 0, linkmon.getX() + (linkmon.getWidth() / 2.0f), linkmon.getY() + (linkmon.getHeight() / 2.0f)));
        return new CompleteMessage(true, null, null);
    }
}
