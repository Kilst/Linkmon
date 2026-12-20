package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.ControllerService;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.interfaces.IPlayerStats;
import com.linkmon.view.screens.interfaces.MyScreen;
import com.linkmon.view.screens.widgets.MyScrollPane;
import com.linkmon.view.screens.widgets.ScrollingBackground;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Menu implements Screen, MyScreen, IPlayerStats {
    private ImageButton achievementsButton;
    private ImageButton alphaButton;
    private ImageButton backButton;
    private ImageButton battleTowerButton;
    private Table bottomTable;
    private Table buttonTable;
    private ImageButton cryoGenicsButton;
    private Image darken;
    private EventManager eManager;
    private Image heading;
    private ImageButton itemButton;
    private ImageButton leftButton;
    private Table middleTable;
    private ImageButton miniGamesButton;
    private Label money;
    private Image moneyTitle;
    private ImageButton movesButton;
    private ImageButton onlineBattleButton;
    private PlayerController playerController;
    private ImageButton rightButton;
    private Table rootTable;
    MyScrollPane scroll;
    private float scrollX;
    ScrollingBackground scrolling;
    private ControllerService service;
    private ImageButton settingsButton;
    private ImageButton shopButton;
    private ImageButton statsButton;
    Texture texture;
    private Table topTable;
    private ImageButton trainButton;
    private Group ui;
    int currentPointer = -1;
    private List<Button> buttonList = new ArrayList();

    public Menu(Group ui, EventManager eManager, ControllerService service) {
        this.eManager = eManager;
        this.playerController = service.getPlayerController();
        this.service = service;
        this.ui = ui;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        Image heading = new Image(skin2.getDrawable("menuHeading"));
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("smallLarge");
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = skin2.getDrawable("button");
        buttonStyle.down = skin2.getDrawable("button");
        buttonStyle.up = skin2.getDrawable("button");
        buttonStyle.font = skin.getFont("default-font");
        this.rootTable = new Table();
        this.rootTable.setSize(1280.0f, 720.0f);
        this.texture = (Texture) ResourceLoader.assetManager.get("UI/statsBackground.png", Texture.class);
        this.texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrolling = new ScrollingBackground(this.texture);
        this.topTable = new Table();
        this.topTable.setSize(Gdx.graphics.getWidth(), 135.0f);
        this.middleTable = new Table();
        this.middleTable.setSize(1280.0f, 500.0f);
        this.buttonTable = new Table();
        this.buttonTable.setSize(880.0f, 500.0f);
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        Table moneyTable = new Table();
        this.moneyTitle = new Image(skin2.getDrawable("money"));
        this.money = new Label(HelpText.MINIGAME_HELP, labelStyle);
        this.scroll = new MyScrollPane(this.buttonTable, scrollStyle);
        this.scroll.setScrollingDisabled(false, true);
        this.shopButton = new ImageButton(skin2.getDrawable("newShopButton"));
        this.itemButton = new ImageButton(skin2.getDrawable("itemButton"));
        this.statsButton = new ImageButton(skin2.getDrawable("newStatsButton"));
        this.movesButton = new ImageButton(skin2.getDrawable("movesButton"));
        this.cryoGenicsButton = new ImageButton(skin2.getDrawable("cryoLabButton"));
        this.achievementsButton = new ImageButton(skin2.getDrawable("newAchievementsButton"));
        this.onlineBattleButton = new ImageButton(skin2.getDrawable("onlineBattleButton"));
        this.trainButton = new ImageButton(skin2.getDrawable("trainButton"));
        this.battleTowerButton = new ImageButton(skin2.getDrawable("battleTowerButton"));
        this.miniGamesButton = new ImageButton(skin2.getDrawable("miniGamesButton"));
        this.settingsButton = new ImageButton(skin2.getDrawable("settingsButton"));
        this.alphaButton = new ImageButton(skin2.getDrawable("alphaTestersButton"));
        this.leftButton = new ImageButton(skin2.getDrawable("arrowButton"));
        this.rightButton = new ImageButton(skin2.getDrawable("arrowButton"));
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        this.darken = new Image(skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        eManager.notify(new ScreenEvent(1, this));
        moneyTable.add(this.moneyTitle).expand().align(16);
        moneyTable.row();
        moneyTable.add(this.money);
        this.topTable.add(heading).expand().align(8);
        this.topTable.add(moneyTable).expand().align(16);
        this.buttonTable.add(this.shopButton).size(this.shopButton.getWidth()).pad(10.0f).padLeft(80.0f);
        this.buttonTable.add(this.itemButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.statsButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.movesButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.miniGamesButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.row().pad(10.0f);
        this.buttonTable.add(this.trainButton).size(this.shopButton.getWidth()).pad(10.0f).padLeft(80.0f);
        this.buttonTable.add(this.cryoGenicsButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.settingsButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.battleTowerButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.achievementsButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.onlineBattleButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.onlineBattleButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.alphaButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.middleTable.add(this.leftButton).align(8).expand();
        this.leftButton.getImage().setScaleX(-1.0f);
        this.leftButton.getImage().setOriginX(this.leftButton.getWidth() / 2.0f);
        this.middleTable.add(this.scroll).width(1280.0f - (this.leftButton.getWidth() * 2.0f));
        this.middleTable.add(this.rightButton).align(16).expand();
        this.bottomTable.add(this.backButton).expandX().align(8);
        this.rootTable.add(this.topTable).size(1280.0f, 110.0f);
        this.rootTable.row();
        this.rootTable.add(this.middleTable).size(1280.0f, 500.0f);
        this.rootTable.row();
        this.rootTable.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.scrolling);
        this.ui.addActor(this.darken);
        this.ui.addActor(this.rootTable);
        this.eManager.notify(new ScreenEvent(1, this));
        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_MENU_MUSIC));
        if (this.playerController.getPlayerName().equalsIgnoreCase("Tester")) {
            this.alphaButton.setVisible(true);
        } else {
            this.alphaButton.setVisible(false);
        }
        this.service.saveGame();
    }

    private void addListeners() {
        this.rightButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (Menu.this.scrollX < 2.0f) {
                    Menu.this.scrollX += 1.0f;
                }
                Menu.this.scroll.scrollTo((Menu.this.scroll.getWidth() - 60.0f) * Menu.this.scrollX, Menu.this.scroll.getY(), (1280.0f - (Menu.this.leftButton.getWidth() * 2.0f)) - 60.0f, 0.0f);
            }
        });
        this.leftButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (Menu.this.scrollX > 0.0f) {
                    Menu.this.scrollX -= 1.0f;
                }
                Menu.this.scroll.scrollTo((Menu.this.scroll.getWidth() - 60.0f) * Menu.this.scrollX, Menu.this.scroll.getY(), (1280.0f - (Menu.this.leftButton.getWidth() * 2.0f)) - 60.0f, 0.0f);
            }
        });
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_DECLINE));
                Menu.this.eManager.notify(new ScreenEvent(0, 0));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.shopButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 73));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.itemButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 75));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.trainButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 5));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.battleTowerButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 77));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.statsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 4));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.movesButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.9
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 72));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.cryoGenicsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.10
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 21));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.achievementsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.11
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 82));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.settingsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.12
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.eManager.notify(new ScreenEvent(0, 79));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.alphaButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.13
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(0, 80));
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.miniGamesButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.14
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(0, 78));
                Menu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
                Menu.this.ui.getStage().cancelTouchFocus();
            }
        });
        this.onlineBattleButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Menu.15
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Menu.this.eManager.notify(new ScreenEvent(0, 1));
                Menu.this.ui.getStage().cancelTouchFocus();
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
        this.scrolling.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerStats
    public void getPlayerStats(String name, int gold) {
        this.money.setText("$" + gold);
    }
}
