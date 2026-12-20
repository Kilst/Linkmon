package com.linkmon.view.screens.minigames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.MyScreen;
import com.linkmon.view.screens.widgets.CountdownWidget;
import com.linkmon.view.screens.widgets.ExpandingTextWidget;
import com.linkmon.view.screens.widgets.FireworksWidget;

/* JADX INFO: loaded from: classes.dex */
public class CoinRollUI implements Screen, MyScreen, ModelListener {
    Table container;
    Table containerLeft;
    Table containerRight;
    private Label countdownLabel;
    CountdownWidget countdownWidget;
    EventManager eManager;
    ExpandingTextWidget expandImage;
    FireworksWidget fireworks;
    Button leftButton;
    Button rightButton;
    private Image ringCountImage;
    private Label ringCountLabel;
    private Label time;
    Group ui;
    private boolean gameStarted = false;
    private boolean gameEnded = false;
    private boolean win = false;
    private float timer = 0.0f;
    private long lastFrame = System.currentTimeMillis();
    private int countdown = 3;
    private float countdownTimer = 0.0f;
    private boolean removeCountDown = false;
    private int ringCount = 0;
    private float expandImageTimer = 0.0f;
    Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    Skin skin2 = new Skin();

    public CoinRollUI(EventManager eManager1, Group ui) {
        this.expandImage = null;
        this.expandImage = null;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.ui = ui;
        this.eManager = eManager1;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.eManager.addModelListener(this);
        this.eManager.notify(new ScreenEvent(ScreenEvents.STOP_MUSIC));
        this.ringCount = 0;
        this.timer = 0.0f;
        this.lastFrame = System.currentTimeMillis();
        this.expandImage = null;
        this.containerLeft = new Table();
        this.containerLeft.setSize(Gdx.graphics.getWidth() / 2, Gdx.graphics.getHeight());
        this.containerLeft.setTouchable(Touchable.enabled);
        this.containerLeft.setPosition(0.0f, 0.0f);
        this.containerRight = new Table();
        this.containerRight.setSize(Gdx.graphics.getWidth() / 2, Gdx.graphics.getHeight());
        this.containerRight.setTouchable(Touchable.enabled);
        this.containerRight.setPosition(Gdx.graphics.getWidth() / 2, 0.0f);
        this.leftButton = new ImageButton(this.skin2.getDrawable("arrowButton"));
        this.rightButton = new ImageButton(this.skin2.getDrawable("arrowButton"));
        this.time = new Label("Time:", this.skin);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        this.ringCountImage = new Image(this.skin2.getDrawable("ringCount"));
        this.ringCountImage.setPosition(640.0f - this.ringCountImage.getWidth(), 720.0f - this.ringCountImage.getHeight());
        this.ringCountLabel = new Label("0", labelStyle);
        this.ringCountLabel.setPosition(640.0f, 720.0f - this.ringCountLabel.getHeight());
        this.containerLeft.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.CoinRollUI.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CoinRollUI.this.eManager.notify(new ScreenEvent(200, -3));
            }
        });
        this.containerRight.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.CoinRollUI.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CoinRollUI.this.eManager.notify(new ScreenEvent(200, 3));
            }
        });
        this.ui.addActor(this.containerLeft);
        this.ui.addActor(this.containerRight);
        this.ui.addActor(this.ringCountLabel);
        this.ui.addActor(this.ringCountImage);
        this.countdownWidget = new CountdownWidget(this.eManager, this.ui, this.skin2);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        int coinReward;
        float delta2 = System.currentTimeMillis() - this.lastFrame;
        this.lastFrame = System.currentTimeMillis();
        this.gameStarted = this.countdownWidget.update(delta2);
        if (this.gameStarted && !this.gameEnded) {
            this.timer += delta2 / 1000.0f;
            this.time.setText("Time: " + String.format("%.2f", Float.valueOf(this.timer)));
        }
        if (this.expandImage != null) {
            this.expandImageTimer += delta2 / 1000.0f;
            if (this.expandImageTimer > 5.0f) {
                if (this.win) {
                    coinReward = (int) (100.0f / this.timer);
                } else {
                    coinReward = (int) ((100.0f / this.timer) / 4.0f);
                }
                this.expandImage.remove();
                this.expandImage = null;
                this.eManager.notify(new ScreenEvent(0, 25, coinReward));
            }
        }
        if (this.fireworks != null) {
            this.fireworks.update();
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void resize(int width, int height) {
    }

    @Override // com.badlogic.gdx.Screen
    public void pause() {
    }

    @Override // com.badlogic.gdx.Screen
    public void resume() {
    }

    @Override // com.badlogic.gdx.Screen
    public void hide() {
        try {
            this.expandImage.remove();
        } catch (Exception e) {
        }
        this.containerLeft.remove();
        this.containerRight.remove();
        this.ringCountLabel.remove();
        this.ringCountImage.remove();
        this.fireworks = null;
        this.expandImage = null;
        this.eManager.removeModelListener(this);
        this.gameStarted = false;
        this.gameEnded = false;
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 30:
                this.gameEnded = true;
                this.gameStarted = false;
                this.expandImage = new ExpandingTextWidget(this.skin2.getDrawable("winImage"), 640, 520);
                this.ui.addActor(this.expandImage);
                this.fireworks = new FireworksWidget(this.eManager);
                this.eManager.notify(new ScreenEvent(ScreenEvents.STOP_MUSIC));
                this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_MINI_GAME_WIN_SOUND));
                this.win = true;
                break;
            case 31:
                this.gameEnded = true;
                this.gameStarted = false;
                this.expandImage = new ExpandingTextWidget(this.skin2.getDrawable("loseImage"), 640, 520);
                this.ui.addActor(this.expandImage);
                this.eManager.notify(new ScreenEvent(ScreenEvents.STOP_MUSIC));
                this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_MINI_GAME_LOSE_SOUND));
                this.win = false;
                break;
            case 32:
                this.ringCount++;
                this.ringCountLabel.setText(new StringBuilder().append(this.ringCount).toString());
                this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_RING_COLLECT_SOUND));
                break;
        }
    }
}
