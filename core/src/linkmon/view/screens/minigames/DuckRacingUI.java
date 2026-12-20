package com.linkmon.view.screens.minigames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.MyScreen;
import com.linkmon.view.screens.widgets.CountdownWidget;
import com.linkmon.view.screens.widgets.ExpandingTextWidget;
import com.linkmon.view.screens.widgets.FireworksWidget;

/* JADX INFO: loaded from: classes.dex */
public class DuckRacingUI implements Screen, MyScreen, ModelListener {
    Table container;
    private Label countdownLabel;
    CountdownWidget countdownWidget;
    EventManager eManager;
    FireworksWidget fireworks;
    Button left;
    Button right;
    Skin skin2;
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
    ExpandingTextWidget expandImage = null;
    private float expandImageTimer = 0.0f;

    public DuckRacingUI(EventManager eManager1, Group ui) {
        this.ui = ui;
        this.eManager = eManager1;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.eManager.addModelListener(this);
        this.gameEnded = false;
        this.gameStarted = false;
        this.expandImage = null;
        this.lastFrame = System.currentTimeMillis();
        this.expandImageTimer = 0.0f;
        this.timer = 0.0f;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.container = new Table();
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setTouchable(Touchable.enabled);
        this.right = new Button(skin);
        this.left = new Button(skin);
        this.time = new Label("Time:", skin);
        this.countdownWidget = new CountdownWidget(this.eManager, this.ui, this.skin2);
        this.container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.DuckRacingUI.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                DuckRacingUI.this.eManager.notify(new ScreenEvent(200, 2));
            }
        });
        this.left.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.DuckRacingUI.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                DuckRacingUI.this.eManager.notify(new ScreenEvent(202));
            }
        });
        this.container.add(this.time).expand();
        this.ui.addActor(this.container);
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
            Gdx.app.log("DuckRacingUI", "Timer: " + this.timer);
        }
        if (this.expandImage != null) {
            this.expandImageTimer += delta2 / 1000.0f;
            if (this.expandImageTimer > 5.0f) {
                if (this.win) {
                    coinReward = (int) (100.0f / this.timer);
                } else {
                    coinReward = (int) ((100.0f / this.timer) / 4.0f);
                }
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
        if (this.expandImage != null) {
            this.expandImage.remove();
        }
        this.container.remove();
        this.fireworks = null;
        this.eManager.removeModelListener(this);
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
                this.win = true;
                break;
            case 31:
                this.gameEnded = true;
                this.gameStarted = false;
                this.expandImage = new ExpandingTextWidget(this.skin2.getDrawable("loseImage"), 640, 520);
                this.ui.addActor(this.expandImage);
                this.win = false;
                break;
        }
    }
}
