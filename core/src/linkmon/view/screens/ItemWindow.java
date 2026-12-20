package com.linkmon.view.screens;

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
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.interfaces.IPlayerItems;
import com.linkmon.view.screens.widgets.ISelectable;
import com.linkmon.view.screens.widgets.ItemBox;
import com.linkmon.view.screens.widgets.SelectableItemButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class ItemWindow implements Screen, IPlayerItems {
    private Button backButton;
    private Image backgroundImage;
    private EventManager eManager;
    private ItemBox itemBox;
    private Label itemText;
    private Table rootTable;
    private ISelectable selectedItem;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();
    private Table table;
    private SelectionTable tableItems;
    private Table tableUse;
    private Group uiGroup;
    private Button useButton;

    public ItemWindow(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = this.skin.getFont("default-font");
        this.backgroundImage = new Image(this.skin2.getDrawable("shopBackground"));
        this.backgroundImage.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.rootTable = new Table();
        this.rootTable.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Table heading = new Table();
        heading.setBackground(this.skin2.getDrawable("title"));
        heading.setSize(250.0f, 136.0f);
        Label title = new Label("ITEMS", this.skin);
        title.setFontScale(1.1f);
        heading.add(title).padBottom(15.0f);
        heading.setPosition((Gdx.graphics.getWidth() / 2) - (heading.getWidth() / 2.0f), Gdx.graphics.getHeight() - heading.getHeight());
        this.table = new Table();
        this.table.setBackground(this.skin2.getDrawable("newContainer"));
        this.tableUse = new Table();
        this.tableUse.setBackground(this.skin2.getDrawable("tableNoHeading"));
        this.tableItems = new SelectionTable();
        this.tableItems.setBackground(this.skin2.getDrawable("tableNoHeading"));
        this.backButton = new TextButton("Back", buttonStyle);
        this.useButton = new TextButton("Use", buttonStyle);
        this.itemBox = new ItemBox();
        this.itemText = new Label("Item Name", this.skin);
        this.table.add(heading).expandX().colspan(2).padTop(-100.0f);
        this.table.row();
        this.tableUse.add(this.itemBox).expand().size(150.0f, 150.0f);
        this.tableUse.row();
        this.tableUse.add(this.itemText).expand();
        this.tableUse.row();
        this.tableUse.add(this.useButton).expand().align(4).pad(5.0f);
        this.table.add(this.tableUse).width(200.0f).expandY().fill().padLeft(20.0f).padRight(20.0f);
        this.table.add(this.tableItems).expand().fill().padLeft(20.0f).padRight(20.0f);
        this.tableItems.align(2);
        this.table.row();
        this.table.add(this.backButton).expandX().colspan(2).padTop(20.0f).padBottom(-55.0f).padRight(-45.0f).align(20);
        this.rootTable.add(this.table).expand().fill();
        addListeners();
        eManager.notify(new ScreenEvent(3, 0, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.ItemWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                ItemWindow.this.eManager.notify(new ScreenEvent(0, 23));
            }
        });
        this.useButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.ItemWindow.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (ItemWindow.this.selectedItem == null) {
                    return;
                }
                ItemWindow.this.useItem();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void useItem() {
        this.eManager.notify(new ScreenEvent(10, ((SelectableItemButton) this.selectedItem).getItemId()));
        this.selectedItem = null;
        this.tableItems.reset();
        this.itemBox.addItemImage(null);
        this.itemText.setText(HelpText.MINIGAME_HELP);
        this.eManager.notify(new ScreenEvent(0, 0));
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.backgroundImage);
        this.uiGroup.addActor(this.rootTable);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.tableItems.isUpdated()) {
            this.selectedItem = this.tableItems.getSelectedItem();
            this.itemBox.addItemImage(ResourceLoader.getItemRegionFromId(((SelectableItemButton) this.selectedItem).getItemId()));
            this.itemText.setText(((SelectableItemButton) this.selectedItem).getItemName());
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
        this.rootTable.remove();
        this.backgroundImage.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerItems
    public void addPlayerItem(int id, String name, int quantity, int price, int type, String itemText) {
        SelectableItemButton item = new SelectableItemButton(id, name, quantity, price, type, itemText, this.tableItems, this.uiGroup);
        this.tableItems.addItem(item);
    }
}
