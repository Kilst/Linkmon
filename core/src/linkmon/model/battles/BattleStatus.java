package com.linkmon.model.battles;

/* JADX INFO: loaded from: classes.dex */
public class BattleStatus {
    private boolean isAttacking;
    private boolean isCasting;
    private boolean isDead;
    private boolean isDefending;
    private boolean isPoisoned;
    private int poisonTick = 0;

    public boolean isDead() {
        return this.isDead;
    }

    public void setDead(boolean isDead) {
        this.isDead = isDead;
    }

    public boolean isPoisoned() {
        return this.isPoisoned;
    }

    public void setPoisoned(boolean isPoisoned) {
        this.isPoisoned = isPoisoned;
    }

    public int getPoisonTick() {
        return this.poisonTick;
    }

    public void setPoisonTick(int poisonTick) {
        this.poisonTick = poisonTick;
    }

    public boolean isDefending() {
        return this.isDefending;
    }

    public void setDefending(boolean isDefending) {
        this.isDefending = isDefending;
    }

    public boolean isCasting() {
        return this.isCasting;
    }

    public void setCasting(boolean isCasting) {
        this.isCasting = isCasting;
    }

    public boolean isAttacking() {
        return this.isAttacking;
    }

    public void setAttacking(boolean isAttacking) {
        this.isAttacking = isAttacking;
    }
}
