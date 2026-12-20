package com.linkmon.controller.services.savesystem;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.CryoLinkmon;
import com.linkmon.model.GameWorld;
import com.linkmon.model.Player;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonStatsComponent;
import com.linkmon.model.linkmon.LinkmonStatusComponent;
import com.linkmon.model.linkmon.LinkmonTimerLengths;
import com.linkmon.model.linkmon.poop.PoopComponent;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class GameSave {
    public int attack;
    public int attackCryo1;
    public int attackCryo2;
    public int attackCryo3;
    public int[] battleTowerFlags;
    public int careMistakes;
    public int cryo1Id;
    public int cryo2Id;
    public int cryo3Id;
    public int day;
    public int defense;
    public int defenseCryo1;
    public int defenseCryo2;
    public int defenseCryo3;
    public int dirtyLevel;
    public int exhaustionLevel;
    public int growthStage;
    public int happiness;
    public int health;
    public int healthCryo1;
    public int healthCryo2;
    public int healthCryo3;
    public int[] helpFlags;
    public int hour;
    public int hungerLevel;
    public int id;
    public boolean isAsleep;
    public boolean isDead;
    public boolean isDirty;
    public boolean isLightOn;
    public boolean isSick;
    public int[][] items;
    public long lastDirty;
    public long lastHappy;
    public long lastHunger;
    public long lastPooped;
    public int lastRewardDay;
    public long lastRewardTime;
    public long millisaved;
    public int minute;
    public int month;
    public int move1;
    public int move1Cryo1;
    public int move1Cryo2;
    public int move1Cryo3;
    public int move2;
    public int move2Cryo1;
    public int move2Cryo2;
    public int move2Cryo3;
    public int move3;
    public int move3Cryo1;
    public int move3Cryo2;
    public int move3Cryo3;
    public long nano;
    public int playerGold;
    public String playerName;
    public float[] poopsX;
    public long savedTime;
    public int speed;
    public int speedCryo1;
    public int speedCryo2;
    public int speedCryo3;
    private boolean timeTamper;
    public int totalCareMistakes;
    public int trainingPoints;
    public int year;

    public GameSave() {
        this.cryo1Id = -1;
        this.cryo2Id = -1;
        this.cryo3Id = -1;
        this.timeTamper = false;
    }

    public GameSave(Player player) {
        this.cryo1Id = -1;
        this.cryo2Id = -1;
        this.cryo3Id = -1;
        this.timeTamper = false;
        this.playerName = player.getName();
        this.playerGold = player.getGold();
        this.lastRewardTime = player.getLastRewardTime();
        this.trainingPoints = player.getTrainingPoints();
        this.lastRewardDay = player.getLastRewardDay();
        this.careMistakes = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getStatus().getYesterdaysCareMistakes();
        this.items = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, player.getItems().size(), 2);
        for (int i = 0; i < player.getItems().size(); i++) {
            this.items[i][0] = player.getItems().get(i).getId();
            this.items[i][1] = ((ItemComponent) player.getItems().get(i).getExtraComponents()).getQuantity();
        }
        this.move1 = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getMoves().getMove1();
        this.move2 = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getMoves().getMove2();
        this.move3 = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getMoves().getMove3();
        this.id = player.getLinkmon().getId();
        this.growthStage = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getStatus().getGrowthStage();
        LinkmonStatusComponent status = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getStatus();
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getStats();
        PoopComponent poops = ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getPoopComponent();
        this.hungerLevel = status.getHungerLevel();
        this.exhaustionLevel = 0;
        this.isSick = status.isSick();
        this.happiness = status.getHappyLevel();
        this.dirtyLevel = status.getDirtyLevel();
        this.isDead = status.isDead();
        this.isDirty = status.isDirty();
        this.isAsleep = status.isAsleep();
        this.lastHunger = status.getLastHungerTime();
        this.lastHappy = status.getLastHappyTime();
        this.lastDirty = status.getLastDirtyTime();
        this.totalCareMistakes = status.getTotalCareMistakes();
        this.poopsX = new float[poops.getPoopList().size()];
        for (int i2 = 0; i2 < poops.getPoopList().size(); i2++) {
            this.poopsX[i2] = poops.getPoopList().get(i2).getX();
        }
        this.lastPooped = poops.getLastPooped();
        this.health = stats.getHealth();
        this.attack = stats.getAttack();
        this.defense = stats.getDefense();
        this.speed = stats.getSpeed();
        this.hour = status.getBirthDate().getHour();
        this.minute = status.getBirthDate().getMinute();
        this.day = status.getBirthDate().getDay();
        this.month = status.getBirthDate().getMonth();
        this.year = status.getBirthDate().getYear();
        this.nano = status.getBirthDate().getNano();
        this.battleTowerFlags = player.getBattleTowerFlags();
        this.helpFlags = player.getHelpFlags();
        try {
            this.cryo1Id = player.getCryoLinkmon(0).getId();
            this.healthCryo1 = player.getCryoLinkmon(0).getHealth();
            this.attackCryo1 = player.getCryoLinkmon(0).getAttack();
            this.defenseCryo1 = player.getCryoLinkmon(0).getDefense();
            this.speedCryo1 = player.getCryoLinkmon(0).getSpeed();
            this.move1Cryo1 = player.getCryoLinkmon(0).getMove1();
            this.move2Cryo1 = player.getCryoLinkmon(0).getMove2();
            this.move3Cryo1 = player.getCryoLinkmon(0).getMove3();
        } catch (Exception e) {
        }
        try {
            this.cryo2Id = player.getCryoLinkmon(1).getId();
            this.healthCryo2 = player.getCryoLinkmon(1).getHealth();
            this.attackCryo2 = player.getCryoLinkmon(1).getAttack();
            this.defenseCryo2 = player.getCryoLinkmon(1).getDefense();
            this.speedCryo2 = player.getCryoLinkmon(1).getSpeed();
            this.move1Cryo2 = player.getCryoLinkmon(1).getMove1();
            this.move2Cryo2 = player.getCryoLinkmon(1).getMove2();
            this.move3Cryo2 = player.getCryoLinkmon(1).getMove3();
        } catch (Exception e2) {
        }
        try {
            this.cryo3Id = player.getCryoLinkmon(2).getId();
            this.healthCryo3 = player.getCryoLinkmon(2).getHealth();
            this.attackCryo3 = player.getCryoLinkmon(2).getAttack();
            this.defenseCryo3 = player.getCryoLinkmon(2).getDefense();
            this.speedCryo3 = player.getCryoLinkmon(2).getSpeed();
            this.move1Cryo3 = player.getCryoLinkmon(2).getMove1();
            this.move2Cryo3 = player.getCryoLinkmon(2).getMove2();
            this.move3Cryo3 = player.getCryoLinkmon(2).getMove3();
        } catch (Exception e3) {
        }
        this.isLightOn = ((GameWorld) player.getWorld()).isLightOn();
        this.millisaved = System.currentTimeMillis();
        this.savedTime = System.nanoTime();
    }

    public void getSavedPlayer(Player player) {
        Gdx.app.log("GameSave", "Saved = " + (System.nanoTime() - this.savedTime) + "  milli = " + (System.currentTimeMillis() - this.millisaved));
        if (System.nanoTime() - this.savedTime < 14400000000000L && (System.currentTimeMillis() - this.millisaved > 14400000 || System.currentTimeMillis() - this.millisaved < -14400000)) {
            player.setTimeTamper(true);
            this.timeTamper = true;
            Gdx.app.log("GameSave", "Tampered!");
            ((LinkmonExtraComponents) player.getLinkmon().getExtraComponents()).getPoopComponent().setLastPooped(System.nanoTime() - 60000000000L);
        }
        player.setName(this.playerName);
        player.setGold(this.playerGold);
        player.setLastRewardTime(this.lastRewardTime);
        player.setLastRewardDay(this.lastRewardDay);
        player.setTrainingPoints(this.trainingPoints);
        player.setSavedItems(this.items);
        player.setLastRewardDay(this.lastRewardDay);
        player.setLinkmon(getSavedLinkmon());
        if (this.cryo1Id != -1) {
            CryoLinkmon linkmon1 = new CryoLinkmon(this.cryo1Id, this.healthCryo1, this.attackCryo1, this.defenseCryo1, this.speedCryo1, this.move1Cryo1, this.move2Cryo1, this.move3Cryo1);
            player.setCryoLinkmon(linkmon1, 0);
        }
        if (this.cryo2Id != -1) {
            CryoLinkmon linkmon2 = new CryoLinkmon(this.cryo2Id, this.healthCryo2, this.attackCryo2, this.defenseCryo2, this.speedCryo2, this.move1Cryo2, this.move2Cryo2, this.move3Cryo2);
            player.setCryoLinkmon(linkmon2, 1);
        }
        if (this.cryo3Id != -1) {
            CryoLinkmon linkmon3 = new CryoLinkmon(this.cryo3Id, this.healthCryo3, this.attackCryo3, this.defenseCryo3, this.speedCryo3, this.move1Cryo3, this.move2Cryo3, this.move3Cryo3);
            player.setCryoLinkmon(linkmon3, 2);
        }
        player.setBattleTowerFlags(this.battleTowerFlags);
        player.setHelpFlags(this.helpFlags);
        ((GameWorld) player.getWorld()).setLightOn(this.isLightOn);
    }

    private GameObject getSavedLinkmon() {
        GameObject linkmon = ObjectFactory.getInstance().createLinkmon(this.id);
        LinkmonStatusComponent status = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus();
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
        PoopComponent poops = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getPoopComponent();
        ArrayList<GameObject> poopList = new ArrayList<>();
        for (int i = 0; i < this.poopsX.length; i++) {
            GameObject poop = ObjectFactory.getInstance().getPoop(poops);
            poop.setX(this.poopsX[i]);
            poopList.add(poop);
        }
        updateTimers(poops, poopList);
        poops.setPoopList(poopList);
        poops.setLastPooped(this.lastPooped);
        status.setLastHungerTime(this.lastHunger);
        status.setLastHappyTime(this.lastHappy);
        status.setLastDirtyTime(this.lastDirty);
        status.setLastDirtyTime(this.totalCareMistakes);
        status.setBirthDate(new BirthDate(this.hour, this.minute, this.day, this.month, this.year, this.nano));
        status.setGrowthstage(this.growthStage);
        status.setHungerLevel(this.hungerLevel);
        status.setSick(this.isSick);
        status.setHappyLevel(this.happiness);
        status.setDead(this.isDead);
        status.setDirtyLevel(this.dirtyLevel);
        status.setDirty(this.isDirty);
        status.setAsleep(this.isAsleep);
        status.setYesterdaysCareMistakes(this.careMistakes);
        stats.setAttack(this.attack);
        stats.setDefense(this.defense);
        stats.setHealth(this.health);
        stats.setSpeed(this.speed);
        return linkmon;
    }

    private void updateTimers(PoopComponent poops, ArrayList<GameObject> poopList) {
        this.hungerLevel = (int) (((double) this.hungerLevel) - Math.floor((System.nanoTime() - this.lastHunger) / LinkmonTimerLengths.HUNGER));
        if (this.hungerLevel < 0) {
            long excessTime = (System.nanoTime() - this.lastHunger) + (((long) Math.abs(this.hungerLevel)) * LinkmonTimerLengths.HUNGER);
            if (excessTime > System.nanoTime() + 10800000000000L) {
                this.careMistakes = (int) (((long) this.careMistakes) + (excessTime / 10800000000000L));
            }
        }
        if (Math.floor((System.nanoTime() - this.lastHunger) / LinkmonTimerLengths.HUNGER) != 0.0d) {
            this.lastHunger += ((System.nanoTime() - this.lastHunger) / LinkmonTimerLengths.HUNGER) * LinkmonTimerLengths.HUNGER;
        }
        this.happiness = (int) (((double) this.happiness) - Math.floor((System.nanoTime() - this.lastHappy) / LinkmonTimerLengths.HAPPY));
        if (Math.floor((System.nanoTime() - this.lastHappy) / LinkmonTimerLengths.HAPPY) != 0.0d) {
            this.lastHappy += ((System.nanoTime() - this.lastHappy) / LinkmonTimerLengths.HAPPY) * LinkmonTimerLengths.HAPPY;
        }
        this.dirtyLevel = (int) (((double) this.dirtyLevel) + Math.floor((System.nanoTime() - this.lastDirty) / LinkmonTimerLengths.DIRTY));
        if (Math.floor((System.nanoTime() - this.lastDirty) / LinkmonTimerLengths.DIRTY) != 0.0d) {
            this.lastDirty += ((System.nanoTime() - this.lastDirty) / LinkmonTimerLengths.DIRTY) * LinkmonTimerLengths.DIRTY;
        }
        this.lastPooped = poopCheck();
        int newPoops = 0;
        if (((int) Math.floor((System.nanoTime() - this.lastPooped) / 60000000000L)) >= 0) {
            newPoops = (int) Math.floor((System.nanoTime() - this.lastPooped) / 60000000000L);
        }
        Gdx.app.log("GameSave", "PooNano: " + System.nanoTime() + "  LastPooped: " + this.lastPooped);
        long excessTime2 = System.nanoTime() - this.lastPooped;
        if (excessTime2 > System.nanoTime() + 10800000000000L) {
            this.careMistakes = (int) (((long) this.careMistakes) + (excessTime2 / 10800000000000L));
        }
        if (newPoops > 0 && poopList.size() < 3) {
            this.lastPooped += 60000000000L * ((long) newPoops);
        }
        for (int i = 0; i < newPoops; i++) {
            if (poopList.size() < 3) {
                GameObject poop = ObjectFactory.getInstance().getPoop(poops);
                poop.setX(((int) (Math.random() * 1000.0d)) + 50);
                poopList.add(poop);
            }
        }
        if (System.nanoTime() - this.nano > LinkmonTimerLengths.OLD_AGE) {
            this.isDead = true;
        }
        if (this.timeTamper) {
            this.lastPooped = System.nanoTime() - 60000000000L;
            Gdx.app.log("GameSave", "Poop tamper reset");
        }
    }

    private long poopCheck() {
        long excessTime = System.nanoTime() - this.lastPooped;
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(11);
        int min = calendar.get(12);
        int sec = calendar.get(13);
        int hourDiff = 19 - hour;
        int minDiff = 1 - min;
        int secDiff = 0 - sec;
        long nanoTimeUntilBed = (((long) hourDiff) * 3600000000000L) + (((long) minDiff) * 60000000000L) + (((long) secDiff) * 1000000000);
        long nanoTimeUntilWake = ((long) hourDiff) + 43200000000000L + ((long) minDiff) + 60000000000L + ((long) secDiff) + 0;
        long selfSleepTime = 0;
        if (!this.isAsleep) {
            selfSleepTime = 10800000000000L;
        }
        if (60000000000L - excessTime < nanoTimeUntilBed + selfSleepTime && nanoTimeUntilBed > 0) {
            Gdx.app.log("GameSave", "No added poop time   NanoTimeTilBed: " + nanoTimeUntilBed);
            return this.lastPooped;
        }
        if (this.lastPooped > System.nanoTime()) {
            Gdx.app.log("GameSave", "Already added sleep poop time!");
            return this.lastPooped;
        }
        Gdx.app.log("GameSave", "Added sleep poop time");
        return this.lastPooped + nanoTimeUntilWake;
    }
}
