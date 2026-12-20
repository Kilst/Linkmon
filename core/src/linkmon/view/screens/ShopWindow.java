package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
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
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.IShop;
import com.linkmon.view.screens.widgets.ISelectable;
import com.linkmon.view.screens.widgets.ItemBox;
import com.linkmon.view.screens.widgets.SelectableItemButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class ShopWindow implements Screen, IShop, ModelListener {
    private Button addButton;
    private boolean addPress;
    private Button backButton;
    private Button buyButton;
    private Table buyTable;
    Image coinsImage;
    private Table container;
    private EventManager eManager;
    private Table heading;
    private Image img;
    private SelectableItemButton item;
    private Label itemAmount;
    private ItemBox itemBox;
    private Label itemPrice;
    private Label itemText;
    Label playerGold;
    ScrollPane scroll;
    private ISelectable selectedItem;
    private Skin skin;
    private Skin skin2;
    private Button subtractButton;
    private boolean subtractPress;
    private SelectionTable tableItems;
    private long touchTime;
    private Group uiGroup;
    private String itemPriceString = "Price: ";
    private String itemAmountString = "Amount: ";
    private int amount = 1;
    String goldString = "Gold: ";

    public ShopWindow(Group group, EventManager eManager) {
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
        this.playerGold = new Label(this.goldString, this.skin);
        this.coinsImage = new Image(this.skin2.getDrawable("coins"));
        this.img = new Image(this.skin2.getDrawable("shopBackground"));
        this.img.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container = new Table();
        this.container.setBackground(this.skin2.getDrawable("newContainer"));
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.heading = new Table();
        this.heading.setBackground(this.skin2.getDrawable("title"));
        Label title = new Label("SHOP", this.skin);
        this.tableItems = new SelectionTable();
        this.tableItems.setBackground(this.skin2.getDrawable("tableNoHeading"));
        this.tableItems.align(10);
        this.buyTable = new Table();
        this.buyTable.setBackground(this.skin2.getDrawable("tableNoHeading"));
        this.scroll = new ScrollPane(this.tableItems, scrollStyle);
        this.scroll.setScrollingDisabled(true, false);
        this.backButton = new TextButton("Back", buttonStyle);
        this.backButton.setPosition((Gdx.graphics.getWidth() - this.backButton.getWidth()) - (Gdx.graphics.getWidth() / 20), Gdx.graphics.getHeight() / 15);
        this.buyButton = new TextButton("Buy", buttonStyle);
        this.addButton = new ImageButton(this.skin2.getDrawable("newAddButton"));
        this.subtractButton = new ImageButton(this.skin2.getDrawable("newSubtractButton"));
        this.itemBox = new ItemBox();
        this.itemText = new Label("Placeholder", this.skin);
        this.itemText.setFontScale(1.2f, 1.2f);
        this.itemAmount = new Label("Amount: ", this.skin);
        this.itemAmount.setFontScale(1.2f, 1.2f);
        this.itemPrice = new Label("Price: ", this.skin);
        this.itemPrice.setFontScale(1.2f, 1.2f);
        Table bottomTable = new Table();
        this.heading.add(title).padBottom(15.0f).align(1);
        this.heading.pack();
        this.heading.setPosition((Gdx.graphics.getWidth() / 2) - (this.heading.getWidth() / 2.0f), (Gdx.graphics.getHeight() - this.heading.getHeight()) + (this.heading.getHeight() / 8.0f));
        this.buyTable.add(this.itemBox).expand().align(2).colspan(2).size(150.0f, 150.0f);
        this.buyTable.row();
        this.buyTable.add(this.itemText).expand().colspan(2);
        this.buyTable.row();
        this.buyTable.add(this.subtractButton).expandX().align(16).padRight(5.0f);
        this.buyTable.add(this.addButton).expandX().align(8).padLeft(5.0f);
        this.buyTable.row();
        this.buyTable.add(this.itemAmount).expand().colspan(2);
        this.buyTable.row();
        this.buyTable.add(this.itemPrice).expand().colspan(2);
        this.buyTable.row();
        this.buyTable.add(this.buyButton).expand().align(4).colspan(2).padTop(5.0f);
        this.container.add(this.heading).colspan(3);
        this.container.row();
        this.container.add(this.buyTable).width(250.0f).expandY().fill().padLeft(20.0f).padRight(20.0f);
        this.container.add(this.scroll).expand().fill().padLeft(20.0f).padRight(20.0f).colspan(2);
        this.container.row();
        bottomTable.add(this.playerGold).padLeft(15.0f);
        bottomTable.add(this.coinsImage).align(8).padLeft(15.0f);
        bottomTable.add(this.backButton).align(16).pad(5.0f).expandX();
        this.container.add(bottomTable).colspan(3).expandX().fillX();
        addListeners();
        eManager.notify(new ScreenEvent(4, 0, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.ShopWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                ShopWindow.this.eManager.notify(new ScreenEvent(0, 23));
            }
        });
        this.buyButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.ShopWindow.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (ShopWindow.this.selectedItem != null) {
                    ShopWindow.this.eManager.notify(new ScreenEvent(6, ((SelectableItemButton) ShopWindow.this.selectedItem).getItemId(), ShopWindow.this.amount));
                    ShopWindow.this.amount = 1;
                    ShopWindow.this.itemAmount.setText(String.valueOf(ShopWindow.this.itemAmountString) + ShopWindow.this.amount);
                    ShopWindow.this.itemPrice.setText(String.valueOf(ShopWindow.this.itemPriceString) + ((SelectableItemButton) ShopWindow.this.selectedItem).getPrice());
                    ShopWindow.this.updateItemTable();
                }
            }
        });
        this.addButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.ShopWindow.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (((SelectableItemButton) ShopWindow.this.selectedItem) != null) {
                    ShopWindow.this.addPress = true;
                    ShopWindow.this.touchTime = System.nanoTime();
                    ShopWindow.this.amount++;
                    ShopWindow.this.itemAmount.setText(String.valueOf(ShopWindow.this.itemAmountString) + ShopWindow.this.amount);
                    ShopWindow.this.itemPrice.setText(String.valueOf(ShopWindow.this.itemPriceString) + (((SelectableItemButton) ShopWindow.this.selectedItem).getPrice() * ShopWindow.this.amount));
                }
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                ShopWindow.this.addPress = false;
            }
        });
        this.subtractButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.ShopWindow.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (((SelectableItemButton) ShopWindow.this.selectedItem) != null) {
                    ShopWindow.this.subtractPress = true;
                    ShopWindow.this.amount--;
                    if (ShopWindow.this.amount < 1) {
                        ShopWindow.this.amount = 1;
                    }
                    ShopWindow.this.itemAmount.setText(String.valueOf(ShopWindow.this.itemAmountString) + ShopWindow.this.amount);
                    ShopWindow.this.itemPrice.setText(String.valueOf(ShopWindow.this.itemPriceString) + (((SelectableItemButton) ShopWindow.this.selectedItem).getPrice() * ShopWindow.this.amount));
                    ShopWindow.this.touchTime = System.nanoTime();
                }
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                ShopWindow.this.subtractPress = false;
            }
        });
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
                if (this.amount < 1) {
                    this.amount = 1;
                } else if (this.amount > 99) {
                    this.amount = 99;
                }
                this.itemAmount.setText(String.valueOf(this.itemAmountString) + this.amount);
                this.itemPrice.setText(String.valueOf(this.itemPriceString) + (((SelectableItemButton) this.selectedItem).getPrice() * this.amount));
            }
        }
        if (this.tableItems.isUpdated()) {
            this.selectedItem = this.tableItems.getSelectedItem();
            this.itemBox.addItemImage(ResourceLoader.getItemRegionFromId(((SelectableItemButton) this.selectedItem).getItemId()));
            this.itemText.setText(((SelectableItemButton) this.selectedItem).getItemName());
            this.itemAmount.setText("Amount: 1");
            this.amount = 1;
            this.itemPrice.setText("Price: " + ((SelectableItemButton) this.selectedItem).getPrice());
            this.tableItems.setUpdated(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateItemTable() {
        this.tableItems.reset();
        this.eManager.notify(new ScreenEvent(4, 0, this));
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.img);
        this.uiGroup.addActor(this.container);
        this.uiGroup.addActor(this.heading);
        this.uiGroup.addActor(this.backButton);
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
        this.img.remove();
        this.container.remove();
        this.heading.remove();
        this.backButton.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IShop
    public void addShopItem(int id, String name, int quantity, int price, int type, String itemText) {
        this.item = new SelectableItemButton(id, name, quantity, price, type, itemText, this.tableItems, this.uiGroup);
        this.tableItems.addItem(this.item);
        this.tableItems.invalidate();
        this.scroll.invalidate();
        this.tableItems.layout();
        this.scroll.layout();
    }

    @Override // com.linkmon.view.screens.interfaces.IShop
    public void getPlayerGold(int gold) {
        this.playerGold.setText(String.valueOf(this.goldString) + gold);
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 1:
                this.playerGold.setText("Gold: " + event.value);
                break;
        }
    }
}
