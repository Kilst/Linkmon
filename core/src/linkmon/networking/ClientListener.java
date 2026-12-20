package com.linkmon.networking;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public class ClientListener implements Runnable {
    private Client client;
    private EventManager eManager;
    private Thread listenerThread;
    private PacketHandler packetHandler;

    public ClientListener(Client client, EventManager eManager) {
        this.eManager = eManager;
        this.client = client;
        this.packetHandler = new PacketHandler(eManager, client);
    }

    public void start() {
        this.listenerThread = new Thread(this);
        this.listenerThread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        receivePacket();
    }

    public void receivePacket() {
        while (this.client.connected) {
            byte[] bArr = new byte[2];
            try {
                try {
                    this.client.getTcpClient().getInputStream().read(bArr, 0, bArr.length);
                    Gdx.app.log("Client2Listener", "Got size packet!");
                    try {
                        byte[] receivedPacket = new byte[bArr[1]];
                        try {
                            this.client.getTcpClient().getInputStream().read(receivedPacket, 0, receivedPacket.length);
                            Gdx.app.log("Client2Listener", "Got packet! Size: " + ((int) bArr[1]));
                            if (bArr[1] == 0) {
                                this.client.connected = false;
                                this.client.disconnect("Disconnected from the server!");
                                return;
                            } else {
                                this.packetHandler.handlePacket(receivedPacket);
                                this.client.getPacketData().setCurrentReceivedPacket(receivedPacket);
                            }
                        } catch (SocketException e) {
                            e.printStackTrace();
                            this.client.connected = false;
                            this.client.disconnect("Timeout error!");
                            return;
                        }
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        Gdx.app.log("Client2Listener", "Failed to read packet.");
                        this.client.connected = false;
                        this.client.disconnect("I/O error!");
                        return;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                    Gdx.app.log("Client2Listener", "Failed to read size packet.");
                    this.client.connected = false;
                    this.client.disconnect("        I/O error\nThough definitely a Time-out!");
                    return;
                }
            } catch (SocketException e4) {
                e4.printStackTrace();
                if (this.client.connected) {
                    this.client.disconnect("Server unresponsive!");
                }
                this.client.connected = false;
                return;
            }
        }
    }
}
