package com.linkmon.eventmanager.controller;

import com.linkmon.eventmanager.GameEvent;
import com.linkmon.model.battles.BattleLinkmon;
import com.linkmon.model.linkmon.Move;

/* JADX INFO: loaded from: classes.dex */
public class ControllerEvent extends GameEvent {
    public BattleLinkmon linkmon;
    public Move move;
    public int myHealth;
    public int oppHealth;
    public int screen;
    public String serverWelcome;
    public boolean status;
    public int[] values;

    public ControllerEvent(int eventId) {
        super(eventId);
    }

    public ControllerEvent(int eventId, boolean status) {
        super(eventId);
        this.status = status;
    }

    public ControllerEvent(int eventId, int screen) {
        super(eventId);
        this.screen = screen;
    }

    public ControllerEvent(int eventId, String serverWelcome) {
        super(eventId);
        this.serverWelcome = serverWelcome;
    }

    public ControllerEvent(int eventId, BattleLinkmon linkmon) {
        super(eventId);
        this.linkmon = linkmon;
    }

    public ControllerEvent(int eventId, int myHealth, int oppHealth) {
        super(eventId);
        this.myHealth = myHealth;
        this.oppHealth = oppHealth;
    }

    public ControllerEvent(int eventId, Move move) {
        super(eventId);
        this.move = move;
    }

    public ControllerEvent(int eventId, int[] values) {
        super(eventId);
        this.values = values;
    }
}
