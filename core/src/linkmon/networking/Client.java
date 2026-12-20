package com.linkmon.networking;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.net.Socket;
import com.badlogic.gdx.net.SocketHints;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;

/* JADX INFO: loaded from: classes.dex */
public class Client {
    private Socket client;
    private NetworkingData data;
    EventManager eManager;
    private SocketHints hints;
    private ClientListener listener;
    private String serverIp = "60.241.166.182";
    private int port = 5566;
    public volatile boolean sending = false;
    public boolean connected = false;

    public Client(EventManager eManager) {
        this.eManager = eManager;
        Gdx.app.log("Client", "client created");
        this.data = new NetworkingData();
    }

    public void connect() {
        this.connected = true;
        this.hints = new SocketHints();
        this.hints.connectTimeout = ScreenEvents.ADD_PARTICLE_EFFECT;
        this.hints.socketTimeout = 40000;
        Gdx.app.log("Client", "client client create");
        this.client = Gdx.net.newClientSocket(Net.Protocol.TCP, this.serverIp, this.port, this.hints);
        Gdx.app.log("Client", "client connect");
        this.listener = new ClientListener(this, this.eManager);
        Gdx.app.log("Client", "clientListener created");
        this.listener.start();
        sendPacket(new Packet(1, -1));
        Gdx.app.log("Client", "Connect Packet Sent");
    }

    public void sendPacket(Packet packet) {
        try {
            this.data.setCurrentSentPacket(packet.getPacketBytes());
            new ClientSender(this, packet);
        } catch (Exception e) {
            disconnect("Send packet error!");
        }
    }

    public Socket getTcpClient() {
        return this.client;
    }

    public void disconnect(String message) {
        try {
            try {
                sendPacket(new Packet(0, -1));
            } catch (Exception e) {
                e.printStackTrace();
                Gdx.app.log("Client", "Error sending disconnect packet");
            }
            this.connected = false;
            this.client.dispose();
            getTcpClient().dispose();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.eManager.notify(new MessageEvent(2, 2, "Disconnect", message));
        this.listener = null;
    }

    public NetworkingData getPacketData() {
        return this.data;
    }
}
