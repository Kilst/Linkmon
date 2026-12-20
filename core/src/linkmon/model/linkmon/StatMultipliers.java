package com.linkmon.model.linkmon;

/* JADX INFO: loaded from: classes.dex */
public class StatMultipliers {
    public static final int FIRE_BABY = 0;
    public static final int FIRE_BOY = 1;
    public static final int FIRE_CHAMPION = 2;
    public static final int FIRE_MEGA = 3;
    public static final int FIRE_ULTIMATE = 4;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static float[] getMultipliers(int id) {
        float[] statMultipliers = new float[4];
        switch (id) {
            case 1:
                statMultipliers[0] = 2.0f;
                statMultipliers[1] = 2.0f;
                statMultipliers[2] = 2.0f;
                statMultipliers[3] = 2.0f;
                return statMultipliers;
            case 2:
                statMultipliers[0] = 1.2f;
                statMultipliers[1] = 1.4f;
                statMultipliers[2] = 1.1f;
                statMultipliers[3] = 3.0f;
                return statMultipliers;
            default:
                return statMultipliers;
        }
    }
}
