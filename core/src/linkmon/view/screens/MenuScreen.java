package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.MyScreen;

/* JADX INFO: loaded from: classes.dex */
public class MenuScreen implements Screen, MyScreen {
    private TextButton achievementsButton;
    private TextButton backButton;
    private TextButton cryoGenicsButton;
    private Image darken;
    private EventManager eManager;
    private TextButton itemButton;
    private TextButton movesButton;
    private Table rootTable;
    private TextButton shopButton;
    private TextButton statsButton;
    private Table table;
    private Group ui;

    public MenuScreen(Group ui, EventManager eManager) {
        this.eManager = eManager;
        this.ui = ui;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = skin2.getDrawable("button");
        buttonStyle.down = skin2.getDrawable("button");
        buttonStyle.up = skin2.getDrawable("button");
        buttonStyle.font = skin.getFont("default-font");
        this.rootTable = new Table();
        this.rootTable.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.table = new Table();
        this.table.setBackground(skin2.getDrawable("newContainer"));
        this.shopButton = new TextButton("Shop", buttonStyle);
        this.itemButton = new TextButton("Items", buttonStyle);
        this.statsButton = new TextButton("Stats", buttonStyle);
        this.movesButton = new TextButton("Moves", buttonStyle);
        this.cryoGenicsButton = new TextButton("CryoGenics", buttonStyle);
        this.achievementsButton = new TextButton("Achievements", buttonStyle);
        this.backButton = new TextButton("Back", buttonStyle);
        this.darken = new Image(skin2.getDrawable("darkenWorld"));
        this.darken.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.darken.getColor().a = 0.7f;
        this.table.add(this.shopButton).pad(20.0f);
        this.table.add(this.itemButton).pad(20.0f);
        this.table.row().pad(20.0f);
        this.table.add(this.statsButton).pad(20.0f);
        this.table.add(this.movesButton).pad(20.0f);
        this.table.row().pad(20.0f);
        this.table.add(this.cryoGenicsButton).pad(20.0f);
        this.table.add(this.achievementsButton).pad(20.0f);
        this.table.row();
        this.table.pack();
        this.table.add(this.backButton).expandX().colspan(2).padBottom((-this.table.getHeight()) / 12.0f).padRight((-this.table.getWidth()) / 12.0f).align(20);
        this.rootTable.add(this.table);
        addListeners();
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.darken);
        this.ui.addActor(this.rootTable);
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen.this.eManager.notify(new ScreenEvent(0, 0));
            }
        });
        this.shopButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen.this.eManager.notify(new ScreenEvent(0, 16));
            }
        });
        this.itemButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen.this.eManager.notify(new ScreenEvent(0, 20));
            }
        });
        this.statsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen.this.eManager.notify(new ScreenEvent(0, 4));
            }
        });
        this.movesButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen.this.eManager.notify(new ScreenEvent(0, 22));
            }
        });
        this.cryoGenicsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen.this.eManager.notify(new ScreenEvent(0, 21));
            }
        });
        this.achievementsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MenuScreen.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }
        });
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
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
