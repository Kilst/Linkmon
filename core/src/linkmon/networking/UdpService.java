package com.linkmon.networking;

import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;

/* JADX INFO: loaded from: classes.dex */
public class UdpService implements INetworkService, Runnable {
    @Override // java.lang.Runnable
    public void run() {
    }

    @Override // com.linkmon.networking.INetworkService
    public Client getClient() {
        return null;
    }

    @Override // com.linkmon.networking.INetworkService
    public void connect() {
    }

    @Override // com.linkmon.networking.INetworkService
    public boolean disconnect() {
        return false;
    }

    @Override // com.linkmon.networking.INetworkService
    public void sendPacket(int packetType, int extra) {
    }

    @Override // com.linkmon.networking.INetworkService
    public void searchOpponent(OnlineBattleLinkmon bLinkmon) {
    }
}
