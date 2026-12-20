package com.linkmon.model.aonevonebattle;

import com.linkmon.model.CryoLinkmon;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonElementalType;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class OnlineBattleLinkmon {
    private int attack;
    private int currentMove;
    private int defense;
    private int energy;
    private int health;
    private int id;
    private int maxHealth;
    private int move1;
    private int move2;
    private int move3;
    private String playerName;
    private int speed;
    private int type;

    public OnlineBattleLinkmon(int id, int health, int attack, int defense, int speed, int move1, int move2, int move3, String playerName) {
        this.id = id;
        this.maxHealth = health;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.energy = 25;
        this.move1 = move1;
        this.move2 = move2;
        this.move3 = move3;
        this.playerName = playerName;
        this.type = LinkmonElementalType.getType(id);
    }

    public OnlineBattleLinkmon(GameObject linkmon) {
        this.id = linkmon.getId();
        LinkmonExtraComponents components = (LinkmonExtraComponents) linkmon.getExtraComponents();
        this.maxHealth = components.getStats().getHealth();
        this.health = components.getStats().getHealth();
        this.attack = components.getStats().getAttack();
        this.defense = components.getStats().getDefense();
        this.speed = components.getStats().getSpeed();
        this.energy = 25;
        this.move1 = components.getMoves().getMove1();
        this.move2 = components.getMoves().getMove2();
        this.move3 = components.getMoves().getMove3();
        this.type = LinkmonElementalType.getType(this.id);
    }

    public OnlineBattleLinkmon(int linkmonId, int attack2, int defense2, int speed2, int move1Id, int move2Id, int health2, String playerName) {
    }

    public OnlineBattleLinkmon(CryoLinkmon cryoLinkmon) {
        this.id = cryoLinkmon.getId();
        this.maxHealth = cryoLinkmon.getHealth();
        this.health = cryoLinkmon.getHealth();
        this.attack = cryoLinkmon.getAttack();
        this.defense = cryoLinkmon.getDefense();
        this.speed = cryoLinkmon.getSpeed();
        this.energy = 25;
        this.move1 = cryoLinkmon.getMove1();
        this.move2 = cryoLinkmon.getMove2();
        this.move3 = cryoLinkmon.getMove3();
        this.type = LinkmonElementalType.getType(this.id);
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMaxHealth() {
        return this.maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return this.attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return this.defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSpeed() {
        return this.speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getEnergy() {
        return this.energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getMove1() {
        return this.move1;
    }

    public void setMove1(int move1) {
        this.move1 = move1;
    }

    public int getMove2() {
        return this.move2;
    }

    public void setMove2(int move2) {
        this.move2 = move2;
    }

    public int getMove3() {
        return this.move3;
    }

    public void setMove3(int move3) {
        this.move3 = move3;
    }

    public int getCurrentMove() {
        return this.currentMove;
    }

    public void setCurrentMove(int currentMove) {
        this.currentMove = currentMove;
    }
}
