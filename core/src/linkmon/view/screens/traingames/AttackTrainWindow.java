package com.linkmon.view.screens.traingames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;

/* JADX INFO: loaded from: classes.dex */
public class AttackTrainWindow implements Screen {
    private Table container;
    private EventManager eManager;
    private Button trainingBag;
    private int trainingBagHealth = 20;
    private Group uiGroup;

    public AttackTrainWindow(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.container = new Table(skin);
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setBackground(skin.getDrawable("default-rect"));
        this.trainingBag = new ImageButton(new TextureRegionDrawable((TextureRegion) null));
        this.container.add(this.trainingBag).size(64.0f, 64.0f);
        addListeners();
    }

    private void addListeners() {
        this.trainingBag.addListener(new ClickListener() { // from class: com.linkmon.view.screens.traingames.AttackTrainWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (AttackTrainWindow.this.trainingBagHealth <= 0) {
                    AttackTrainWindow.this.eManager.notify(new ScreenEvent(7, 1));
                    AttackTrainWindow.this.eManager.notify(new ScreenEvent(0, 11));
                } else {
                    AttackTrainWindow.this.trainingBagHealth--;
                }
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.container);
        this.uiGroup.toFront();
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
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
