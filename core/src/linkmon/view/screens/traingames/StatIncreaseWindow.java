package com.linkmon.view.screens.traingames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.game.GameClass;
import com.linkmon.model.linkmon.BirthDate;
import com.linkmon.view.screens.interfaces.ILinkmonAddedStats;

/* JADX INFO: loaded from: classes.dex */
public class StatIncreaseWindow implements Screen, ILinkmonAddedStats {
    private Label attackLabel;
    public String attackString;
    private Table container;
    private Label defenseLabel;
    public String defenseString;
    private EventManager eManager;
    private GameClass game;
    private Label healthLabel;
    public String healthString;
    private Button okayButton;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Label speedLabel;
    public String speedString;
    private Table statsTable;
    private Group uiGroup;

    public StatIncreaseWindow(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
    }

    private void addListeners() {
        this.okayButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.traingames.StatIncreaseWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                StatIncreaseWindow.this.eManager.notify(new ScreenEvent(0, 0));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container = new Table(this.skin);
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setBackground(this.skin.getDrawable("default-rect"));
        this.statsTable = new Table();
        this.statsTable.setBackground(this.skin.getDrawable("default-rect"));
        this.healthString = "Health: ";
        this.attackString = "Attack: ";
        this.defenseString = "Defense: ";
        this.speedString = "Speed: ";
        this.eManager.notify(new ScreenEvent(2, this));
        this.eManager.notify(new ScreenEvent(8, this));
        this.healthLabel = new Label(this.healthString, this.skin);
        this.attackLabel = new Label(this.attackString, this.skin);
        this.defenseLabel = new Label(this.defenseString, this.skin);
        this.speedLabel = new Label(this.speedString, this.skin);
        this.statsTable.add(this.healthLabel);
        this.statsTable.row();
        this.statsTable.add(this.attackLabel);
        this.statsTable.row();
        this.statsTable.add(this.defenseLabel);
        this.statsTable.row();
        this.statsTable.add(this.speedLabel);
        TextureRegionDrawable okay = new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("okayButton.png"))));
        this.okayButton = new ImageButton(okay);
        this.container.add(this.statsTable).size(Gdx.graphics.getWidth() / 1.2f, (Gdx.graphics.getHeight() / 1.2f) * 1.0f);
        this.container.row();
        this.container.add(this.okayButton).size(128.0f, 64.0f);
        addListeners();
        this.uiGroup.addActor(this.container);
        this.uiGroup.toFront();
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
        this.container.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonAddedStats
    public void getAddedStats(int addedHealth, int addedAttack, int addedDefense, int addedSpeed) {
        this.attackString = String.valueOf(this.attackString) + " + " + addedAttack;
        this.defenseString = String.valueOf(this.defenseString) + " + " + addedDefense;
        this.speedString = String.valueOf(this.speedString) + " + " + addedSpeed;
        this.healthString = String.valueOf(this.healthString) + " + " + addedHealth;
    }

    @Override // com.linkmon.view.screens.interfaces.ILinkmonStats
    public void getLinkmonStats(int id, int health, int attack, int defense, int speed, int careMistakes, BirthDate dob, int rank) {
        this.attackString = String.valueOf(this.attackString) + attack;
        this.defenseString = String.valueOf(this.defenseString) + defense;
        this.speedString = String.valueOf(this.speedString) + speed;
        this.healthString = String.valueOf(this.healthString) + health;
    }
}
