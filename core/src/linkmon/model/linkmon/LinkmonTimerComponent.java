package com.linkmon.model.linkmon;

import com.linkmon.helpers.Timer;
import com.linkmon.model.components.ITimerComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonTimerComponent implements ITimerComponent {
    private Timer deathTimer;
    private Timer dirtyTimer;
    private Timer evolutionTimer;
    private Timer happyTimer;
    private Timer hungerMistakeTimer;
    private Timer hungerTimer;
    private boolean isRunning = false;
    private Timer oldAgeTimer;
    private Timer poopMistakeTimer;
    private Timer poopTimer;
    private Timer sickMistakeTimer;
    private Timer sickTimer;
    private Timer sleepMistakeTimer;
    private Timer sleepTimer;
    private Timer walkTimer;
    private Timer waveTimer;

    public LinkmonTimerComponent() {
        setHappyTimer(new Timer(1L, true));
        setEvolutionTimer(new Timer(1L, true));
        setHungerTimer(new Timer(1L, true));
        setPoopTimer(new Timer(1L, true));
        setSleepTimer(new Timer(1L, true));
        setSickTimer(new Timer(360L, true));
        setWaveTimer(new Timer(15L, true));
        setWalkTimer(new Timer(30L, true));
        setOldAgeTimer(new Timer(360L, true));
        setDirtyTimer(new Timer(1L, true));
        startAll();
    }

    @Override // com.linkmon.model.components.ITimerComponent
    public void startAll() {
        this.happyTimer.start();
        getEvolutionTimer().start();
        getHungerTimer().start();
        getPoopTimer().start();
        this.sleepTimer.start();
        getSickTimer().start();
        getWaveTimer().start();
        getWalkTimer().start();
        getOldAgeTimer().start();
        this.dirtyTimer.start();
        this.isRunning = true;
    }

    @Override // com.linkmon.model.components.ITimerComponent
    public void stopAll() {
        getEvolutionTimer().stop();
        getHungerTimer().stop();
        getPoopTimer().stop();
        this.sleepTimer.stop();
        getSickTimer().stop();
        getWaveTimer().stop();
        getWalkTimer().stop();
        getOldAgeTimer().stop();
        this.dirtyTimer.stop();
        this.happyTimer.stop();
        this.isRunning = false;
    }

    @Override // com.linkmon.model.components.ITimerComponent
    public void update(GameObject object) {
    }

    public void updateTimers(int growthStage) {
        switch (growthStage) {
            case 0:
                setBabyTimers();
                break;
            case 1:
                break;
            default:
                return;
        }
        setRookieTimers();
    }

    private void setBabyTimers() {
        setHungerTimer(new Timer(1L, true));
        this.hungerTimer.start();
        setPoopTimer(new Timer(1L, true));
        this.poopTimer.start();
    }

    private void setRookieTimers() {
        setHungerTimer(new Timer(1L, true));
        this.hungerTimer.start();
        setPoopTimer(new Timer(1L, true));
        this.poopTimer.start();
    }

    @Override // com.linkmon.model.components.ITimerComponent
    public boolean isRunning() {
        return this.isRunning;
    }

    public Timer getEvolutionTimer() {
        return this.evolutionTimer;
    }

    public void setEvolutionTimer(Timer evolutionTimer) {
        this.evolutionTimer = evolutionTimer;
    }

    public Timer getHungerTimer() {
        return this.hungerTimer;
    }

    public void setHungerTimer(Timer hungerTimer) {
        this.hungerTimer = hungerTimer;
    }

    public Timer getHungerMistakeTimer() {
        return this.hungerMistakeTimer;
    }

    public void setHungerMistakeTimer(Timer hungerMistakeTimer) {
        this.hungerMistakeTimer = hungerMistakeTimer;
    }

    public Timer getPoopTimer() {
        return this.poopTimer;
    }

    public void setPoopTimer(Timer poopTimer) {
        this.poopTimer = poopTimer;
    }

    public Timer getPoopMistakeTimer() {
        return this.poopMistakeTimer;
    }

    public void setPoopMistakeTimer(Timer poopMistakeTimer) {
        this.poopMistakeTimer = poopMistakeTimer;
    }

    public Timer getSleepTimer() {
        return this.sleepTimer;
    }

    public void setSleepTimer(Timer sleepTimer) {
        this.sleepTimer = sleepTimer;
    }

    public Timer getSleepMistakeTimer() {
        return this.sleepMistakeTimer;
    }

    public void setSleepMistakeTimer(Timer sleepMistakeTimer) {
        this.sleepMistakeTimer = sleepMistakeTimer;
    }

    public Timer getSickTimer() {
        return this.sickTimer;
    }

    public void setSickTimer(Timer sickTimer) {
        this.sickTimer = sickTimer;
    }

    public Timer getSickMistakeTimer() {
        return this.sickMistakeTimer;
    }

    public void setSickMistakeTimer(Timer sickMistakeTimer) {
        this.sickMistakeTimer = sickMistakeTimer;
    }

    public Timer getDeathTimer() {
        return this.deathTimer;
    }

    public void setDeathTimer(Timer deathTimer) {
        this.deathTimer = deathTimer;
    }

    public Timer getOldAgeTimer() {
        return this.oldAgeTimer;
    }

    public void setOldAgeTimer(Timer oldAgeTimer) {
        this.oldAgeTimer = oldAgeTimer;
    }

    public Timer getWaveTimer() {
        return this.waveTimer;
    }

    public void setWaveTimer(Timer waveTimer) {
        this.waveTimer = waveTimer;
    }

    public Timer getWalkTimer() {
        return this.walkTimer;
    }

    public void setWalkTimer(Timer walkTimer) {
        this.walkTimer = walkTimer;
    }

    public Timer getHappyTimer() {
        return this.happyTimer;
    }

    public void setHappyTimer(Timer happyTimer) {
        this.happyTimer = happyTimer;
    }

    public Timer getDirtyTimer() {
        return this.dirtyTimer;
    }

    public void setDirtyTimer(Timer dirtyTimer) {
        this.dirtyTimer = dirtyTimer;
    }
}
