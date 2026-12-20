package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.LinkmonController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.interfaces.IPlayerStats;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.MyProgressBar;
import com.linkmon.view.screens.widgets.StatWidget;

/* JADX INFO: loaded from: classes.dex */
public class StatsWindow extends BaseMenuScreen implements Screen, ILinkmonStats, IPlayerStats, ModelListener {
    private AnimationWidget anim;
    public Label attack;
    private ImageButton backButton;
    private Label careMistakes;
    private Label careMistakesLabel;
    public Label defense;
    private Label dob;
    private Label dobLabel;
    private EventManager eManager;
    public Label health;
    private Table image;
    Label linkmonDOBText;
    private Label linkmonLabel;
    private Image linkmonRank;
    private Table linkmonTable;
    MyProgressBar pBarHappy;
    MyProgressBar pBarHunger;
    private Label playerGoldLabel;
    private Label playerGoldText;
    private Label playerHeading;
    private Label playerNameLabel;
    private Label playerNameText;
    private Table playerTable;
    private Image rankLabel;
    private ScrollPane scrollPane;
    Skin skin;
    Skin skin2;
    public Label speed;
    private Table statsTable;
    Table tableLeft;
    Table tableRight;
    private Group uiGroup;

    public StatsWindow(Group group, EventManager eManager, LinkmonController linkmonController) {
        this.eManager = eManager;
        eManager.addModelListener(this);
        this.uiGroup = group;
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        Label.LabelStyle labelStyleLut = new Label.LabelStyle();
        labelStyleLut.font = ResourceLoader.getLutFont("medium");
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = this.skin.getFont("default-font");
        this.container = new Table();
        this.container.setBackground(new Image((Texture) ResourceLoader.assetManager.get("statsBackground.png", Texture.class)).getDrawable());
        this.container.setSize(1280.0f, 720.0f);
        this.topTable = new Table();
        this.topTable.setSize(1280.0f, 135.0f);
        this.middleTable = new Table();
        this.middleTable.setSize(1280.0f, 500.0f);
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        this.statsTable = new Table();
        this.statsTable.setSize(640.0f, 480.0f);
        this.statsTable.setPosition(106.0f, 180.0f);
        this.linkmonLabel = new Label("Linkmon Stats", this.skin);
        this.rankLabel = new Image(this.skin2.getDrawable("rankLabel"));
        this.linkmonRank = new Image(this.skin2.getDrawable("rank-s"));
        Table infoTable = new Table();
        this.playerTable = new Table();
        this.playerTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("bigContainerBlue.png", Texture.class)).getDrawable());
        Table playerTitle = new Table();
        playerTitle.setBackground(this.skin2.getDrawable("title"));
        playerTitle.pack();
        Label headingPlayer = new Label("Player", labelStyle);
        playerTitle.add(headingPlayer).align(1).padBottom(playerTitle.getHeight() / 6.0f);
        this.playerNameLabel = new Label("Name:", labelStyleLut);
        this.playerNameText = new Label(HelpText.MINIGAME_HELP, labelStyleLut);
        this.playerGoldLabel = new Label("Gold:", labelStyleLut);
        this.playerGoldText = new Label(HelpText.MINIGAME_HELP, labelStyleLut);
        Table linkmonInfoTable = new Table();
        linkmonInfoTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("bigContainerBlue.png", Texture.class)).getDrawable());
        Table linkmonInfoTitle = new Table();
        linkmonInfoTitle.setBackground(this.skin2.getDrawable("title"));
        linkmonInfoTitle.pack();
        Label headingLinkmonInfo = new Label("Linkmon", labelStyle);
        linkmonInfoTitle.add(headingLinkmonInfo).align(1).padBottom(linkmonInfoTitle.getHeight() / 6.0f);
        this.pBarHunger = new MyProgressBar(this.skin2, 25, 100);
        this.pBarHunger.update(linkmonController.getHungerLevel());
        this.pBarHappy = new MyProgressBar(this.skin2, 75, 100);
        this.pBarHappy.update(linkmonController.getHappyLevel());
        Label linkmonDOBLabel = new Label("DOB :", labelStyleLut);
        this.linkmonDOBText = new Label(HelpText.MINIGAME_HELP, labelStyleLut);
        Image linkmonHungerImage = new Image(this.skin2.getDrawable("meat"));
        Label linkmonHungerLabel = new Label(" :", labelStyleLut);
        Image linkmonHappyImage = new Image(this.skin2.getDrawable("happy"));
        Label linkmonHappyLabel = new Label(" :", labelStyleLut);
        linkmonInfoTable.add(linkmonInfoTitle).expandX().center().colspan(3).padTop((linkmonInfoTitle.getHeight() / 2.0f) * (-1.0f));
        linkmonInfoTable.row();
        linkmonInfoTable.add(linkmonDOBLabel).align(8).padLeft(10.0f);
        linkmonInfoTable.add(this.linkmonDOBText).align(1).expandX().colspan(2);
        linkmonInfoTable.row();
        linkmonInfoTable.add(linkmonHungerImage).align(8).padLeft(10.0f).size(40.0f);
        linkmonInfoTable.add(linkmonHungerLabel).align(8).expandX();
        linkmonInfoTable.add(this.pBarHunger).align(1).expandX().width(200.0f);
        linkmonInfoTable.row();
        linkmonInfoTable.add(linkmonHappyImage).align(10).padLeft(10.0f).size(40.0f);
        linkmonInfoTable.add(linkmonHappyLabel).align(10).expand();
        linkmonInfoTable.add(this.pBarHappy).align(2).expand().width(200.0f);
        Table linkmonStatsTable = new Table();
        linkmonStatsTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("bigContainerBlue.png", Texture.class)).getDrawable());
        this.linkmonTable = new Table();
        Image heading = new Image(this.skin2.getDrawable("statsTitle"));
        this.topTable.add(heading).expand().align(8);
        this.playerTable.add(playerTitle).expandX().center().colspan(2).padTop((playerTitle.getHeight() / 2.0f) * (-1.0f));
        this.playerTable.row();
        this.playerTable.add(this.playerNameLabel).align(8).padLeft(15.0f);
        this.playerTable.add(this.playerNameText).align(16).padRight(15.0f);
        this.playerTable.row();
        this.playerTable.add(this.playerGoldLabel).align(10).padLeft(15.0f).expand();
        this.playerTable.add(this.playerGoldText).align(18).padRight(15.0f).expand();
        this.playerTable.row();
        this.middleTable.row();
        infoTable.add(this.playerTable).expand().pad(10.0f);
        infoTable.row();
        infoTable.add(linkmonInfoTable).expand().pad(10.0f);
        this.middleTable.add(infoTable).expand().align(8).pad(20.0f);
        linkmonStatsTable.add(this.statsTable).align(8).expand();
        linkmonStatsTable.add(this.linkmonTable).expand();
        linkmonStatsTable.row();
        this.middleTable.add(linkmonStatsTable).expandY().pad(20.0f);
        this.bottomTable.add(this.backButton).align(8).expandX();
        this.container.add(this.topTable).size(1280.0f, 110.0f);
        this.container.row();
        this.container.add(this.middleTable).size(1280.0f, 500.0f);
        this.container.row();
        this.container.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
        eManager.notify(new ScreenEvent(2, this));
        eManager.notify(new ScreenEvent(1, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.StatsWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                StatsWindow.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.container);
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonStats
    public void getLinkmonStats(int id, int health, int attack, int defense, int speed, int careMistakes, BirthDate dob, int rank) {
        String minutes;
        String hours;
        this.linkmonTable.clear();
        this.statsTable.clear();
        StatWidget widget = new StatWidget(this.skin, this.skin2, health, 999, 0);
        this.statsTable.add(widget);
        this.statsTable.row();
        StatWidget widget2 = new StatWidget(this.skin, this.skin2, attack, 99, 1);
        this.statsTable.add(widget2);
        this.statsTable.row();
        StatWidget widget3 = new StatWidget(this.skin, this.skin2, defense, 99, 2);
        this.statsTable.add(widget3);
        this.statsTable.row();
        StatWidget widget4 = new StatWidget(this.skin, this.skin2, speed, 99, 3);
        this.statsTable.add(widget4);
        this.statsTable.row();
        this.anim = new AnimationWidget(id, 0.02631579f);
        switch (rank) {
            case 1:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-e"));
                break;
            case 2:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-d"));
                break;
            case 3:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-c"));
                break;
            case 4:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-b"));
                break;
            case 5:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-a"));
                break;
            case 6:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-s"));
                break;
        }
        if (dob.getMinute() < 10) {
            minutes = "0" + dob.getMinute();
        } else {
            minutes = new StringBuilder().append(dob.getMinute()).toString();
        }
        if (dob.getHour() == 0) {
            hours = "12";
        } else if (dob.getHour() < 10) {
            hours = "0" + dob.getHour();
        } else {
            hours = new StringBuilder().append(dob.getHour()).toString();
        }
        this.linkmonDOBText.setText(String.valueOf(dob.getDay()) + "/" + dob.getMonth() + "/" + dob.getYear() + "  " + hours + ":" + minutes);
        this.linkmonTable.add(this.anim).colspan(2).pad(5.0f);
        this.linkmonTable.row();
        this.linkmonTable.add(this.rankLabel).expandX().align(16);
        this.linkmonTable.add(this.linkmonRank).expandX().align(8);
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerStats
    public void getPlayerStats(String name, int gold) {
        this.playerNameText.setText(name);
        this.playerGoldText.setText(new StringBuilder().append(gold).toString());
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
        this.eManager.removeModelListener(this);
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 2:
                this.pBarHunger.update(event.value);
                break;
            case 4:
                this.pBarHappy.update(event.value);
                break;
        }
    }
}
