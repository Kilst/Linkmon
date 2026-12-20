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
import com.linkmon.controller.LocalBattleController;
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
public class LocalBattleScreen implements Screen, MyScreen, ILocalBattle, IPlayerItems, ModelListener {
    private Button attackBack;
    private Table attackContainer;
    private Table container;
    private EventManager eManager;
    private Button itemBack;
    private List<BattleItemTable> itemButtons;
    private Table itemContainer;
    LocalBattleController localBattleController;
    private Table menuContainer;
    private Button move1Button;
    private Table move1Container;
    private Button move2Button;
    private Table move2Container;
    private Button move3Button;
    private Table move3Container;
    MyProgressBar opp1Bar;
    int opp1Energy;
    int opp1Health;
    MyProgressBar opp2Bar;
    MyProgressBar opp3Bar;
    MyProgressBar p1Bar;
    int p1Energy;
    int p1Health;
    MyProgressBar p2Bar;
    MyProgressBar p3Bar;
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

    public LocalBattleScreen(Group group, EventManager eManager, LocalBattleController localBattleController, PlayerController playerController) {
        this.playerController = playerController;
        this.localBattleController = localBattleController;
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
        this.move1Button = new ImageButton(this.skin2.getDrawable("battleButtonAttack"));
        this.move2Button = new ImageButton(this.skin2.getDrawable("battleButtonDefend"));
        this.move3Button = new ImageButton(this.skin2.getDrawable("battleButtonItem"));
        this.attackBack = new ImageButton(this.skin2.getDrawable("newBackButton"));
        this.itemBack = new ImageButton(this.skin2.getDrawable("newBackButton"));
        eManager.notify(new ScreenEvent(45, this));
        this.opp1Bar = new MyProgressBar(this.skin2, this.opp1Health, this.opp1Health);
        this.opp1Bar.update(this.opp1Health);
        this.opp2Bar = new MyProgressBar(this.skin2, this.opp1Energy, 50);
        this.opp2Bar.update(this.opp1Energy);
        this.p1Bar = new MyProgressBar(this.skin2, this.p1Health, this.p1Health);
        this.p1Bar.update(this.p1Health);
        this.p2Bar = new MyProgressBar(this.skin2, this.p1Energy, 50);
        this.p2Bar.update(this.p1Energy);
        localBattleController.getMoves(this);
        localBattleController.getItems(this);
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
        this.statsContainerPlayer.add(this.p1Bar).size(200.0f, 20.0f).padTop(-20.0f);
        this.statsContainerPlayer.row();
        this.statsContainerPlayer.add(playerEnergy).padTop(-20.0f);
        this.statsContainerPlayer.add(this.p2Bar).size(200.0f, 20.0f).padTop(-20.0f);
        this.statsContainerOpponent.add(opponentName).colspan(2);
        this.statsContainerOpponent.row();
        this.statsContainerOpponent.add(opponentHp).padTop(-20.0f);
        this.statsContainerOpponent.add(this.opp1Bar).size(200.0f, 20.0f).padTop(-20.0f);
        this.statsContainerOpponent.row();
        this.statsContainerOpponent.add(opponentEnergy).padTop(-20.0f);
        this.statsContainerOpponent.add(this.opp2Bar).size(200.0f, 20.0f).padTop(-20.0f);
        this.menuContainer.add(this.move1Button).expand();
        this.menuContainer.add(this.move2Button).expand();
        this.menuContainer.add(this.move3Button).expand();
        this.container.add(this.statsContainerPlayer).expand().align(10);
        this.container.add(this.statsContainerOpponent).expand().align(18);
        this.container.row();
        this.container.add(this.menuContainer).expand().align(4).colspan(2);
        this.itemContainer.add(this.itemBack).expand().align(20);
        addListeners();
        BattleIntroWidget intro = new BattleIntroWidget(this.uiGroup, localBattleController.getPlayerId(), localBattleController.getOpponentId());
        this.uiGroup.addActor(intro);
    }

