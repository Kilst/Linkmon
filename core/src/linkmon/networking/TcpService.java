package com.linkmon.networking;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;

/* JADX INFO: loaded from: classes.dex */
public class TcpService implements INetworkService, Runnable {
    private Client client = null;
    private Thread connectThread;
    private EventManager eManager;

    public TcpService(EventManager eManager) {
        this.eManager = eManager;
    }

    @Override // com.linkmon.networking.INetworkService
    public Client getClient() {
        return this.client;
    }

    @Override // com.linkmon.networking.INetworkService
    public void connect() {
        this.connectThread = new Thread(this);
        this.connectThread.start();
    }

    @Override // com.linkmon.networking.INetworkService
    public boolean disconnect() {
        if (this.client.sending) {
            return false;
        }
        this.client.sendPacket(new Packet(0, -1));
        return true;
    }

    @Override // com.linkmon.networking.INetworkService
    public void searchOpponent(OnlineBattleLinkmon linkmon) {
        if (!this.client.sending) {
            this.client.sendPacket(new Packet(linkmon));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.client == null) {
                this.client = new Client(this.eManager);
            }
            this.client.connect();
        } catch (Exception e) {
            this.client.disconnect("Network Service: Server Time-out!");
        }
    }

    @Override // com.linkmon.networking.INetworkService
    public void sendPacket(int packetType, int extra) {
        this.client.sendPacket(new Packet(packetType, extra));
    }
}
