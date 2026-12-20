package com.linkmon.controller;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.helpers.CompleteMessage;
import com.linkmon.model.CryoLinkmon;
import com.linkmon.model.GameWorld;
import com.linkmon.model.MService;
import com.linkmon.model.Player;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;
import com.linkmon.model.aonevonebattle.moves.OneVMove;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.LinkmonStatusComponent;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.interfaces.IMovesScreen;
import com.linkmon.view.screens.interfaces.IPlayerItems;
import com.linkmon.view.screens.interfaces.IPlayerStats;
import com.linkmon.view.screens.interfaces.IShop;

/* JADX INFO: loaded from: classes.dex */
public class PlayerController implements ScreenListener {
    public static String playerName;
    private LinkmonController linkmonController;
    private MService mService;
    private Player player;

    public PlayerController(MService mService) {
        this.mService = mService;
        this.player = mService.getPlayer();
        playerName = this.player.getName();
    }

    public void addLinkmonController(LinkmonController linkmonController) {
        this.linkmonController = linkmonController;
    }

    public void buyItem(int id, int amount) {
        GameObject item = ObjectFactory.getInstance().getObjectFromId(id);
        ((ItemComponent) item.getExtraComponents()).setQuantity(amount);
        this.player.buyItem(item);
        this.mService.saveGame();
    }

    public CompleteMessage useItem(int id) {
        GameObject item = ObjectFactory.getInstance().getObjectFromId(id);
        CompleteMessage success = this.player.useItem(item);
        this.mService.saveGame();
        return success;
    }

    public void getPlayerItems(IPlayerItems window, int type) {
        for (GameObject itemObject : this.player.getItems()) {
            ItemComponent item = (ItemComponent) itemObject.getExtraComponents();
            Gdx.app.log("PC", "Test Item!  TypeId: " + type + "   ItemTypeId: " + item.getType() + "    ItemName: " + itemObject.getName());
            if (item.getType() == type) {
                window.addPlayerItem(itemObject.getId(), itemObject.getName(), item.getQuantity(), item.getPrice(), item.getType(), item.getItemText());
                Gdx.app.log("PC", "Adding Item ID!");
            } else if (type == 0) {
                window.addPlayerItem(itemObject.getId(), itemObject.getName(), item.getQuantity(), item.getPrice(), item.getType(), item.getItemText());
                Gdx.app.log("PC", "Adding Item ALL!");
            }
        }
    }

    public void getPlayerStats(IPlayerStats window) {
        window.getPlayerStats(this.player.getName(), this.player.getGold());
    }

