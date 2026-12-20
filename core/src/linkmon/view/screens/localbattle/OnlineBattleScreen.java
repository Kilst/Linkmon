package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.OnlineBattleController;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.IPlayerItems;
import com.linkmon.view.screens.interfaces.MyScreen;
import com.linkmon.view.screens.widgets.ExpandingTextWidget;
import com.linkmon.view.screens.widgets.LocalMessageBox;
import com.linkmon.view.screens.widgets.MoveTable;
import com.linkmon.view.screens.widgets.MyProgressBar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OnlineBattleScreen implements Screen, MyScreen, ILocalBattle, IPlayerItems, ModelListener {
    private Button attackBack;
    private Button attackButton;
    private Table attackContainer;
    private Table container;
    private Button defendButton;
    private EventManager eManager;
    private Button itemBack;
    private List<BattleItemTable> itemButtons;
    private Table itemContainer;
    private Button itemsButton;
    private Table menuContainer;
    private Table move1Container;
    private Table move2Container;
    private Table move3Container;
    OnlineBattleController onlineBattleController;
    MyProgressBar opp1BarHealth;
    int opp1Energy;
    int opp1Health;
    MyProgressBar opp2BarEnergy;
    MyProgressBar p1BarHealth;
    int p1Energy;
    int p1Health;
    MyProgressBar p2BarEnergy;
    PlayerController playerController;
    private Skin skin;
    private Skin skin2;
    private Table statsContainerOpponent;
    private Table statsContainerPlayer;
    private Group uiGroup;
    private ExpandingTextWidget winMessage;
    private boolean battleEnded = false;
    private boolean playing = false;
    long time = 0;

    public OnlineBattleScreen(Group group, EventManager eManager, OnlineBattleController onlineBattleController, PlayerController playerController) {
        this.playerController = playerController;
        this.onlineBattleController = onlineBattleController;
        this.uiGroup = group;
        this.eManager = eManager;
        eManager.addModelListener(this);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.menuContainer = new Table();
        this.menuContainer.setBackground(this.skin2.getDrawable("battleMenu"));
        this.attackContainer = new Table();
        this.attackContainer.setBackground(this.skin2.getDrawable("attackMenu"));
        this.attackContainer.setSize(this.skin2.getDrawable("attackMenu").getMinWidth(), this.skin2.getDrawable("attackMenu").getMinHeight());
        this.attackContainer.setPosition(0.0f, 0.0f);
        this.attackContainer.setVisible(false);
        this.itemContainer = new Table();
        this.itemContainer.setBackground(this.skin2.getDrawable("itemMenu"));
        this.itemContainer.setSize(this.skin2.getDrawable("itemMenu").getMinWidth(), this.skin2.getDrawable("itemMenu").getMinHeight());
        this.itemContainer.setPosition(1280.0f - this.skin2.getDrawable("itemMenu").getMinWidth(), 0.0f);
        this.itemContainer.setVisible(false);
        this.itemButtons = new ArrayList();
        this.statsContainerPlayer = new Table();
        this.statsContainerPlayer.setBackground(this.skin2.getDrawable("playerStatsContainer"));
        this.statsContainerOpponent = new Table();
        this.statsContainerOpponent.setBackground(this.skin2.getDrawable("playerStatsContainer"));
        this.attackButton = new ImageButton(this.skin2.getDrawable("battleButtonAttack"));
        this.defendButton = new ImageButton(this.skin2.getDrawable("battleButtonDefend"));
        this.itemsButton = new ImageButton(this.skin2.getDrawable("battleButtonItem"));
        this.attackBack = new ImageButton(this.skin2.getDrawable("newBackButton"));
        this.itemBack = new ImageButton(this.skin2.getDrawable("newBackButton"));
        this.opp1BarHealth = new MyProgressBar(this.skin2, this.opp1Health, this.opp1Health);
        this.opp1BarHealth.update(this.opp1Health);
        this.opp2BarEnergy = new MyProgressBar(this.skin2, this.opp1Energy, 50);
        this.opp2BarEnergy.update(this.opp1Energy);
        this.p1BarHealth = new MyProgressBar(this.skin2, this.p1Health, this.p1Health);
        this.p1BarHealth.update(this.p1Health);
        this.p2BarEnergy = new MyProgressBar(this.skin2, this.p1Energy, 50);
        this.p2BarEnergy.update(this.p1Energy);
        onlineBattleController.getMoves(this);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        Label playerName = new Label("Name: ", labelStyle);
        Label playerHp = new Label("HP: ", labelStyle);
        Label playerEnergy = new Label("Energy: ", labelStyle);
        Label opponentName = new Label("Name: ", labelStyle);
        Label opponentHp = new Label("HP: ", labelStyle);
        Label opponentEnergy = new Label("Energy: ", labelStyle);
        this.statsContainerPlayer.add(playerName).colspan(2);
        this.statsContainerPlayer.row();
        this.statsContainerPlayer.add(playerHp).padTop(-20.0f);
        this.statsContainerPlayer.add(this.p1BarHealth).size(200.0f, 20.0f).padTop(-20.0f);
        this.statsContainerPlayer.row();
        this.statsContainerPlayer.add(playerEnergy).padTop(-20.0f);
        this.statsContainerPlayer.add(this.p2BarEnergy).size(200.0f, 20.0f).padTop(-20.0f);
        this.statsContainerOpponent.add(opponentName).colspan(2);
        this.statsContainerOpponent.row();
        this.statsContainerOpponent.add(opponentHp).padTop(-20.0f);
        this.statsContainerOpponent.add(this.opp1BarHealth).size(200.0f, 20.0f).padTop(-20.0f);
        this.statsContainerOpponent.row();
        this.statsContainerOpponent.add(opponentEnergy).padTop(-20.0f);
        this.statsContainerOpponent.add(this.opp2BarEnergy).size(200.0f, 20.0f).padTop(-20.0f);
        this.menuContainer.add(this.attackButton).expand();
        this.menuContainer.add(this.defendButton).expand();
        this.menuContainer.add(this.itemsButton).expand();
        this.container.add(this.statsContainerPlayer).expand().align(10);
        this.container.add(this.statsContainerOpponent).expand().align(18);
        this.container.row();
        this.container.add(this.menuContainer).expand().align(4).colspan(2);
        this.itemContainer.add(this.itemBack).expand().align(20);
        addListeners();
        BattleIntroWidget intro = new BattleIntroWidget(this.uiGroup, onlineBattleController.getPlayerId(), onlineBattleController.getOpponentId());
        this.uiGroup.addActor(intro);
    }

    private void addListeners() {
        this.attackButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineBattleScreen.this.menuContainer.setVisible(false);
                OnlineBattleScreen.this.attackContainer.setVisible(true);
            }
        });
        this.defendButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineBattleScreen.this.eManager.notify(new ScreenEvent(102, 4));
                OnlineBattleScreen.this.playing = true;
                OnlineBattleScreen.this.menuContainer.setVisible(false);
                OnlineBattleScreen.this.attackContainer.setVisible(false);
            }
        });
        this.itemsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineBattleScreen.this.menuContainer.setVisible(false);
                OnlineBattleScreen.this.itemContainer.setVisible(true);
            }
        });
        this.move1Container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (OnlineBattleScreen.this.onlineBattleController.setMove(1)) {
                    OnlineBattleScreen.this.eManager.notify(new ScreenEvent(102, 1));
                    OnlineBattleScreen.this.playing = true;
                    OnlineBattleScreen.this.menuContainer.setVisible(false);
                    OnlineBattleScreen.this.attackContainer.setVisible(false);
                    return;
                }
                new LocalMessageBox("Energy Error", "Not enough energy!", OnlineBattleScreen.this.uiGroup);
            }
        });
        this.move2Container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (OnlineBattleScreen.this.onlineBattleController.setMove(2)) {
                    OnlineBattleScreen.this.eManager.notify(new ScreenEvent(102, 2));
                    OnlineBattleScreen.this.playing = true;
                    OnlineBattleScreen.this.menuContainer.setVisible(false);
                    OnlineBattleScreen.this.attackContainer.setVisible(false);
                    return;
                }
                new LocalMessageBox("Energy Error", "Not enough energy!", OnlineBattleScreen.this.uiGroup);
            }
        });
        this.move3Container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (OnlineBattleScreen.this.onlineBattleController.setMove(3)) {
                    OnlineBattleScreen.this.eManager.notify(new ScreenEvent(102, 3));
                    OnlineBattleScreen.this.playing = true;
                    OnlineBattleScreen.this.menuContainer.setVisible(false);
                    OnlineBattleScreen.this.attackContainer.setVisible(false);
                    return;
                }
                new LocalMessageBox("Energy Error", "Not enough energy!", OnlineBattleScreen.this.uiGroup);
            }
        });
        this.attackBack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineBattleScreen.this.menuContainer.setVisible(true);
                OnlineBattleScreen.this.attackContainer.setVisible(false);
            }
        });
        this.itemBack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.OnlineBattleScreen.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                OnlineBattleScreen.this.menuContainer.setVisible(true);
                OnlineBattleScreen.this.itemContainer.setVisible(false);
            }
        });
        for (BattleItemTable table : this.itemButtons) {
            table.addClickListener(this.attackContainer, this.itemContainer, this.onlineBattleController, this);
        }
    }

    @Override // com.linkmon.view.screens.localbattle.ILocalBattle
    public void getMoves(String move1Name, int move1Power, int move1Energy, int move1Id, int type1, String effect1, String move2Name, int move2Power, int move2Energy, int move2Id, int type2, String effect2, String move3Name, int move3Power, int move3Energy, int move3Id, int type3, String effect3) {
        this.move1Container = new MoveTable(this.skin2, move1Id, move1Name, move1Power, move1Energy, type1, effect1, null, null, false);
        this.move1Container.setTouchable(Touchable.enabled);
        this.move2Container = new MoveTable(this.skin2, move2Id, move2Name, move2Power, move2Energy, type2, effect2, null, null, false);
        this.move2Container.setTouchable(Touchable.enabled);
        this.move3Container = new MoveTable(this.skin2, move3Id, move3Name, move3Power, move3Energy, type3, effect3, null, null, false);
        this.move3Container.setTouchable(Touchable.enabled);
        this.attackContainer.add(this.move1Container).expand().padTop(40.0f).width(492.0f).height(120.0f);
        this.attackContainer.row();
        this.attackContainer.add(this.move2Container).expand().width(492.0f).height(120.0f);
        this.attackContainer.row();
        this.attackContainer.add(this.move3Container).expand().width(492.0f).height(120.0f);
        this.attackContainer.row();
        this.attackContainer.add(this.attackBack).expand().align(12);
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerItems
    public void addPlayerItem(int id, String name, int quantity, int price, int type, String itemText) {
        BattleItemTable table = new BattleItemTable(this.skin2, name, quantity, itemText);
        table.setId(id);
        table.setBackground(this.skin2.getDrawable("attackMenuButton"));
        table.setSize(this.skin2.getDrawable("attackMenuButton").getMinWidth(), this.skin2.getDrawable("attackMenuButton").getMinHeight());
        table.setTouchable(Touchable.enabled);
        this.itemButtons.add(table);
        this.itemContainer.add(table);
        this.itemContainer.row();
    }

    @Override // com.linkmon.view.screens.localbattle.ILocalBattle
    public void updateHealths(int p1, int opp1) {
        this.opp1Health = opp1;
        this.p1Health = p1;
        if (this.opp1BarHealth != null) {
            this.opp1BarHealth.update(this.opp1Health);
            this.p1BarHealth.update(this.p1Health);
        }
    }

    @Override // com.linkmon.view.screens.localbattle.ILocalBattle
    public void updateEnergy(int energy, int energy2) {
        this.p1Energy = energy;
        this.opp1Energy = energy2;
        if (this.p2BarEnergy != null) {
            this.p2BarEnergy.update(this.p1Energy);
            this.opp2BarEnergy.update(this.opp1Energy);
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BATTLE_MUSIC));
        this.uiGroup.addActor(this.container);
        this.uiGroup.addActor(this.attackContainer);
        this.uiGroup.addActor(this.itemContainer);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.battleEnded) {
            if (System.currentTimeMillis() - this.time > 5000) {
                this.battleEnded = false;
                new BattleRewardsMessageBox(this.uiGroup, this.skin2, this.eManager, this.onlineBattleController, this.playerController);
            }
            this.attackButton.setVisible(false);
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
        this.container.remove();
        this.attackContainer.remove();
        this.itemContainer.remove();
        if (this.winMessage != null) {
            this.winMessage.remove();
        }
        if (this.onlineBattleController.getPlayerId() != this.onlineBattleController.getOpponentId()) {
            AnimationTextureManager.unLoadLinkmonAnimation(this.onlineBattleController.getOpponentId());
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 5:
                break;
            case 41:
                if (this.menuContainer != null) {
                    this.menuContainer.setVisible(false);
                    if (this.winMessage == null) {
                        if (event.value == 0) {
                            this.winMessage = new ExpandingTextWidget(this.skin2.getDrawable("winImage"));
                        } else {
                            this.winMessage = new ExpandingTextWidget(this.skin2.getDrawable("loseImage"));
                        }
                        this.winMessage.setPosition(640.0f - (this.winMessage.getWidth() / 2.0f), 360.0f - (this.winMessage.getHeight() / 2.0f));
                        this.uiGroup.addActor(this.winMessage);
                        this.battleEnded = true;
                        this.time = System.currentTimeMillis();
                        return;
                    }
                    return;
                }
                return;
            case 42:
                this.playing = false;
                return;
            case 43:
                if (this.menuContainer != null) {
                    this.menuContainer.setVisible(true);
                }
                break;
            case 44:
            default:
                return;
        }
        this.playing = false;
    }

    public void setPlaying(boolean b) {
        this.playing = b;
    }
}
