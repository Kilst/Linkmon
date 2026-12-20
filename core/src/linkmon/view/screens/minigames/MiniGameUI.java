package com.linkmon.view.screens.minigames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.MyScreen;

/* JADX INFO: loaded from: classes.dex */
public class MiniGameUI implements Screen, MyScreen {
    Table container;
    EventManager eManager;
    Button left;
    Button right;
    Group ui;

    public MiniGameUI(EventManager eManager1, Group ui) {
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.ui = ui;
        this.eManager = eManager1;
        this.container = new Table();
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.right = new Button(skin);
        this.left = new Button(skin);
        this.right.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.MiniGameUI.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameUI.this.eManager.notify(new ScreenEvent(200, 3));
            }
        });
        this.left.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.MiniGameUI.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameUI.this.eManager.notify(new ScreenEvent(200, -3));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container.add(this.left).width(Gdx.graphics.getWidth() / 2).height(50.0f);
        this.container.add(this.right).width(Gdx.graphics.getWidth() / 2).height(50.0f);
        this.ui.addActor(this.container);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.right.isPressed()) {
            this.eManager.notify(new ScreenEvent(200, 1));
        }
        if (this.left.isPressed()) {
            this.eManager.notify(new ScreenEvent(200, -1));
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
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
