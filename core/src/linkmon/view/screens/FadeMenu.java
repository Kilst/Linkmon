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
public class FadeMenu implements Screen, MyScreen, IPlayerStats {
    private ImageButton achievementsButton;
    private ImageButton backButton;
    private ImageButton battleTowerButton;
    private Table bottomTable;
    private Table buttonTable;
    private ImageButton cryoGenicsButton;
    private Image darken;
    private EventManager eManager;
    private boolean fadeIn;
    private boolean fadeOut;
    private Image heading;
    private ImageButton itemButton;
    private ImageButton leftButton;
    private Table middleTable;
    private ImageButton miniGamesButton;
    private Label money;
    private Image moneyTitle;
    private ImageButton movesButton;
    private ImageButton onlineBattleButton;
    private ImageButton rightButton;
    private Table rootTable;
    MyScrollPane scroll;
    private float scrollX;
    ScrollingBackground scrolling;
    private ImageButton shopButton;
    private ImageButton statsButton;
    Texture texture;
    private Table topTable;
    private ImageButton trainButton;
    private Group ui;
    private boolean buttonPressed = false;
    private int pointer = -5;
    private boolean enableButtons = false;
    private List<Button> buttonList = new ArrayList();

    public FadeMenu(Group ui, EventManager eManager) {
        this.fadeOut = false;
        this.fadeIn = true;
        this.fadeOut = false;
        this.fadeIn = true;
        this.eManager = eManager;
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
        this.rootTable = new Table() { // from class: com.linkmon.view.screens.FadeMenu.1
            @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (FadeMenu.this.rootTable.getColor().a < 0.0f) {
                    if (FadeMenu.this.rootTable.getColor().a < 0.0f) {
                        FadeMenu.this.rootTable.getColor().a = 0.0f;
                        FadeMenu.this.removeActors();
                        return;
                    }
                    return;
                }
                if (FadeMenu.this.fadeOut) {
                    FadeMenu.this.rootTable.getColor().a -= 0.05f;
                } else if (FadeMenu.this.fadeIn) {
                    if (FadeMenu.this.rootTable.getColor().a < 1.0f) {
                        FadeMenu.this.rootTable.getColor().a += 0.05f;
                    } else if (FadeMenu.this.rootTable.getColor().a >= 1.0f) {
                        FadeMenu.this.fadeIn = false;
                        FadeMenu.this.rootTable.getColor().a = 1.0f;
                    }
                }
            }
        };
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
        this.buttonTable.add(this.achievementsButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.battleTowerButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.onlineBattleButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.onlineBattleButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.onlineBattleButton).size(this.shopButton.getWidth()).pad(10.0f);
        this.buttonTable.add(this.onlineBattleButton).size(this.shopButton.getWidth()).pad(10.0f);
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
        removeListeners();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeActors() {
        this.rootTable.remove();
        this.scrolling.remove();
        this.fadeOut = false;
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.fadeIn = true;
        this.enableButtons = true;
        this.scrolling.getColor().a = 0.0f;
        this.rootTable.getColor().a = 0.0f;
        this.ui.addActor(this.scrolling);
        this.ui.addActor(this.darken);
        this.ui.addActor(this.rootTable);
        this.eManager.notify(new ScreenEvent(1, this));
        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_MENU_MUSIC));
    }

    private void removeListeners() {
        this.buttonList.add(this.achievementsButton);
        this.buttonList.add(this.battleTowerButton);
        this.buttonList.add(this.cryoGenicsButton);
        this.buttonList.add(this.itemButton);
        this.buttonList.add(this.leftButton);
        this.buttonList.add(this.miniGamesButton);
        this.buttonList.add(this.movesButton);
        this.buttonList.add(this.onlineBattleButton);
        this.buttonList.add(this.backButton);
        this.buttonList.add(this.rightButton);
        this.buttonList.add(this.rightButton);
        this.buttonList.add(this.statsButton);
        this.buttonList.add(this.shopButton);
        this.buttonList.add(this.trainButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonsTouchable(Touchable touchable) {
        for (Button button : this.buttonList) {
            button.setTouchable(touchable);
        }
    }

    private void addListeners() {
        this.rightButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (FadeMenu.this.scrollX < 2.0f) {
                    FadeMenu.this.scrollX += 1.0f;
                }
                FadeMenu.this.scroll.scrollTo((FadeMenu.this.scroll.getWidth() - 60.0f) * FadeMenu.this.scrollX, FadeMenu.this.scroll.getY(), (1280.0f - (FadeMenu.this.leftButton.getWidth() * 2.0f)) - 60.0f, 0.0f);
            }
        });
        this.leftButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (FadeMenu.this.scrollX > 0.0f) {
                    FadeMenu.this.scrollX -= 1.0f;
                }
                FadeMenu.this.scroll.scrollTo((FadeMenu.this.scroll.getWidth() - 60.0f) * FadeMenu.this.scrollX, FadeMenu.this.scroll.getY(), (1280.0f - (FadeMenu.this.leftButton.getWidth() * 2.0f)) - 60.0f, 0.0f);
            }
        });
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 0));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_DECLINE));
            }
        });
        this.shopButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 73));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.itemButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 75));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.trainButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointers, int button) {
                if (FadeMenu.this.buttonPressed) {
                    return false;
                }
                super.touchDown(event, x, y, pointers, button);
                FadeMenu.this.buttonPressed = true;
                FadeMenu.this.pointer = pointers;
                FadeMenu.this.setButtonsTouchable(Touchable.disabled);
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                super.touchUp(event, x, y, pointer, button);
                FadeMenu.this.enableButtons = true;
                FadeMenu.this.buttonPressed = false;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                super.clicked(event, x, y);
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 5));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.battleTowerButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 77));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.statsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.9
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointers, int button) {
                if (FadeMenu.this.buttonPressed) {
                    return false;
                }
                super.touchDown(event, x, y, pointers, button);
                FadeMenu.this.buttonPressed = true;
                FadeMenu.this.pointer = pointers;
                FadeMenu.this.setButtonsTouchable(Touchable.disabled);
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                super.touchUp(event, x, y, pointer, button);
                FadeMenu.this.enableButtons = true;
                FadeMenu.this.buttonPressed = false;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                super.clicked(event, x, y);
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 4));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.movesButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.10
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 72));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.cryoGenicsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.11
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 21));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.achievementsButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.12
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 79));
            }
        });
        this.miniGamesButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.13
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FadeMenu.this.eManager.notify(new ScreenEvent(0, 78));
                FadeMenu.this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_BUTTON_ACCEPT));
            }
        });
        this.onlineBattleButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FadeMenu.14
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.enableButtons) {
            setButtonsTouchable(Touchable.enabled);
            this.enableButtons = false;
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
        this.fadeOut = true;
        this.darken.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerStats
    public void getPlayerStats(String name, int gold) {
        this.money.setText("$" + gold);
    }
}
