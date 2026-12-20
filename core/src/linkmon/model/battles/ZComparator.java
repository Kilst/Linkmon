package com.linkmon.model.battles;

import com.linkmon.model.gameobject.GameObject;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class ZComparator implements Comparator<GameObject> {
    @Override // java.util.Comparator
    public int compare(GameObject arg0, GameObject arg1) {
        return (int) (arg1.getY() - arg0.getY());
    }
}
