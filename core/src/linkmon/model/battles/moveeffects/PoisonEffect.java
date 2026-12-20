package com.linkmon.model.battles.moveeffects;

import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.items.equipment.IBattleEffect;

/* JADX INFO: loaded from: classes.dex */
public class PoisonEffect implements IBattleEffect {
    @Override // com.linkmon.model.items.equipment.IBattleEffect
    public void applyEffect(BattleExtraComponent target) {
        target.setPoisoned(true);
    }
}
