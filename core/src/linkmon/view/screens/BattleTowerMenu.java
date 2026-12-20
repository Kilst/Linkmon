package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.LocalBattleController;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.aonevonebattle.OpponentFactory;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.interfaces.MyScreen;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.LocalMessageBox;
import com.linkmon.view.screens.widgets.ScrollingBackground;

/* JADX INFO: loaded from: classes.dex */
public class BattleTowerMenu implements Screen, MyScreen, ILinkmonStats {
    AnimationWidget anim;
    private Button back;
    private LocalBattleController battleController;
    private Table buttonTable;
    private Table checkedTable;
    private Table container;
    private TextButton current;
    private EventManager eManager;
    private TextButton levelEight;
    private TextButton levelFive;
    private TextButton levelFour;
    private TextButton levelNine;
    private TextButton levelOne;
    private TextButton levelSeven;
    private TextButton levelSix;
    private TextButton levelTen;
    private TextButton levelThree;
    private TextButton levelTwo;
    Table linkmonTable;
    Table opp1;
    Table opp2;
    Table opp3;
    Table opp4;
    private Button opponentBack;
    private int opponentId;
    private Table opponentSelectContainer;
    private Table opponentTable;
    private TextButton playButton;
    private PlayerController playerController;
    private Table playerSelectContainer;
    private Table playerTable;
    private Table rootTable;
    private ScrollPane scrollPane;
    private ScrollingBackground scrollingClouds;
    private ScrollingBackground scrollingSky;
    private Skin skin2;
    private TextButton slot1;
    private TextButton slot2;
    private TextButton slot3;
    private Group uiGroup;
    private int levelId = 0;
    private int slot = -1;
    ILinkmonStats screen = this;

