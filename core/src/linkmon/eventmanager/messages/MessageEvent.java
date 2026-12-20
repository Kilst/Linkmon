package com.linkmon.eventmanager.messages;

import com.linkmon.eventmanager.GameEvent;

/* JADX INFO: loaded from: classes.dex */
public class MessageEvent extends GameEvent {
    public String heading;
    public String message;
    public int messageId;
    public String[] messages;
    public boolean returnToMain;

    public MessageEvent(int eventId) {
        super(eventId);
    }

    public MessageEvent(int eventId, String heading, String message, boolean returnToMain) {
        super(eventId);
        this.heading = heading;
        this.message = message;
        this.returnToMain = returnToMain;
    }

    public MessageEvent(int eventId, int messageId, String heading, String[] messages) {
        super(eventId);
        this.heading = heading;
        this.messageId = messageId;
        this.messages = messages;
    }

    public MessageEvent(int eventId, int messageType, String heading, String message) {
        super(eventId);
        this.heading = heading;
        this.messageId = messageType;
        this.message = message;
    }

    public MessageEvent(int eventId, int messageId) {
        super(eventId);
        this.messageId = messageId;
    }
}
