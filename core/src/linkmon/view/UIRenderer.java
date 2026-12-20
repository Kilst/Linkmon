package com.linkmon.view;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.linkmon.controller.services.particlesystem.ParticleRenderer;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.game.GameClass;

/* JADX INFO: loaded from: classes.dex */
public class UIRenderer {
    public static final int HEIGHT = 720;
    public static final int WIDTH = 1280;
    public static final float scaleX = 1.0f;
    public static final float scaleXY = 1.0f;
    public static final float scaleY = 1.0f;
    EventManager eManager;
    private GameClass game;
    private ParticleRenderer pRenderer;
    public Stage stage = new Stage(new FitViewport(1280.0f, 720.0f));
    public Group ui;

    public UIRenderer(GameClass game, EventManager eManager) {
        this.eManager = eManager;
        this.game = game;
        this.stage.getViewport().apply();
        this.ui = new Group();
        this.stage.addActor(this.ui);
    }

    public void render() {
        this.stage.act();
        this.stage.draw();
        this.stage.getBatch().begin();
        if (this.pRenderer != null) {
            this.pRenderer.render(this.stage.getBatch());
        }
        this.stage.getBatch().end();
    }

    public ParticleRenderer getpLoader() {
        return this.pRenderer;
    }

    public void addParticleLoader(ParticleRenderer pLoader) {
        this.pRenderer = pLoader;
    }

    public void resize(int width, int height) {
        this.stage.getViewport().update(width, height);
    }
}
