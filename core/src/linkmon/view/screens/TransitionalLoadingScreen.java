package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.linkmon.controller.LibgdxScreenController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.AnimationWidget;

/* JADX INFO: loaded from: classes.dex */
public class TransitionalLoadingScreen implements Screen {
    EventManager eManager;
    AnimationWidget loadingAnimationCirlce = new AnimationWidget(Gdx.files.internal("Animations/LoadingRing/LoadingRing.pack"), 0.5f);
    LibgdxScreenController screenController;
    Group ui;

    public TransitionalLoadingScreen(Group ui, EventManager eManager, LibgdxScreenController screenController) {
        this.loadingAnimationCirlce.setPosition(640.0f, 360.0f);
        this.ui = ui;
        this.eManager = eManager;
        this.screenController = screenController;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.loadingAnimationCirlce);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.loadingAnimationCirlce.toFront();
        this.loadingAnimationCirlce.act(delta);
        if (ResourceLoader.assetManager.update()) {
            this.screenController.swapScreen(24);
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
        this.loadingAnimationCirlce.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
