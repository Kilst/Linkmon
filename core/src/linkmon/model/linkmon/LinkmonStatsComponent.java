package com.linkmon.model.linkmon;

import com.linkmon.model.components.IStatsComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonStatsComponent implements IStatsComponent {
    private int attack;
    private int defense;
    private int health;
    private int maxHealth;
    private int rank;
    private int speed;
    private int type;
    public boolean updated;

    public LinkmonStatsComponent() {
        this.maxHealth = 0;
        this.updated = true;
        this.health = 100;
        this.attack = 10;
        this.defense = 10;
        this.speed = 10;
        this.maxHealth = this.health;
    }

    public LinkmonStatsComponent(int health, int attack, int defense, int speed) {
        this.maxHealth = 0;
        this.updated = true;
        this.maxHealth = 500;
    }

    @Override // com.linkmon.model.components.IStatsComponent
    public void update(GameObject object) {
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

    public void addHealth(int addedHealth) {
        this.health += addedHealth;
        if (this.health > 999) {
            this.health = 999;
        }
    }

    public void addAttack(int addedAttack) {
        this.attack += addedAttack;
        if (this.attack > 99) {
            this.attack = 99;
        }
    }

    public void addDefense(int addedDefense) {
        this.defense += addedDefense;
        if (this.defense > 99) {
            this.defense = 99;
        }
    }

    public void addSpeed(int addedSpeed) {
        this.speed += addedSpeed;
        if (this.speed > 99) {
            this.speed = 99;
        }
    }

    public int rankCheck() {
        int total = this.health + this.attack + this.defense + this.speed;
        if (total < 200) {
            return 1;
        }
        if (total < 400) {
            return 2;
        }
        if (total < 700) {
            return 3;
        }
        if (total < 900) {
            return 4;
        }
        if (total < 1500) {
            return 5;
        }
        return 6;
    }

    public int getRank() {
        return this.rank;
    }

    public int getMaxHealth() {
        return this.maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void setElementalType(int type) {
        this.type = type;
    }

    public int getElementalType() {
        return this.type;
    }
}
