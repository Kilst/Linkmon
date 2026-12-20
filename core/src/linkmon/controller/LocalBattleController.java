package com.linkmon.controller;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.model.Player;
import com.linkmon.model.World;
import com.linkmon.model.aonevonebattle.OneVOneBattle;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.aonevonebattle.OpponentFactory;
import com.linkmon.model.battles.BattleManager;
import com.linkmon.model.battles.LocalBattleLinkmon;
import com.linkmon.model.battles.SoloBattle;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.view.screens.interfaces.IPlayerItems;
import com.linkmon.view.screens.localbattle.ILocalBattle;

/* JADX INFO: loaded from: classes.dex */
public class LocalBattleController implements ScreenListener {
    private BattleManager battle;
    private EventManager eManager;
    private OneVOneBattle oneVBattle;
    private Player player;
    private PlayerController playerController;
    private SoloBattle soloBattle;
    private WorldController worldController;

    public LocalBattleController(Player player, EventManager eManager, PlayerController playerController, WorldController worldController) {
        this.eManager = eManager;
        this.player = player;
        this.playerController = playerController;
        this.worldController = worldController;
    }

    private void createBattle() {
        LocalBattleLinkmon opp1 = ObjectFactory.getInstance().createLocalBattleLinkmon(1, 0);
        opp1.setOwner("opp");
        LocalBattleLinkmon opp2 = ObjectFactory.getInstance().createLocalBattleLinkmon(1, 1);
        opp2.setOwner("opp");
        LocalBattleLinkmon opp3 = ObjectFactory.getInstance().createLocalBattleLinkmon(1, 2);
        opp3.setOwner("opp");
        LocalBattleLinkmon p1 = new LocalBattleLinkmon(this.player.getLinkmon(), false, 3);
        p1.setOwner("player");
        LocalBattleLinkmon p2 = new LocalBattleLinkmon(this.player.getLinkmon(), true, 4);
        p2.setOwner("player");
        LocalBattleLinkmon p3 = new LocalBattleLinkmon(this.player.getLinkmon(), false, 5);
        p3.setOwner("player");
        this.soloBattle = new SoloBattle(opp1, opp2, opp3, p1, p2, p3, this.eManager);
        this.battle = new BattleManager(this.soloBattle, this.eManager);
        this.soloBattle.addManager(this.battle);
    }

    private void createOnlineBattle() {
        LocalBattleLinkmon opp1 = ObjectFactory.getInstance().createLocalBattleLinkmon(1, 0);
        opp1.setOwner("opp");
        LocalBattleLinkmon opp2 = ObjectFactory.getInstance().createLocalBattleLinkmon(1, 1);
        opp2.setOwner("opp");
        LocalBattleLinkmon opp3 = ObjectFactory.getInstance().createLocalBattleLinkmon(1, 2);
        opp3.setOwner("opp");
        LocalBattleLinkmon p1 = new LocalBattleLinkmon(this.player.getLinkmon(), false, 3);
        p1.setOwner("player");
        LocalBattleLinkmon p2 = new LocalBattleLinkmon(this.player.getLinkmon(), true, 4);
        p2.setOwner("player");
        LocalBattleLinkmon p3 = new LocalBattleLinkmon(this.player.getLinkmon(), false, 5);
        p3.setOwner("player");
    }

    public int getOpponentBattleId() {
        return this.oneVBattle.getOpponentBattleId();
    }

    public int getOpponentId() {
        return this.oneVBattle.getOpponent().getId();
    }

    public int getPlayerId() {
        return this.oneVBattle.getPlayer().getId();
    }

