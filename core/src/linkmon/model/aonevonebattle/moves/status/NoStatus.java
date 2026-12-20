package com.linkmon.model.aonevonebattle.moves.status;

import com.linkmon.model.aonevonebattle.OneVStatusComponent;

/* JADX INFO: loaded from: classes.dex */
public class NoStatus implements IStatusEffect {
    float chance = 1.0f;

    @Override // com.linkmon.model.aonevonebattle.moves.status.IStatusEffect
    public void setStatus(OneVStatusComponent statusComponent) {
    }

    @Override // com.linkmon.model.aonevonebattle.moves.status.IStatusEffect
    public float getChance() {
        return this.chance;
    }

    public String toString() {
        return "None";
    }
}
