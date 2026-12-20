package com.linkmon.controller.services.messagesystem;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.messages.MessageListener;
import com.linkmon.view.screens.widgets.messages.ChatMessageBox;
import com.linkmon.view.screens.widgets.messages.MessageBox;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxMessageService implements MessageListener {
    private MessageBuilder messageFactory;
    private MessageReciever messages;
    private Group ui;
    private MessageBox messageBox = null;
    private ChatMessageBox chatMessage = null;

    public LibgdxMessageService(EventManager eManager, Group ui) {
        this.messages = new MessageReciever(eManager);
        this.messageFactory = new MessageBuilder(eManager);
        this.ui = ui;
        eManager.addMessageListener(this);
    }

    private void displayMessageBox(MessageEvent event) {
        this.messageBox = this.messageFactory.getMessage(event);
        if (this.messageBox != null) {
            this.messageBox.addToUI(this.ui);
        }
    }

    private void displayChatMessage(MessageEvent event) {
        this.chatMessage = this.messageFactory.getChatMessage(event);
        if (this.chatMessage != null) {
            this.chatMessage.addToUI(this.ui);
        }
    }

    public void update() {
        if (this.messageBox == null && this.chatMessage == null && this.messages.getCurrentMessage() != null) {
            if (this.messages.getCurrentMessage().eventId == 5) {
                displayChatMessage(this.messages.getCurrentMessage());
            } else {
                displayMessageBox(this.messages.getCurrentMessage());
            }
        }
    }

    @Override // com.linkmon.eventmanager.messages.MessageListener
    public boolean onNotify(MessageEvent event) {
        switch (event.eventId) {
            case 0:
                this.messageBox = null;
                this.chatMessage = null;
                break;
        }
        return false;
    }
}
