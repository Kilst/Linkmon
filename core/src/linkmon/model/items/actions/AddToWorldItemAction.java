package com.linkmon.model.items.actions;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.CompleteMessage;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class AddToWorldItemAction implements IItemAction {
    @Override // com.linkmon.model.items.actions.IItemAction
    public CompleteMessage use(GameObject item, GameObject linkmon, World world) {
        world.addObjectToWorld(item);
        item.getWorld().geteManager().notify(new ModelEvent(100, 3, item.getX() + (item.getWidth() / 2.0f), item.getY() + (item.getHeight() / 2.0f)));
        return new CompleteMessage(true, null, null);
    }
}
