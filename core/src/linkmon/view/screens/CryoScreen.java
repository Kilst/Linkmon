package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.LinkmonController;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.view.screens.interfaces.ILinkmonStats;
import com.linkmon.view.screens.interfaces.IMovesScreen;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.LocalMessageBox;
import com.linkmon.view.screens.widgets.StatWidget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CryoScreen implements Screen, ILinkmonStats, IMovesScreen {
    private AnimationWidget anim;
    private ImageButton backButton;
    private Table bottomTable;
    private int checkedSlot;
    private TextButton current;
    private Image darken;
    private EventManager eManager;
    private Image heading;
    Label.LabelStyle labelStyle;
    private Table leftMiddleTable;
    private LinkmonController linkmonController;
    private Image linkmonRank;
    private Table linkmonTable;
    private Table middleTable;
    Image moveImage;
    private Label moves;
    private Table movesTable;
    private PlayerController playerController;
    private Image rankLabel;
    private Table rightMiddleTable;
    private Table rootTable;
    private ImageButton saveButton;
    private CryoScreen screen = this;
    Skin skin;
    Skin skin2;
    private TextButton slot1;
    private TextButton slot2;
    private TextButton slot3;
    private List<TextButton> slotList;
    private Table statsTable;
    private Table topTable;
    private Group ui;

    public CryoScreen(Group ui, EventManager eManager, PlayerController playerController, LinkmonController linkmonController) {
        this.eManager = eManager;
        this.playerController = playerController;
        this.linkmonController = linkmonController;
        this.ui = ui;
        try {
            AnimationTextureManager.loadLinkmonAnimation(playerController.getCryoLinkmonId(0));
        } catch (Exception e) {
        }
        try {
            AnimationTextureManager.loadLinkmonAnimation(playerController.getCryoLinkmonId(1));
        } catch (Exception e2) {
        }
        try {
            AnimationTextureManager.loadLinkmonAnimation(playerController.getCryoLinkmonId(2));
        } catch (Exception e3) {
        }
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.labelStyle = new Label.LabelStyle();
        this.labelStyle.font = ResourceLoader.getLutFont("large");
        Image heading = new Image(this.skin2.getDrawable("cryoTitle"));
        this.moveImage = new Image(this.skin2.getDrawable("moveImage"));
        this.rootTable = new Table();
        this.rootTable.setSize(1280.0f, 720.0f);
        this.rootTable.setBackground(new Image((Texture) ResourceLoader.assetManager.get("statsBackground.png", Texture.class)).getDrawable());
        this.topTable = new Table();
        this.topTable.setSize(1280.0f, 135.0f);
        this.middleTable = new Table();
        this.middleTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        this.middleTable.setSize(1280.0f, 500.0f);
        this.leftMiddleTable = new Table();
        this.leftMiddleTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.rightMiddleTable = new Table();
        this.rightMiddleTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.bottomTable = new Table();
        this.bottomTable.setSize(1280.0f, 135.0f);
        this.statsTable = new Table();
        this.linkmonTable = new Table();
        this.movesTable = new Table();
        this.rankLabel = new Image(this.skin2.getDrawable("rankLabel"));
        this.linkmonRank = new Image(this.skin2.getDrawable("rank-s"));
        this.topTable.add(heading).width(heading.getWidth()).height(heading.getHeight()).expand().align(8);
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        ImageButton.ImageButtonStyle saveButtonStyle = new ImageButton.ImageButtonStyle();
        saveButtonStyle.down = this.skin2.getDrawable("saveButtonRed");
        saveButtonStyle.up = this.skin2.getDrawable("saveButtonGreen");
        this.saveButton = new ImageButton(saveButtonStyle);
        this.saveButton.setVisible(false);
        this.backButton = new ImageButton(backButtonStyle);
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("blankButtonGreen");
        buttonStyle.down = this.skin2.getDrawable("blankButtonRed");
        buttonStyle.up = this.skin2.getDrawable("blankButton");
        buttonStyle.font = ResourceLoader.getLutFont("large");
        this.current = new TextButton("Current", buttonStyle);
        this.current.setChecked(true);
        this.slot1 = new TextButton("Slot 1", buttonStyle);
        this.slot2 = new TextButton("Slot 2", buttonStyle);
        this.slot3 = new TextButton("Slot 3", buttonStyle);
        this.slotList = new ArrayList();
        this.slotList.add(this.slot1);
        this.slotList.add(this.slot2);
        this.slotList.add(this.slot3);
        this.slotList.add(this.current);
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        this.leftMiddleTable.add(this.current).padBottom(10.0f);
        this.leftMiddleTable.row();
        this.leftMiddleTable.add(this.slot1);
        this.leftMiddleTable.row();
        this.leftMiddleTable.add(this.slot2);
        this.leftMiddleTable.row();
        this.leftMiddleTable.add(this.slot3);
        this.rightMiddleTable.add(this.statsTable);
        this.rightMiddleTable.add(this.linkmonTable).padLeft(100.0f);
        this.rightMiddleTable.add(this.movesTable).expand();
        this.middleTable.add(this.leftMiddleTable).height(460.0f).pad(10.0f).align(8);
        this.middleTable.add(this.rightMiddleTable).height(460.0f).pad(10.0f).expand().fill();
        this.bottomTable.add(this.backButton).width(this.backButton.getWidth()).height(this.backButton.getHeight()).expandX().align(8);
        this.bottomTable.add(this.saveButton).width(this.saveButton.getWidth()).height(this.saveButton.getHeight()).expandX().align(16);
        this.rootTable.add(this.topTable).size(1280.0f, 110.0f);
        this.rootTable.row();
        this.rootTable.add(this.middleTable).size(1280.0f, 500.0f);
        this.rootTable.row();
        this.rootTable.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
        linkmonController.getLinkmonStats(this.screen);
        linkmonController.getLinkmonMoves(this.screen);
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        if (ResourceLoader.assetManager.update()) {
            this.ui.addActor(this.rootTable);
            if (this.playerController.checkHelpFlag(3)) {
                this.playerController.updateHelpFlag(3);
                this.eManager.notify(new MessageEvent(5, 4));
            } else {
                this.eManager.notify(new MessageEvent(5, 5));
            }
        }
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.CryoScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CryoScreen.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.saveButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.CryoScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                boolean z = true;
                if (!CryoScreen.this.playerController.isCryoSlotFilled(CryoScreen.this.checkedSlot)) {
                    CryoScreen.this.playerController.saveCurrentLinkmon(CryoScreen.this.checkedSlot);
                    new LocalMessageBox("Saved", "Saved your current Linkmon!", CryoScreen.this.ui);
                    CryoScreen.this.movesTable.clear();
                    CryoScreen.this.linkmonTable.clear();
                    CryoScreen.this.statsTable.clear();
                    CryoScreen.this.linkmonController.getLinkmonStats(CryoScreen.this.screen);
                    CryoScreen.this.linkmonController.getLinkmonMoves(CryoScreen.this.screen);
                    CryoScreen.this.resetChecked(CryoScreen.this.current);
                    CryoScreen.this.current.setChecked(true);
                    CryoScreen.this.saveButton.setVisible(false);
                    return;
                }
                new LocalMessageBox(z, "Slot Not Empty", "The slot is currently filled.\n\nDo you wish to overwrite\nthe saved Linkmon?", CryoScreen.this.ui) { // from class: com.linkmon.view.screens.CryoScreen.2.1
                    @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                    public void onOkay() {
                        CryoScreen.this.playerController.saveCurrentLinkmon(CryoScreen.this.checkedSlot);
                        new LocalMessageBox("Saved", "The slot was overwritten!", CryoScreen.this.ui);
                        CryoScreen.this.movesTable.clear();
                        CryoScreen.this.linkmonTable.clear();
                        CryoScreen.this.statsTable.clear();
                        CryoScreen.this.linkmonController.getLinkmonStats(CryoScreen.this.screen);
                        CryoScreen.this.linkmonController.getLinkmonMoves(CryoScreen.this.screen);
                        CryoScreen.this.resetChecked(CryoScreen.this.current);
                        CryoScreen.this.current.setChecked(true);
                        CryoScreen.this.saveButton.setVisible(false);
                    }
                };
            }
        });
        this.current.addListener(new ClickListener() { // from class: com.linkmon.view.screens.CryoScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CryoScreen.this.movesTable.clear();
                CryoScreen.this.linkmonTable.clear();
                CryoScreen.this.statsTable.clear();
                CryoScreen.this.linkmonController.getLinkmonStats(CryoScreen.this.screen);
                CryoScreen.this.linkmonController.getLinkmonMoves(CryoScreen.this.screen);
                CryoScreen.this.resetChecked(CryoScreen.this.current);
                CryoScreen.this.saveButton.setVisible(false);
            }
        });
        this.slot1.addListener(new ClickListener() { // from class: com.linkmon.view.screens.CryoScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CryoScreen.this.movesTable.clear();
                CryoScreen.this.linkmonTable.clear();
                CryoScreen.this.statsTable.clear();
                if (CryoScreen.this.playerController.getCryoStats(CryoScreen.this.screen, 0)) {
                    CryoScreen.this.playerController.getCryoMoves(CryoScreen.this.screen, 0);
                } else {
                    Label label = new Label("No saved Linkmon", CryoScreen.this.labelStyle);
                    CryoScreen.this.linkmonTable.add(label).padLeft(label.getWidth() / 2.0f);
                }
                CryoScreen.this.resetChecked(CryoScreen.this.slot1);
                CryoScreen.this.saveButton.setVisible(true);
                CryoScreen.this.checkedSlot = 0;
            }
        });
        this.slot2.addListener(new ClickListener() { // from class: com.linkmon.view.screens.CryoScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CryoScreen.this.movesTable.clear();
                CryoScreen.this.linkmonTable.clear();
                CryoScreen.this.statsTable.clear();
                if (CryoScreen.this.playerController.getCryoStats(CryoScreen.this.screen, 1)) {
                    CryoScreen.this.playerController.getCryoMoves(CryoScreen.this.screen, 1);
                } else {
                    Label label = new Label("No saved Linkmon", CryoScreen.this.labelStyle);
                    CryoScreen.this.linkmonTable.add(label).padLeft(label.getWidth() / 2.0f);
                }
                CryoScreen.this.resetChecked(CryoScreen.this.slot2);
                CryoScreen.this.saveButton.setVisible(true);
                CryoScreen.this.checkedSlot = 1;
            }
        });
        this.slot3.addListener(new ClickListener() { // from class: com.linkmon.view.screens.CryoScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                CryoScreen.this.movesTable.clear();
                CryoScreen.this.linkmonTable.clear();
                CryoScreen.this.statsTable.clear();
                if (CryoScreen.this.playerController.getCryoStats(CryoScreen.this.screen, 2)) {
                    CryoScreen.this.playerController.getCryoMoves(CryoScreen.this.screen, 2);
                } else {
                    Label label = new Label("No saved Linkmon", CryoScreen.this.labelStyle);
                    CryoScreen.this.linkmonTable.add(label).padLeft(label.getWidth() / 2.0f);
                }
                CryoScreen.this.resetChecked(CryoScreen.this.slot3);
                CryoScreen.this.saveButton.setVisible(true);
                CryoScreen.this.checkedSlot = 2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetChecked(TextButton currentChecked) {
        for (TextButton button : this.slotList) {
            if (currentChecked != button) {
                button.setChecked(false);
            } else {
                button.setChecked(true);
            }
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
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
        this.darken.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonStats
    public void getLinkmonStats(int id, int health, int attack, int defense, int speed, int careMistakes, BirthDate dob, int rank) {
        this.linkmonTable.clear();
        this.statsTable.clear();
        StatWidget widget = new StatWidget(this.skin, this.skin2, health, 999, 0);
        this.statsTable.add(widget).pad(-10.0f);
        this.statsTable.row();
        StatWidget widget2 = new StatWidget(this.skin, this.skin2, attack, 99, 1);
        this.statsTable.add(widget2).pad(-10.0f);
        this.statsTable.row();
        StatWidget widget3 = new StatWidget(this.skin, this.skin2, defense, 99, 2);
        this.statsTable.add(widget3).pad(-10.0f);
        this.statsTable.row();
        StatWidget widget4 = new StatWidget(this.skin, this.skin2, speed, 99, 3);
        this.statsTable.add(widget4).pad(-10.0f);
        this.statsTable.row();
        this.anim = new AnimationWidget(id, 0.02631579f);
        switch (rank) {
            case 1:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-e"));
                break;
            case 2:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-d"));
                break;
            case 3:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-c"));
                break;
            case 4:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-b"));
                break;
            case 5:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-a"));
                break;
            case 6:
                this.linkmonRank.setDrawable(this.skin2.getDrawable("rank-s"));
                break;
        }
        this.linkmonTable.add(this.anim).colspan(2).pad(5.0f);
        this.linkmonTable.row();
        this.linkmonTable.add(this.rankLabel).expandX().align(16);
        this.linkmonTable.add(this.linkmonRank).expandX().align(8);
        this.movesTable.add(this.moveImage);
        this.movesTable.row();
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setLinkmonMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("medium");
        this.movesTable.add(new Label(name, labelStyle));
        this.movesTable.row();
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setChoosableMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
    }
}
