package com.linkmon.networking;

/* JADX INFO: loaded from: classes.dex */
public class NetworkingData {
    private byte[] currentReceivedPacket;
    private byte[] currentSentPacket;
    private byte[] lastReceivedPacket;
    private byte[] lastSentPacket;
    private String serverWelcomeMessage;

    public byte[] getLastSentPacket() {
        return this.lastSentPacket;
    }

    public void setLastSentPacket(byte[] lastSentPacket) {
        this.lastSentPacket = lastSentPacket;
    }

    public byte[] getCurrentSentPacket() {
        return this.currentSentPacket;
    }

    public void setCurrentSentPacket(byte[] currentSentPacket) {
        setLastSentPacket(this.currentSentPacket);
        this.currentSentPacket = currentSentPacket;
    }

    public byte[] getLastReceivedPacket() {
        return this.lastReceivedPacket;
    }

    private void setLastReceivedPacket(byte[] lastReceivedPacket) {
        this.lastReceivedPacket = lastReceivedPacket;
    }

    public byte[] getCurrentReceivedPacket() {
        return this.currentReceivedPacket;
    }

    public void setCurrentReceivedPacket(byte[] currentReceivedPacket) {
        setLastReceivedPacket(this.currentReceivedPacket);
        this.currentReceivedPacket = currentReceivedPacket;
    }

    public String getServerWelcomeMessage() {
        return this.serverWelcomeMessage;
    }

    public void setServerWelcomeMessage(String serverWelcomeMessage) {
        this.serverWelcomeMessage = serverWelcomeMessage;
    }
}
