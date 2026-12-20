package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.controller.SoundController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.game.GameClass;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.MyProgressBar;
import com.linkmon.view.screens.widgets.ScrollingLabel;

/* JADX INFO: loaded from: classes.dex */
public class LoadingScreen implements Screen {
    private Table container;
    private EventManager eManager;
    private GameClass game;
    private Image introImage;
    private ScrollingLabel introLabel;
    private AnimationWidget loading;
    private MyProgressBar pBarLoaded;
    SoundController sound;
    private Image titleImage;
    private Group uiGroup;
    private boolean finishedLoading = false;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));

    public LoadingScreen(GameClass game, Group group, EventManager eManager, SoundController sound) {
        this.game = game;
        this.uiGroup = group;
        this.sound = sound;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = new TextureAtlas(Gdx.files.internal(ResourceLoader.UIAtlas));
        skin2.addRegions(uiAtlas);
        this.eManager = eManager;
        this.loading = new AnimationWidget(Gdx.files.internal("Animations/Loading/loading.pack"), 0.5f);
        this.loading.setPosition(Gdx.graphics.getWidth() - this.loading.getWidth(), 0.0f);
        this.pBarLoaded = new MyProgressBar(skin2, 0, 100);
        this.pBarLoaded.setSize(200.0f, 20.0f);
        this.pBarLoaded.setPosition((Gdx.graphics.getWidth() - this.pBarLoaded.getWidth()) - 30.0f, this.loading.getHeight());
        this.container = new Table(this.skin);
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setBackground(new Image(new Texture(Gdx.files.internal("darkenWorld.png"))).getDrawable());
        this.introImage = new Image(new Texture(Gdx.files.internal("my-robot.png"))) { // from class: com.linkmon.view.screens.LoadingScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (LoadingScreen.this.introImage.getColor().a < 1.0f) {
                    Color color = LoadingScreen.this.introImage.getColor();
                    color.a = (float) (((double) color.a) + 0.03d);
                } else if (LoadingScreen.this.introImage.getColor().a > 1.0f) {
                    LoadingScreen.this.introImage.getColor().a = 1.0f;
                }
            }
        };
        this.introImage.getColor().a = 0.0f;
        this.container.add(this.introImage);
        this.container.row();
        this.titleImage = new Image(new Texture(Gdx.files.internal("mainTitle.png"))) { // from class: com.linkmon.view.screens.LoadingScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (LoadingScreen.this.titleImage.getColor().a < 1.0f) {
                    Color color = LoadingScreen.this.titleImage.getColor();
                    color.a = (float) (((double) color.a) + 0.03d);
                } else if (LoadingScreen.this.titleImage.getColor().a > 1.0f) {
                    LoadingScreen.this.titleImage.getColor().a = 1.0f;
                } else if (!LoadingScreen.this.introLabel.isVisible()) {
                    LoadingScreen.this.introLabel.setVisible(true);
                }
            }
        };
        this.titleImage.getColor().a = 0.0f;
        this.container.add(this.titleImage);
        this.container.row();
        this.introLabel = new ScrollingLabel("By Kilst", this.skin, 0.05f, eManager) { // from class: com.linkmon.view.screens.LoadingScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (LoadingScreen.this.introLabel.isFinished) {
                    LoadingScreen.this.finishedLoading = true;
                }
            }
        };
        this.introLabel.setVisible(false);
        this.container.add(this.introLabel).padTop(20.0f);
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.container);
        this.uiGroup.addActor(this.loading);
        this.uiGroup.addActor(this.pBarLoaded);
        this.uiGroup.toFront();
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        Gdx.app.log("LOADING", "Rendering");
        if (!ResourceLoader.assetManager.update()) {
            this.sound.update();
            this.pBarLoaded.update((int) (ResourceLoader.assetManager.getProgress() * 100.0f));
            Gdx.app.log("LOADING", "Progress: " + ResourceLoader.assetManager.getProgress());
        } else if (this.finishedLoading) {
            this.game.loadGame();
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
        this.container.setVisible(false);
        this.container.remove();
        this.loading.remove();
        this.pBarLoaded.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