    public void getLinkmonStats(ILinkmonStats window) {
        GameObject linkmon = this.player.getLinkmon();
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
        LinkmonStatusComponent status = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus();
        window.getLinkmonStats(linkmon.getId(), stats.getHealth(), stats.getAttack(), stats.getDefense(), stats.getSpeed(), 0, status.getBirthDate(), stats.getRank());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 1:
                getPlayerStats((IPlayerStats) event.screen);
                return false;
            case 3:
                getPlayerItems((IPlayerItems) event.screen, event.value);
                return false;
            case 4:
                ((IShop) event.screen).getPlayerGold(this.player.getGold());
                return false;
            case 6:
                buyItem(event.value, event.value2);
                return false;
            case 10:
                useItem(event.value);
                return false;
            case 16:
                this.player.addGold(event.value);
                return false;
            default:
                return false;
        }
    }

    public void update() {
        this.player.update();
    }

    public void updateBattleTowerFlag(int opponentId) {
        this.player.addBattleTowerFlag(opponentId);
        this.mService.saveGame();
    }

    public boolean checkBattleTowerFlag(int opponentId) {
        return this.player.checkBattleTowerFlag(opponentId);
    }

    public void updateHelpFlag(int helpId) {
        this.player.addHelpFlag(helpId);
        this.mService.saveGame();
    }

    public boolean checkHelpFlag(int helpId) {
        return this.player.checkHelpFlag(helpId);
    }

    public void updateLinkmonStats(int addedHealth, int addedAttack, int addedDefense, int addedSpeed) {
        ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStats().addHealth(addedHealth);
        ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStats().addAttack(addedAttack);
        ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStats().addDefense(addedDefense);
        ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStats().addSpeed(addedSpeed);
        this.mService.saveGame();
    }

    public boolean getCryoStats(ILinkmonStats window, int slot) {
        CryoLinkmon linkmon = this.player.getCryoLinkmon(slot);
        if (linkmon == null) {
            return false;
        }
        window.getLinkmonStats(linkmon.getId(), linkmon.getHealth(), linkmon.getAttack(), linkmon.getDefense(), linkmon.getSpeed(), 0, null, linkmon.getRank());
        return true;
    }

    public void saveCurrentLinkmon(int slot) {
        this.player.cryoCurrentLinkmon(slot);
        this.mService.saveGame();
    }

    public void getCryoMoves(IMovesScreen window, int slot) {
        CryoLinkmon linkmon = this.player.getCryoLinkmon(slot);
        if (linkmon != null) {
            OneVMove move1 = MoveFactory.getMoveFromId(linkmon.getMove1());
            OneVMove move2 = MoveFactory.getMoveFromId(linkmon.getMove2());
            OneVMove move3 = MoveFactory.getMoveFromId(linkmon.getMove3());
            window.setLinkmonMoves(move1.getId(), move1.getName(), move1.getType(), 0, move1.getDamage(), 0, move1.getEnergy(), move1.getStatusEffect().toString());
            window.setLinkmonMoves(move2.getId(), move2.getName(), move2.getType(), 0, move2.getDamage(), 0, move2.getEnergy(), move2.getStatusEffect().toString());
            window.setLinkmonMoves(move3.getId(), move3.getName(), move3.getType(), 0, move3.getDamage(), 0, move3.getEnergy(), move3.getStatusEffect().toString());
        }
    }

    public boolean isCryoSlotFilled(int slot) {
        CryoLinkmon linkmon = this.player.getCryoLinkmon(slot);
        return linkmon != null;
    }

    public void removeTrainingPoints(int totalPoints) {
        this.player.removeTrainingPoints(totalPoints);
        this.mService.saveGame();
    }

    public boolean getDailyReward() {
        boolean success = this.player.getDailyRewards(200, 3);
        this.mService.saveGame();
        return success;
    }

    public int addDailyTrainingPoints() {
        Gdx.app.log("PlayerController", "yesterdays care mistakes: " + ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStatus().getYesterdaysCareMistakes());
        int trainingPoints = 10 - (((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStatus().getYesterdaysCareMistakes() * 2);
        if (trainingPoints < 1) {
            trainingPoints = 1;
        } else if (trainingPoints > 10) {
            trainingPoints = 10;
        }
        this.player.addTrainingPoints(trainingPoints);
        ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getStatus().setYesterdaysCareMistakes(0);
        return trainingPoints;
    }

    public void addTrainingPoints(int totalPoints) {
        this.player.addTrainingPoints(totalPoints);
        this.mService.saveGame();
    }

    public int getTrainingPoints() {
        return this.player.getTrainingPoints();
    }

    public void addGold(int amount) {
        this.player.addGold(amount);
    }

    public void unlockAllBattles() {
        for (int i = 0; i <= 11; i++) {
            this.player.addBattleTowerFlag(i);
        }
        this.mService.saveGame();
    }

    public void resetBattles() {
        for (int i = 0; i <= 11; i++) {
            this.player.removeBattleTowerFlag(i);
        }
        this.mService.saveGame();
    }

    public void setLinkmon(int linkmonId) {
        GameObject linkmon = ObjectFactory.getInstance().createLinkmon(linkmonId);
        this.player.updateLinkmon(linkmon);
        this.linkmonController.setLinkmon(linkmon);
        this.mService.saveGame();
    }

    public int getCryoLinkmonId(int slot) {
        try {
            return this.player.getCryoLinkmon(slot).getId();
        } catch (Exception e) {
            return -1;
        }
    }

    public int getLinkmonId() {
        return this.player.getLinkmon().getId();
    }

    public void addItem(int itemId, int amount) {
        GameObject item = ObjectFactory.getInstance().getObjectFromId(itemId);
        ((ItemComponent) item.getExtraComponents()).setQuantity(amount);
        this.player.addItem(item);
        this.mService.saveGame();
    }

    public String getPlayerName() {
        return this.player.getName();
    }

    public void setName(String playerName2) {
        this.player.setName(playerName2);
        playerName = this.player.getName();
        this.mService.saveGame();
    }

    public long getGiftTime() {
        return this.player.getLastRewardTime();
    }

    public void hatchEgg(int linkmonId) {
        GameObject linkmon = ObjectFactory.getInstance().createLinkmon(linkmonId);
        ((GameWorld) this.player.getWorld()).removePoops();
        this.player.updateLinkmon(linkmon);
        this.linkmonController.setLinkmon(linkmon);
        this.mService.saveGame();
    }
}
