package com.linkmon.eventmanager.input;

import com.linkmon.eventmanager.GameEvent;
import com.linkmon.model.MyVector2;

/* JADX INFO: loaded from: classes.dex */
public class InputEvent extends GameEvent {
    public MyVector2 position;
    public int value;

    public InputEvent(int eventId) {
        super(eventId);
    }

    public InputEvent(int eventId, MyVector2 position) {
        super(eventId);
        this.position = position;
    }

    public MyVector2 getPosition() {
        return this.position;
    }

    public InputEvent(int eventId, int value) {
        super(eventId);
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}
