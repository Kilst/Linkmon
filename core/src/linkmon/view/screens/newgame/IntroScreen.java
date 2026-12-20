package com.linkmon.view.screens.newgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.game.GameClass;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.ScrollingLabel;

/* JADX INFO: loaded from: classes.dex */
public class IntroScreen implements Screen {
    private Table container;
    private EventManager eManager;
    private GameClass game;
    private Image introImage;
    private ScrollingLabel introLabel;
    private AnimationWidget loading;
    private Image titleImage;
    private Group uiGroup;
    private boolean finishedLoading = false;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();

    public IntroScreen(GameClass game, Group group, EventManager eManager) {
        this.game = game;
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.eManager = eManager;
        this.loading = new AnimationWidget(Gdx.files.internal("Animations/Loading/loading.pack"), 0.5f);
        this.loading.setPosition(Gdx.graphics.getWidth() - this.loading.getWidth(), 0.0f);
        this.container = new Table(this.skin);
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setBackground(this.skin2.getDrawable("darkenWorld"));
        this.introImage = new Image(ResourceLoader.getRegionFromId(1)) { // from class: com.linkmon.view.screens.newgame.IntroScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (IntroScreen.this.introImage.getColor().a < 1.0f) {
                    Color color = IntroScreen.this.introImage.getColor();
                    color.a = (float) (((double) color.a) + 0.001d);
                }
            }
        };
        this.introImage.getColor().a = 0.0f;
        this.container.add(this.introImage);
        this.container.row();
        this.titleImage = new Image(this.skin2.getDrawable("mainTitle")) { // from class: com.linkmon.view.screens.newgame.IntroScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (IntroScreen.this.titleImage.getColor().a < 1.0f) {
                    Color color = IntroScreen.this.titleImage.getColor();
                    color.a = (float) (((double) color.a) + 0.001d);
                } else if (IntroScreen.this.introLabel == null) {
                    IntroScreen.this.introLabel = new ScrollingLabel("By Kilst", IntroScreen.this.skin, 0.1f, IntroScreen.this.eManager) { // from class: com.linkmon.view.screens.newgame.IntroScreen.2.1
                        @Override // com.badlogic.gdx.scenes.scene2d.Actor
                        public void act(float delta2) {
                            if (IntroScreen.this.introLabel.isFinished) {
                                if (IntroScreen.this.introLabel.getColor().a <= 0.0f) {
                                    IntroScreen.this.finishedLoading = true;
                                } else {
                                    Color color2 = IntroScreen.this.introLabel.getColor();
                                    color2.a = (float) (((double) color2.a) - 0.01d);
                                }
                            }
                        }
                    };
                    IntroScreen.this.container.add(IntroScreen.this.introLabel).padTop(20.0f);
                }
            }
        };
        this.titleImage.getColor().a = 0.0f;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container.add(this.titleImage);
        this.container.row();
        this.uiGroup.addActor(this.container);
        this.uiGroup.addActor(this.loading);
        this.uiGroup.toFront();
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.introImage.act(delta);
        this.titleImage.act(delta);
        this.introImage.act(delta);
        if (this.finishedLoading) {
            this.game.setScreen(new NewGameScreen(this.game, this.uiGroup, this.eManager));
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
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
