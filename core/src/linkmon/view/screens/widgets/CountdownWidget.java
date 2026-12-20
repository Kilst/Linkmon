package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;

/* JADX INFO: loaded from: classes.dex */
public class CountdownWidget {
    private Image countdown1;
    private Image countdown2;
    private Image countdown3;
    private Image countdownGo;
    private Label countdownLabel;
    private Image currentImage;
    EventManager eManager;
    Group ui;
    private int countdown = 4;
    private float countdownTimer = 1.0f;
    private boolean removeCountDown = false;
    private boolean gameStarted = false;

    public CountdownWidget(EventManager eManager, Group ui, Skin skin2) {
        this.eManager = eManager;
        this.ui = ui;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.countdownLabel = new Label(new StringBuilder().append(this.countdown).toString(), skin);
        this.countdownLabel.setFontScale(5.0f);
        this.countdownLabel.setPosition(640.0f, 360.0f);
        this.countdownLabel.setColor(1.0f, 0.0f, 0.0f, 1.0f);
        this.countdown3 = new Image(skin2.getDrawable("countdown3"));
        this.countdown2 = new Image(skin2.getDrawable("countdown2"));
        this.countdown1 = new Image(skin2.getDrawable("countdown1"));
        this.countdownGo = new Image(skin2.getDrawable("countdownGo"));
        this.currentImage = new Image(skin2.getDrawable("countdown3"));
        this.currentImage.layout();
        this.currentImage.setPosition(640.0f - (this.currentImage.getImageWidth() / 2.0f), 360.0f - (this.currentImage.getImageHeight() / 2.0f));
    }

    public boolean update(float delta) {
        if (!this.removeCountDown) {
            this.countdownTimer += delta / 1000.0f;
            this.currentImage.getColor().a -= 0.01f;
            if (this.countdownTimer > 1.5f) {
                Gdx.app.log("CountdownWidget", "TICK");
                this.countdownTimer = 0.0f;
                this.countdown--;
                if (this.countdown >= 0) {
                    this.currentImage.getColor().a = 1.0f;
                    this.currentImage.setPosition(640.0f - (this.currentImage.getImageWidth() / 2.0f), 360.0f - (this.currentImage.getImageHeight() / 2.0f));
                    if (this.countdown == 1) {
                        if (this.currentImage.getDrawable() != this.countdown1.getDrawable()) {
                            this.currentImage.setDrawable(this.countdown1.getDrawable());
                        }
                        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BEEP_SOUND));
                    } else if (this.countdown == 2) {
                        if (this.currentImage.getDrawable() != this.countdown2.getDrawable()) {
                            this.currentImage.setDrawable(this.countdown2.getDrawable());
                        }
                        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BEEP_SOUND));
                    } else if (this.countdown == 3) {
                        this.ui.addActor(this.currentImage);
                        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BEEP_SOUND));
                    } else if (this.countdown == 0) {
                        this.currentImage.setDrawable(this.countdownGo.getDrawable());
                        this.gameStarted = true;
                        this.eManager.notify(new ScreenEvent(201));
                        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BEEP_FINAL_SOUND));
                        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_MINI_GAME_MUSIC));
                    }
                } else if (this.currentImage.getColor().a < 0.2f) {
                    this.currentImage.remove();
                    this.removeCountDown = true;
                }
            }
        }
        return this.gameStarted;
    }
}
