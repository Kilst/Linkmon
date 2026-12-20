package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.Gdx;

/* JADX INFO: loaded from: classes.dex */
public class DamageFormula {
    private static final int damageMod = 6;

    public static int damage(int rank, int attack, int defense, int moveDamage, boolean defending, int targetType, int moveType) {
        double random = (Math.random() * 0.15d) + 0.85d;
        int totalDamage = (int) (((int) (((double) (rank * (attack / defense) * moveDamage * 6.0f)) * random)) * getDamageBonus(targetType, moveType));
        if (defending) {
            totalDamage = (int) (totalDamage / 2.0f);
        }
        Gdx.app.log("DamageFormula", "Rank: " + rank + "  Random: " + random + "  Total Damage: " + totalDamage + "  Attack: " + attack + "  Defense: " + defense + "  Move Damage:" + moveDamage + "  Defending: " + defending + " targetType: " + targetType + " moveType: " + moveType + " Bonus: " + getDamageBonus(targetType, moveType));
        Gdx.app.log("DamageFormula", "Total Damage: " + totalDamage);
        return totalDamage + 1;
    }

    public static int poisonDamage(int rank, int tick, int baseDamage) {
        int poisonDamage = (int) (((double) rank) * Math.sqrt(tick) * ((double) baseDamage) * (((Math.random() / 10.0d) * 1.5d) + 0.85d));
        return poisonDamage + 1;
    }

    private static float getDamageBonus(int targetType, int moveType) {
        switch (moveType) {
            case 5:
                if (targetType == 5) {
                    return 1.0f;
                }
                if (targetType == 6) {
                    return 0.5f;
                }
                if (targetType == 7) {
                    return 1.5f;
                }
            case 6:
                if (targetType == 5) {
                    return 1.5f;
                }
                if (targetType == 6) {
                    return 1.0f;
                }
                if (targetType == 7) {
                    return 0.5f;
                }
            case 7:
                if (targetType == 5) {
                    return 0.5f;
                }
                if (targetType == 6) {
                    return 1.5f;
                }
                if (targetType == 7) {
                }
                return 1.0f;
            default:
                return 1.0f;
        }
    }
}
