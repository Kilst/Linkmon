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
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.LocalMessageBox;
import com.linkmon.view.screens.widgets.StatWidget;

/* JADX INFO: loaded from: classes.dex */
public class TrainWindow extends BaseMenuScreen implements Screen, ILinkmonStats {
    private ImageButton addButtonAttack;
    private ImageButton addButtonDefense;
    private ImageButton addButtonHealth;
    private ImageButton addButtonSpeed;
    private int addedAttack;
    private int addedDefense;
    private int addedHealth;
    private int addedSpeed;
    private AnimationWidget anim;
    private ImageButton applyButton;
    public Label attack;
    private ImageButton backButton;
    public Label defense;
    private EventManager eManager;
    public Label health;
    private Image linkmonRank;
    private Table linkmonTable;
    private ImageButton minusButtonAttack;
    private ImageButton minusButtonDefense;
    private ImageButton minusButtonHealth;
    private ImageButton minusButtonSpeed;
    private PlayerController playerController;
    private Table pointsLeftTable;
    private Image rankLabel;
    Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    Skin skin2 = new Skin();
    public Label speed;
    private int statPoints;
    private Label statPointsLabel;
    private Table statsTable;
    Table tableLeft;
    Table tableRight;
    private Group uiGroup;
    private StatWidget widgetAttack;
    private StatWidget widgetDefense;
    private StatWidget widgetHealth;
    private StatWidget widgetSpeed;

