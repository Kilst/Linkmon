package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.LinkmonController;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.LocalMessageBox;

/* JADX INFO: loaded from: classes.dex */
public class AlphaTesters implements Screen {
    private ImageButton addFlagsOkay;
    private ImageButton backButton;
    private Table bottomTable;
    private Image darken;
    private ImageButton dirtyOkay;
    private EventManager eManager;
    private ImageButton goldOkay;
    private Image heading;
    private Table leftMiddleTable;
    private LinkmonController linkmonController;
    private Table middleTable;
    private PlayerController playerController;
    private ImageButton reduceHungerOkay;
    private ImageButton removeFlagsOkay;
    private Table rightMiddleTable;
    private Table rootTable;
    private ScrollPane scrollPane;
    private Table scrollTable;
    Skin skin2;
    private ImageButton swapButton;
    private Table topTable;
    private ImageButton trainingOkay;
    private Group ui;

    public AlphaTesters(Group ui, EventManager eManager, PlayerController playerController, LinkmonController linkmonController) {
        this.eManager = eManager;
        this.ui = ui;
        this.playerController = playerController;
        this.linkmonController = linkmonController;
        new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        this.rootTable = new Table();
        this.rootTable.setSize(1280.0f, 720.0f);
        this.rootTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("statsBackground.png", Texture.class)).getDrawable());
        this.topTable = new Table();
        this.topTable.setSize(1280.0f, 135.0f);
        this.middleTable = new Table();
        this.middleTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.middleTable.setSize(1280.0f, 500.0f);
        this.leftMiddleTable = new Table();
        this.leftMiddleTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.rightMiddleTable = new Table();
        this.rightMiddleTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        this.heading = new Image(this.skin2.getDrawable("settingsHeading"));
        this.topTable.add(this.heading).expandX().align(8);
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        this.swapButton = new ImageButton(backButtonStyle);
        this.swapButton.setVisible(false);
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        this.scrollTable = new Table();
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        this.scrollPane = new ScrollPane(this.scrollTable, scrollStyle);
        this.scrollPane.setScrollingDisabled(true, false);
        Label volumeLabel = new Label("Add 10 Training Points: ", labelStyle);
        Label musicVolumeLabel = new Label("Add 10,000g: ", labelStyle);
        Label setAllBattleFlag = new Label("Unlock all Battles: ", labelStyle);
        Label resetAllBattleFlag = new Label("Reset all Battles: ", labelStyle);
        Label reduceHungerLabel = new Label("Hunger = 1: ", labelStyle);
        Label setDirtyLabel = new Label("Make Linkmon Dirty: ", labelStyle);
        ImageButton.ImageButtonStyle okayStyle = new ImageButton.ImageButtonStyle();
        okayStyle.up = this.skin2.getDrawable("okayButtonGreen");
        okayStyle.down = this.skin2.getDrawable("okayButtonRed");
        this.trainingOkay = new ImageButton(okayStyle);
        this.goldOkay = new ImageButton(okayStyle);
        this.addFlagsOkay = new ImageButton(okayStyle);
        this.removeFlagsOkay = new ImageButton(okayStyle);
        this.reduceHungerOkay = new ImageButton(okayStyle);
        this.dirtyOkay = new ImageButton(okayStyle);
        this.scrollTable.add(volumeLabel).pad(10.0f);
        this.scrollTable.add(this.trainingOkay).pad(10.0f);
        this.scrollTable.row();
        this.scrollTable.add(musicVolumeLabel).pad(10.0f);
        this.scrollTable.add(this.goldOkay).pad(10.0f);
        this.scrollTable.row();
        this.scrollTable.add(setAllBattleFlag).pad(10.0f);
        this.scrollTable.add(this.addFlagsOkay).pad(10.0f);
        this.scrollTable.row();
        this.scrollTable.add(resetAllBattleFlag).pad(10.0f);
        this.scrollTable.add(this.removeFlagsOkay).pad(10.0f);
        this.scrollTable.row();
        this.scrollTable.add(reduceHungerLabel).pad(10.0f);
        this.scrollTable.add(this.reduceHungerOkay).pad(10.0f);
        this.scrollTable.row();
        this.scrollTable.add(setDirtyLabel).pad(10.0f);
        this.scrollTable.add(this.dirtyOkay).pad(10.0f);
        this.rightMiddleTable.add(this.scrollPane);
        this.middleTable.add(this.scrollPane).expand();
        this.bottomTable.add(this.backButton).width(this.backButton.getWidth()).height(this.backButton.getHeight()).expandX().align(8);
        this.rootTable.add(this.topTable).size(1280.0f, 110.0f);
        this.rootTable.row();
        this.rootTable.add(this.middleTable).size(1280.0f, 500.0f);
        this.rootTable.row();
        this.rootTable.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.darken);
        this.ui.addActor(this.rootTable);
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.AlphaTesters.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                AlphaTesters.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.trainingOkay.addListener(new ChangeListener() { // from class: com.linkmon.view.screens.AlphaTesters.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ChangeListener
            public void changed(ChangeListener.ChangeEvent event, Actor actor) {
                AlphaTesters.this.playerController.addTrainingPoints(10);
                new LocalMessageBox("Player Updated", "Added 10 training points!", AlphaTesters.this.ui);
            }
        });
        this.goldOkay.addListener(new ClickListener() { // from class: com.linkmon.view.screens.AlphaTesters.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                AlphaTesters.this.playerController.addGold(10000);
                new LocalMessageBox("Player Updated", "Added 10,000 gold!\nWow!", AlphaTesters.this.ui);
            }
        });
        this.addFlagsOkay.addListener(new ClickListener() { // from class: com.linkmon.view.screens.AlphaTesters.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                AlphaTesters.this.playerController.unlockAllBattles();
                new LocalMessageBox("Player Updated", "Unlocked all the Battles!", AlphaTesters.this.ui);
            }
        });
        this.removeFlagsOkay.addListener(new ClickListener() { // from class: com.linkmon.view.screens.AlphaTesters.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                new LocalMessageBox(true, "Player Update?", "Reset all the Battles?", AlphaTesters.this.ui) { // from class: com.linkmon.view.screens.AlphaTesters.5.1
                    @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                    public void onOkay() {
                        AlphaTesters.this.playerController.resetBattles();
                        new LocalMessageBox("Player Updated", "All the Battles have been reset.", AlphaTesters.this.ui);
                    }
                };
            }
        });
        this.reduceHungerOkay.addListener(new ClickListener() { // from class: com.linkmon.view.screens.AlphaTesters.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                AlphaTesters.this.linkmonController.setHungerLevel(1);
                new LocalMessageBox("Player Updated", "Hunger set to 1!", AlphaTesters.this.ui);
            }
        });
        this.dirtyOkay.addListener(new ClickListener() { // from class: com.linkmon.view.screens.AlphaTesters.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                AlphaTesters.this.linkmonController.setDirtyLevel(100);
                new LocalMessageBox("Player Updated", "Set dirty!", AlphaTesters.this.ui);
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
