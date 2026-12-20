package com.linkmon.model;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonMoveComponent;
import com.linkmon.model.linkmon.LinkmonStatsComponent;

/* JADX INFO: loaded from: classes.dex */
public class CryoLinkmon {
    private int attack;
    private int defense;
    private EventManager eManager;
    private int health;
    private int id;
    private int move1;
    private int move2;
    private int move3;
    private int rank;
    private int speed;

    public CryoLinkmon(int linkmonId, int health, int attack, int defense, int speed, int move1Id, int move2Id, int move3Id) {
        this.id = linkmonId;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.move1 = move1Id;
        this.move2 = move2Id;
        this.move3 = move3Id;
        this.health = health;
    }

    public int getLinkmonId() {
        return this.id;
    }

    public CryoLinkmon(GameObject linkmon) {
        LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
        LinkmonMoveComponent moves = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getMoves();
        this.id = linkmon.getId();
        this.health = stats.getHealth();
        this.attack = stats.getAttack();
        this.defense = stats.getDefense();
        this.speed = stats.getSpeed();
        this.move1 = moves.getMove1();
        this.move2 = moves.getMove2();
        this.move3 = moves.getMove3();
        this.rank = stats.getRank();
        this.eManager = linkmon.getWorld().geteManager();
    }

    public int getHealth() {
        return this.health;
    }

    public int getId() {
        return this.id;
    }

    public int getAttack() {
        return this.attack;
    }

    public int getDefense() {
        return this.defense;
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getMove1() {
        return this.move1;
    }

    public int getMove2() {
        return this.move2;
    }

    public int getMove3() {
        return this.move3;
    }

    public String toString() {
        return "Fireboy " + this.id;
    }

    public int getRank() {
        return this.rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
}
