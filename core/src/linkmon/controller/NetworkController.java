package com.linkmon.controller;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.network.NetworkEvent;
import com.linkmon.eventmanager.network.NetworkListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.model.Player;
import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonMoveComponent;
import com.linkmon.networking.INetworkService;
import com.linkmon.networking.TcpService;
import com.linkmon.view.screens.interfaces.IBattleView;
import com.linkmon.view.screens.interfaces.INetworkScreen;

/* JADX INFO: loaded from: classes.dex */
public class NetworkController implements ScreenListener, NetworkListener {
    private OnlineBattleLinkmon bLinkmon;
    private EventManager eManager;
    private OnlineBattleController onlineBattleController;
    private Player player;
    private INetworkService service;

    public NetworkController(EventManager eManager, Player player, OnlineBattleController onlineBattleController) {
        this.eManager = eManager;
        this.player = player;
        this.onlineBattleController = onlineBattleController;
        this.bLinkmon = new OnlineBattleLinkmon(player.getLinkmon());
    }

    public void update() {
    }

    private void connect() {
        if (this.service == null) {
            this.service = new TcpService(this.eManager);
        }
        this.service.connect();
        Gdx.app.log("NetworkController", "Connecting!");
    }

    private void searchOpponents(int choice) {
        Gdx.app.log("NetworkController", "Searching!");
        switch (choice) {
            case 0:
                this.bLinkmon = new OnlineBattleLinkmon(this.player.getCryoLinkmon(choice));
                break;
            case 1:
                this.bLinkmon = new OnlineBattleLinkmon(this.player.getCryoLinkmon(choice));
                break;
            case 2:
                this.bLinkmon = new OnlineBattleLinkmon(this.player.getCryoLinkmon(choice));
                break;
            case 3:
                this.bLinkmon = new OnlineBattleLinkmon(this.player.getLinkmon());
                break;
        }
        this.service.searchOpponent(this.bLinkmon);
    }

    private void cancelSearch() {
        Gdx.app.log("NetworkController", "Cancelling Searching!");
        this.service.sendPacket(9, -1);
    }

    public void sendMove(int choice) {
        if (this.onlineBattleController.setMove(choice)) {
            this.service.sendPacket(3, choice);
        }
    }

    private void closeConnection() {
        if (this.service.getClient() != null) {
            try {
                this.service.getClient().disconnect("Connection closed!");
            } catch (Exception e) {
            }
            this.service = null;
        }
    }

    private void getMysteryGift() {
        this.service.sendPacket(6, -1);
    }

    private void getServerWelcome(INetworkScreen screen) {
        screen.setServerWelcome(this.service.getClient().getPacketData().getServerWelcomeMessage());
    }

    private void setMoves(IBattleView screen) {
        LinkmonMoveComponent moves = ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getMoves();
        OneVMove move1 = MoveFactory.getMoveFromId(moves.getMove1());
        OneVMove move2 = MoveFactory.getMoveFromId(moves.getMove2());
        OneVMove move3 = MoveFactory.getMoveFromId(moves.getMove3());
        screen.getMoves(move1.getId(), move1.getName(), move2.getId(), move2.getName(), move3.getId(), move3.getName());
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 100:
                connect();
                break;
            case 101:
                searchOpponents(event.value);
                break;
            case 102:
                sendMove(event.value);
                break;
            case 103:
                closeConnection();
                break;
            case 104:
                if (this.player.checkGiftTime()) {
                    getMysteryGift();
                }
                break;
            case 105:
                cancelSearch();
                break;
            case 106:
                getServerWelcome((INetworkScreen) event.screen);
                break;
        }
        return false;
    }

    @Override // com.linkmon.eventmanager.network.NetworkListener
    public boolean onNotify(NetworkEvent event) {
        switch (event.eventId) {
            case 22:
                this.eManager.notify(new ScreenEvent(110));
                this.onlineBattleController.setupBattle(this.bLinkmon, event.battleLinkmon);
                this.eManager.notify(new ScreenEvent(0, 2));
                break;
            case 25:
                this.player.receiveGift(event.value);
                break;
            case 26:
                this.onlineBattleController.updateBattle(event.values[0], event.values[1], event.values[2], event.values[3], event.values[4], event.values[5], event.values[6], event.values[7], event.values[8], event.values[9], event.values[10], event.values[11], event.values[12], event.values[13], event.values[14], event.values[15], event.values[16], event.values[17], event.values[18]);
                break;
        }
        return false;
    }

    public void close() {
        if (this.service != null) {
            this.service.disconnect();
        }
    }
}
