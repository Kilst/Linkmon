package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.network.NetworkEvent;
import com.linkmon.eventmanager.network.NetworkListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.battles.BattleLinkmon;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.interfaces.INetworkScreen;
import com.linkmon.view.screens.interfaces.IOnlineScreen;
import com.linkmon.view.screens.interfaces.IPlayableLinkmons;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.LocalMessageBox;

/* JADX INFO: loaded from: classes.dex */
public class OnlineScreen implements Screen, IPlayableLinkmons, INetworkScreen, IOnlineScreen, NetworkListener, ILinkmonStats {
    AnimationWidget anim;
    private Button backButton;
    private TextButton connectButton;
    private Table container;
    private TextButton current;
    private EventManager eManager;
    private TextButton giftButton;
    private Table leftTable;
    Table linkmonTable;
    PlayerController playerController;
    Table playerTable;
    private Table rightTable;
    private Table searchingTable;
    private Label serverWelcome;
    private Skin skin;
    Skin skin2;
    private TextButton slot1;
    private TextButton slot2;
    private TextButton slot3;
    private Table table;
    private Group uiGroup;
    private String welcomeString;
    private int slot = -1;
    OnlineScreen screen = this;

    public OnlineScreen(Group group, EventManager eManager, PlayerController playerController) {
        eManager.addNetworkListener(this);
        this.uiGroup = group;
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.eManager = eManager;
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.playerController = playerController;
        TextButton.TextButtonStyle buttonStyle1 = new TextButton.TextButtonStyle();
        buttonStyle1.down = this.skin2.getDrawable("blankButtonRed");
        buttonStyle1.up = this.skin2.getDrawable("blankButton");
        buttonStyle1.font = ResourceLoader.getLutFont("large");
        this.container = new Table(this.skin);
        this.container.setSize(1280.0f, 720.0f);
        this.container.setBackground(this.skin.getDrawable("default-rect"));
        this.table = new Table(this.skin);
        this.leftTable = new Table();
        this.rightTable = new Table();
        this.table.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.leftTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.rightTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.serverWelcome = new Label(HelpText.MINIGAME_HELP, this.skin);
        this.table.add(this.serverWelcome).colspan(2);
        this.table.row();
        this.connectButton = new TextButton("Battle", buttonStyle1);
        this.giftButton = new TextButton("Gift", buttonStyle1);
        this.leftTable.add(this.connectButton).expand();
        this.leftTable.row();
        this.leftTable.add(this.giftButton).expand();
        this.table.add(this.leftTable).expand().fill().pad(15.0f);
        this.table.add(this.rightTable).expand().fill().pad(15.0f);
        this.table.row();
        this.backButton = new Button(this.skin2.getDrawable("backButtonRed"));
        this.table.add(this.backButton).colspan(2).align(20);
        this.playerTable = new Table();
        this.playerTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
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
        this.rightTable.add(this.playerTable).expand().fill();
        this.container.add(this.table).size(1280.0f, 720.0f);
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
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonStats
    public void getLinkmonStats(int id, int health, int attack, int defense, int speed, int careMistakes, BirthDate dob, int rank) {
        this.linkmonTable.clear();
        this.anim = new AnimationWidget(id, 0.02631579f);
        this.linkmonTable.add(this.anim).expand();
    }

    private void addListeners() {
        this.current.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineScreen.this.linkmonTable.clear();
                OnlineScreen.this.slot = 3;
                OnlineScreen.this.slot1.setChecked(false);
                OnlineScreen.this.slot2.setChecked(false);
                OnlineScreen.this.slot3.setChecked(false);
                OnlineScreen.this.current.setChecked(true);
                OnlineScreen.this.playerController.getLinkmonStats(OnlineScreen.this.screen);
            }
        });
        this.slot1.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (OnlineScreen.this.playerController.getCryoStats(OnlineScreen.this.screen, 0)) {
                    OnlineScreen.this.slot = 0;
                    OnlineScreen.this.current.setChecked(false);
                    OnlineScreen.this.slot2.setChecked(false);
                    OnlineScreen.this.slot3.setChecked(false);
                    OnlineScreen.this.slot1.setChecked(true);
                    return;
                }
                OnlineScreen.this.slot1.setChecked(false);
            }
        });
        this.slot2.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (OnlineScreen.this.playerController.getCryoStats(OnlineScreen.this.screen, 1)) {
                    OnlineScreen.this.slot = 1;
                    OnlineScreen.this.current.setChecked(false);
                    OnlineScreen.this.slot1.setChecked(false);
                    OnlineScreen.this.slot3.setChecked(false);
                    OnlineScreen.this.slot2.setChecked(true);
                    return;
                }
                OnlineScreen.this.slot2.setChecked(false);
            }
        });
        this.slot3.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (OnlineScreen.this.playerController.getCryoStats(OnlineScreen.this.screen, 2)) {
                    OnlineScreen.this.slot = 2;
                    OnlineScreen.this.current.setChecked(false);
                    OnlineScreen.this.slot1.setChecked(false);
                    OnlineScreen.this.slot2.setChecked(false);
                    OnlineScreen.this.slot3.setChecked(true);
                    return;
                }
                OnlineScreen.this.slot3.setChecked(false);
            }
        });
        this.giftButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineScreen.this.eManager.notify(new ScreenEvent(104));
            }
        });
        this.connectButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineScreen.this.showSearch();
                OnlineScreen.this.eManager.notify(new ScreenEvent(101, OnlineScreen.this.slot));
            }
        });
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                new LocalMessageBox(true, "Disconnect", "Disconnect from the server?", OnlineScreen.this.uiGroup) { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.7.1
                    @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                    public void onOkay() {
                        OnlineScreen.this.eManager.notify(new ScreenEvent(103));
                    }
                };
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        if (ResourceLoader.assetManager.update()) {
            this.playerController.getLinkmonStats(this.screen);
            this.uiGroup.addActor(this.container);
            this.uiGroup.toFront();
            addListeners();
            this.eManager.notify(new ScreenEvent(106, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSearch() {
        this.searchingTable = new Table();
        this.searchingTable.setSize(1280.0f, 720.0f);
        this.searchingTable.setBackground(this.skin.getDrawable("default-rect"));
        Label searching = new Label("Searching", this.skin);
        AnimationWidget load = new AnimationWidget(Gdx.files.internal("Animations/Loading/loading.pack"), 0.5f);
        Button cancelButton = new Button(this.skin2.getDrawable("backButton"));
        cancelButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineScreen.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineScreen.this.searchingTable.remove();
                OnlineScreen.this.eManager.notify(new ScreenEvent(105));
            }
        });
        this.searchingTable.add(searching).expand();
        this.searchingTable.row();
        this.searchingTable.add(load).expand().align(4);
        this.searchingTable.row();
        this.searchingTable.add(cancelButton).expand().align(4);
        this.uiGroup.addActor(this.searchingTable);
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
        try {
            this.searchingTable.remove();
        } catch (Exception e) {
        }
        this.container.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayableLinkmons
    public void updatePlayableLinkmons(BattleLinkmon linkmon1, BattleLinkmon linkmon2) {
    }

    @Override // com.linkmon.view.screens.interfaces.INetworkScreen
    public void setServerWelcome(String welcomeMessage) {
        this.welcomeString = welcomeMessage;
        this.serverWelcome.setText(this.welcomeString);
        Gdx.app.log("OnlineScreen", "Got Server Welcome: " + this.welcomeString);
    }

    @Override // com.linkmon.eventmanager.network.NetworkListener
    public boolean onNotify(NetworkEvent event) {
        return false;
    }
}
