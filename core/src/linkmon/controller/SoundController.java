package com.linkmon.controller;

import com.badlogic.gdx.Audio;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.SoundFilePath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SoundController implements ModelListener, ScreenListener {
    private Music loadedCurrently;
    private Sound loadedCurrentlySound;
    private Music playingCurrently;
    private Sound playingCurrentlySound;
    private float musicMaxVolume = 0.1f;
    private float soundMaxVolume = 0.1f;
    private float fadeSpeed = 0.003f;
    private Music remove = null;
    private Audio audioLoader = Gdx.audio;
    private List<Music> musicList = new ArrayList();

    private void playSound(String filePath) {
        Sound sound = this.audioLoader.newSound(Gdx.files.internal(filePath));
        sound.play(this.soundMaxVolume);
    }

    private void playSound(Sound sound) {
        sound.play(this.soundMaxVolume);
    }

    private void playMusic(String filePath, boolean loop) {
        Music music = this.audioLoader.newMusic(Gdx.files.internal(filePath));
        music.setVolume(0.0f);
        music.setLooping(loop);
        music.play();
        this.musicList.add(music);
        this.loadedCurrently = music;
    }

    private void updateMusic() {
        if (this.loadedCurrently != null) {
            try {
                if (this.playingCurrently.getVolume() > 0.0f) {
                    float volume = this.playingCurrently.getVolume() - this.fadeSpeed;
                    if (volume < 0.0f) {
                        volume = 0.0f;
                    }
                    this.playingCurrently.setVolume(volume);
                    return;
                }
                if (this.playingCurrently.isPlaying()) {
                    this.playingCurrently.stop();
                }
                this.playingCurrently.dispose();
                this.musicList.remove(this.playingCurrently);
                this.playingCurrently = this.loadedCurrently;
                this.loadedCurrently = null;
                return;
            } catch (Exception e) {
                this.playingCurrently = this.loadedCurrently;
                this.loadedCurrently = null;
                return;
            }
        }
        if (this.playingCurrently != null) {
            if (this.playingCurrently.getVolume() < this.musicMaxVolume) {
                float volume2 = this.playingCurrently.getVolume() + this.fadeSpeed;
                if (volume2 > this.musicMaxVolume) {
                    volume2 = this.musicMaxVolume;
                }
                this.playingCurrently.setVolume(volume2);
                return;
            }
            if (this.playingCurrently.getVolume() > this.musicMaxVolume) {
                float volume3 = this.playingCurrently.getVolume() - (this.fadeSpeed * 10.0f);
                if (volume3 < this.musicMaxVolume) {
                    volume3 = this.musicMaxVolume;
                }
                this.playingCurrently.setVolume(volume3);
            }
        }
    }

    private void updateSound() {
        if (this.loadedCurrentlySound != null) {
            try {
                this.playingCurrentlySound.stop();
                this.playingCurrentlySound.dispose();
                this.playingCurrentlySound = this.loadedCurrentlySound;
                this.loadedCurrentlySound = null;
            } catch (Exception e) {
                this.playingCurrentlySound = this.loadedCurrentlySound;
                this.loadedCurrentlySound = null;
            }
        }
    }

    private void checkForNonDisposedMusic() {
        for (Music music : this.musicList) {
            if (music != this.playingCurrently && music != this.loadedCurrently) {
                if (music.isPlaying()) {
                    music.stop();
                }
                music.dispose();
                this.remove = music;
                break;
            }
        }
        if (this.remove != null) {
            this.musicList.remove(this.remove);
            this.remove = null;
        }
    }

    public void update() {
        updateMusic();
        updateSound();
        checkForNonDisposedMusic();
    }

    public void setMusicVolume(float volume) {
        this.musicMaxVolume = volume;
    }

    public void setSoundVolume(float volume) {
        this.soundMaxVolume = volume;
    }

    public float getSoundVolume() {
        return this.soundMaxVolume;
    }

    public float getMusicVolume() {
        return this.musicMaxVolume;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case ScreenEvents.PLAY_MAIN_GAME_MUSIC /* 3000 */:
                playMusic(SoundFilePath.MAIN_GAME_MUSIC, true);
                return false;
            case ScreenEvents.PLAY_MENU_MUSIC /* 3001 */:
                playMusic(SoundFilePath.MENU_MUSIC, true);
                return false;
            case ScreenEvents.PLAY_BATTLE_MUSIC /* 3002 */:
                playMusic(SoundFilePath.BATTLE_MUSIC, true);
                return false;
            case ScreenEvents.PLAY_SHOP_MUSIC /* 3003 */:
                playMusic(SoundFilePath.SHOP_MUSIC, true);
                return false;
            case ScreenEvents.PLAY_BUTTON_DECLINE /* 3004 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.BUTTON_DECLINE, Sound.class));
                return false;
            case ScreenEvents.PLAY_BUTTON_ACCEPT /* 3005 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.BUTTON_ACCEPT, Sound.class));
                return false;
            case ScreenEvents.PLAY_THEME_MUSIC /* 3006 */:
                playMusic(SoundFilePath.THEME_MUSIC, true);
                return false;
            case ScreenEvents.PLAY_BATTLE_TOWER_MUSIC /* 3007 */:
                playMusic(SoundFilePath.BATTLE_TOWER_MUSIC, true);
                return false;
            case ScreenEvents.PLAY_DING /* 3008 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.DING, Sound.class));
                return false;
            case ScreenEvents.PLAY_SOAP_SOUND /* 3009 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.SOAP, Sound.class));
                return false;
            case ScreenEvents.PLAY_HAPPY_SOUND /* 3010 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.HAPPY, Sound.class));
                return false;
            case ScreenEvents.PLAY_PAT_SOUND /* 3011 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.PAT, Sound.class));
                return false;
            case ScreenEvents.PLAY_BEEP_SOUND /* 3012 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.BEEP, Sound.class));
                return false;
            case ScreenEvents.PLAY_BEEP_FINAL_SOUND /* 3013 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.BEEP_FINAL, Sound.class));
                return false;
            case ScreenEvents.PLAY_MINI_GAME_MUSIC /* 3014 */:
                playMusic(SoundFilePath.MINI_GAME_MUSIC, true);
                return false;
            case ScreenEvents.STOP_MUSIC /* 3015 */:
                try {
                    this.playingCurrently.stop();
                    this.playingCurrently.dispose();
                    break;
                } catch (Exception e) {
                }
                try {
                    this.loadedCurrently.stop();
                    this.loadedCurrently.dispose();
                    break;
                } catch (Exception e2) {
                }
                this.loadedCurrently = null;
                this.playingCurrently = null;
                return false;
            case ScreenEvents.PLAY_RING_COLLECT_SOUND /* 3016 */:
                playSound((Sound) ResourceLoader.assetManager.get(SoundFilePath.RING_COLLECT, Sound.class));
                return false;
            case ScreenEvents.PLAY_MINI_GAME_WIN_SOUND /* 3017 */:
                playMusic(SoundFilePath.MINI_GAME_WIN, false);
                return false;
            case ScreenEvents.PLAY_MINI_GAME_LOSE_SOUND /* 3018 */:
                playMusic(SoundFilePath.MINI_GAME_LOSE, false);
                return false;
            case ScreenEvents.TEXT_TICK /* 3019 */:
                playSound((Sound) ResourceLoader.assetManager.get("Sounds/UI/textTick.wav", Sound.class));
                return false;
            default:
                return false;
        }
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
    }
}
