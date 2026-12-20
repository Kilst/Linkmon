package com.linkmon.view.screens.traingames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.Timer;

/* JADX INFO: loaded from: classes.dex */
public class AttackGame implements Screen {
    private Table container;
    private Image darken;
    private EventManager eManager;
    private Group group;
    private Label hits;
    private Label timeLeft;
    private Timer timer;
    private TrainingBag trainingBag;
    private final float width = Gdx.graphics.getWidth();
    private final float height = Gdx.graphics.getHeight();
    private String timeString = "Time Left: ";
    private String hitsString = "Hits: ";
    private String amountString = "/20";
    private Skin skin = new Skin();

    public AttackGame(Group group, EventManager eManager) {
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin.addRegions(uiAtlas);
        this.timer = new Timer(30L, false);
        this.group = group;
        this.eManager = eManager;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container = new Table();
        this.container.setSize(this.width, this.height);
        this.darken = new Image(this.skin.getDrawable("darkenWorld"));
        this.darken.setSize(this.width, this.height);
        this.timer.start();
        this.trainingBag = new TrainingBag(this.width, this.height);
        BitmapFont font = new BitmapFont(Gdx.files.internal("fontSmall-export.fnt"), Gdx.files.internal("fontSmall-export.png"), false);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = font;
        this.timeLeft = new Label(String.valueOf(this.timeString) + " 20", labelStyle);
        this.timeLeft.setPosition(this.width - this.timeLeft.getWidth(), this.height - this.timeLeft.getHeight());
        this.hits = new Label(String.valueOf(this.hitsString) + "0" + this.amountString, labelStyle);
        this.hits.setPosition(0.0f, this.height - this.timeLeft.getHeight());
        this.container.row();
        this.container.add(this.trainingBag);
        this.group.addActor(this.darken);
        this.group.addActor(this.container);
        this.group.addActor(this.timeLeft);
        this.group.addActor(this.hits);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.trainingBag.update();
        this.timeLeft.setText(String.valueOf(this.timeString) + (30 - this.timer.getTotalElapsedTime()));
        this.hits.setText(String.valueOf(this.hitsString) + (20 - this.trainingBag.getHealth()) + this.amountString);
        if (30 - this.timer.getTotalElapsedTime() < 1) {
            this.eManager.notify(new ScreenEvent(0, 0));
            this.eManager.notify(new MessageEvent(7, "FAILED", "You failed!", true));
        }
        if (this.trainingBag.getHealth() < 1) {
            this.eManager.notify(new ScreenEvent(7, 1));
            this.eManager.notify(new ScreenEvent(0, 11));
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
        this.hits.remove();
        this.timeLeft.remove();
        this.darken.remove();
        this.container.remove();
        this.timer = null;
        this.trainingBag = null;
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
