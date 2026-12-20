package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.ControllerService;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.game.GameClass;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.ScrollingBackground;

/* JADX INFO: loaded from: classes.dex */
public class DeathScreen implements Screen {
    Image darken;
    EventManager eManager;
    ImageButton egg1;
    ImageButton egg2;
    ImageButton egg3;
    private Table eggContainer;
    GameClass game;
    ImageButton okayButton;
    private Table rootTable;
    ScrollingBackground scrolling;
    ControllerService service;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();
    TextField textBox;
    Texture texture;
    Group ui;

    public DeathScreen(Group ui, EventManager eManager, ControllerService service, GameClass game) {
        this.game = game;
        this.ui = ui;
        this.eManager = eManager;
        this.service = service;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.rootTable = new Table();
        this.rootTable.setSize(1280.0f, 720.0f);
        this.texture = (Texture) ResourceLoader.assetManager.get("UI/statsBackground.png", Texture.class);
        this.texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrolling = new ScrollingBackground(this.texture);
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        this.eggContainer = new Table();
        this.eggContainer.setSize(1000.0f, 600.0f);
        this.eggContainer.setPosition(140.0f, 60.0f);
        this.eggContainer.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        Label.LabelStyle gillLabelStyle = new Label.LabelStyle();
        gillLabelStyle.font = ResourceLoader.getGillFont("large");
        ImageButton.ImageButtonStyle okayButtonStyle = new ImageButton.ImageButtonStyle();
        okayButtonStyle.up = this.skin2.getDrawable("okayButtonGreen");
        okayButtonStyle.down = this.skin2.getDrawable("okayButtonRed");
        ImageButton.ImageButtonStyle eggButtonStyle = new ImageButton.ImageButtonStyle();
        eggButtonStyle.up = this.skin2.getDrawable("spottedEgg");
        eggButtonStyle.down = this.skin2.getDrawable("spottedEggSelected");
        eggButtonStyle.checked = this.skin2.getDrawable("spottedEggSelected");
        this.egg1 = new ImageButton(eggButtonStyle);
        this.egg1.setColor(0.5f, 0.5f, 0.7f, 1.0f);
        this.egg2 = new ImageButton(eggButtonStyle);
        this.egg2.setColor(0.7f, 0.5f, 0.5f, 1.0f);
        this.egg3 = new ImageButton(eggButtonStyle);
        this.egg3.setColor(0.5f, 0.7f, 0.5f, 1.0f);
        Label eggLabel = new Label("Egg Choice: ", gillLabelStyle);
        eggLabel.setColor(Color.YELLOW);
        this.eggContainer.add(eggLabel).align(1).colspan(3);
        this.eggContainer.row();
        this.eggContainer.add(this.egg1).padTop(80.0f).align(1).expandX();
        this.eggContainer.add(this.egg2).padTop(80.0f).align(1).expandX();
        this.eggContainer.add(this.egg3).padTop(80.0f).align(1).expandX();
        addListeners();
    }

    public void addListeners() {
        this.egg1.addListener(new ClickListener() { // from class: com.linkmon.view.screens.DeathScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                DeathScreen.this.service.getPlayerController().hatchEgg(6);
                AnimationTextureManager.loadLinkmonAnimation(DeathScreen.this.service.getPlayerController().getLinkmonId());
                DeathScreen.this.game.startGame(DeathScreen.this.service.getPlayerController().getLinkmonId());
            }
        });
        this.egg2.addListener(new ClickListener() { // from class: com.linkmon.view.screens.DeathScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                DeathScreen.this.service.getPlayerController().hatchEgg(5);
                AnimationTextureManager.loadLinkmonAnimation(DeathScreen.this.service.getPlayerController().getLinkmonId());
                DeathScreen.this.game.startGame(DeathScreen.this.service.getPlayerController().getLinkmonId());
            }
        });
        this.egg3.addListener(new ClickListener() { // from class: com.linkmon.view.screens.DeathScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                DeathScreen.this.service.getPlayerController().hatchEgg(7);
                AnimationTextureManager.loadLinkmonAnimation(DeathScreen.this.service.getPlayerController().getLinkmonId());
                DeathScreen.this.game.startGame(DeathScreen.this.service.getPlayerController().getLinkmonId());
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.scrolling);
        this.ui.addActor(this.darken);
        this.ui.addActor(this.rootTable);
        this.ui.addActor(this.eggContainer);
        this.eManager.notify(new MessageEvent(5, 8));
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
        this.rootTable.remove();
        this.darken.remove();
        this.scrolling.remove();
        this.eggContainer.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
