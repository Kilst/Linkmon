package com.linkmon.model.linkmon;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonElementalType {
    public static int getType(int linkmonId) {
        switch (linkmonId) {
            case 0:
            case 1:
            case 5:
                return 5;
            case 2:
            case 3:
            case 4:
            default:
                return -1;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 7;
            case 9:
                return 6;
            case 10:
                return 7;
            case 11:
                return 6;
        }
    }
}
