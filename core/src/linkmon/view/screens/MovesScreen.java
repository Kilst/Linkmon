package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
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
import com.linkmon.view.screens.widgets.SelectableMoveButton;
import com.linkmon.view.screens.widgets.SelectionTable;

/* JADX INFO: loaded from: classes.dex */
public class MovesScreen implements Screen, IMovesScreen {
    private Button backButton;
    private Image backgroundImage;
    private EventManager eManager;
    private Table rootTable;
    private ScrollPane scrollPane;
    private ScrollPane scrollPaneCurrent;
    Table scrollTable;
    Table scrollTableCurrent;
    private ISelectable selectedItem;
    private Button swapButton;
    private Table table;
    private SelectionTable tableCurrentMoves;
    private SelectionTable tableSelectableMoves;
    private Group uiGroup;
    MovesScreen screen = this;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();

    public MovesScreen(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = this.skin.getFont("default-font");
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        this.backgroundImage = new Image(this.skin2.getDrawable("statsBackground"));
        this.backgroundImage.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.rootTable = new Table();
        this.rootTable.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.rootTable.debug();
        Table heading = new Table();
        heading.setBackground(this.skin2.getDrawable("title"));
        heading.setSize(250.0f, 136.0f);
        Label title = new Label("MOVES", labelStyle);
        heading.add(title).padBottom(15.0f);
        heading.setPosition((Gdx.graphics.getWidth() / 2) - (heading.getWidth() / 2.0f), Gdx.graphics.getHeight() - heading.getHeight());
        this.table = new Table();
        this.table.setBackground(this.skin2.getDrawable("newContainer"));
        this.table.debug();
        this.tableCurrentMoves = new SelectionTable();
        this.tableSelectableMoves = new SelectionTable();
        this.tableSelectableMoves.align(2);
        this.backButton = new TextButton("Back", buttonStyle);
        this.swapButton = new TextButton("Swap", buttonStyle);
        this.scrollTableCurrent = new Table();
        this.scrollTableCurrent.setBackground(this.skin2.getDrawable("tableNoHeading"));
        SelectableMoveButton heading1 = new SelectableMoveButton();
        this.scrollPaneCurrent = new ScrollPane(this.tableCurrentMoves, scrollStyle);
        this.scrollPaneCurrent.setScrollingDisabled(true, false);
        this.scrollTable = new Table();
        this.scrollTable.setBackground(this.skin2.getDrawable("tableNoHeading"));
        SelectableMoveButton heading2 = new SelectableMoveButton();
        this.scrollPane = new ScrollPane(this.tableSelectableMoves, scrollStyle);
        this.scrollPane.setScrollingDisabled(true, false);
        this.table.add(heading).expandX().colspan(2).padTop(-100.0f).size(250.0f, 136.0f);
        this.table.row();
        this.scrollTableCurrent.add(heading1).expandX();
        this.scrollTableCurrent.row();
        this.scrollTableCurrent.add(this.scrollPaneCurrent).expand();
        this.table.add(this.scrollTableCurrent).expand().fill().padLeft(20.0f).padRight(20.0f);
        if (Gdx.graphics.getWidth() <= 500) {
            this.table.row();
        }
        this.scrollTable.add(heading2).expandX();
        this.scrollTable.row();
        this.scrollTable.add(this.scrollPane).expand();
        this.table.add(this.scrollTable).expand().fill().padLeft(20.0f).padRight(20.0f);
        this.table.row();
        this.table.add(this.swapButton).expandX().colspan(2).padTop(20.0f);
        this.table.row();
        this.table.add(this.backButton).expandX().colspan(2).padTop(20.0f).padBottom(-55.0f).padRight(-45.0f).align(20);
        this.rootTable.add(this.table).expand().fill();
        addListeners();
        eManager.notify(new ScreenEvent(11, this));
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MovesScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MovesScreen.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.swapButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MovesScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (((SelectableMoveButton) MovesScreen.this.tableCurrentMoves.getSelectedItem()) != null && ((SelectableMoveButton) MovesScreen.this.tableSelectableMoves.getSelectedItem()) != null) {
                    MovesScreen.this.eManager.notify(new ScreenEvent(13, ((SelectableMoveButton) MovesScreen.this.tableCurrentMoves.getSelectedItem()).getMoveId(), ((SelectableMoveButton) MovesScreen.this.tableSelectableMoves.getSelectedItem()).getMoveId()));
                    MovesScreen.this.tableCurrentMoves.reset();
                    MovesScreen.this.tableSelectableMoves.reset();
                    MovesScreen.this.eManager.notify(new ScreenEvent(11, MovesScreen.this.screen));
                }
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.backgroundImage);
        this.uiGroup.addActor(this.rootTable);
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.tableCurrentMoves.isUpdated()) {
            this.tableSelectableMoves.reset();
            this.eManager.notify(new ScreenEvent(12, ((SelectableMoveButton) this.tableCurrentMoves.getSelectedItem()).getSlot(), this));
            this.tableCurrentMoves.setUpdated(false);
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
        this.backgroundImage.remove();
        this.rootTable.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setLinkmonMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        SelectableMoveButton item = new SelectableMoveButton(id, name, type, slot, damage, ignoreDamage, energy, this.tableCurrentMoves);
        this.tableCurrentMoves.addItem(item);
    }

    @Override // com.linkmon.view.screens.interfaces.IMovesScreen
    public void setChoosableMoves(int id, String name, int type, int slot, int damage, int ignoreDamage, int energy, String effect) {
        SelectableMoveButton item = new SelectableMoveButton(id, name, type, slot, damage, ignoreDamage, energy, this.tableSelectableMoves);
        this.tableSelectableMoves.addItem(item);
    }
}
