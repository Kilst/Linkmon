package com.linkmon.model.aonevonebattle.moves.status;

import com.linkmon.model.aonevonebattle.OneVStatusComponent;

/* JADX INFO: loaded from: classes.dex */
public class DarknessStatus implements IStatusEffect {
    float chance = 0.2f;

    @Override // com.linkmon.model.aonevonebattle.moves.status.IStatusEffect
    public void setStatus(OneVStatusComponent statusComponent) {
        statusComponent.setDarkness(true);
    }

    @Override // com.linkmon.model.aonevonebattle.moves.status.IStatusEffect
    public float getChance() {
        return this.chance;
    }

    public String toString() {
        return "Darkness";
    }
}
