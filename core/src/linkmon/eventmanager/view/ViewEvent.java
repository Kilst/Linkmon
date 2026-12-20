package com.linkmon.eventmanager.view;

import com.linkmon.eventmanager.GameEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewEvent extends GameEvent {
    public List<Object> objects;
    public boolean status;
    public String str;
    public int value;
    public int value2;
    public float x;
    public float y;

    public ViewEvent(int eventId) {
        super(eventId);
    }

    public ViewEvent(int eventId, String str) {
        super(eventId);
        this.str = str;
    }

    public ViewEvent(int eventId, float x, float y) {
        super(eventId);
        this.x = x;
        this.y = y;
    }

    public ViewEvent(int eventId, boolean status) {
        super(eventId);
        this.status = status;
    }

    public ViewEvent(int eventId, ArrayList<Object> objects) {
        super(eventId);
        this.objects = objects;
    }

    public ViewEvent(int eventId, int value) {
        super(eventId);
        this.value = value;
    }

    public ViewEvent(int eventId, int value, int value2) {
        super(eventId);
        this.value = value;
        this.value2 = value2;
    }
}
