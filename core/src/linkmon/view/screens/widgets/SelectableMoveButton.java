package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class SelectableMoveButton extends Table implements ISelectable {
    private Label amount;
    private TextureRegion green;
    private TextButton infoButton;
    private int moveId;
    private String moveName;
    private SelectionTable parent;
    private int slot;
    private int type;
    private boolean selected = false;
    private SelectableMoveButton itemButton = this;

    public SelectableMoveButton(int moveId, String name, int type, int slot, int damage, int ignoreDamage, int energy, SelectionTable view) {
        this.moveId = moveId;
        this.moveName = name;
        this.type = type;
        this.slot = slot;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        new Skin(Gdx.files.internal("Skins/uiskin.json"));
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = skin2.getDrawable("infoButton");
        buttonStyle.down = skin2.getDrawable("infoButton");
        buttonStyle.up = skin2.getDrawable("infoButton");
        buttonStyle.font = ResourceLoader.getLutFont("small");
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        this.infoButton = new TextButton("Info", buttonStyle);
        setTouchable(Touchable.enabled);
        setBackground(skin2.getDrawable("tableButton"));
        this.parent = view;
        Label itemNameLabel = new Label(name, labelStyle);
        Label moveType = new Label(getTypeString(), labelStyle);
        moveType.setAlignment(1);
        Label moveDamage = new Label("Damage: " + damage + "\nIgnore Def: " + ignoreDamage + "\nEnergy Dmg: 0", labelStyle);
        moveDamage.setAlignment(8);
        Label moveIgnoreDamage = new Label(new StringBuilder().append(ignoreDamage).toString(), labelStyle);
        moveIgnoreDamage.setAlignment(1);
        Label moveEnergy = new Label(new StringBuilder().append(energy).toString(), labelStyle);
        moveEnergy.setAlignment(1);
        Image img = new Image(new NinePatch(skin2.getPatch("spacer")));
        img.getColor().a = 0.5f;
        Image img2 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img2.getColor().a = 0.5f;
        Image img3 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img3.getColor().a = 0.5f;
        Image img4 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img4.getColor().a = 0.5f;
        add(itemNameLabel).width(100.0f).pad(5.0f).align(8).expandX();
        itemNameLabel.setTouchable(Touchable.disabled);
        add(img).width(3.0f).height(60.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img.setTouchable(Touchable.disabled);
        add(moveType).width(70.0f).fill();
        add(img2).width(3.0f).height(60.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img2.setTouchable(Touchable.disabled);
        add(moveDamage).width(110.0f).fill();
        add(img4).width(3.0f).height(60.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img4.setTouchable(Touchable.disabled);
        add(moveEnergy).width(50.0f).padRight(15.0f).fill();
        this.green = new TextureRegion(skin2.getRegion("green"));
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.SelectableMoveButton.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                SelectableMoveButton.this.parent.setSelectedItem(SelectableMoveButton.this.itemButton);
            }
        });
    }

    public SelectableMoveButton() {
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        new Skin(Gdx.files.internal("Skins/uiskin.json"));
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        setBackground(skin2.getDrawable("tableButton"));
        setColor(0.3f, 0.3f, 1.0f, 0.75f);
        Label itemNameLabel = new Label("Name", labelStyle);
        itemNameLabel.setAlignment(1);
        Label moveType = new Label("Type", labelStyle);
        moveType.setAlignment(1);
        Label moveDamage = new Label("Damage", labelStyle);
        moveDamage.setAlignment(1);
        Label moveEnergy = new Label("Energy", labelStyle);
        moveEnergy.setAlignment(1);
        Image img = new Image(new NinePatch(skin2.getPatch("spacer")));
        img.getColor().a = 0.5f;
        Image img2 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img2.getColor().a = 0.5f;
        Image img3 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img3.getColor().a = 0.5f;
        Image img4 = new Image(new NinePatch(skin2.getPatch("spacer")));
        img4.getColor().a = 0.5f;
        add(itemNameLabel).width(100.0f).pad(5.0f).align(8).expandX();
        itemNameLabel.setTouchable(Touchable.disabled);
        add(img).width(3.0f).height(30.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img.setTouchable(Touchable.disabled);
        add(moveType).width(70.0f).fill();
        add(img2).width(3.0f).height(30.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img2.setTouchable(Touchable.disabled);
        add(moveDamage).width(110.0f).fill();
        add(img4).width(3.0f).height(30.0f).align(8).padLeft(15.0f).padRight(15.0f);
        img4.setTouchable(Touchable.disabled);
        add(moveEnergy).width(50.0f).padRight(15.0f).fill();
    }

    private String getTypeString() {
        if (this.type == 0) {
            return "No Type";
        }
        if (this.type == 1) {
            return "Fire";
        }
        if (this.type == 2) {
            return "Water";
        }
        if (this.type == 3) {
            return "Electric";
        }
        if (this.type != 4) {
            return HelpText.MINIGAME_HELP;
        }
        return "Earth";
    }

    @Override // com.linkmon.view.screens.widgets.ISelectable
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public int getMoveId() {
        return this.moveId;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        batch.setColor(1.0f, 1.0f, 1.0f, 0.7f);
        if (this.selected) {
            batch.draw(this.green, getX(), getY(), getWidth(), getHeight());
        }
        batch.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        super.draw(batch, alpha);
    }

    public int getType() {
        return this.type;
    }

    public int getSlot() {
        return this.slot;
    }
}
