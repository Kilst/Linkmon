package com.linkmon.networking;

import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;

/* JADX INFO: loaded from: classes.dex */
public interface INetworkService {
    void connect();

    boolean disconnect();

    Client getClient();

    void searchOpponent(OnlineBattleLinkmon onlineBattleLinkmon);

    void sendPacket(int i, int i2);
}
