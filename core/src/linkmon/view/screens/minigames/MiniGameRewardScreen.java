package com.linkmon.view.screens.minigames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class MiniGameRewardScreen implements Screen {
    TextButton back;
    private Image coinImage;
    private Label coinLabel;
    private int coins;
    private Table container;
    EventManager eManager;
    private Image heading;
    TextButton replay;
    private Table rewardsTable;
    Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    Skin skin2 = new Skin();
    Group uiGroup;

    public MiniGameRewardScreen(Group group, EventManager eManager, int coinAmount) {
        this.coins = 0;
        this.uiGroup = group;
        this.eManager = eManager;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.rewardsTable = new Table();
        this.rewardsTable.setSize(800.0f, 600.0f);
        this.rewardsTable.setBackground(this.skin2.getDrawable("container"));
        this.heading = new Image(this.skin2.getDrawable("rewardsLabel"));
        this.coinImage = new Image(this.skin2.getDrawable("coins"));
        this.coins = coinAmount;
        this.coinLabel = new Label(String.valueOf(this.coins) + "g", this.skin);
        this.back = new TextButton("Back", this.skin);
        this.replay = new TextButton("Replay", this.skin);
        this.rewardsTable.add(this.heading).colspan(2);
        this.rewardsTable.row();
        this.rewardsTable.add(this.coinImage);
        this.rewardsTable.add(this.coinLabel);
        this.rewardsTable.row();
        this.rewardsTable.add(this.back).padTop(140.0f).size(80.0f, 40.0f);
        this.rewardsTable.add(this.replay).padTop(140.0f).size(80.0f, 40.0f);
        this.container.add(this.rewardsTable);
        addListeners();
        eManager.notify(new ScreenEvent(16, this.coins));
    }

    private void addListeners() {
        this.back.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.MiniGameRewardScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameRewardScreen.this.eManager.notify(new ScreenEvent(47));
                MiniGameRewardScreen.this.eManager.notify(new ScreenEvent(0, 0));
            }
        });
        this.replay.addListener(new ClickListener() { // from class: com.linkmon.view.screens.minigames.MiniGameRewardScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameRewardScreen.this.eManager.notify(new ScreenEvent(202));
                MiniGameRewardScreen.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.container);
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
