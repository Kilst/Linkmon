package com.linkmon.view.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.LinkmonController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.interfaces.IMovesScreen;
import com.linkmon.view.screens.widgets.LocalMessageBox;
import com.linkmon.view.screens.widgets.MoveTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Move implements Screen, IMovesScreen {
    private ImageButton backButton;
    private Table bottomTable;
    private List<MoveTable> choosableButtonList;
    private Image darken;
    private EventManager eManager;
    private Image heading;
    private Table leftMiddleTable;
    private List<MoveTable> linkmonButtonList;
    private LinkmonController linkmonController;
    private Table middleTable;
    private Table rightMiddleTable;
    private Table rootTable;
    private ScrollPane scrollPane;
    private Table scrollTable;
    private List<MoveTable> showMovesButtonList;
    private ImageButton swapButton;
    private Table topTable;
    private Group ui;
    private int playerMoveId = -1;
    private int newMoveId = -1;
    Skin skin2 = new Skin();

    public Move(Group ui, EventManager eManager, LinkmonController linkmonController) {
        this.eManager = eManager;
        this.linkmonController = linkmonController;
        this.ui = ui;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        this.linkmonButtonList = new ArrayList();
        this.choosableButtonList = new ArrayList();
        this.showMovesButtonList = new ArrayList();
        new Image(this.skin2.getDrawable("menuHeading"));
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
        Image moveImage = new Image(this.skin2.getDrawable("moveImage"));
        Image moveSelectImage = new Image(this.skin2.getDrawable("moveSelectImage"));
        this.topTable.add(moveImage).size(moveImage.getWidth(), moveImage.getHeight()).expand().align(4);
        this.topTable.add(moveSelectImage).size(moveSelectImage.getWidth(), moveSelectImage.getHeight()).expand().align(4);
        this.topTable.row();
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        ImageButton.ImageButtonStyle swapButtonStyle = new ImageButton.ImageButtonStyle();
        swapButtonStyle.up = this.skin2.getDrawable("swapButtonGreen");
        swapButtonStyle.down = this.skin2.getDrawable("swapButtonRed");
        this.swapButton = new ImageButton(swapButtonStyle);
        this.swapButton.setVisible(false);
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        eManager.notify(new ScreenEvent(11, this));
        Iterator<MoveTable> it = this.linkmonButtonList.iterator();
        while (it.hasNext()) {
            this.leftMiddleTable.add(it.next()).expand().fill().pad(5.0f);
            this.leftMiddleTable.row();
        }
        this.scrollTable = new Table();
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        this.scrollPane = new ScrollPane(this.scrollTable, scrollStyle);
        this.scrollPane.setScrollingDisabled(true, false);
        eManager.notify(new ScreenEvent(12, 1, this));
        setShowMovesList();
        this.rightMiddleTable.add(this.scrollPane);
        this.middleTable.add(this.leftMiddleTable).expandY().fillY().pad(20.0f);
        this.middleTable.add(this.rightMiddleTable).expand().fill().pad(20.0f);
        this.bottomTable.add(this.backButton).width(this.backButton.getWidth()).height(this.backButton.getHeight()).expandX().align(8);
        this.bottomTable.add(this.swapButton).width(this.swapButton.getWidth()).height(this.swapButton.getHeight()).expandX().align(16);
        this.rootTable.add(this.topTable).size(1280.0f, 110.0f);
        this.rootTable.row();
        this.rootTable.add(this.middleTable).size(1280.0f, 500.0f);
        this.rootTable.row();
        this.rootTable.add(this.bottomTable).size(1280.0f, 110.0f);
        addListeners();
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.ui.addActor(this.darken);
        this.ui.addActor(this.rootTable);
        this.eManager.notify(new MessageEvent(5, 7));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Move.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Move.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.swapButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.Move.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                Move.this.swapMove();
                Move.this.setShowMovesList();
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.newMoveId != -1 && this.playerMoveId != -1) {
            this.swapButton.setVisible(true);
        } else {
            this.swapButton.setVisible(false);
        }
        if (this.playerMoveId != -1) {
            this.scrollPane.setVisible(true);
        } else {
            this.scrollPane.setVisible(false);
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
        this.darken.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setLinkmonMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        MoveTable button = new MoveTable(this.skin2, id, name, damage, energy, type, effect, this.linkmonButtonList, this, true);
        button.addMoveSwapListener();
        this.linkmonButtonList.add(button);
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setChoosableMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        MoveTable button = new MoveTable(this.skin2, id, name, damage, energy, type, effect, this.choosableButtonList, this, false);
        button.addMoveSwapListener();
        this.choosableButtonList.add(button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShowMovesList() {
        this.showMovesButtonList.clear();
        this.scrollTable.clearChildren();
        for (MoveTable move : this.choosableButtonList) {
            if (move.getId() != this.linkmonButtonList.get(0).getId() && move.getId() != this.linkmonButtonList.get(1).getId() && move.getId() != this.linkmonButtonList.get(2).getId()) {
                this.showMovesButtonList.add(move);
            }
        }
        Iterator<MoveTable> it = this.showMovesButtonList.iterator();
        while (it.hasNext()) {
            this.scrollTable.add(it.next()).expand().pad(5.0f).width(492.0f).height(120.0f);
            this.scrollTable.row();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void swapMove() {
        if (this.newMoveId != -1 && this.playerMoveId != -1) {
            this.linkmonController.swapMove(this.playerMoveId, this.newMoveId);
            new LocalMessageBox("Move Swap", "The moves were swapped.", this.ui);
            this.leftMiddleTable.clearChildren();
            this.linkmonButtonList.clear();
            this.eManager.notify(new ScreenEvent(11, this));
            Iterator<MoveTable> it = this.linkmonButtonList.iterator();
            while (it.hasNext()) {
                this.leftMiddleTable.add(it.next()).expand().fill().pad(5.0f);
                this.leftMiddleTable.row();
            }
            for (MoveTable move : this.choosableButtonList) {
                move.setSelected(false);
                move.setColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
            this.playerMoveId = -1;
            this.newMoveId = -1;
        }
    }

    public void setPlayerMove(int id) {
        this.playerMoveId = id;
    }

    public void setNewMove(int id) {
        this.newMoveId = id;
    }
}
