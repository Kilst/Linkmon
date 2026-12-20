package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.linkmon.controller.ControllerService;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.view.screens.interfaces.MyScreen;
import com.linkmon.view.screens.widgets.AnimationWidget;

/* JADX INFO: loaded from: classes.dex */
public class DebuggingScreen implements Screen, MyScreen {
    private Button backButton;
    private Table container;
    EventManager eManager;
    private Label fps;
    private Label linkmonHappyTimer;
    private Label linkmonHungerTimer;
    private Label linkmonPoop;
    private Label linkmonPoopTimer;
    AnimationWidget load;
    private Label objects;
    ControllerService service;
    private Group uiGroup;
    private String objectsString = "GameObjects in World: ";
    private String fpsString = "FPS: ";
    private String linkmonPoopString = "Poops: ";
    private String linkmonHungerTimerString = "Hunger Timer: ";
    private String linkmonPoopTimerString = "Poop Timer: ";
    private String linkmonHappyTimerString = "Happy Timer: ";
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));

    public DebuggingScreen(Group group, EventManager eManager, ControllerService service) {
        this.eManager = eManager;
        this.uiGroup = group;
        this.service = service;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container = new Table(this.skin);
        this.container.setSize(1280.0f, 720.0f);
        this.container.setBackground(this.skin.getDrawable("default-rect"));
        this.objects = new Label(this.objectsString, this.skin);
        this.fps = new Label(this.fpsString, this.skin);
        this.linkmonPoop = new Label(this.linkmonPoopString, this.skin);
        this.linkmonPoopTimer = new Label(this.linkmonPoopTimerString, this.skin);
        this.linkmonHungerTimer = new Label(this.linkmonHungerTimerString, this.skin);
        this.linkmonHappyTimer = new Label(this.linkmonHappyTimerString, this.skin);
        TextureRegionDrawable back = new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("backButton.png"))));
        this.backButton = new Button(back);
        this.container.add(this.objects).expand();
        this.container.row();
        this.container.add(this.fps).expand();
        this.container.row();
        this.container.add(this.linkmonPoop).expand();
        this.container.row();
        this.container.add(this.linkmonPoopTimer).expand();
        this.container.row();
        this.container.add(this.linkmonHungerTimer).expand();
        this.container.row();
        this.container.add(this.linkmonHappyTimer).expand();
        this.container.row();
        this.container.add(this.backButton).expand().align(20);
        this.uiGroup.addActor(this.container);
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.DebuggingScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                DebuggingScreen.this.eManager.notify(new ScreenEvent(0, 0));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.objects.setText(String.valueOf(this.objectsString) + this.service.getWorldController().getGameWorld().getObjects().size());
        this.linkmonPoop.setText(String.valueOf(this.linkmonPoopString) + this.service.getLinkmonController().getPoopCount());
        this.linkmonPoopTimer.setText(String.valueOf(this.linkmonPoopTimerString) + "  Total Time Needed: 60 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastPoop()) / 1000000000));
        this.linkmonHungerTimer.setText(String.valueOf(this.linkmonHungerTimerString) + "  Total Time Needed: 432 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastHunger()) / 1000000000));
        this.linkmonHappyTimer.setText(String.valueOf(this.linkmonHappyTimerString) + "  Total Time Needed: 864 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastHappy()) / 1000000000));
        this.fps.setText(String.valueOf(this.fpsString) + Gdx.graphics.getFramesPerSecond());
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
        this.container.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
