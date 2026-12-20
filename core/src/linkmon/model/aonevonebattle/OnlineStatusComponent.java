package com.linkmon.model.aonevonebattle;

/* JADX INFO: loaded from: classes.dex */
public class OnlineStatusComponent extends OneVStatusComponent {
    public OnlineStatusComponent(OneVOneBattleComponent comp) {
        super(comp);
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public void preMoveChecks() {
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public boolean isStunned() {
        return this.isStunned;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public void setStunned(boolean isStunned) {
        this.isStunned = isStunned;
        if (isStunned) {
            this.comp.addEffectAppliedMessage("Stunned!");
            this.stunEffectPercent = 0.6f;
        } else {
            this.comp.addWornOffMessage("Stun faded");
        }
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public boolean isAsleep() {
        return this.isAsleep;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public void setAsleep(boolean isAsleep) {
        this.isAsleep = isAsleep;
        if (isAsleep) {
            this.comp.addEffectAppliedMessage("Sleeping!");
        } else {
            this.comp.addWornOffMessage("Sleep faded");
        }
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public boolean isDarkness() {
        return this.isDarkness;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public void setDarkness(boolean isDarkness) {
        this.isDarkness = isDarkness;
        if (isDarkness) {
            this.comp.addEffectAppliedMessage("Darkness!");
            this.darknessEffectPercent = 0.1f;
        } else {
            this.comp.addWornOffMessage("Darkness faded");
        }
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public boolean roll(float chance) {
        return Math.random() < ((double) chance);
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public float getStunnedPercent() {
        return this.stunEffectPercent;
    }

    @Override // com.linkmon.model.aonevonebattle.OneVStatusComponent
    public float getDarknessPercent() {
        return this.darknessEffectPercent;
    }
}
