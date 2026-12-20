package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class LocalMessageBox extends Table {
    public Button cancelButton;
    public boolean choice;
    public Image darken;
    private Group gameUi;
    public Table heading;
    public Table headingTable;
    public Label message;
    public Table messageBox;
    public String messageString;
    public Table messageTable;
    public Button okayButton;
    public float scale = 0.01f;
    public Skin skin;
    public Skin skin2;

    public LocalMessageBox(String titleText, String text, Group ui) {
        this.gameUi = ui;
        this.messageString = text;
        setTransform(true);
        this.messageBox = this;
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        ImageButton.ImageButtonStyle okayButtonStyle = new ImageButton.ImageButtonStyle();
        okayButtonStyle.down = this.skin2.getDrawable("okayButtonRed");
        okayButtonStyle.up = this.skin2.getDrawable("okayButtonGreen");
        setBackground(this.skin2.getDrawable("menuContainerPatch"));
        setSize(640.0f, 480.0f);
        setPosition(640.0f - (getWidth() / 2.0f), 360.0f - (getHeight() / 2.0f));
        setOrigin(640.0f - (getWidth() / 2.0f), 360.0f - (getHeight() / 2.0f));
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.setColor(1.0f, 1.0f, 1.0f, 0.85f);
        this.darken.setTouchable(Touchable.enabled);
        Label.LabelStyle labelStyleLarge = new Label.LabelStyle();
        labelStyleLarge.font = ResourceLoader.getLutFont("large");
        Label.LabelStyle labelStyleMedium = new Label.LabelStyle();
        labelStyleMedium.font = ResourceLoader.getLutFont("medium");
        this.heading = new Table();
        this.heading.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.heading.setSize(290.0f, 136.0f);
        this.heading.setColor(0.5f, 0.9f, 0.5f, 1.0f);
        Label title = new Label(titleText, labelStyleLarge);
        this.heading.add(title).padRight(25.0f).padLeft(25.0f);
        this.messageTable = new Table();
        this.messageTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.message = new Label(this.messageString, labelStyleMedium);
        this.message.setWrap(true);
        this.message.setAlignment(1);
        this.messageTable.add(this.message).fill().width(560.0f);
        add(this.heading).padTop(-50.0f).padBottom(20.0f);
        row();
        add(this.messageTable).expand().fill().padBottom(20.0f);
        row();
        this.okayButton = new ImageButton(okayButtonStyle);
        add(this.okayButton).align(16).size(this.okayButton.getWidth() * 1.0f, this.okayButton.getHeight() * 1.0f);
        row();
        this.okayButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.LocalMessageBox.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalMessageBox.this.messageBox.remove();
                LocalMessageBox.this.darken.remove();
                LocalMessageBox.this.onOkay();
            }
        });
        this.darken.addListener(new ClickListener());
        this.gameUi.addActor(this.darken);
        this.gameUi.addActor(this);
    }

    public LocalMessageBox(boolean yesNoBox, String titleText, String text, Group ui) {
        this.gameUi = ui;
        this.messageString = text;
        setTransform(true);
        this.messageBox = this;
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        ImageButton.ImageButtonStyle okayButtonStyle = new ImageButton.ImageButtonStyle();
        okayButtonStyle.down = this.skin2.getDrawable("okayButtonRed");
        okayButtonStyle.up = this.skin2.getDrawable("okayButtonGreen");
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        setBackground(this.skin2.getDrawable("menuContainerPatch"));
        setSize(640.0f, 480.0f);
        setPosition(640.0f - (getWidth() / 2.0f), 360.0f - (getHeight() / 2.0f));
        setOrigin(640.0f - (getWidth() / 2.0f), 360.0f - (getHeight() / 2.0f));
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.setColor(1.0f, 1.0f, 1.0f, 0.85f);
        this.darken.setTouchable(Touchable.enabled);
        Label.LabelStyle labelStyleLarge = new Label.LabelStyle();
        labelStyleLarge.font = ResourceLoader.getLutFont("large");
        Label.LabelStyle labelStyleMedium = new Label.LabelStyle();
        labelStyleMedium.font = ResourceLoader.getLutFont("medium");
        this.heading = new Table();
        this.heading.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.heading.setSize(290.0f, 136.0f);
        this.heading.setColor(0.5f, 0.5f, 0.7f, 1.0f);
        Label title = new Label(titleText, labelStyleLarge);
        this.heading.add(title).padRight(25.0f).padLeft(25.0f);
        this.messageTable = new Table();
        this.messageTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.message = new Label(this.messageString, labelStyleMedium);
        this.message.setWrap(true);
        this.message.setAlignment(1);
        this.messageTable.add(this.message).fill().width(560.0f);
        add(this.heading).padTop(-50.0f).padBottom(20.0f).colspan(2);
        row();
        add(this.messageTable).expand().fill().padBottom(20.0f).colspan(2);
        row();
        this.okayButton = new ImageButton(okayButtonStyle);
        add(this.okayButton).align(8).size(this.okayButton.getWidth(), this.okayButton.getHeight());
        this.okayButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.LocalMessageBox.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalMessageBox.this.messageBox.remove();
                LocalMessageBox.this.darken.remove();
                LocalMessageBox.this.onOkay();
            }
        });
        this.cancelButton = new ImageButton(backButtonStyle);
        add(this.cancelButton).align(16).size(this.cancelButton.getWidth(), this.cancelButton.getHeight());
        row();
        this.cancelButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.LocalMessageBox.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                LocalMessageBox.this.messageBox.remove();
                LocalMessageBox.this.darken.remove();
                LocalMessageBox.this.choice = false;
                LocalMessageBox.this.onBack();
            }
        });
        this.darken.addListener(new ClickListener());
        this.gameUi.addActor(this.darken);
        this.gameUi.addActor(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        if (this.scale < 1.0f) {
            this.scale = (float) (((double) this.scale) + 0.01d + (0.5d * ((double) this.scale)));
        } else {
            this.scale = 1.0f;
        }
        if (this.scale > 1.0f) {
            this.scale = 1.0f;
        }
        setScale(this.scale);
        this.darken.toFront();
        toFront();
    }

    public void onOkay() {
    }

    public void onBack() {
    }

    public Table getMessageTable() {
        return this.messageTable;
    }
}
