package com.linkmon.networking;

import com.badlogic.gdx.Gdx;
import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public class ClientSender implements Runnable {
    private Client client;
    private Packet packet;
    private Thread senderThread = new Thread(this);

    public ClientSender(Client client, Packet packet) {
        this.client = client;
        this.packet = packet;
        this.senderThread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.client.connected) {
            sendPacket();
        }
    }

    private void sendPacket() {
        try {
            this.client.sending = true;
            byte[] sizePacket = {this.packet.getPacketBytes()[0], this.packet.getPacketBytes()[1]};
            try {
                Gdx.app.log("Client2Sender", "Sending size packet!");
                this.client.getTcpClient().getOutputStream().write(sizePacket);
                Gdx.app.log("Client2Sender", "Sending packet!");
                this.client.getTcpClient().getOutputStream().write(this.packet.getPacketBytes());
            } catch (SocketException e) {
                e.printStackTrace();
                this.client.disconnect("Sender: Timeout error!");
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            this.client.disconnect("Sender: I/O error!");
        }
        this.client.sending = false;
    }
}
