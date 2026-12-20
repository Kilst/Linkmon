package com.linkmon.model;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.view.ViewEvent;
import com.linkmon.helpers.CompleteMessage;
import com.linkmon.helpers.TimerLengths;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.LinkmonStatusComponent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Player {
    private int[] battleTowerFlags;
    private CryoLinkmon[] cryoLinkmons;
    private EventManager eManager;
    private int giftId;
    private int gold;
    private int[] helpFlags;
    private List<GameObject> items;
    private List<GameObject> itemsRemoveQueue;
    private long lastGiftTime;
    private int lastRewardDay;
    private long lastRewardTime;
    private GameObject linkmon;
    private String name;
    private boolean timeTamper;
    private int trainingPoints;
    private int trainingPointsSpent;
    private World world;

    public Player() {
        this.giftId = -1;
        this.trainingPoints = 0;
        this.trainingPointsSpent = 0;
        this.timeTamper = false;
        this.gold = 0;
        this.name = "Kilst";
        this.items = new ArrayList();
        this.itemsRemoveQueue = new ArrayList();
        this.battleTowerFlags = new int[40];
        for (int i = 0; i < 40; i++) {
            this.battleTowerFlags[i] = 0;
        }
        this.helpFlags = new int[10];
        this.helpFlags[0] = 0;
        this.helpFlags[1] = 0;
        this.helpFlags[2] = 0;
        this.helpFlags[3] = 0;
        this.helpFlags[4] = 0;
        this.helpFlags[5] = 0;
        this.helpFlags[6] = 0;
        this.helpFlags[7] = 0;
        this.helpFlags[8] = 0;
        this.helpFlags[9] = 0;
        this.cryoLinkmons = new CryoLinkmon[3];
        this.lastRewardTime = Calendar.getInstance().get(7) - 1;
    }

    public Player(EventManager eManager, int eggChoice, World world) {
        this.giftId = -1;
        this.trainingPoints = 0;
        this.trainingPointsSpent = 0;
        this.timeTamper = false;
        this.linkmon = ObjectFactory.getInstance().createLinkmon(eggChoice);
        this.world = world;
        this.gold = 0;
        this.name = "Kilst";
        this.items = new ArrayList();
        this.itemsRemoveQueue = new ArrayList();
        this.eManager = eManager;
        GameObject item = ObjectFactory.getInstance().getObjectFromId(3);
        ((ItemComponent) item.getExtraComponents()).setQuantity(1);
        addItem(item);
        this.battleTowerFlags = new int[40];
        for (int i = 0; i < 40; i++) {
            this.battleTowerFlags[i] = 0;
        }
        this.helpFlags = new int[10];
        this.helpFlags[0] = 0;
        this.helpFlags[1] = 0;
        this.helpFlags[2] = 0;
        this.helpFlags[3] = 0;
        this.helpFlags[4] = 0;
        this.helpFlags[5] = 0;
        this.helpFlags[6] = 0;
        this.helpFlags[7] = 0;
        this.helpFlags[8] = 0;
        this.helpFlags[9] = 0;
        this.cryoLinkmons = new CryoLinkmon[3];
        this.lastRewardTime = 0L;
    }

    public void update() {
        if (this.giftId != -1) {
            GameObject item = ObjectFactory.getInstance().getObjectFromId(3);
            addItem(item);
            this.giftId = -1;
            this.eManager.notify(new MessageEvent(7, 1, "GIFT", "Got gift: " + item.getName() + " x" + ((ItemComponent) item.getExtraComponents()).getQuantity()));
        }
    }

    public void addeManager(EventManager eManager) {
        this.eManager = eManager;
    }

    public GameObject getLinkmon() {
        return this.linkmon;
    }

    public void buyItem(GameObject item) {
        int price = ((ItemComponent) item.getExtraComponents()).getPrice() * ((ItemComponent) item.getExtraComponents()).getQuantity();
        if (this.gold >= price) {
            addItem(item);
            removeGold(price);
            this.eManager.notify(new MessageEvent(7, 1, "BUY", "Bought item: " + item.getName() + " x" + ((ItemComponent) item.getExtraComponents()).getQuantity()));
            return;
        }
        this.eManager.notify(new MessageEvent(7, 1, "BUY", "Not Enough Gold!"));
    }

    private void removeItemsFromQueue() {
        for (GameObject item : this.itemsRemoveQueue) {
            ((ItemComponent) item.getExtraComponents()).setQuantity(((ItemComponent) item.getExtraComponents()).getQuantity() - 1);
            if (((ItemComponent) item.getExtraComponents()).getQuantity() < 1) {
                this.items.remove(item);
            }
        }
        this.itemsRemoveQueue.clear();
    }

    public void removeItem(GameObject item) {
        for (GameObject itemObject : this.items) {
            if (itemObject.getId() == item.getId()) {
                this.itemsRemoveQueue.add(itemObject);
            }
        }
        removeItemsFromQueue();
    }

    public void addItem(GameObject newItem) {
        int amount = ((ItemComponent) newItem.getExtraComponents()).getQuantity();
        boolean match = false;
        for (GameObject item : this.items) {
            if (item.getId() == newItem.getId()) {
                ((ItemComponent) item.getExtraComponents()).add(amount);
                match = true;
            }
        }
        if (!match) {
            this.items.add(newItem);
        }
    }

    public CompleteMessage useItem(GameObject item) {
        CompleteMessage message = ((ItemComponent) item.getExtraComponents()).use(item, getLinkmon(), getWorld());
        if (message.completed) {
            removeItem(item);
        }
        return message;
    }

    public void addGold(int amount) {
        this.gold += amount;
        this.linkmon.getWorld().geteManager().notify(new ViewEvent(13, this.gold));
    }

    private void removeGold(int amount) {
        this.gold -= amount;
        this.linkmon.getWorld().geteManager().notify(new ModelEvent(1, this.gold));
    }

    public int getGold() {
        return this.gold;
    }

    public String getName() {
        return this.name;
    }

    public List<GameObject> getItems() {
        return this.items;
    }

    public void setName(String playerName) {
        this.name = playerName;
    }

    public void setGold(int playerGold) {
        this.gold = playerGold;
    }

    public void setLinkmon(GameObject savedLinkmon) {
        this.linkmon = savedLinkmon;
    }

    public void updateLinkmon(GameObject newLinkmon) {
        if (this.world != null) {
            this.world.removeObjectFromWorld(this.linkmon);
            this.world.addObjectToWorld(newLinkmon);
        }
        this.linkmon = newLinkmon;
    }

    public World getWorld() {
        return this.world;
    }

    public void setWorld(World world) {
        this.world = world;
    }

    public void setSavedItems(int[][] savedItems) {
        for (int i = 0; i < savedItems.length; i++) {
            GameObject item = ObjectFactory.getInstance().getObjectFromId(savedItems[i][0]);
            ((ItemComponent) item.getExtraComponents()).setQuantity(savedItems[i][1]);
            this.items.add(item);
        }
    }

    public boolean checkGiftTime() {
        if (System.nanoTime() - this.lastGiftTime > 50000000) {
            this.lastGiftTime = System.nanoTime();
            return true;
        }
        this.eManager.notify(new MessageEvent(7, 1, "ERROR", "Can't do that yet!\n" + ((50000000 - (System.nanoTime() - this.lastGiftTime)) / TimerLengths.NANO_FROM_MILLI) + " seconds left"));
        return false;
    }

    public long getLastGiftTime() {
        return this.lastGiftTime;
    }

    public void receiveGift(int itemId) {
        this.giftId = itemId;
    }

    public boolean getDailyRewards(int gold, int itemId) {
        Calendar calendar = Calendar.getInstance();
        int dayOfWeek = calendar.get(7);
        Gdx.app.log("Player", "timeTamper = " + this.timeTamper);
        if (this.timeTamper) {
            this.lastRewardDay = dayOfWeek;
            this.lastRewardTime = System.nanoTime() + 86400000000000L;
            this.timeTamper = false;
            this.eManager.notify(new MessageEvent(5, -1));
        } else if ((this.lastRewardDay == dayOfWeek - 1 && System.nanoTime() - this.lastRewardTime > 10800000000000L) || System.nanoTime() - this.lastRewardTime >= 86400000000000L) {
            Gdx.app.log("Player", (System.nanoTime() - this.lastRewardTime) + " > 10800000000000 ||  > 86400000000000");
            this.lastRewardTime = System.nanoTime();
            this.lastRewardDay = dayOfWeek;
            if (dayOfWeek == 7) {
                this.lastRewardDay = -1;
            }
            addGold(gold);
            addItem(ObjectFactory.getInstance().getObjectFromId(itemId));
            return true;
        }
        return false;
    }

    public long getLastRewardTime() {
        return this.lastRewardTime;
    }

    public void setLastRewardTime(long lastRewardTime2) {
        this.lastRewardTime = lastRewardTime2;
    }

    public void receiveRewards(int[] rewards) {
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStats();
        stats.setHealth(stats.getHealth() + rewards[0]);
        stats.setAttack(stats.getAttack() + rewards[1]);
        stats.setDefense(stats.getDefense() + rewards[2]);
        stats.setSpeed(stats.getSpeed() + rewards[3]);
        addGold(rewards[4]);
    }

    public CryoLinkmon getCryoLinkmon(int slot) {
        return this.cryoLinkmons[slot];
    }

    public void cryoCurrentLinkmon(int slot) {
        if (this.linkmon != null) {
            LinkmonStatusComponent status = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus();
            if (!status.isDead()) {
                this.cryoLinkmons[slot] = new CryoLinkmon(this.linkmon);
            }
        }
    }

    public boolean checkBattleTowerFlag(int opponentId) {
        return this.battleTowerFlags[opponentId + (-1)] == 1;
    }

    public void addBattleTowerFlag(int opponentId) {
        this.battleTowerFlags[opponentId] = 1;
    }

    public void removeBattleTowerFlag(int opponentId) {
        this.battleTowerFlags[opponentId] = 0;
    }

    public int[] getBattleTowerFlags() {
        return this.battleTowerFlags;
    }

    public void setBattleTowerFlags(int[] battleTowerFlags) {
        this.battleTowerFlags = battleTowerFlags;
    }

    public int[] getHelpFlags() {
        return this.helpFlags;
    }

    public void addHelpFlag(int helpId) {
        this.helpFlags[helpId] = 1;
    }

    public void setHelpFlags(int[] helpFlags) {
        this.helpFlags = helpFlags;
    }

    public boolean checkHelpFlag(int helpId) {
        return this.helpFlags[helpId] == 0;
    }

    public int getTrainingPoints() {
        return this.trainingPoints;
    }

    public void removeTrainingPoints(int trainingPoints) {
        this.trainingPoints -= trainingPoints;
        if (this.trainingPoints < 0) {
            this.trainingPoints = 0;
        }
    }

    public int getTrainingPointsSpent() {
        return this.trainingPointsSpent;
    }

    public void addTrainingPointsSpent(int linkmonStatPointsSpent) {
        this.trainingPointsSpent += linkmonStatPointsSpent;
    }

    public void addTrainingPoints(int trainingPoints) {
        this.trainingPoints += trainingPoints;
    }

    public void setTrainingPoints(int trainingPoints) {
        this.trainingPoints = trainingPoints;
    }

    public void setCryoLinkmon(CryoLinkmon cryoLinkmon, int slot) {
        this.cryoLinkmons[slot] = cryoLinkmon;
    }

    public int getLastRewardDay() {
        return this.lastRewardDay;
    }

    public void setLastRewardDay(int lastRewardDay2) {
        this.lastRewardDay = lastRewardDay2;
    }

    public boolean isTimeTamper() {
        return this.timeTamper;
    }

    public void setTimeTamper(boolean timeTamper) {
        this.timeTamper = timeTamper;
    }
}
