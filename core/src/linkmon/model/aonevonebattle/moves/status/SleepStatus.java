package com.linkmon.model.aonevonebattle.moves.status;

import com.linkmon.model.aonevonebattle.OneVStatusComponent;

/* JADX INFO: loaded from: classes.dex */
public class SleepStatus implements IStatusEffect {
    private float chance = 0.1f;

    @Override // com.linkmon.model.aonevonebattle.moves.status.IStatusEffect
    public void setStatus(OneVStatusComponent statusComponent) {
        statusComponent.setAsleep(true);
    }

    @Override // com.linkmon.model.aonevonebattle.moves.status.IStatusEffect
    public float getChance() {
        return this.chance;
    }

    public String toString() {
        return "Sleep";
    }
}
