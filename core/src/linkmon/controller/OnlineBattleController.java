package com.linkmon.controller;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.model.Player;
import com.linkmon.model.World;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.aonevonebattle.OnlineBattle;
import com.linkmon.model.aonevonebattle.OnlineBattleLinkmon;
import com.linkmon.model.aonevonebattle.OpponentFactory;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.view.screens.localbattle.ILocalBattle;

/* JADX INFO: loaded from: classes.dex */
public class OnlineBattleController implements ScreenListener {
    private EventManager eManager;
    private OnlineBattle onlineBattle;
    private Player player;
    private WorldController worldController;

    public OnlineBattleController(Player player, EventManager eManager, WorldController worldController) {
        this.eManager = eManager;
        this.player = player;
        this.worldController = worldController;
    }

    public int getOpponentBattleId() {
        return this.onlineBattle.getOpponentBattleId();
    }

    public int getOpponentId() {
        return this.onlineBattle.getOpponent().getId();
    }

    public int getPlayerId() {
        return this.onlineBattle.getPlayer().getId();
    }

    public boolean setupBattle(OnlineBattleLinkmon playerBattleLinkmon, OnlineBattleLinkmon opponentBattleLinkmon) {
        this.onlineBattle = new OnlineBattle();
        AnimationTextureManager.loadLinkmonAnimation(opponentBattleLinkmon.getId());
        this.onlineBattle.setupBattle(playerBattleLinkmon, opponentBattleLinkmon, this.worldController.getWorld(), this.eManager);
        this.onlineBattle.setPlayer(this.player);
        return true;
    }

    public boolean setupBattle(int opponentId, int slotId) {
        this.onlineBattle = new OnlineBattle();
        if (slotId != -1) {
            try {
                this.onlineBattle.setupBattle(this.player.getCryoLinkmon(slotId), OpponentFactory.getOpponentFromId(opponentId), this.worldController.getWorld(), this.eManager);
            } catch (Exception e) {
                this.worldController.setWorld(this.worldController.getGameWorld());
                return false;
            }
        } else {
            this.onlineBattle.setupBattle(this.player.getLinkmon(), OpponentFactory.getOpponentFromId(opponentId), this.worldController.getWorld(), this.eManager);
        }
        this.onlineBattle.setPlayer(this.player);
        return true;
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 41:
                ((OneVOneBattleComponent) this.onlineBattle.getPlayer().getExtraComponents()).setCurrentMove(event.value);
                break;
            case 43:
                this.onlineBattle.playRound();
                break;
            case 45:
                OneVOneBattleComponent bc = (OneVOneBattleComponent) this.onlineBattle.getPlayer().getExtraComponents();
                OneVOneBattleComponent bcOpp = (OneVOneBattleComponent) this.onlineBattle.getOpponent().getExtraComponents();
                ((ILocalBattle) event.screen).updateHealths(bc.getHealth(), bcOpp.getHealth());
                break;
            case 48:
                OneVOneBattleComponent bc2 = (OneVOneBattleComponent) this.onlineBattle.getPlayer().getExtraComponents();
                ((ILocalBattle) event.screen).getMoves(bc2.getMove1().getName(), bc2.getMove1().getDamage(), bc2.getMove1().getEnergy(), bc2.getMove1().getId(), bc2.getMove1().getType(), bc2.getMove1().getStatusEffect().toString(), bc2.getMove2().getName(), bc2.getMove2().getDamage(), bc2.getMove2().getEnergy(), bc2.getMove2().getId(), bc2.getMove2().getType(), bc2.getMove2().getStatusEffect().toString(), bc2.getMove3().getName(), bc2.getMove3().getDamage(), bc2.getMove3().getEnergy(), bc2.getMove3().getId(), bc2.getMove3().getType(), bc2.getMove3().getStatusEffect().toString());
                break;
        }
        return true;
    }

    public void getMoves(ILocalBattle screen) {
        OneVOneBattleComponent bc = (OneVOneBattleComponent) this.onlineBattle.getPlayer().getExtraComponents();
        screen.getMoves(bc.getMove1().getName(), bc.getMove1().getDamage(), bc.getMove1().getEnergy(), bc.getMove1().getId(), bc.getMove1().getType(), bc.getMove1().getStatusEffect().toString(), bc.getMove2().getName(), bc.getMove2().getDamage(), bc.getMove2().getEnergy(), bc.getMove2().getId(), bc.getMove2().getType(), bc.getMove2().getStatusEffect().toString(), bc.getMove3().getName(), bc.getMove3().getDamage(), bc.getMove3().getEnergy(), bc.getMove3().getId(), bc.getMove3().getType(), bc.getMove3().getStatusEffect().toString());
    }

    public void updateHealths(ILocalBattle screen) {
    }

    public void playRound() {
        this.onlineBattle.playRound();
    }

    public boolean setMove(int choice) {
        return ((OneVOneBattleComponent) this.onlineBattle.getPlayer().getExtraComponents()).setCurrentMove(choice);
    }

    public World getWorld() {
        return this.onlineBattle.getWorld();
    }

    public void useItem(int id) {
        GameObject itemRemove = null;
        for (GameObject item : this.player.getItems()) {
            if (item.getId() == id) {
                ((ItemComponent) item.getExtraComponents()).use(item, this.onlineBattle.getPlayer(), this.onlineBattle.getWorld());
                itemRemove = item;
            }
        }
        if (itemRemove != null) {
            this.player.removeItem(itemRemove);
        }
    }

    public void update() {
        if (this.onlineBattle != null) {
            this.onlineBattle.update();
        }
    }

    public void updateBattle(int myHealth, int mydamage, int myMove, int myMiss, int myEnergy, int myHealing, int mySleep, int myDarkness, int myStun, int oppHealth, int oppDamage, int oppMove, int oppMiss, int oppEnergy, int oppHealing, int oppSleep, int oppDarkness, int oppStun, int playerFirst) {
        this.onlineBattle.updateBattle(myHealth, mydamage, myMove, myMiss, myEnergy, myHealing, mySleep, myDarkness, myStun, oppHealth, oppDamage, oppMove, oppMiss, oppEnergy, oppHealing, oppSleep, oppDarkness, oppStun, playerFirst);
    }

    public boolean getWin() {
        return this.onlineBattle.getWin();
    }
}
