package com.linkmon.eventmanager.model;

import com.linkmon.eventmanager.GameEvent;

/* JADX INFO: loaded from: classes.dex */
public class ModelEvent extends GameEvent {
    public int value;
    public int value2;
    public float x;
    public float y;

    public ModelEvent(int eventId) {
        super(eventId);
    }

    public ModelEvent(int eventId, float x, float y) {
        super(eventId);
        this.x = x;
        this.y = y;
    }

    public ModelEvent(int eventId, int value, float x, float y) {
        super(eventId);
        this.value = value;
        this.x = x;
        this.y = y;
    }

    public ModelEvent(int eventId, int value) {
        super(eventId);
        this.value = value;
    }

    public ModelEvent(int eventId, int value, int value2) {
        super(eventId);
        this.value = value;
        this.value2 = value2;
    }
}
