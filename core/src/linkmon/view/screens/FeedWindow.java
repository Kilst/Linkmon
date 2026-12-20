package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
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
import com.linkmon.view.screens.interfaces.IPlayerItems;
import com.linkmon.view.screens.widgets.ISelectable;
import com.linkmon.view.screens.widgets.ItemBox;
import com.linkmon.view.screens.widgets.SelectableItemButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class FeedWindow implements Screen, IPlayerItems {
    private Button backButton;
    private Image backgroundImage;
    private Table container;
    private EventManager eManager;
    private Button feedButton;
    private ItemBox itemBox;
    private Label itemText;
    private ISelectable selectedItem;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();
    private Table table;
    private SelectionTable tableFeed;
    private Table tableItems;
    private Group uiGroup;

    public FeedWindow(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = this.skin.getFont("default-font");
        this.backgroundImage = new Image(this.skin2.getDrawable("feedBackground"));
        this.backgroundImage.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container = new Table();
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setBackground(this.skin2.getDrawable("newContainer"));
        Image image = new Image(new TextureRegion(new Texture(Gdx.files.internal("feedButton.png"))));
        this.table = new Table();
        this.tableFeed = new SelectionTable();
        this.tableFeed.setBackground(this.skin2.getDrawable("tableNoHeading"));
        this.tableItems = new Table(this.skin);
        this.tableItems.setBackground(this.skin2.getDrawable("tableNoHeading"));
        this.backButton = new TextButton("Back", buttonStyle);
        this.feedButton = new TextButton("Feed", buttonStyle);
        this.itemBox = new ItemBox();
        this.itemText = new Label("Item Name", this.skin);
        this.tableItems.add(this.itemBox).expand().size(150.0f, 150.0f);
        this.tableItems.row();
        this.tableItems.add(this.itemText).expand();
        this.tableItems.row();
        this.tableItems.add(this.feedButton).expand().align(4).pad(5.0f);
        this.table.add(this.tableItems).expandY().fill().padLeft(20.0f).padRight(20.0f);
        this.table.add(this.tableFeed).expand().fill().padLeft(20.0f).padRight(20.0f);
        this.tableFeed.align(2);
        this.container.add(image);
        this.container.row();
        this.container.add(this.table).expand().fill();
        this.container.row();
        this.container.add(this.backButton).align(16).padRight(-80.0f).padBottom(-90.0f);
        addListeners();
        eManager.notify(new ScreenEvent(3, 1, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FeedWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                FeedWindow.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.feedButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.FeedWindow.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (FeedWindow.this.selectedItem != null) {
                    FeedWindow.this.eManager.notify(new ScreenEvent(10, ((SelectableItemButton) FeedWindow.this.selectedItem).getItemId()));
                    FeedWindow.this.eManager.notify(new ScreenEvent(0, 24));
                }
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.backgroundImage);
        this.uiGroup.addActor(this.container);
        this.uiGroup.toFront();
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.tableFeed.isUpdated()) {
            this.selectedItem = this.tableFeed.getSelectedItem();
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
        this.container.remove();
        this.backgroundImage.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IPlayerItems
    public void addPlayerItem(int id, String name, int quantity, int price, int type, String itemText) {
        SelectableItemButton item = new SelectableItemButton(id, name, quantity, price, type, itemText, this.tableFeed, this.uiGroup);
        this.tableFeed.add(item).expandX().fillX();
    }
}
