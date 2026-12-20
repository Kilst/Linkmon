package com.linkmon.model.battles;

import com.linkmon.model.gameobject.GameObject;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class SpeedComparator implements Comparator<GameObject> {
    @Override // java.util.Comparator
    public int compare(GameObject arg0, GameObject arg1) {
        return ((BattleExtraComponent) arg0.getExtraComponents()).getStats().getSpeed() - ((BattleExtraComponent) arg1.getExtraComponents()).getStats().getSpeed();
    }
}
