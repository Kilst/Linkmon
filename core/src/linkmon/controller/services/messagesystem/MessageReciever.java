package com.linkmon.controller.services.messagesystem;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.messages.MessageListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MessageReciever implements MessageListener {
    private MessageEvent currentMessage;
    private EventManager eManager;
    private List<MessageEvent> messageQueue = new ArrayList();

    public MessageReciever(EventManager eManager) {
        this.eManager = eManager;
        this.eManager.addMessageListener(this);
    }

    public MessageEvent getCurrentMessage() {
        return this.currentMessage;
    }

    private void updateGameMessages() {
        if (this.currentMessage == null) {
            try {
                this.currentMessage = this.messageQueue.get(0);
                this.messageQueue.remove(0);
            } catch (Exception e) {
                Gdx.app.log("MessageSystem", "No message EXCEPTION!");
            }
        }
    }

    @Override // com.linkmon.eventmanager.messages.MessageListener
    public boolean onNotify(MessageEvent event) {
        switch (event.eventId) {
            case 0:
                this.currentMessage = null;
                updateGameMessages();
                break;
            default:
                this.messageQueue.add(event);
                updateGameMessages();
                break;
        }
        return false;
    }
}