    private void addListeners() {
        this.move1Button.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalBattleScreen.this.menuContainer.setVisible(false);
                LocalBattleScreen.this.attackContainer.setVisible(true);
            }
        });
        this.move2Button.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalBattleScreen.this.localBattleController.setMove(4);
                LocalBattleScreen.this.playing = true;
                LocalBattleScreen.this.menuContainer.setVisible(false);
                LocalBattleScreen.this.eManager.notify(new ScreenEvent(43));
            }
        });
        this.move3Button.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalBattleScreen.this.menuContainer.setVisible(false);
                LocalBattleScreen.this.itemContainer.setVisible(true);
            }
        });
        this.move1Container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (LocalBattleScreen.this.localBattleController.setMove(1)) {
                    LocalBattleScreen.this.playing = true;
                    LocalBattleScreen.this.menuContainer.setVisible(false);
                    LocalBattleScreen.this.eManager.notify(new ScreenEvent(43));
                    LocalBattleScreen.this.attackContainer.setVisible(false);
                    return;
                }
                new LocalMessageBox("Energy Error", "Not enough energy!", LocalBattleScreen.this.uiGroup);
            }
        });
        this.move2Container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (LocalBattleScreen.this.localBattleController.setMove(2)) {
                    LocalBattleScreen.this.playing = true;
                    LocalBattleScreen.this.menuContainer.setVisible(false);
                    LocalBattleScreen.this.eManager.notify(new ScreenEvent(43));
                    LocalBattleScreen.this.attackContainer.setVisible(false);
                    return;
                }
                new LocalMessageBox("Energy Error", "Not enough energy!", LocalBattleScreen.this.uiGroup);
            }
        });
        this.move3Container.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (LocalBattleScreen.this.localBattleController.setMove(3)) {
                    LocalBattleScreen.this.playing = true;
                    LocalBattleScreen.this.menuContainer.setVisible(false);
                    LocalBattleScreen.this.attackContainer.setVisible(false);
                    LocalBattleScreen.this.eManager.notify(new ScreenEvent(43));
                    return;
                }
                new LocalMessageBox("Energy Error", "Not enough energy!", LocalBattleScreen.this.uiGroup);
            }
        });
        this.attackBack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalBattleScreen.this.menuContainer.setVisible(true);
                LocalBattleScreen.this.attackContainer.setVisible(false);
            }
        });
        this.itemBack.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.LocalBattleScreen.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalBattleScreen.this.menuContainer.setVisible(true);
                LocalBattleScreen.this.itemContainer.setVisible(false);
            }
        });
        for (BattleItemTable table : this.itemButtons) {
            table.addClickListener(this.attackContainer, this.itemContainer, this.localBattleController, this);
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
        this.p1Health = p1;
        this.opp1Health = opp1;
        if (this.opp1Bar != null) {
            this.opp1Bar.update(this.opp1Health);
            this.p1Bar.update(this.p1Health);
        }
    }

    @Override // com.linkmon.view.screens.localbattle.ILocalBattle
    public void updateEnergy(int energy, int energy2) {
        this.p1Energy = energy;
        this.opp1Energy = energy2;
        if (this.opp2Bar != null) {
            this.opp2Bar.update(this.opp1Energy);
            this.p2Bar.update(this.p1Energy);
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
                this.eManager.notify(new ScreenEvent(0, 24));
                this.eManager.notify(new ScreenEvent(47));
            }
            this.move1Button.setVisible(false);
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
        AnimationTextureManager.unLoadLinkmonAnimation(this.localBattleController.getOpponentId());
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 5:
                this.playing = false;
                break;
            case 41:
                this.move1Button.setVisible(false);
                this.move2Button.setVisible(false);
                this.move3Button.setVisible(false);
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
                }
                break;
            case 42:
                this.playing = false;
                break;
            case 43:
                if (this.p2Bar.isVisible()) {
                    this.menuContainer.setVisible(true);
                } else {
                    this.eManager.notify(new ScreenEvent(43));
                    this.playing = true;
                }
                break;
            case 44:
                this.eManager.notify(new ScreenEvent(45, this));
                break;
        }
    }

    public void setPlaying(boolean b) {
        this.playing = b;
    }
}
