package com.linkmon.view.screens.widgets.messages;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;

/* JADX INFO: loaded from: classes.dex */
public class ReviveMessageAction implements IMessageAction {
    private EventManager eManager;

    public ReviveMessageAction(EventManager eManager) {
        this.eManager = eManager;
    }

    @Override // com.linkmon.view.screens.widgets.messages.IMessageAction
    public void doAction() {
        this.eManager.notify(new ScreenEvent(10, 2));
    }
}
