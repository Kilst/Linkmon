package com.linkmon.model.items.actions;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.helpers.CompleteMessage;
import com.linkmon.helpers.CompleteMessageFactory;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class FeedItemAction implements IItemAction {
    private int feedAmount;

    public FeedItemAction(int feedAmount) {
        this.feedAmount = feedAmount;
    }

    @Override // com.linkmon.model.items.actions.IItemAction
    public CompleteMessage use(GameObject item, GameObject linkmon, World world) {
        if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isAsleep()) {
            return CompleteMessageFactory.getMessageFromId(4);
        }
        if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getHungerLevel() >= 90) {
            return CompleteMessageFactory.getMessageFromId(0);
        }
        if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getHungerLevel() < 90) {
            ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().addHungerLevel(this.feedAmount);
            linkmon.getWorld().geteManager().notify(new ModelEvent(100, 6, linkmon.getX() + (linkmon.getWidth() / 2.0f), linkmon.getY() + (linkmon.getHeight() / 2.0f)));
            ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().addHappyLevel(10);
            return new CompleteMessage(true, null, null);
        }
        return new CompleteMessage(true, null, null);
    }
}