    public boolean setupBattle(int opponentId, int slotId) {
        this.oneVBattle = new OneVOneBattle();
        if (slotId != -1) {
            try {
                this.oneVBattle.setupBattle(this.player.getCryoLinkmon(slotId), OpponentFactory.getOpponentFromId(opponentId), this.worldController.getWorld(), this.eManager);
            } catch (Exception e) {
                this.worldController.setWorld(this.worldController.getGameWorld());
                return false;
            }
        } else {
            this.oneVBattle.setupBattle(this.player.getLinkmon(), OpponentFactory.getOpponentFromId(opponentId), this.worldController.getWorld(), this.eManager);
        }
        AnimationTextureManager.loadLinkmonAnimation(this.oneVBattle.getOpponent().getId());
        this.oneVBattle.setOpponentBattleId(opponentId);
        this.oneVBattle.setPlayer(this.player);
        return true;
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 41:
                ((OneVOneBattleComponent) this.oneVBattle.getPlayer().getExtraComponents()).setCurrentMove(event.value);
                break;
            case 42:
                this.battle.setPlayerTarget(event.value);
                this.soloBattle.setPlayerTarget(event.value);
                break;
            case 43:
                this.oneVBattle.playRound();
                break;
            case 44:
                setupBattle(event.value, event.value2);
                break;
            case 45:
                OneVOneBattleComponent bc = (OneVOneBattleComponent) this.oneVBattle.getPlayer().getExtraComponents();
                OneVOneBattleComponent bcOpp = (OneVOneBattleComponent) this.oneVBattle.getOpponent().getExtraComponents();
                ((ILocalBattle) event.screen).updateHealths(bc.getHealth(), bcOpp.getHealth());
                ((ILocalBattle) event.screen).updateEnergy(bc.getEnergy(), bcOpp.getEnergy());
                break;
            case 48:
                OneVOneBattleComponent bc2 = (OneVOneBattleComponent) this.oneVBattle.getPlayer().getExtraComponents();
                ((ILocalBattle) event.screen).getMoves(bc2.getMove1().getName(), bc2.getMove1().getDamage(), bc2.getMove1().getEnergy(), bc2.getMove1().getId(), bc2.getMove1().getType(), bc2.getMove1().getStatusEffect().toString(), bc2.getMove2().getName(), bc2.getMove2().getDamage(), bc2.getMove2().getEnergy(), bc2.getMove2().getId(), bc2.getMove2().getType(), bc2.getMove2().getStatusEffect().toString(), bc2.getMove3().getName(), bc2.getMove3().getDamage(), bc2.getMove3().getEnergy(), bc2.getMove3().getId(), bc2.getMove3().getType(), bc2.getMove3().getStatusEffect().toString());
                break;
        }
        return true;
    }

    public void getMoves(ILocalBattle screen) {
        OneVOneBattleComponent bc = (OneVOneBattleComponent) this.oneVBattle.getPlayer().getExtraComponents();
        screen.getMoves(bc.getMove1().getName(), bc.getMove1().getDamage(), bc.getMove1().getEnergy(), bc.getMove1().getId(), bc.getMove1().getType(), bc.getMove1().getStatusEffect().toString(), bc.getMove2().getName(), bc.getMove2().getDamage(), bc.getMove2().getEnergy(), bc.getMove2().getId(), bc.getMove2().getType(), bc.getMove2().getStatusEffect().toString(), bc.getMove3().getName(), bc.getMove3().getDamage(), bc.getMove3().getEnergy(), bc.getMove3().getId(), bc.getMove3().getType(), bc.getMove3().getStatusEffect().toString());
    }

    public void updateHealths(ILocalBattle screen) {
    }

    public void playRound() {
        this.oneVBattle.playRound();
    }

    public boolean setMove(int choice) {
        return ((OneVOneBattleComponent) this.oneVBattle.getPlayer().getExtraComponents()).setCurrentMove(choice);
    }

    public World getWorld() {
        return this.oneVBattle.getWorld();
    }

    public void getItems(IPlayerItems screen) {
        this.playerController.getPlayerItems(screen, 4);
    }

    public void useItem(int id) {
        GameObject itemRemove = null;
        for (GameObject item : this.player.getItems()) {
            if (item.getId() == id) {
                ((ItemComponent) item.getExtraComponents()).use(item, this.oneVBattle.getPlayer(), this.oneVBattle.getWorld());
                itemRemove = item;
            }
        }
        if (itemRemove != null) {
            this.player.removeItem(itemRemove);
        }
    }

    public void update() {
        if (this.oneVBattle != null) {
            this.oneVBattle.update();
        }
    }
}
