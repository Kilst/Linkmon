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
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.CompleteMessage;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.interfaces.IPlayerItems;
import com.linkmon.view.screens.interfaces.IPlayerStats;
import com.linkmon.view.screens.widgets.ISelectable;
import com.linkmon.view.screens.widgets.ItemBox;
import com.linkmon.view.screens.widgets.LocalMessageBox;
import com.linkmon.view.screens.widgets.ScrollingBackground;
import com.linkmon.view.screens.widgets.SelectableItemButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class Item implements Screen, IPlayerItems, IPlayerStats, ModelListener {
    private Button backButton;
    private Table bottomTable;
    private Button buyButton;
    private Table buyTable;
    private Table container;
    private EventManager eManager;
    private SelectableItemButton item;
    private ItemBox itemBox;
    private Label itemName;
    private Table itemTable;
    private Label itemText;
    private Table middleTable;
    private Label money;
    private Image moneyTitle;
    private PlayerController playerController;
    private int playerGold;
    ScrollPane scroll;
    private ScrollingBackground scrolling;
    private ISelectable selectedItem;
    private Skin skin;
    private Skin skin2;
    private SelectionTable tableItems;
    private Table topTable;
    private Group uiGroup;
    private String itemNameString = "Name: ";
    private int amount = 1;

    public Item(Group group, EventManager eManager, PlayerController playerController) {
        this.playerController = playerController;
        this.uiGroup = group;
        this.eManager = eManager;
        eManager.addModelListener(this);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Texture texture = (Texture) ResourceLoader.assetManager.get("feedBackground.png", Texture.class);
        texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrolling = new ScrollingBackground(texture);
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
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.itemTable = new Table();
        this.itemTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.topTable = new Table();
        this.topTable.setSize(1280.0f, 135.0f);
        this.middleTable = new Table();
        this.middleTable.setSize(1280.0f, 500.0f);
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        Image heading = new Image(this.skin2.getDrawable("itemsTitle"));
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
        ImageButton.ImageButtonStyle useButtonStyle = new ImageButton.ImageButtonStyle();
        useButtonStyle.up = this.skin2.getDrawable("useButtonGreen");
        useButtonStyle.down = this.skin2.getDrawable("useButtonRed");
        this.buyButton = new ImageButton(useButtonStyle);
        this.itemBox = new ItemBox();
        this.itemText = new Label("Name", labelStyle);
        this.itemName = new Label("Info", labelStyle3);
        this.itemName.setWrap(true);
        this.itemName.setColor(0.8f, 0.0f, 0.8f, 1.0f);
        this.itemName.setAlignment(1);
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
        this.buyTable.add(this.itemName).expand().colspan(2).width(300.0f);
        Image name = new Image(this.skin2.getDrawable("itemName"));
        Image own = new Image(this.skin2.getDrawable("itemOwn"));
        this.itemTable.add(name).expandX().size(name.getWidth(), name.getHeight());
        this.itemTable.add(own).align(16).expandX().size(own.getWidth(), own.getHeight());
        this.itemTable.row();
        this.itemTable.add(this.scroll).colspan(2).expandY().align(2);
        this.middleTable.add(this.itemTable).expandY().fillY().padRight(40.0f);
        this.middleTable.add(this.buyTable).expand().fill();
        this.bottomTable.add(this.backButton).align(8).expandX();
        this.bottomTable.add(this.buyButton).expand().align(16);
        this.container.add(this.topTable).size(1280.0f, 110.0f);
        this.container.row();
        this.container.add(this.middleTable).size(1280.0f, 500.0f);
        this.container.row();
        this.container.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
        eManager.notify(new ScreenEvent(3, 0, this));
        this.item = new SelectableItemButton(1, HelpText.MINIGAME_HELP, 1, 1, 1, HelpText.MINIGAME_HELP, this.tableItems, this.uiGroup, false);
        this.item.setVisible(false);
        this.tableItems.addItem(this.item, 10.0f);
        this.tableItems.invalidate();
        this.scroll.invalidate();
        this.tableItems.layout();
        this.scroll.layout();
        this.tableItems.removeItem(this.item);
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Item.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Item.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.buyButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Item.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (Item.this.selectedItem != null) {
                    CompleteMessage message = Item.this.playerController.useItem(((SelectableItemButton) Item.this.selectedItem).getItemId());
                    if (!message.completed) {
                        if (((SelectableItemButton) Item.this.selectedItem).getType() == 4) {
                            new LocalMessageBox(message.heading, String.valueOf(((SelectableItemButton) Item.this.selectedItem).getItemName()) + " " + message.text, Item.this.uiGroup);
                            return;
                        } else {
                            new LocalMessageBox(message.heading, message.text, Item.this.uiGroup);
                            return;
                        }
                    }
                    Item.this.eManager.notify(new ScreenEvent(0, 0));
                }
            }
        });
    }

    private void updateBuyTable() {
        if (this.tableItems.isUpdated()) {
            this.selectedItem = this.tableItems.getSelectedItem();
            this.itemBox.addItemImage(ResourceLoader.getItemRegionFromId(((SelectableItemButton) this.selectedItem).getItemId()));
            this.itemText.setText(((SelectableItemButton) this.selectedItem).getItemName());
            this.itemName.setText(((SelectableItemButton) this.selectedItem).getItemText());
            this.tableItems.setUpdated(false);
        }
    }

    private void updateItemTable() {
        this.tableItems.reset();
        this.eManager.notify(new ScreenEvent(3, 0, this));
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.scrolling);
        this.uiGroup.addActor(this.container);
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
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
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

    @Override // com.linkmon.view.screens.interfaces.IPlayerItems
    public void addPlayerItem(int id, String name, int quantity, int price, int type, String itemText) {
        Gdx.app.log("ItemScreen Addplayeritem", "ItemTypeId: " + type + "    ItemName: " + name);
        this.item = new SelectableItemButton(id, name, quantity, price, type, itemText, this.tableItems, this.uiGroup, false);
        this.tableItems.addItem(this.item, 10.0f);
        this.tableItems.invalidate();
        this.scroll.invalidate();
        this.tableItems.layout();
        this.scroll.layout();
    }
}
