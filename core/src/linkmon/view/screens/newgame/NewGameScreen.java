package com.linkmon.view.screens.newgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.game.GameClass;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class NewGameScreen implements Screen {
    private Table container;
    private EventManager eManager;
    private GameClass game;
    private Label label;
    private Button okayButton;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();
    private TextField textField;
    private Group uiGroup;

    public NewGameScreen(GameClass game, Group group, EventManager eManager) {
        this.game = game;
        this.eManager = eManager;
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.eManager = eManager;
    }

    public void updateLabel(String text) {
        this.label.setText(text);
    }

    private void addListeners() {
        this.okayButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.newgame.NewGameScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                NewGameScreen.this.game.setScreen(new EggChoiceScreen(NewGameScreen.this.textField.getText(), NewGameScreen.this.uiGroup, NewGameScreen.this.game, NewGameScreen.this.eManager));
                Gdx.input.setOnscreenKeyboardVisible(false);
                NewGameScreen.this.container.remove();
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container = new Table(this.skin);
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.setBackground(this.skin2.getDrawable("container"));
        this.textField = new TextField(HelpText.MINIGAME_HELP, this.skin);
        this.label = new Label("Enter Your Name:", this.skin);
        this.okayButton = new ImageButton(this.skin2.getDrawable("okayButton"));
        this.container.add(this.label);
        this.container.row();
        this.container.add(this.textField);
        this.container.row();
        this.container.add(this.okayButton);
        this.uiGroup.addActor(this.container);
        addListeners();
        this.uiGroup.getStage().setKeyboardFocus(this.textField);
        Gdx.input.setOnscreenKeyboardVisible(true);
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
}
