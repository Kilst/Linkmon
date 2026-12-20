package com.linkmon.controller.services.savesystem;

/* JADX INFO: loaded from: classes.dex */
public class SettingsSave {
    private boolean disablePushNotifications;
    private float musicVolume;
    private float soundVolume;

    public void disablePushNotifications(boolean disable) {
        this.disablePushNotifications = disable;
    }

    public boolean getDisablePushNotifications() {
        return this.disablePushNotifications;
    }

    public void setMusicVolume(float volume) {
        this.musicVolume = volume;
    }

    public void setSoundVolume(float volume) {
        this.soundVolume = volume;
    }

    public float getMusicVolume() {
        return this.musicVolume;
    }

    public float getSoundVolume() {
        return this.soundVolume;
    }
}
