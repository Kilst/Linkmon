package com.linkmon.model.linkmon;

import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class EvolutionConditions {
    public static int wormRed(GameObject linkmon) {
        if (System.nanoTime() - ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getBirthDate().getNano() > 432000000000000L) {
            LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
            if (stats.getSpeed() >= 50 && stats.getHealth() >= 500) {
                return 9;
            }
            return linkmon.getId();
        }
        return linkmon.getId();
    }

    public static int eyeGuyGreen(GameObject linkmon) {
        if (System.nanoTime() - ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getBirthDate().getNano() > 432000000000000L) {
            LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
            if (stats.getHealth() >= 500 && stats.getSpeed() >= 50) {
                return 8;
            }
            return linkmon.getId();
        }
        return linkmon.getId();
    }

    public static int fireBoy(GameObject linkmon) {
        if (System.nanoTime() - ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getBirthDate().getNano() > 1800000000000L) {
            LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
            if (stats.getAttack() >= 50 && stats.getHealth() >= 500) {
                return 1;
            }
            return linkmon.getId();
        }
        return linkmon.getId();
    }

    public static int fireBaby(GameObject linkmon) {
        if (System.nanoTime() - ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getBirthDate().getNano() > 1800000000000L) {
            LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
            if (stats.getAttack() >= 20 && stats.getHealth() >= 200) {
                return 0;
            }
            return linkmon.getId();
        }
        return linkmon.getId();
    }

    public static int redBlob(GameObject linkmon) {
        if (System.nanoTime() - ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getBirthDate().getNano() > 1800000000000L) {
            LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
            if (stats.getSpeed() >= 20 && stats.getHealth() >= 200) {
                return 11;
            }
            return linkmon.getId();
        }
        return linkmon.getId();
    }

    public static int robotBaby(GameObject linkmon) {
        if (System.nanoTime() - ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getBirthDate().getNano() > 10000) {
            LinkmonStatsComponent stats = ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats();
            if (stats.getDefense() > 20 && stats.getHealth() > 200) {
                return 10;
            }
            return linkmon.getId();
        }
        return linkmon.getId();
    }
}
