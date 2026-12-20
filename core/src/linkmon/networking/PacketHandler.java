package com.linkmon.networking;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.network.NetworkEvent;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class PacketHandler implements Runnable {
    private Client client;
    private EventManager eManager;
    private Thread handleThread;
    private byte[] packet;

    public PacketHandler(EventManager eManager, Client client) {
        this.eManager = eManager;
        this.client = client;
    }

    public void handle(byte[] packet) {
        int packetId = packet[0];
        Gdx.app.log("PacketHandler", "Handling packet!  ID: " + packetId);
        switch (packetId) {
            case 0:
                Gdx.app.log("PacketHandler", "Got disconnect packet");
                this.client.disconnect("PacketHandler: Disconnected from the server!");
                break;
            case 1:
                Gdx.app.log("PacketHandler", "Got connect packet");
                this.eManager.notify(new NetworkEvent(55));
                break;
            case 2:
                Gdx.app.log("PacketHandler", "Got BattleSteup packet");
                this.eManager.notify(new NetworkEvent(22, Packet.linkmonFromPacket(packet)));
                break;
            case 4:
                int[] healths = Packet.healthFromPacket(packet);
                int[] energies = Packet.energiesFromPacket(packet);
                int[] damages = Packet.damageFromPacket(packet);
                int[] dodges = Packet.dodgeFromPacket(packet);
                int[] sleeps = Packet.sleepFromPacket(packet);
                int[] darknesses = Packet.darknessFromPacket(packet);
                int[] stuns = Packet.stunFromPacket(packet);
                int[] moves = Packet.movesFromPacket(packet);
                byte first = packet[40];
                int[] healing = Packet.healingFromPacket(packet);
                int[] battleData = {healths[0], damages[0], moves[0], dodges[0], energies[0], healing[0], sleeps[0], darknesses[0], stuns[0], healths[1], damages[1], moves[1], dodges[1], energies[1], healing[1], sleeps[1], darknesses[1], stuns[1], first};
                this.eManager.notify(new NetworkEvent(26, battleData));
                Gdx.app.log("PacketHandler", "My Health: " + healths[0] + "  Opponent Health: " + healths[1]);
                break;
            case 6:
                Gdx.app.log("PacketHandler", "Got Mystery Gift packet");
                byte[] bytes = {packet[2], packet[3], packet[4], packet[5]};
                this.eManager.notify(new NetworkEvent(25, Packet.byteArrayToInt(bytes)));
                break;
            case 7:
                break;
            case 99:
                this.client.sendPacket(new Packet(99, -1));
                Gdx.app.log("PacketHandler", "Got HeartBeat!");
                break;
            default:
                try {
                    this.client.getPacketData().setServerWelcomeMessage(new String(packet, "UTF-8"));
                    this.eManager.notify(new NetworkEvent(55));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    Gdx.app.log("PacketHandler", "Server Welcome failed!");
                    return;
                }
                break;
        }
    }

    public void handlePacket(byte[] packet) {
        this.packet = packet;
        this.handleThread = new Thread(this);
        this.handleThread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        handle(this.packet);
    }
}
