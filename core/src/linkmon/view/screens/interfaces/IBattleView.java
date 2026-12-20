package com.linkmon.view.screens.interfaces;

/* JADX INFO: loaded from: classes.dex */
public interface IBattleView extends IOnlineScreen {
    void battleEnded();

    void getMoves(int i, String str, int i2, String str2, int i3, String str3);

    void getSprites(int i, int i2);

    void getStats(int i, String str, int i2, String str2);

    void updateHealths(boolean z, int i, int i2, int i3, int i4, int i5, int i6, String[][] strArr);
}