    public BattleTowerMenu(Group group, EventManager eManager, PlayerController playerController, LocalBattleController battleController) {
        this.playerController = playerController;
        this.eManager = eManager;
        this.battleController = battleController;
        try {
            AnimationTextureManager.loadLinkmonAnimation(playerController.getCryoLinkmonId(0));
        } catch (Exception e) {
        }
        try {
            AnimationTextureManager.loadLinkmonAnimation(playerController.getCryoLinkmonId(1));
        } catch (Exception e2) {
        }
        try {
            AnimationTextureManager.loadLinkmonAnimation(playerController.getCryoLinkmonId(2));
        } catch (Exception e3) {
        }
        this.uiGroup = group;
        new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Texture textureSky = (Texture) ResourceLoader.assetManager.get("battleTowerBackgroundSky.png", Texture.class);
        textureSky.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrollingSky = new ScrollingBackground(textureSky);
        this.scrollingSky.setScrollSpeed(-80.0f, 0.0f);
        this.rootTable = new Table();
        this.rootTable.setSize(1280.0f, 720.0f);
        this.rootTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("battleTowerBackgroundTower.png", Texture.class)).getDrawable());
        Texture texture = (Texture) ResourceLoader.assetManager.get("battleTowerBackgroundClouds.png", Texture.class);
        texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrollingClouds = new ScrollingBackground(texture);
        this.scrollingClouds.setScrollSpeed(80.0f, 0.0f);
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.opponentSelectContainer = new Table();
        this.opponentSelectContainer.setSize(640.0f, 720.0f);
        this.opponentSelectContainer.setVisible(false);
        this.playerSelectContainer = new Table();
        this.playerSelectContainer.setSize(640.0f, 720.0f);
        this.playerSelectContainer.setPosition(640.0f, 0.0f);
        this.playerSelectContainer.setVisible(false);
        this.opponentTable = new Table();
        this.opponentTable.setBackground(this.skin2.getDrawable("battleTowerMenu"));
        this.playerTable = new Table();
        this.playerTable.setBackground(this.skin2.getDrawable("TransparentmenuContainerPatch"));
        Table mainMenu = new Table();
        mainMenu.setBackground(this.skin2.getDrawable("battleTowerMenu"));
        this.buttonTable = new Table();
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        this.scrollPane = new ScrollPane(this.buttonTable, scrollStyle);
        this.scrollPane.setScrollingDisabled(true, false);
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("blankButtonGreen");
        buttonStyle.down = this.skin2.getDrawable("blankButtonRed");
        buttonStyle.up = this.skin2.getDrawable("blankButton");
        buttonStyle.font = ResourceLoader.getLutFont("large");
        this.current = new TextButton("Current", buttonStyle);
        this.current.setChecked(true);
        this.slot1 = new TextButton("Slot 1", buttonStyle);
        this.slot2 = new TextButton("Slot 2", buttonStyle);
        this.slot3 = new TextButton("Slot 3", buttonStyle);
        TextButton.TextButtonStyle buttonStyle1 = new TextButton.TextButtonStyle();
        buttonStyle1.down = this.skin2.getDrawable("blankButtonRed");
        buttonStyle1.up = this.skin2.getDrawable("blankButton");
        buttonStyle1.font = ResourceLoader.getLutFont("large");
        this.playButton = new TextButton("Battle!", buttonStyle1);
        this.linkmonTable = new Table();
        this.linkmonTable.add(this.anim).expand();
        this.playerTable.add(new Image(this.skin2.getDrawable("selectLinkmonHeading"))).colspan(2).padTop(-70.0f);
        this.playerTable.row();
        this.playerTable.add(this.linkmonTable).expand().colspan(2);
        this.playerTable.row();
        this.playerTable.add(this.current);
        this.playerTable.add(this.slot1);
        this.playerTable.row();
        this.playerTable.add(this.slot2);
        this.playerTable.add(this.slot3);
        this.playerTable.row();
        this.playerTable.add(this.playButton).colspan(2);
        this.levelOne = new TextButton("Level 1", buttonStyle1);
        this.levelTwo = new TextButton("Level 2", buttonStyle1);
        this.levelThree = new TextButton("Level 3", buttonStyle1);
        this.levelFour = new TextButton("Level 4", buttonStyle1);
        this.levelFive = new TextButton("Level 5", buttonStyle1);
        this.levelSix = new TextButton("Level 6", buttonStyle1);
        this.levelSeven = new TextButton("Level 7", buttonStyle1);
        this.levelEight = new TextButton("Level 8", buttonStyle1);
        this.levelNine = new TextButton("Level 9", buttonStyle1);
        this.levelTen = new TextButton("Level 10", buttonStyle1);
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.back = new ImageButton(backButtonStyle);
        this.opponentBack = new ImageButton(backButtonStyle);
        this.buttonTable.add(this.levelOne).expand().padTop(40.0f);
        this.buttonTable.add(this.levelTwo).expand().padTop(40.0f);
        this.buttonTable.row();
        this.buttonTable.add(this.levelThree).expand().padTop(40.0f);
        this.buttonTable.add(this.levelFour).expand().padTop(40.0f);
        this.buttonTable.row();
        this.buttonTable.add(this.levelFive).expand().padTop(40.0f);
        this.buttonTable.add(this.levelSix).expand().padTop(40.0f);
        this.buttonTable.row();
        this.buttonTable.add(this.levelSeven).expand().padTop(40.0f);
        this.buttonTable.add(this.levelEight).expand().padTop(40.0f);
        this.buttonTable.row();
        this.buttonTable.add(this.levelNine).expand().padTop(40.0f);
        this.buttonTable.add(this.levelTen).expand().padTop(40.0f);
        mainMenu.add(this.scrollPane).expand().fill().padTop(40.0f);
        mainMenu.row();
        mainMenu.add(this.back).align(12);
        this.container.add(mainMenu);
        this.opponentSelectContainer.add(this.opponentTable).expand().align(8);
        this.playerSelectContainer.add(this.playerTable).expand().align(8).size(516.0f, 605.0f);
        addListeners();
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonStats
    public void getLinkmonStats(int id, int health, int attack, int defense, int speed, int careMistakes, BirthDate dob, int rank) {
        this.linkmonTable.clear();
        this.anim = new AnimationWidget(id, 0.02631579f);
        this.linkmonTable.add(this.anim).expand();
    }

    private void addListeners() {
        this.levelOne.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(100);
                BattleTowerMenu.this.levelId = 100;
            }
        });
        this.levelTwo.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(101);
                BattleTowerMenu.this.levelId = 101;
            }
        });
        this.levelThree.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(102);
                BattleTowerMenu.this.levelId = 102;
            }
        });
        this.levelFour.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(103);
                BattleTowerMenu.this.levelId = 103;
            }
        });
        this.levelFive.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(104);
                BattleTowerMenu.this.levelId = 104;
            }
        });
        this.levelSix.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(105);
                BattleTowerMenu.this.levelId = 105;
            }
        });
        this.levelSeven.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(106);
                BattleTowerMenu.this.levelId = 106;
            }
        });
        this.levelEight.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(107);
                BattleTowerMenu.this.levelId = 107;
            }
        });
        this.levelNine.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.9
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(108);
                BattleTowerMenu.this.levelId = 108;
            }
        });
        this.levelTen.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.10
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(false);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(true);
                BattleTowerMenu.this.setOpponents(109);
                BattleTowerMenu.this.levelId = 109;
            }
        });
        this.back.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.11
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.opponentBack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.12
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.container.setVisible(true);
                BattleTowerMenu.this.opponentSelectContainer.setVisible(false);
                BattleTowerMenu.this.playerSelectContainer.setVisible(false);
            }
        });
        this.current.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.13
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.linkmonTable.clear();
                BattleTowerMenu.this.current.setChecked(true);
                BattleTowerMenu.this.slot = -1;
                BattleTowerMenu.this.slot1.setChecked(false);
                BattleTowerMenu.this.slot2.setChecked(false);
                BattleTowerMenu.this.slot3.setChecked(false);
                BattleTowerMenu.this.playerController.getLinkmonStats(BattleTowerMenu.this.screen);
            }
        });
        this.slot1.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.14
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (BattleTowerMenu.this.playerController.getCryoStats(BattleTowerMenu.this.screen, 0)) {
                    BattleTowerMenu.this.slot = 0;
                    BattleTowerMenu.this.current.setChecked(false);
                    BattleTowerMenu.this.slot2.setChecked(false);
                    BattleTowerMenu.this.slot3.setChecked(false);
                    BattleTowerMenu.this.slot1.setChecked(true);
                    return;
                }
                BattleTowerMenu.this.slot1.setChecked(false);
            }
        });
        this.slot2.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.15
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (BattleTowerMenu.this.playerController.getCryoStats(BattleTowerMenu.this.screen, 1)) {
                    BattleTowerMenu.this.slot = 1;
                    BattleTowerMenu.this.current.setChecked(false);
                    BattleTowerMenu.this.slot1.setChecked(false);
                    BattleTowerMenu.this.slot3.setChecked(false);
                    BattleTowerMenu.this.slot2.setChecked(true);
                    return;
                }
                BattleTowerMenu.this.slot2.setChecked(false);
            }
        });
        this.slot3.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.16
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (BattleTowerMenu.this.playerController.getCryoStats(BattleTowerMenu.this.screen, 2)) {
                    BattleTowerMenu.this.slot = 2;
                    BattleTowerMenu.this.current.setChecked(false);
                    BattleTowerMenu.this.slot1.setChecked(false);
                    BattleTowerMenu.this.slot2.setChecked(false);
                    BattleTowerMenu.this.slot3.setChecked(true);
                    return;
                }
                BattleTowerMenu.this.slot3.setChecked(false);
            }
        });
        this.playButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.17
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                BattleTowerMenu.this.startGame();
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.playerController.getLinkmonStats(this.screen);
        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BATTLE_TOWER_MUSIC));
        this.uiGroup.addActor(this.scrollingSky);
        this.uiGroup.addActor(this.rootTable);
        this.uiGroup.addActor(this.scrollingClouds);
        this.uiGroup.addActor(this.container);
        this.uiGroup.addActor(this.opponentSelectContainer);
        this.uiGroup.addActor(this.playerSelectContainer);
        this.playerSelectContainer.setVisible(false);
        if (this.levelId != 0) {
            setOpponents(this.levelId);
            resetChecked();
            this.slot = -1;
        }
    }

    public void setOpponents(int oppId) {
        this.opponentTable.clear();
        final int[] ids = OpponentFactory.getIds(oppId);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        if (ids[0] == 0 || this.playerController.checkBattleTowerFlag(ids[0])) {
            this.opp1 = new Table();
            this.opp1.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp1.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            this.opp1.setTouchable(Touchable.enabled);
            Image itemImage = new Image();
            itemImage.setDrawable(this.skin2.getDrawable("completeStamp"));
            itemImage.setSize(this.skin2.getDrawable("completeStamp").getMinWidth(), this.skin2.getDrawable("completeStamp").getMinHeight());
            Label opp1Text = new Label("Opponent 1", labelStyle);
            this.opp1.add(opp1Text).expandX();
            this.opp1.add(itemImage);
            this.opponentTable.add(this.opp1).expand().padTop(40.0f);
            this.opponentTable.row();
            if (this.playerController.checkBattleTowerFlag(ids[0] + 1)) {
                itemImage.setVisible(true);
            } else {
                itemImage.setVisible(false);
            }
            this.opp1.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.18
                @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
                public void clicked(InputEvent event, float x, float y) {
                    BattleTowerMenu.this.opponentId = ids[0];
                    BattleTowerMenu.this.playerSelectContainer.setVisible(true);
                    BattleTowerMenu.this.checkedTable = BattleTowerMenu.this.opp1;
                    BattleTowerMenu.this.opp1.setColor(0.0f, 1.0f, 0.0f, 1.0f);
                    BattleTowerMenu.this.clearChecked();
                }
            });
        } else {
            this.opp1 = new Table();
            this.opp1.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp1.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            Image image = new Image(this.skin2.getDrawable("lock"));
            this.opp1.add(image).expand();
            this.opponentTable.add(this.opp1).expand().padTop(40.0f);
            this.opponentTable.row();
        }
        if (this.playerController.checkBattleTowerFlag(ids[1])) {
            this.opp2 = new Table();
            this.opp2.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp2.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            this.opp2.setTouchable(Touchable.enabled);
            Label opp2Text = new Label("Opponent 2", labelStyle);
            Image itemImage2 = new Image();
            itemImage2.setDrawable(this.skin2.getDrawable("completeStamp"));
            itemImage2.setSize(this.skin2.getDrawable("completeStamp").getMinWidth(), this.skin2.getDrawable("completeStamp").getMinHeight());
            this.opp2.add(opp2Text).expandX();
            this.opp2.add(itemImage2);
            this.opponentTable.add(this.opp2).expand();
            this.opponentTable.row();
            if (this.playerController.checkBattleTowerFlag(ids[1] + 1)) {
                itemImage2.setVisible(true);
            } else {
                itemImage2.setVisible(false);
            }
            this.opp2.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.19
                @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
                public void clicked(InputEvent event, float x, float y) {
                    BattleTowerMenu.this.opponentId = ids[1];
                    BattleTowerMenu.this.playerSelectContainer.setVisible(true);
                    BattleTowerMenu.this.checkedTable = BattleTowerMenu.this.opp2;
                    BattleTowerMenu.this.opp2.setColor(0.0f, 1.0f, 0.0f, 1.0f);
                    BattleTowerMenu.this.clearChecked();
                }
            });
        } else {
            this.opp2 = new Table();
            this.opp2.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp2.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            Image image2 = new Image(this.skin2.getDrawable("lock"));
            this.opp2.add(image2).expand();
            this.opponentTable.add(this.opp2).expand();
            this.opponentTable.row();
        }
        if (this.playerController.checkBattleTowerFlag(ids[2])) {
            this.opp3 = new Table();
            this.opp3.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp3.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            this.opp3.setTouchable(Touchable.enabled);
            Image itemImage3 = new Image();
            itemImage3.setDrawable(this.skin2.getDrawable("completeStamp"));
            itemImage3.setSize(this.skin2.getDrawable("completeStamp").getMinWidth(), this.skin2.getDrawable("completeStamp").getMinHeight());
            Label opp3Text = new Label("Opponent 3", labelStyle);
            this.opp3.add(opp3Text).expandX();
            this.opp3.add(itemImage3);
            this.opponentTable.add(this.opp3).expand();
            this.opponentTable.row();
            if (this.playerController.checkBattleTowerFlag(ids[2] + 1)) {
                itemImage3.setVisible(true);
            } else {
                itemImage3.setVisible(false);
            }
            this.opp3.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.20
                @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
                public void clicked(InputEvent event, float x, float y) {
                    BattleTowerMenu.this.opponentId = ids[2];
                    BattleTowerMenu.this.playerSelectContainer.setVisible(true);
                    BattleTowerMenu.this.checkedTable = BattleTowerMenu.this.opp3;
                    BattleTowerMenu.this.opp3.setColor(0.0f, 1.0f, 0.0f, 1.0f);
                    BattleTowerMenu.this.clearChecked();
                }
            });
        } else {
            this.opp3 = new Table();
            this.opp3.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp3.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            Image image3 = new Image(this.skin2.getDrawable("lock"));
            this.opp3.add(image3).expand();
            this.opponentTable.add(this.opp3).expand();
            this.opponentTable.row();
        }
        if (this.playerController.checkBattleTowerFlag(ids[3])) {
            this.opp4 = new Table();
            this.opp4.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp4.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            this.opp4.setTouchable(Touchable.enabled);
            Image itemImage4 = new Image();
            itemImage4.setDrawable(this.skin2.getDrawable("completeStamp"));
            itemImage4.setSize(this.skin2.getDrawable("completeStamp").getMinWidth(), this.skin2.getDrawable("completeStamp").getMinHeight());
            Label opp4Text = new Label("Opponent 4", labelStyle);
            this.opp4.add(opp4Text).expandX();
            this.opp4.add(itemImage4);
            this.opponentTable.add(this.opp4).expand();
            this.opponentTable.row();
            if (this.playerController.checkBattleTowerFlag(ids[3] + 1)) {
                itemImage4.setVisible(true);
            } else {
                itemImage4.setVisible(false);
            }
            this.opp4.addListener(new ClickListener() { // from class: com.linkmon.view.screens.BattleTowerMenu.21
                @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
                public void clicked(InputEvent event, float x, float y) {
                    BattleTowerMenu.this.opponentId = ids[3];
                    BattleTowerMenu.this.playerSelectContainer.setVisible(true);
                    BattleTowerMenu.this.checkedTable = BattleTowerMenu.this.opp4;
                    BattleTowerMenu.this.opp4.setColor(0.0f, 1.0f, 0.0f, 1.0f);
                    BattleTowerMenu.this.clearChecked();
                }
            });
        } else {
            this.opp4 = new Table();
            this.opp4.setBackground(this.skin2.getDrawable("attackMenuButton"));
            this.opp4.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
            Image image4 = new Image(this.skin2.getDrawable("lock"));
            this.opp4.add(image4).expand();
            this.opponentTable.add(this.opp4).expand();
            this.opponentTable.row();
        }
        this.opponentTable.add(this.opponentBack).expand().align(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChecked() {
        if (this.opp1 != this.checkedTable) {
            this.opp1.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.opp2 != this.checkedTable) {
            this.opp2.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.opp3 != this.checkedTable) {
            this.opp3.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.opp4 != this.checkedTable) {
            this.opp4.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    private void resetChecked() {
        this.current.setChecked(true);
        this.slot1.setChecked(false);
        this.slot2.setChecked(false);
        this.slot3.setChecked(false);
        this.opp1.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.opp2.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.opp3.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.opp4.setColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGame() {
        this.eManager.notify(new ScreenEvent(46));
        if (!this.battleController.setupBattle(this.opponentId, this.slot)) {
            new LocalMessageBox("No Linkmon", "There is no saved Linkmon in that slot.", this.uiGroup);
        } else {
            this.eManager.notify(new ScreenEvent(0, 76));
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.scrollingSky.act(delta);
        this.scrollingClouds.act(delta);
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
        this.opponentSelectContainer.remove();
        this.playerSelectContainer.remove();
        this.scrollingSky.remove();
        this.scrollingClouds.remove();
        this.rootTable.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
