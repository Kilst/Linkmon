package com.linkmon.controller.services.messagesystem;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.view.screens.widgets.messages.IMessageAction;

/* JADX INFO: loaded from: classes.dex */
public class ReturnToServerMessageAction implements IMessageAction {
    private EventManager eManager;

    public ReturnToServerMessageAction(EventManager eManager) {
        this.eManager = eManager;
    }

    @Override // com.linkmon.view.screens.widgets.messages.IMessageAction
    public void doAction() {
        this.eManager.notify(new ScreenEvent(0, 3));
    }
}
