package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.aonevonebattle.moves.MoveFactory;

/* JADX INFO: loaded from: classes.dex */
public class OneVStatusComponent {
    protected OneVOneBattleComponent comp;
    protected boolean isStunned = false;
    protected int stunCounter = 0;
    protected float stunEffectPercent = 1.0f;
    protected boolean isAsleep = false;
    protected int sleepCounter = 0;
    protected boolean isDarkness = false;
    protected int darknessCounter = 0;
    protected float darknessEffectPercent = 1.0f;

    public OneVStatusComponent(OneVOneBattleComponent comp) {
        this.comp = comp;
    }

    public void preMoveChecks() {
        checkStunned();
        checkSleep();
        checkDarkness();
    }

    public boolean isStunned() {
        return this.isStunned;
    }

    public void setStunned(boolean isStunned) {
        if (!this.isStunned && isStunned) {
            this.isStunned = isStunned;
            this.comp.addEffectAppliedMessage("Atk Down!");
            this.stunCounter = 0;
        } else if (this.isStunned && !isStunned) {
            this.comp.addWornOffMessage("Atk Down faded");
            this.isStunned = false;
        }
    }

    private void checkStunned() {
        if (this.isStunned) {
            if (((double) this.stunCounter) + (Math.random() * 3.0d) < 3.0d) {
                this.stunEffectPercent = 0.6f;
                Gdx.app.log("Status Comp", "Atk Down!");
                this.stunCounter++;
            } else {
                this.isStunned = false;
                this.stunEffectPercent = 1.0f;
                this.comp.addWornOffMessage("Atk Down faded");
            }
        }
    }

    public boolean isAsleep() {
        return this.isAsleep;
    }

    public void setAsleep(boolean isAsleep) {
        if (!this.isAsleep && isAsleep) {
            this.isAsleep = isAsleep;
            this.comp.addEffectAppliedMessage("Sleep!");
            this.sleepCounter = 0;
        } else if (this.isAsleep && !isAsleep) {
            this.comp.addWornOffMessage("Sleep faded");
            this.isAsleep = false;
        }
    }

    private void checkSleep() {
        if (this.isAsleep) {
            if (((double) this.sleepCounter) + (Math.random() * 3.0d) < 3.0d) {
                this.comp.setCurrentMove(MoveFactory.getMoveFromId(200));
                Gdx.app.log("Status Comp", "asleep!");
                this.sleepCounter++;
            } else {
                this.isAsleep = false;
                this.comp.addWornOffMessage("Sleep faded");
            }
        }
    }

    public boolean isDarkness() {
        return this.isDarkness;
    }

    public void setDarkness(boolean isDarkness) {
        if (!this.isDarkness && isDarkness) {
            this.isDarkness = isDarkness;
            this.comp.addEffectAppliedMessage("Darkness!");
            this.darknessCounter = 0;
        } else if (this.isDarkness && !isDarkness) {
            this.comp.addWornOffMessage("Darkness faded");
            this.isDarkness = false;
        }
    }

    private void checkDarkness() {
        if (this.isDarkness) {
            if (((double) this.darknessCounter) + (Math.random() * 3.0d) < 3.0d) {
                this.darknessEffectPercent = 0.2f;
                Gdx.app.log("Status Comp", "darkness!");
                this.darknessCounter++;
            } else {
                this.isDarkness = false;
                this.darknessEffectPercent = 1.0f;
                this.comp.addWornOffMessage("Darkness faded");
            }
        }
    }

    public boolean roll(float chance) {
        return Math.random() < ((double) chance);
    }

    public float getStunnedPercent() {
        return this.stunEffectPercent;
    }

    public float getDarknessPercent() {
        return this.darknessEffectPercent;
    }
}
