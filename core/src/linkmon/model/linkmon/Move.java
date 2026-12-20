package com.linkmon.model.linkmon;

/* JADX INFO: loaded from: classes.dex */
public class Move {
    private int damage;
    private int elementalType;
    private int energy;
    private int id;
    private int ignoreDamage;
    private String name;
    private int slot;
    private int type;

    public Move(int id, int elementalType, int slot, int damage, int ignoreDamage, int energy, String name, int type) {
        this.id = id;
        this.elementalType = elementalType;
        this.slot = slot;
        this.damage = damage;
        this.ignoreDamage = ignoreDamage;
        this.energy = energy;
        this.name = name;
        this.type = type;
    }

    public int getId() {
        return this.id;
    }

    public int getElementalType() {
        return this.elementalType;
    }

    public int getDamage() {
        return this.damage;
    }

    public String getName() {
        return this.name;
    }

    public int getEnergy() {
        return this.energy;
    }

    public int getIgnoreDamage() {
        return this.ignoreDamage;
    }

    public int getSlot() {
        return this.slot;
    }

    public int getType() {
        return this.type;
    }
}
