package com.linkmon.model.battles;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.World;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class BattleWorld extends World {
    public BattleWorld(EventManager eManager, float width, float height) {
        super(eManager, width, height);
    }

    public void zSortWorld() {
        Collections.sort(getObjects(), new ZComparator());
    }

    @Override // com.linkmon.model.World
    public void update() {
        super.update();
    }
}
