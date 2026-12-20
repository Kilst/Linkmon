package com.linkmon.controller.services.savesystem;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.linkmon.controller.SoundController;
import com.linkmon.controller.services.notifcationsystem.NotificationService;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class SettingsSaveService {
    private NotificationService notificationService;
    SettingsSave settings;
    private SoundController soundController;

    public SettingsSaveService(SoundController soundController, NotificationService notificationService) {
        this.soundController = soundController;
        this.notificationService = notificationService;
        try {
            this.settings = load();
            soundController.setMusicVolume(this.settings.getMusicVolume());
            soundController.setSoundVolume(this.settings.getSoundVolume());
            notificationService.setDisabled(this.settings.getDisablePushNotifications());
        } catch (Exception e) {
            this.settings = new SettingsSave();
        }
    }

    public void setMusicVolume(float volume) {
        this.soundController.setMusicVolume(volume);
        this.settings.setMusicVolume(volume);
    }

    public void setSoundVolume(float volume) {
        this.soundController.setSoundVolume(volume);
        this.settings.setSoundVolume(volume);
    }

    public void setDisablePushNotifications(boolean disable) {
        this.notificationService.setDisabled(disable);
        this.settings.disablePushNotifications(disable);
    }

    public void save() {
        new String();
        Json json = new Json();
        String jsonText = json.toJson(this.settings);
        Gdx.app.log("SAVE SETTINGS", jsonText);
        FileHandle file = Gdx.files.local("settings.sav");
        file.writeBytes(jsonText.getBytes(), false);
    }

    public SettingsSave load() {
        FileHandle file = Gdx.files.local("settings.sav");
        byte[] bytes = file.readBytes();
        String saveString = new String(bytes, StandardCharsets.UTF_8);
        Gdx.app.log("LOAD GAME", saveString);
        Json json = new Json();
        SettingsSave settings = (SettingsSave) json.fromJson(SettingsSave.class, saveString);
        return settings;
    }

    public float getSoundVolume() {
        return this.soundController.getSoundVolume();
    }

    public float getMusicVolume() {
        return this.soundController.getMusicVolume();
    }

    public boolean getDisablePushNotifications() {
        return this.notificationService.getDisablePushNotifications();
    }
}
