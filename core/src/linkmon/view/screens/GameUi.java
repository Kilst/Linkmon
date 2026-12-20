package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.ControllerService;
import com.linkmon.controller.LinkmonController;
import com.linkmon.controller.PlayerController;
import com.linkmon.controller.WorldController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.game.GameClass;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.SmartFontGenerator;
import com.linkmon.view.screens.interfaces.IPlayerStats;
import com.linkmon.view.screens.widgets.DebugWidget;
import com.linkmon.view.screens.widgets.MyProgressBar;
import com.linkmon.view.screens.widgets.RewardsWidget;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class GameUi implements Screen, IPlayerStats, ModelListener {
    Image coinsImage;
    Table containerBottom;
    Table containerTop;
    private EventManager eManager;
    private EvolutionScreen evolutionScreen;
    private boolean evolve = false;
    Button feed;
    private BitmapFont font;
    public Label fpsLabel;
    public GameClass game;
    String goldString;
    public Label happy;
    MyProgressBar happyBar;
    public Label hunger;
    MyProgressBar hungerBar;
    private ImageButton light;
    private LinkmonController linkmonController;
    Button menu;
    Button online;
    private PlayerController playerController;
    Label playerGold;
    private ControllerService service;
    ImageButton settings;
    public Skin skin;
    private Skin skin2;
    Label time;
    Button train;
    public Group ui;
    private WorldController worldController;

    public GameUi(Group uiGroup, GameClass game, EventManager eManager, PlayerController playerController, WorldController worldController, LinkmonController linkmonController, ControllerService service) {
        this.eManager = eManager;
        this.eManager.addModelListener(this);
        this.playerController = playerController;
        this.linkmonController = linkmonController;
        this.worldController = worldController;
        this.service = service;
        this.game = game;
        this.ui = uiGroup;
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.font = new BitmapFont(Gdx.files.internal("fontSmall-export.fnt"), Gdx.files.internal("fontSmall-export.png"), false);
        SmartFontGenerator fontGen = new SmartFontGenerator();
        FileHandle exoFile = Gdx.files.internal("UI/samplefont.ttf");
        fontGen.createFont(exoFile, "exo-small", 17);
        BitmapFont fontMedium = fontGen.createFont(exoFile, "exo-medium", 24);
        fontGen.createFont(exoFile, "exo-large", 48);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("mainUIButton");
        buttonStyle.down = this.skin2.getDrawable("mainUIButton");
        buttonStyle.up = this.skin2.getDrawable("mainUIButton");
        labelStyle.font = fontMedium;
        buttonStyle.font = fontMedium;
        this.train = new TextButton("Train", buttonStyle);
        this.feed = new TextButton("Feed", buttonStyle);
        this.menu = new TextButton("Menu", buttonStyle);
        this.online = new TextButton("Online", buttonStyle);
        this.containerBottom = new Table();
        this.containerBottom.setSize(1280.0f, this.train.getHeight());
        this.containerBottom.add(this.menu);
        this.containerBottom.add(new Image(this.skin2.getDrawable("mainUIButtonLink")));
        this.containerBottom.add(this.train);
        this.containerBottom.add(new Image(this.skin2.getDrawable("mainUIButtonLink")));
        this.containerBottom.add(this.feed);
        this.containerBottom.add(new Image(this.skin2.getDrawable("mainUIButtonLink"))).expandX().fillX();
        this.containerBottom.add(this.online);
        this.playerGold = new Label(": ", labelStyle);
        this.coinsImage = new Image(this.skin2.getDrawable("coins"));
        this.hunger = new Label(": ", labelStyle);
        this.hunger.setFontScale(1.0f);
        Image hungerImage = new Image(ResourceLoader.getRegionFromId(3));
        hungerImage.setOrigin(1);
        hungerImage.setScale(0.5f);
        this.hungerBar = new MyProgressBar(this.skin2, linkmonController.getHungerLevel(), 100);
        this.hungerBar.update(linkmonController.getHungerLevel());
        this.happy = new Label(": ", labelStyle);
        Image happyImage = new Image(this.skin2.getDrawable("happy"));
        happyImage.setOrigin(1);
        happyImage.setScale(0.7f);
        this.happyBar = new MyProgressBar(this.skin2, linkmonController.getHappyLevel(), 100);
        this.happyBar.update(linkmonController.getHappyLevel());
        this.time = new Label("Time:  " + Calendar.getInstance().get(11) + ":" + Calendar.getInstance().get(12), labelStyle);
        this.time.setFontScale(1.0f);
        this.containerTop = new Table();
        this.containerTop.setSize(1280.0f, 30.0f);
        this.containerTop.setPosition(0.0f, 690.0f);
        this.containerTop.setBackground(this.skin.getDrawable("default-rect"));
        this.settings = new ImageButton(this.skin2.getDrawable("mainMenuButton"));
        this.light = new ImageButton(this.skin2.getDrawable("lightBulbOn"), this.skin2.getDrawable("lightBulbOn"), this.skin2.getDrawable("lightBulbOff"));
        this.light.setPosition(0.0f, 690.0f - (this.light.getHeight() * 1.0f));
        this.containerTop.add(this.coinsImage).align(16).expandX();
        this.containerTop.add(this.playerGold).height(30.0f).padRight(5.0f);
        this.containerTop.add(hungerImage).align(16).expandX();
        this.containerTop.add(this.hunger).height(30.0f);
        this.containerTop.add(this.hungerBar).size(150.0f, 10.0f).expandX().align(8);
        this.containerTop.add(happyImage).align(16).expandX();
        this.containerTop.add(this.happy).height(30.0f);
        this.containerTop.add(this.happyBar).size(150.0f, 10.0f).expandX().align(8);
        this.containerTop.add(this.settings).padTop(60.0f);
        eManager.notify(new ScreenEvent(1, this));
        addListeners();
        game.gameLoaded = true;
    }

    public void update() {
        if (Calendar.getInstance().get(12) < 10) {
            this.time.setText("Time:  " + Calendar.getInstance().get(11) + ":0" + Calendar.getInstance().get(12));
        } else {
            this.time.setText("Time:  " + Calendar.getInstance().get(11) + ":" + Calendar.getInstance().get(12));
        }
    }

    private void addListeners() {
        this.light.addListener(new ClickListener() { // from class: com.linkmon.view.screens.GameUi.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                GameUi.this.eManager.notify(new ScreenEvent(99, !GameUi.this.light.isChecked()));
                new DebugWidget(GameUi.this.ui, GameUi.this.service);
            }
        });
        this.settings.addListener(new ClickListener() { // from class: com.linkmon.view.screens.GameUi.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.log("GameUi", "Clicked Settings");
                GameUi.this.eManager.notify(new ScreenEvent(0, 71));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.eManager.notify(new ScreenEvent(47));
        if (ResourceLoader.assetManager.update()) {
            this.light.setChecked(!this.worldController.getGameWorld().isLightOn());
            this.ui.addActor(this.containerTop);
            this.ui.addActor(this.light);
            if (this.playerController.getDailyReward()) {
                new RewardsWidget(this.ui, this.skin2, this.eManager, this.playerController.addDailyTrainingPoints());
            }
            this.eManager.notify(new ScreenEvent(1, this));
            this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_MAIN_GAME_MUSIC));
            if (this.playerController.checkHelpFlag(0)) {
                this.playerController.updateHelpFlag(0);
                this.eManager.notify(new MessageEvent(5, 2));
            }
        }
        if (this.linkmonController.isDead() && ResourceLoader.assetManager.update()) {
            this.eManager.notify(new ScreenEvent(0, 83));
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        update();
        if (this.evolve) {
            this.game.setScreen(this.evolutionScreen);
            this.evolve = false;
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
        this.containerTop.remove();
        this.light.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
        this.containerBottom.remove();
        this.containerTop.remove();
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 1:
                this.playerGold.setText("Gold: " + event.value);
                break;
            case 2:
                this.hungerBar.update(event.value);
                break;
            case 4:
                this.happyBar.update(event.value);
                break;
        }
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerStats
    public void getPlayerStats(String name, int gold) {
        this.playerGold.setText(": " + gold + "g");
    }
}
