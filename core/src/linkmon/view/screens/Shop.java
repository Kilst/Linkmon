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
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.interfaces.IPlayerStats;
import com.linkmon.view.screens.interfaces.IShop;
import com.linkmon.view.screens.widgets.ISelectable;
import com.linkmon.view.screens.widgets.ItemBox;
import com.linkmon.view.screens.widgets.ScrollingBackground;
import com.linkmon.view.screens.widgets.SelectableItemButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class Shop implements Screen, IShop, IPlayerStats, ModelListener {
    private Button addButton;
    private boolean addPress;
    private Button backButton;
    private Table bottomTable;
    private Button buyButton;
    private Table buyTable;
    private Table container;
    private Image darken;
    private EventManager eManager;
    private SelectableItemButton item;
    private Label itemAmount;
    private ItemBox itemBox;
    private Label itemInfo;
    private Label itemPrice;
    private Table itemTable;
    private Label itemText;
    private Table middleTable;
    private Label money;
    private Image moneyTitle;
    private PlayerController playerController;
    private int playerGold;
    ScrollPane scroll;
    ScrollingBackground scrolling;
    private ISelectable selectedItem;
    private Skin skin;
    private Skin skin2;
    private Button subtractButton;
    private boolean subtractPress;
    private SelectionTable tableItems;
    Texture texture;
    private Table topTable;
    private long touchTime;
    private Group uiGroup;
    private String itemPriceString = "Price: ";
    private String itemAmountString = "Amount: ";
    private int amount = 1;

    public Shop(Group group, EventManager eManager, PlayerController playerController) {
        this.playerController = playerController;
        this.uiGroup = group;
        this.eManager = eManager;
        eManager.addModelListener(this);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = this.skin.getFont("default-font");
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        Label.LabelStyle labelStyle2 = new Label.LabelStyle();
        labelStyle2.font = ResourceLoader.getLutFont("smallLarge");
        Label.LabelStyle labelStyle3 = new Label.LabelStyle();
        labelStyle3.font = ResourceLoader.getLutFont("medium");
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        this.texture = new Texture(Gdx.files.internal("UI/shopBackground.png"));
        this.texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrolling = new ScrollingBackground(this.texture);
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.itemTable = new Table();
        this.itemTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.itemTable.setHeight(500.0f);
        this.topTable = new Table();
        this.topTable.setSize(1280.0f, 135.0f);
        this.middleTable = new Table();
        this.middleTable.setSize(1280.0f, 500.0f);
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        Image heading = new Image(this.skin2.getDrawable("shopTitle"));
        Table moneyTable = new Table();
        this.moneyTitle = new Image(this.skin2.getDrawable("money"));
        this.money = new Label(HelpText.MINIGAME_HELP, labelStyle2);
        this.tableItems = new SelectionTable();
        this.tableItems.align(10);
        this.buyTable = new Table();
        this.buyTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.scroll = new ScrollPane(this.tableItems, scrollStyle);
        this.scroll.setScrollingDisabled(true, false);
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        ImageButton.ImageButtonStyle buyButtonStyle = new ImageButton.ImageButtonStyle();
        buyButtonStyle.up = this.skin2.getDrawable("buyButtonGreen");
        buyButtonStyle.down = this.skin2.getDrawable("buyButtonRed");
        this.buyButton = new ImageButton(buyButtonStyle);
        this.addButton = new ImageButton(this.skin2.getDrawable("plusButton"));
        this.subtractButton = new ImageButton(this.skin2.getDrawable("minusButton"));
        this.itemBox = new ItemBox();
        this.itemText = new Label("Name", labelStyle);
        this.itemInfo = new Label("Info", labelStyle3);
        this.itemInfo.setWrap(true);
        this.itemInfo.setColor(0.8f, 0.0f, 0.8f, 1.0f);
        this.itemInfo.setAlignment(1);
        this.itemAmount = new Label("Amount: ", labelStyle);
        this.itemPrice = new Label("Price: ", labelStyle);
        eManager.notify(new ScreenEvent(1, this));
        moneyTable.add(this.moneyTitle).expand().align(16);
        moneyTable.row();
        moneyTable.add(this.money);
        this.topTable.add(heading).expand().align(8);
        this.topTable.add(moneyTable).expand().align(16);
        this.buyTable.add(this.itemBox).align(2).colspan(2).size(150.0f, 150.0f);
        this.buyTable.row();
        this.buyTable.add(this.itemText).colspan(2);
        this.buyTable.row();
        this.buyTable.add(this.itemInfo).expand().colspan(2).width(400.0f);
        this.buyTable.row();
        this.buyTable.add(this.itemAmount).colspan(2);
        this.buyTable.row();
        this.buyTable.add(this.itemPrice).colspan(2);
        Image name = new Image(this.skin2.getDrawable("itemName"));
        Image own = new Image(this.skin2.getDrawable("itemOwn"));
        this.itemTable.add(name).expandX().size(name.getWidth(), name.getHeight());
        this.itemTable.add(own).align(16).expandX().size(own.getWidth(), own.getHeight());
        this.itemTable.row();
        this.itemTable.add(this.scroll).colspan(2);
        this.middleTable.add(this.buyTable).expand().fill().padRight(40.0f);
        this.middleTable.add(this.itemTable).fillY();
        this.bottomTable.add(this.backButton).align(8).expandX();
        this.bottomTable.add(this.subtractButton).expandX().padRight(5.0f).size(100.0f);
        this.bottomTable.add(this.addButton).expandX().padLeft(5.0f).size(100.0f);
        this.bottomTable.add(this.buyButton).expand().align(16);
        this.container.add(this.topTable).size(1280.0f, 110.0f);
        this.container.row();
        this.container.add(this.middleTable).size(1280.0f, 500.0f);
        this.container.row();
        this.container.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
        eManager.notify(new ScreenEvent(4, 0, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Shop.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Shop.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.buyButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Shop.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (Shop.this.selectedItem != null) {
                    Shop.this.eManager.notify(new ScreenEvent(6, ((SelectableItemButton) Shop.this.selectedItem).getItemId(), Shop.this.amount));
                    Shop.this.amount = 1;
                    Shop.this.itemAmount.setText(String.valueOf(Shop.this.itemAmountString) + Shop.this.amount);
                    Shop.this.itemPrice.setText(String.valueOf(Shop.this.itemPriceString) + ((SelectableItemButton) Shop.this.selectedItem).getPrice());
                    Shop.this.updateItemTable();
                }
            }
        });
        this.addButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Shop.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (((SelectableItemButton) Shop.this.selectedItem) != null) {
                    Shop.this.addPress = true;
                    Shop.this.touchTime = System.nanoTime();
                    Shop.this.amount++;
                    Shop.this.updatePriceAmount();
                }
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                Shop.this.addPress = false;
            }
        });
        this.subtractButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Shop.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (((SelectableItemButton) Shop.this.selectedItem) != null) {
                    Shop.this.subtractPress = true;
                    Shop.this.amount--;
                    Shop.this.updatePriceAmount();
                    Shop.this.touchTime = System.nanoTime();
                }
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                Shop.this.subtractPress = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePriceAmount() {
        this.itemPrice.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        if (((SelectableItemButton) this.selectedItem).getPrice() * this.amount > this.playerGold) {
            this.amount--;
            this.itemPrice.setColor(1.0f, 0.0f, 0.0f, 1.0f);
        }
        if (this.amount < 1) {
            this.amount = 1;
        } else if (this.amount > 99) {
            this.amount = 99;
        }
        this.itemAmount.setText(String.valueOf(this.itemAmountString) + this.amount);
        this.itemPrice.setText(String.valueOf(this.itemPriceString) + (((SelectableItemButton) this.selectedItem).getPrice() * this.amount));
    }

    private void updateBuyTable() {
        int direction = 0;
        if ((this.subtractPress || this.addPress) && System.nanoTime() - this.touchTime > 1000000000 && this.selectedItem != null) {
            if (this.addPress) {
                direction = 1;
            } else if (this.subtractPress) {
                direction = -1;
            }
            if (this.selectedItem != null) {
                this.amount += direction;
                updatePriceAmount();
            }
        }
        if (this.tableItems.isUpdated()) {
            this.itemPrice.setColor(1.0f, 1.0f, 1.0f, 1.0f);
            this.selectedItem = this.tableItems.getSelectedItem();
            this.itemBox.addItemImage(ResourceLoader.getItemRegionFromId(((SelectableItemButton) this.selectedItem).getItemId()));
            this.itemText.setText(((SelectableItemButton) this.selectedItem).getItemName());
            this.itemInfo.setText(((SelectableItemButton) this.selectedItem).getItemText());
            this.itemAmount.setText("Amount: 1");
            this.amount = 1;
            this.itemPrice.setText("Price: " + ((SelectableItemButton) this.selectedItem).getPrice());
            this.tableItems.setUpdated(false);
            Gdx.app.log("tableItems - Shop", "UPDATED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateItemTable() {
        this.tableItems.reset();
        this.eManager.notify(new ScreenEvent(4, 0, this));
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_SHOP_MUSIC));
        this.uiGroup.addActor(this.scrolling);
        this.uiGroup.addActor(this.darken);
        this.uiGroup.addActor(this.container);
        this.eManager.notify(new MessageEvent(5, 3));
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        updateBuyTable();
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
        this.scrolling.remove();
        this.darken.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IShop
    public void addShopItem(int id, String name, int quantity, int price, int type, String itemText) {
        this.item = new SelectableItemButton(id, name, quantity, price, type, itemText, this.tableItems, this.uiGroup, false);
        this.tableItems.addItem(this.item, 10.0f);
        this.tableItems.invalidate();
        this.scroll.invalidate();
        this.tableItems.layout();
        this.scroll.layout();
    }

    @Override // com.linkmon.view.screens.interfaces.IShop
    public void getPlayerGold(int gold) {
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 1:
                this.money.setText("$" + event.value);
                this.playerGold = event.value;
                break;
        }
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerStats
    public void getPlayerStats(String name, int gold) {
        this.money.setText("$" + gold);
        this.playerGold = gold;
    }
}
