package com.linkmon.eventmanager.network;

import com.linkmon.eventmanager.GameEvent;
import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;
import com.linkmon.model.linkmon.Move;

/* JADX INFO: loaded from: classes.dex */
public class NetworkEvent extends GameEvent {
    public OnlineBattleLinkmon battleLinkmon;
    public Move move;
    public int myEnergy;
    public int myHealth;
    public int oppEnergy;
    public int oppHealth;
    public String serverWelcome;
    public boolean status;
    public int value;
    public int[] values;

    public NetworkEvent(int eventId, OnlineBattleLinkmon battleLinkmon) {
        super(eventId);
        this.battleLinkmon = battleLinkmon;
    }

    public NetworkEvent(int eventId, Move move) {
        super(eventId);
        this.move = move;
    }

    public NetworkEvent(int eventId, int myNewHealth, int myEnergy, int oppNewHealth, int oppEnergy) {
        super(eventId);
        this.myHealth = myNewHealth;
        this.oppHealth = oppNewHealth;
        this.myEnergy = myEnergy;
        this.oppEnergy = oppEnergy;
    }

    public NetworkEvent(int eventId) {
        super(eventId);
    }

    public NetworkEvent(int eventId, String welcome) {
        super(eventId);
        this.serverWelcome = welcome;
    }

    public NetworkEvent(int eventId, int value) {
        super(eventId);
        this.value = value;
    }

    public NetworkEvent(int eventId, int[] values) {
        super(eventId);
        this.values = values;
    }

    public NetworkEvent(int eventId, boolean status) {
        super(eventId);
        this.status = status;
    }
}
