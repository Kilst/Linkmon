package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.ControllerService;

/* JADX INFO: loaded from: classes.dex */
public class DebugWidget extends Table {
    private Label fps;
    private Label linkmonDeathTimer;
    private Label linkmonDirtyTimer;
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
    private String linkmonDirtyTimerString = "Dirty Timer: ";
    private String linkmonDeathTimerString = "Death Timer: ";
    private boolean fade = true;
    long fadeTime = System.nanoTime();
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));

    public DebugWidget(Group group, ControllerService service) {
        this.uiGroup = group;
        this.service = service;
        setBackground(this.skin.getDrawable("default-rect"));
        this.objects = new Label(this.objectsString, this.skin);
        this.fps = new Label(this.fpsString, this.skin);
        this.linkmonPoop = new Label(this.linkmonPoopString, this.skin);
        this.linkmonPoopTimer = new Label(this.linkmonPoopTimerString, this.skin);
        this.linkmonHungerTimer = new Label(this.linkmonHungerTimerString, this.skin);
        this.linkmonHappyTimer = new Label(this.linkmonHappyTimerString, this.skin);
        this.linkmonDirtyTimer = new Label(this.linkmonDirtyTimerString, this.skin);
        this.linkmonDeathTimer = new Label(this.linkmonDeathTimerString, this.skin);
        add(this.objects).expandX();
        row();
        add(this.fps);
        row();
        add(this.linkmonPoop);
        row();
        add(this.linkmonPoopTimer);
        row();
        add(this.linkmonHungerTimer);
        row();
        add(this.linkmonHappyTimer);
        row();
        add(this.linkmonDirtyTimer);
        row();
        add(this.linkmonDeathTimer);
        setPosition(390.0f, 360.0f);
        setSize(500.0f, 300.0f);
        this.uiGroup.addActor(this);
        setTouchable(Touchable.enabled);
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.DebugWidget.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                DebugWidget.this.getColor().a = 1.0f;
                DebugWidget.this.fade = false;
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                DebugWidget.this.fade = true;
                DebugWidget.this.fadeTime = System.nanoTime();
            }
        });
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        this.objects.setText(String.valueOf(this.objectsString) + this.service.getWorldController().getGameWorld().getObjects().size());
        this.linkmonPoop.setText(String.valueOf(this.linkmonPoopString) + this.service.getLinkmonController().getPoopCount());
        this.linkmonPoopTimer.setText(String.valueOf(this.linkmonPoopTimerString) + "  Total Time Needed: 60 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastPoop()) / 1000000000));
        this.linkmonHungerTimer.setText(String.valueOf(this.linkmonHungerTimerString) + "  Total Time Needed: 432 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastHunger()) / 1000000000));
        this.linkmonHappyTimer.setText(String.valueOf(this.linkmonHappyTimerString) + "  Total Time Needed: 864 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastHappy()) / 1000000000));
        this.linkmonDirtyTimer.setText(String.valueOf(this.linkmonDirtyTimerString) + "  Total Time Needed: 108 Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getLastDirty()) / 1000000000));
        this.linkmonDeathTimer.setText(String.valueOf(this.linkmonDeathTimerString) + "  Total Time Needed: " + (2592000 / ((long) (this.service.getLinkmonController().getTotalCareMistakes() + 1))) + " Timer: " + ((System.nanoTime() - this.service.getLinkmonController().getBirthNano()) / 1000000000));
        this.fps.setText(String.valueOf(this.fpsString) + Gdx.graphics.getFramesPerSecond());
        if (this.fade && System.nanoTime() - this.fadeTime > 5000000000L) {
            getColor().a -= 0.05f;
            if (getColor().a < 0.2f) {
                this.fade = false;
                getColor().a = 0.2f;
            }
        }
    }
}
