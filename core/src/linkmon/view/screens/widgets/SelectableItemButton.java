package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class SelectableItemButton extends Table implements ISelectable {
    private Label amount;
    private Group gameUi;
    private TextureRegion green;
    private TextButton infoButton;
    private int itemId;
    private String itemName;
    private String itemText;
    private int price;
    private SelectionTable screen;
    private int type;
    private boolean selected = false;
    private SelectableItemButton itemButton = this;

    public SelectableItemButton(int id, String itemsName, int quantity, int price, int type, String text, SelectionTable view, Group ui) {
        this.type = 0;
        this.itemId = id;
        this.itemName = itemsName;
        this.itemText = text;
        this.price = price;
        this.type = type;
        this.gameUi = ui;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = skin2.getDrawable("infoButton");
        buttonStyle.down = skin2.getDrawable("infoButton");
        buttonStyle.up = skin2.getDrawable("infoButton");
        buttonStyle.font = skin.getFont("default-font");
        this.infoButton = new TextButton("Info", buttonStyle);
        setTouchable(Touchable.enabled);
        setBackground(skin2.getDrawable("tableButton"));
        this.screen = view;
        this.amount = new Label("Own: " + quantity, skin);
        Label itemNameLabel = new Label(this.itemName, skin);
        Label priceLabel = new Label(String.valueOf(price) + "g", skin);
        Image img = new Image(new NinePatch(skin2.getPatch("spacer")));
        img.getColor().a = 0.5f;
        Image img2 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img2.getColor().a = 0.5f;
        Image img3 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img3.getColor().a = 0.5f;
        add(itemNameLabel).pad(5.0f).align(8).expandX();
        itemNameLabel.setTouchable(Touchable.disabled);
        add(img).width(3.0f).height(60.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img.setTouchable(Touchable.disabled);
        add(this.infoButton).width(100.0f).height(this.infoButton.getHeight() * 1.5f).padLeft(2.0f).padRight(2.0f).fill();
        add(img2).width(3.0f).height(60.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img2.setTouchable(Touchable.disabled);
        add(priceLabel).width(50.0f).pad(5.0f).align(1);
        priceLabel.setTouchable(Touchable.disabled);
        add(img3).width(3.0f).height(60.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img3.setTouchable(Touchable.disabled);
        add(this.amount).align(8).padRight(15.0f).width(50.0f);
        this.amount.setTouchable(Touchable.disabled);
        this.green = new TextureRegion(skin2.getRegion("green"));
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.SelectableItemButton.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                SelectableItemButton.this.screen.setSelectedItem(SelectableItemButton.this.itemButton);
            }
        });
        this.infoButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.SelectableItemButton.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                SelectableItemButton.this.gameUi.addActor(new LocalMessageBox("Item Info", String.valueOf(SelectableItemButton.this.itemName) + "\n\n" + SelectableItemButton.this.itemText, SelectableItemButton.this.gameUi));
            }
        });
    }

    public SelectableItemButton(int id, String itemsName, int quantity, int price, int type, String text, SelectionTable view, Group ui, boolean no) {
        this.type = 0;
        this.itemId = id;
        this.itemName = itemsName;
        this.itemText = text;
        this.price = price;
        this.type = type;
        this.gameUi = ui;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = skin2.getDrawable("infoButton");
        buttonStyle.down = skin2.getDrawable("infoButton");
        buttonStyle.up = skin2.getDrawable("infoButton");
        buttonStyle.font = skin.getFont("default-font");
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        setTouchable(Touchable.enabled);
        setBackground(skin2.getDrawable("selectionContainer"));
        this.screen = view;
        this.amount = new Label(new StringBuilder().append(quantity).toString(), labelStyle);
        this.amount.setAlignment(16);
        Label itemNameLabel = new Label(this.itemName, labelStyle);
        add(itemNameLabel).pad(5.0f).align(8).expandX();
        itemNameLabel.setTouchable(Touchable.disabled);
        add(this.amount).align(16).padRight(15.0f).width(50.0f);
        this.amount.setTouchable(Touchable.disabled);
        this.green = new TextureRegion(skin2.getRegion("green"));
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.SelectableItemButton.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                SelectableItemButton.this.screen.setSelectedItem(SelectableItemButton.this.itemButton);
                Gdx.app.log("tableItems - SelctableItemButton", "UPDATED");
            }
        });
        setColor(0.5f, 0.6f, 0.5f, 1.0f);
    }

    @Override // com.linkmon.view.screens.widgets.ISelectable
    public void setSelected(boolean selected) {
        this.selected = selected;
        if (selected) {
            setColor(1.0f, 1.0f, 1.0f, 1.0f);
        } else {
            setColor(0.5f, 0.6f, 0.5f, 1.0f);
        }
    }

    public int getItemId() {
        return this.itemId;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        super.draw(batch, alpha);
    }

    public String getItemName() {
        return this.itemName;
    }

    public int getPrice() {
        return this.price;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getItemText() {
        return this.itemText;
    }
}
