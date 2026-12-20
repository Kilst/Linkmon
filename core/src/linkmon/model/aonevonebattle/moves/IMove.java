package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.model.aonevonebattle.OneVStatusComponent;
import com.linkmon.model.aonevonebattle.moves.status.IStatusEffect;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public interface IMove {
    void applyStatusEffect(OneVStatusComponent oneVStatusComponent);

    int getDamage();

    int getEnergy();

    int getId();

    String getName();

    int getParticleId();

    IStatusEffect getStatusEffect();

    int getType();

    void statusSuccess(boolean z);

    void update(GameObject gameObject);

    void useMove(GameObject gameObject, GameObject gameObject2);
}