    public TrainWindow(Group group, EventManager eManager, PlayerController playerController) {
        this.statPoints = 0;
        this.eManager = eManager;
        this.uiGroup = group;
        this.playerController = playerController;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        Label.LabelStyle labelStyle1 = new Label.LabelStyle();
        labelStyle1.font = ResourceLoader.getSampleFont("large");
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = this.skin.getFont("default-font");
        this.addedHealth = 0;
        this.addedAttack = 0;
        this.addedDefense = 0;
        this.addedSpeed = 0;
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
        ImageButton.ImageButtonStyle applyButtonStyle = new ImageButton.ImageButtonStyle();
        applyButtonStyle.up = this.skin2.getDrawable("applyButtonGreen");
        applyButtonStyle.down = this.skin2.getDrawable("applyButtonRed");
        this.applyButton = new ImageButton(applyButtonStyle);
        this.applyButton.setVisible(false);
        this.statsTable = new Table();
        this.statsTable.setSize(640.0f, 480.0f);
        this.statsTable.setPosition(106.0f, 180.0f);
        this.rankLabel = new Image(this.skin2.getDrawable("rankLabel"));
        this.linkmonRank = new Image(this.skin2.getDrawable("rank-s"));
        Table linkmonStatsTable = new Table();
        linkmonStatsTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("bigContainerBlue.png", Texture.class)).getDrawable());
        this.linkmonTable = new Table();
        this.statPoints = playerController.getTrainingPoints();
        Label statsLeft = new Label("Points Left:", labelStyle);
        this.statPointsLabel = new Label(new StringBuilder().append(this.statPoints).toString(), labelStyle1);
        this.pointsLeftTable = new Table();
        this.pointsLeftTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("bigContainerBlue.png", Texture.class)).getDrawable());
        this.pointsLeftTable.add(statsLeft);
        this.pointsLeftTable.row();
        this.pointsLeftTable.add(this.statPointsLabel);
        Image heading = new Image(this.skin2.getDrawable("trainTitle"));
        this.addButtonHealth = new ImageButton(this.skin2.getDrawable("plusButton"));
        this.addButtonAttack = new ImageButton(this.skin2.getDrawable("plusButton"));
        this.addButtonDefense = new ImageButton(this.skin2.getDrawable("plusButton"));
        this.addButtonSpeed = new ImageButton(this.skin2.getDrawable("plusButton"));
        statPointCheck();
        this.minusButtonHealth = new ImageButton(this.skin2.getDrawable("minusButton"));
        this.minusButtonHealth.setVisible(false);
        this.minusButtonAttack = new ImageButton(this.skin2.getDrawable("minusButton"));
        this.minusButtonAttack.setVisible(false);
        this.minusButtonDefense = new ImageButton(this.skin2.getDrawable("minusButton"));
        this.minusButtonDefense.setVisible(false);
        this.minusButtonSpeed = new ImageButton(this.skin2.getDrawable("minusButton"));
        this.minusButtonSpeed.setVisible(false);
        this.topTable.add(heading).expand().align(8);
        linkmonStatsTable.add(this.statsTable).align(8);
        linkmonStatsTable.add(this.linkmonTable).expand();
        linkmonStatsTable.row();
        this.middleTable.add(linkmonStatsTable).expand().pad(20.0f);
        this.middleTable.add(this.pointsLeftTable).expandY().pad(20.0f);
        this.bottomTable.add(this.backButton).align(8).expandX();
        this.bottomTable.add(this.applyButton).align(16).expandX();
        this.container.add(this.topTable).size(1280.0f, 110.0f);
        this.container.row();
        this.container.add(this.middleTable).size(1280.0f, 500.0f);
        this.container.row();
        this.container.add(this.bottomTable).size(1280.0f, 110.0f);
        eManager.notify(new ScreenEvent(2, this));
        addListeners();
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.applyButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.playerController.removeTrainingPoints(TrainWindow.this.addedHealth + TrainWindow.this.addedAttack + TrainWindow.this.addedDefense + TrainWindow.this.addedSpeed);
                TrainWindow.this.playerController.updateLinkmonStats(TrainWindow.this.addedHealth * 10, TrainWindow.this.addedAttack, TrainWindow.this.addedDefense, TrainWindow.this.addedSpeed);
                TrainWindow.this.statPoints = TrainWindow.this.playerController.getTrainingPoints();
                TrainWindow.this.addedHealth = 0;
                TrainWindow.this.addedAttack = 0;
                TrainWindow.this.addedDefense = 0;
                TrainWindow.this.addedSpeed = 0;
                TrainWindow.this.minusButtonHealth.setVisible(false);
                TrainWindow.this.minusButtonAttack.setVisible(false);
                TrainWindow.this.minusButtonDefense.setVisible(false);
                TrainWindow.this.minusButtonSpeed.setVisible(false);
                TrainWindow.this.statPointCheck();
                TrainWindow.this.eManager.notify(new ScreenEvent(2, TrainWindow.this));
                new LocalMessageBox("Stats Updated", "Applied the stat changes!", TrainWindow.this.uiGroup);
            }
        });
        this.addButtonHealth.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.minusButtonHealth.setVisible(true);
                TrainWindow.this.addedHealth++;
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetHealth.setStat(TrainWindow.this.addedHealth * 10);
                if ((TrainWindow.this.addedHealth * 10) + TrainWindow.this.widgetHealth.getStat() == 1000) {
                    TrainWindow.this.addButtonHealth.setVisible(false);
                    TrainWindow.this.widgetHealth.setStat((TrainWindow.this.addedHealth * 10) - 1);
                }
            }
        });
        this.addButtonAttack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.minusButtonAttack.setVisible(true);
                TrainWindow.this.addedAttack++;
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetAttack.setStat(TrainWindow.this.addedAttack);
                if (TrainWindow.this.addedAttack + TrainWindow.this.widgetAttack.getStat() == 99) {
                    TrainWindow.this.addButtonAttack.setVisible(false);
                }
            }
        });
        this.addButtonDefense.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.minusButtonDefense.setVisible(true);
                TrainWindow.this.addedDefense++;
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetDefense.setStat(TrainWindow.this.addedDefense);
                if (TrainWindow.this.addedDefense + TrainWindow.this.widgetDefense.getStat() == 99) {
                    TrainWindow.this.addButtonDefense.setVisible(false);
                }
            }
        });
        this.addButtonSpeed.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.minusButtonSpeed.setVisible(true);
                TrainWindow.this.addedSpeed++;
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetSpeed.setStat(TrainWindow.this.addedSpeed);
                if (TrainWindow.this.addedSpeed + TrainWindow.this.widgetSpeed.getStat() == 99) {
                    TrainWindow.this.addButtonSpeed.setVisible(false);
                }
            }
        });
        this.minusButtonHealth.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.addedHealth--;
                if (TrainWindow.this.addedHealth == 0) {
                    TrainWindow.this.minusButtonHealth.setVisible(false);
                }
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetHealth.setStat(TrainWindow.this.addedHealth * 10);
            }
        });
        this.minusButtonAttack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.addedAttack--;
                if (TrainWindow.this.addedAttack == 0) {
                    TrainWindow.this.minusButtonAttack.setVisible(false);
                }
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetAttack.setStat(TrainWindow.this.addedAttack);
            }
        });
        this.minusButtonDefense.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.9
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.addedDefense--;
                if (TrainWindow.this.addedDefense == 0) {
                    TrainWindow.this.minusButtonDefense.setVisible(false);
                }
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetDefense.setStat(TrainWindow.this.addedDefense);
            }
        });
        this.minusButtonSpeed.addListener(new ClickListener() { // from class: com.linkmon.view.screens.TrainWindow.10
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                TrainWindow.this.addedSpeed--;
                if (TrainWindow.this.addedSpeed == 0) {
                    TrainWindow.this.minusButtonSpeed.setVisible(false);
                }
                TrainWindow.this.statPointCheck();
                TrainWindow.this.widgetSpeed.setStat(TrainWindow.this.addedSpeed);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statPointCheck() {
        int total = this.addedHealth + this.addedAttack + this.addedDefense + this.addedSpeed;
        if (this.statPoints - total == 0) {
            this.addButtonHealth.setVisible(false);
            this.addButtonAttack.setVisible(false);
            this.addButtonDefense.setVisible(false);
            this.addButtonSpeed.setVisible(false);
        } else {
            this.addButtonHealth.setVisible(true);
            this.addButtonAttack.setVisible(true);
            this.addButtonDefense.setVisible(true);
            this.addButtonSpeed.setVisible(true);
        }
        if (total > 0) {
            this.applyButton.setVisible(true);
        } else {
            this.applyButton.setVisible(false);
        }
        this.statPointsLabel.setText(new StringBuilder().append(this.statPoints - total).toString());
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.container);
        if (this.playerController.checkHelpFlag(4)) {
            this.playerController.updateHelpFlag(4);
            this.eManager.notify(new MessageEvent(5, 6));
        }
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonStats
    public void getLinkmonStats(int id, int health, int attack, int defense, int speed, int careMistakes, BirthDate dob, int rank) {
        this.linkmonTable.clear();
        this.statsTable.clear();
        this.widgetHealth = new StatWidget(this.skin, this.skin2, health, 999, 0);
        this.statsTable.add(this.widgetHealth);
        this.statsTable.add(this.minusButtonHealth).size(80.0f);
        this.statsTable.add(this.addButtonHealth).size(80.0f);
        this.statsTable.row();
        this.widgetAttack = new StatWidget(this.skin, this.skin2, attack, 99, 1);
        this.statsTable.add(this.widgetAttack);
        this.statsTable.add(this.minusButtonAttack).size(80.0f);
        this.statsTable.add(this.addButtonAttack).size(80.0f);
        this.statsTable.row();
        this.widgetDefense = new StatWidget(this.skin, this.skin2, defense, 99, 2);
        this.statsTable.add(this.widgetDefense);
        this.statsTable.add(this.minusButtonDefense).size(80.0f);
        this.statsTable.add(this.addButtonDefense).size(80.0f);
        this.statsTable.row();
        this.widgetSpeed = new StatWidget(this.skin, this.skin2, speed, 99, 3);
        this.statsTable.add(this.widgetSpeed);
        this.statsTable.add(this.minusButtonSpeed).size(80.0f);
        this.statsTable.add(this.addButtonSpeed).size(80.0f);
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
        this.linkmonTable.add(this.anim).colspan(2).pad(5.0f);
        this.linkmonTable.row();
        this.linkmonTable.add(this.rankLabel).expandX().align(16);
        this.linkmonTable.add(this.linkmonRank).expandX().align(8);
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
