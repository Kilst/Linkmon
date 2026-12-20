package com.linkmon.model.linkmon;

import com.badlogic.gdx.Gdx;
import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.Timer;
import com.linkmon.model.GameWorld;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.components.libgdx.LinkmonRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateSleeping;
import com.linkmon.model.linkmon.animations.AnimationStateWave;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonStatusComponent implements IExtraComponents {
    private BirthDate birthDate;
    private boolean isDead;
    private GameObject linkmon;
    private LinkmonTimerComponent timers;
    private int yesterdaysCareMistakes = 0;
    private int totalCareMistakes = 0;
    private boolean isHungry = false;
    private int hungerLevel = 100;
    private long lastHungerTime = System.nanoTime();
    private boolean isAsleep = false;
    private boolean isSleepy = false;
    private int happyLevel = 100;
    private long lastHappyTime = System.nanoTime();
    private boolean isSick = false;
    private boolean isPoopy = false;
    private boolean isDirty = false;
    private int dirtyLevel = 0;
    private long lastDirtyTime = System.nanoTime();
    private int growthStage = 0;

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
        if (this.linkmon == null) {
            this.linkmon = object;
            this.timers = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getTimers();
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(4, this.happyLevel));
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(2, this.hungerLevel));
        }
        updateHunger(this.timers.getHungerTimer());
        updateHappy(this.timers.getHappyTimer());
        updateDirty(this.timers.getDirtyTimer());
        updateSleepy(this.timers.getSleepTimer());
    }

    private void updateHappy(Timer happyTimer) {
        if (happyTimer.checkTimer()) {
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(4, this.happyLevel));
            if (System.nanoTime() - this.lastHappyTime > LinkmonTimerLengths.HAPPY) {
                addHappyLevel(-1);
                this.lastHappyTime = System.nanoTime();
            }
        }
    }

    public void addHappyLevel(int amount) {
        if (amount > 0) {
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(100, ParticleIds.HEARTS, this.linkmon.getX() + this.linkmon.getWidth(), this.linkmon.getY() + this.linkmon.getHeight()));
            this.linkmon.getWorld().geteManager().notify(new ScreenEvent(ScreenEvents.PLAY_HAPPY_SOUND));
            if (!this.isAsleep) {
                ((LinkmonRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent().setState(new AnimationStateWave(((LinkmonRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent()));
            }
        }
        this.happyLevel += amount;
        if (this.happyLevel < 0) {
            this.happyLevel = 0;
        } else if (this.happyLevel > 100) {
            this.happyLevel = 100;
        }
        this.linkmon.getWorld().geteManager().notify(new ModelEvent(4, this.happyLevel));
    }

    public boolean isHungry() {
        return this.isHungry;
    }

    public boolean isSleepy() {
        return this.isSleepy;
    }

    public boolean isSick() {
        return this.isSick;
    }

    private void updateHunger(Timer hungerTimer) {
        if (hungerTimer.checkTimer()) {
            this.linkmon.getWorld().geteManager().notify(new ModelEvent(2, this.hungerLevel));
            if (System.nanoTime() - this.lastHungerTime > LinkmonTimerLengths.HUNGER) {
                Gdx.app.log("LinkmonStatusComponent", "Hunger timer ended");
                addHungerLevel(-1);
                if (this.hungerLevel >= 0) {
                    this.lastHungerTime = System.nanoTime();
                }
            }
            if (System.nanoTime() - this.lastHungerTime > 10800000000000L) {
                this.yesterdaysCareMistakes++;
                this.lastHungerTime = System.nanoTime();
            }
        }
    }

    private void updateSleepy(Timer sleepTimer) {
        if (sleepTimer.checkTimer()) {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(11);
            if (hour >= 19 || hour <= 7) {
                if (!((GameWorld) this.linkmon.getWorld()).isLightOn()) {
                    this.isAsleep = true;
                    if (!(((LinkmonRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent().getState() instanceof AnimationStateSleeping)) {
                        ((LinkmonRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent().setState(new AnimationStateSleeping(((LinkmonRenderingComponent) this.linkmon.getRenderer()).getAnimationComponent()));
                    }
                    this.isSleepy = false;
                    return;
                }
                if (((GameWorld) this.linkmon.getWorld()).isLightOn()) {
                    this.isAsleep = false;
                    this.isSleepy = true;
                    return;
                }
                return;
            }
            if (hour > 7 && hour < 19) {
                this.isSleepy = false;
                this.isAsleep = false;
            }
        }
    }

    private void hungryCheck() {
        if (this.hungerLevel <= 0) {
            this.isHungry = true;
        } else {
            this.isHungry = false;
        }
        if (this.hungerLevel < 0) {
            this.hungerLevel = 0;
        } else if (this.hungerLevel > 100) {
            this.hungerLevel = 100;
        }
    }

    public void addHungerLevel(int amount) {
        this.hungerLevel += amount;
        hungryCheck();
        this.linkmon.getWorld().geteManager().notify(new ModelEvent(2, this.hungerLevel));
    }

    public int getHungerLevel() {
        return this.hungerLevel;
    }

    public BirthDate getBirthDate() {
        return this.birthDate;
    }

    public void setBirthDate() {
        this.birthDate = new BirthDate();
    }

    public void setBirthDate(BirthDate birthDate) {
        this.birthDate = birthDate;
    }

    public int getGrowthStage() {
        return this.growthStage;
    }

    public void updateGrowthStage() {
        this.growthStage++;
    }

    public void setHungerLevel(int hungerLevel) {
        this.hungerLevel = hungerLevel;
        hungryCheck();
    }

    public void setSick(boolean isSick) {
        this.isSick = isSick;
    }

    public boolean isDead() {
        return this.isDead;
    }

    public void setDead(boolean isDead) {
        this.isDead = isDead;
    }

    public boolean isPoopy() {
        return this.isPoopy;
    }

    public void setIsPoopy(boolean isPoopy) {
        this.isPoopy = isPoopy;
    }

    public boolean isDirty() {
        return this.isDirty;
    }

    public void setDirty(boolean isDirty) {
        this.isDirty = isDirty;
    }

    public int getDirtyLevel() {
        return this.dirtyLevel;
    }

    public void removeDirt() {
        if (this.isDirty) {
            this.dirtyLevel -= 10;
            if (this.dirtyLevel <= 0) {
                this.dirtyLevel = 0;
                addHappyLevel(50);
                this.isDirty = false;
            }
        }
    }

    public void setDirtyLevel(int dirtyLevel) {
        this.dirtyLevel = dirtyLevel;
        if (dirtyLevel >= 100) {
            this.isDirty = true;
        }
    }

    private void updateDirty(Timer dirtyTimer) {
        if (dirtyTimer.checkTimer()) {
            if (System.nanoTime() - this.lastDirtyTime > LinkmonTimerLengths.DIRTY) {
                this.dirtyLevel++;
                this.lastDirtyTime = System.nanoTime();
            }
            if (this.dirtyLevel >= 100) {
                this.dirtyLevel = 100;
                this.isDirty = true;
            }
        }
    }

    public int getHappyLevel() {
        return this.happyLevel;
    }

    public void setGrowthstage(int growthStage) {
        this.growthStage = growthStage;
    }

    public void setHappyLevel(int happiness) {
        this.happyLevel = happiness;
        if (this.happyLevel < 0) {
            this.happyLevel = 0;
        } else if (this.happyLevel > 100) {
            this.happyLevel = 100;
        }
    }

    public long getLastHungerTime() {
        return this.lastHungerTime;
    }

    public void setLastHungerTime(long lastHungerTime) {
        this.lastHungerTime = lastHungerTime;
    }

    public long getLastHappyTime() {
        return this.lastHappyTime;
    }

    public void setLastHappyTime(long lastHappyTime) {
        this.lastHappyTime = lastHappyTime;
    }

    public long getLastDirtyTime() {
        return this.lastDirtyTime;
    }

    public void setLastDirtyTime(long lastDirtyTime) {
        this.lastDirtyTime = lastDirtyTime;
    }

    public int getYesterdaysCareMistakes() {
        return this.yesterdaysCareMistakes;
    }

    public void setYesterdaysCareMistakes(int careMistakes) {
        this.yesterdaysCareMistakes = careMistakes;
    }

    public void addCareMistake(int amount) {
        this.yesterdaysCareMistakes += amount;
        this.totalCareMistakes += amount;
    }

    public boolean isAsleep() {
        return this.isAsleep;
    }

    public void setAsleep(boolean isAsleep) {
        this.isAsleep = isAsleep;
    }

    public int getTotalCareMistakes() {
        return this.totalCareMistakes;
    }

    public void setTotalCareMistakes(int totalCareMistakes) {
        this.totalCareMistakes = totalCareMistakes;
    }
}
