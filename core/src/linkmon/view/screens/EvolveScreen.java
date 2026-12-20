package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.ReverseVignette;

/* JADX INFO: loaded from: classes.dex */
public class EvolveScreen implements Screen {
    private Image darken;
    private EventManager eManager;
    private Skin skin = new Skin();
    private Group ui;
    private ReverseVignette vignette;

    public EvolveScreen(Group ui, EventManager eManager) {
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin.addRegions(uiAtlas);
        this.ui = ui;
        this.eManager = eManager;
        this.vignette = new ReverseVignette(this.skin);
        this.darken = new Image(this.skin.getDrawable("darkenWorld"));
        this.darken.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.darken);
        this.ui.addActor(this.vignette);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.darken.toFront();
        this.vignette.toFront();
        this.vignette.act(delta);
        if (this.vignette.isFinished()) {
            this.eManager.notify(new ScreenEvent(0, 0));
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
        this.vignette.remove();
        this.darken.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
