package com.linkmon.controller.services.messagesystem;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.view.screens.widgets.messages.ChatMessageBox;
import com.linkmon.view.screens.widgets.messages.MessageBox;

/* JADX INFO: loaded from: classes.dex */
public class MessageBuilder {
    private EventManager eManager;

    public MessageBuilder(EventManager eManager) {
        this.eManager = eManager;
    }

    public ChatMessageBox getChatMessage(MessageEvent event) {
        switch (event.eventId) {
            case 5:
                ChatMessage message = MessageFactory.getChatMessage(event.messageId);
                ChatMessageBox messageBox = new ChatMessageBox(message.characterId, message.messages, this.eManager);
                return messageBox;
            default:
                return null;
        }
    }

    public MessageBox getMessage(MessageEvent event) {
        switch (event.eventId) {
            case 2:
                MessageBox messageBox = new MessageBox(event.heading, event.message, this.eManager);
                messageBox.addMessageAction(new ReturnToMenuMessageAction(this.eManager));
                return messageBox;
            case 7:
                return new MessageBox(event.heading, event.message, this.eManager);
            case 8:
                return new MessageBox(event.heading, event.message, this.eManager);
            default:
                return null;
        }
    }
}
