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
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.IMovesScreen;
import com.linkmon.view.screens.widgets.ISelectable;
import com.linkmon.view.screens.widgets.ItemBox;
import com.linkmon.view.screens.widgets.SelectableItemButton;
import com.linkmon.view.screens.widgets.SelectableMoveButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class MoveSwap implements Screen, IMovesScreen {
    private Button addButton;
    private boolean addPress;
    private Button backButton;
    private Table bottomTable;
    private Button buyButton;
    private Table buyTable;
    private Table container;
    private EventManager eManager;
    private Table heading;
    private Image img;
    private SelectableItemButton item;
    private Label itemAmount;
    private ItemBox itemBox;
    private Label itemPrice;
    private Table itemTable;
    private Label itemText;
    private Table middleTable;
    private int moveSlot;
    private int moveid;
    ScrollPane scroll;
    private ISelectable selectedItem;
    private Button subtractButton;
    private boolean subtractPress;
    private SelectionTable tableItems;
    private Table topTable;
    private long touchTime;
    private Group uiGroup;
    private String itemPriceString = "Price: ";
    private String itemAmountString = "Amount: ";
    private int amount = 1;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();

    public MoveSwap(Group group, EventManager eManager, int moveid) {
        this.moveid = moveid;
        this.uiGroup = group;
        this.eManager = eManager;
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
        this.img = new Image(this.skin2.getDrawable("shopBackground"));
        this.img.setSize(1280.0f, 720.0f);
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.itemTable = new Table();
        this.itemTable.setBackground(this.skin2.getDrawable("bigContainer"));
        this.topTable = new Table();
        this.topTable.setSize(1280.0f, 135.0f);
        this.middleTable = new Table();
        this.middleTable.setSize(1280.0f, 500.0f);
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        Image heading = new Image(this.skin2.getDrawable("menuHeading"));
        this.tableItems = new SelectionTable();
        this.tableItems.align(10);
        this.buyTable = new Table();
        this.buyTable.setBackground(this.skin2.getDrawable("littleContainer"));
        this.scroll = new ScrollPane(this.tableItems, scrollStyle);
        this.scroll.setScrollingDisabled(true, false);
        this.backButton = new ImageButton(this.skin2.getDrawable("newBackButton"));
        this.buyButton = new TextButton("Buy", buttonStyle);
        this.addButton = new ImageButton(this.skin2.getDrawable("newAddButton"));
        this.subtractButton = new ImageButton(this.skin2.getDrawable("newSubtractButton"));
        this.itemBox = new ItemBox();
        this.itemText = new Label("Placeholder", labelStyle);
        this.itemAmount = new Label("Amount: ", labelStyle);
        this.itemPrice = new Label("Price: ", labelStyle);
        this.topTable.add(heading).width(heading.getWidth()).height(heading.getHeight()).expand().align(8);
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
        this.itemTable.add(new Image(this.skin2.getDrawable("itemName")));
        this.itemTable.row();
        this.itemTable.add(this.scroll).height(500.0f - new Image(this.skin2.getDrawable("itemName")).getHeight()).colspan(2);
        this.middleTable.add(this.buyTable).expandX().padRight(40.0f);
        this.middleTable.add(this.itemTable);
        this.bottomTable.add(this.backButton).align(8).expandX();
        this.bottomTable.add(this.buyButton).expand().align(16);
        this.container.add(this.topTable).size(1280.0f, 135.0f);
        this.container.row();
        this.container.add(this.middleTable).size(1280.0f, 500.0f);
        this.container.row();
        this.container.add(this.bottomTable).size(1280.0f, 135.0f);
        addListeners();
        eManager.notify(new ScreenEvent(11, this));
        eManager.notify(new ScreenEvent(12, this.moveSlot, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MoveSwap.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MoveSwap.this.eManager.notify(new ScreenEvent(0, 23));
            }
        });
        this.buyButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MoveSwap.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (MoveSwap.this.selectedItem != null) {
                    MoveSwap.this.eManager.notify(new ScreenEvent(6, ((SelectableItemButton) MoveSwap.this.selectedItem).getItemId(), MoveSwap.this.amount));
                    MoveSwap.this.amount = 1;
                    MoveSwap.this.itemAmount.setText(String.valueOf(MoveSwap.this.itemAmountString) + MoveSwap.this.amount);
                    MoveSwap.this.itemPrice.setText(String.valueOf(MoveSwap.this.itemPriceString) + ((SelectableItemButton) MoveSwap.this.selectedItem).getPrice());
                    MoveSwap.this.updateItemTable();
                }
            }
        });
        this.addButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MoveSwap.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (((SelectableItemButton) MoveSwap.this.selectedItem) != null) {
                    MoveSwap.this.addPress = true;
                    MoveSwap.this.touchTime = System.nanoTime();
                    MoveSwap.this.amount++;
                    MoveSwap.this.itemAmount.setText(String.valueOf(MoveSwap.this.itemAmountString) + MoveSwap.this.amount);
                    MoveSwap.this.itemPrice.setText(String.valueOf(MoveSwap.this.itemPriceString) + (((SelectableItemButton) MoveSwap.this.selectedItem).getPrice() * MoveSwap.this.amount));
                }
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                MoveSwap.this.addPress = false;
            }
        });
        this.subtractButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MoveSwap.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (((SelectableItemButton) MoveSwap.this.selectedItem) != null) {
                    MoveSwap.this.subtractPress = true;
                    MoveSwap.this.amount--;
                    if (MoveSwap.this.amount < 1) {
                        MoveSwap.this.amount = 1;
                    }
                    MoveSwap.this.itemAmount.setText(String.valueOf(MoveSwap.this.itemAmountString) + MoveSwap.this.amount);
                    MoveSwap.this.itemPrice.setText(String.valueOf(MoveSwap.this.itemPriceString) + (((SelectableItemButton) MoveSwap.this.selectedItem).getPrice() * MoveSwap.this.amount));
                    MoveSwap.this.touchTime = System.nanoTime();
                }
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                MoveSwap.this.subtractPress = false;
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
        this.uiGroup.addActor(this.img);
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
        this.img.remove();
        this.container.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setLinkmonMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        if (this.moveid == id) {
            this.itemText.setText(name);
            this.moveSlot = slot;
        }
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setChoosableMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        SelectableMoveButton item = new SelectableMoveButton(id, name, type, slot, damage, ignoreDamage, energy, this.tableItems);
        this.tableItems.addItem(item);
    }
}
