package com.linkmon.eventmanager.screen;

import com.linkmon.eventmanager.GameEvent;
import com.linkmon.view.screens.interfaces.MyScreen;

/* JADX INFO: loaded from: classes.dex */
public class ScreenEvent extends GameEvent {
    public boolean bool;
    public float fValue;
    public MyScreen screen;
    public int value;
    public int value2;
    public float x;
    public float y;

    public ScreenEvent(int eventId) {
        super(eventId);
    }

    public ScreenEvent(int eventId, MyScreen screen) {
        super(eventId);
        this.screen = screen;
    }

    public ScreenEvent(int eventId, int value) {
        super(eventId);
        this.value = value;
    }

    public ScreenEvent(int eventId, int value, float x, float y) {
        super(eventId);
        this.value = value;
        this.x = x;
        this.y = y;
    }

    public ScreenEvent(int eventId, int value, MyScreen screen) {
        super(eventId);
        this.screen = screen;
        this.value = value;
    }

    public ScreenEvent(int eventId, int value, int value2) {
        super(eventId);
        this.value = value;
        this.value2 = value2;
    }

    public ScreenEvent(int eventId, boolean bool) {
        super(eventId);
        this.bool = bool;
    }

    public ScreenEvent(int eventId, float fValue) {
        super(eventId);
        this.fValue = fValue;
    }
}
