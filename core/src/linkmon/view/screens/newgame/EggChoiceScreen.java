package com.linkmon.view.screens.newgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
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
import com.linkmon.game.GameClass;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.EggButton;
import com.linkmon.view.screens.widgets.ReverseVignette;

/* JADX INFO: loaded from: classes.dex */
public class EggChoiceScreen implements Screen {
    private Table container;
    private EventManager eManager;
    private Button egg1;
    private Button egg2;
    private Button egg3;
    private GameClass game;
    private Label label;
    private Button okayButton;
    private String playerName;
    private Group uiGroup;
    private ReverseVignette vignette;
    private int eggId = -1;
    private boolean startGame = false;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();

    public EggChoiceScreen(String playerName, Group uiGroup, GameClass game, EventManager eManager) {
        this.eManager = eManager;
        this.game = game;
        this.uiGroup = uiGroup;
        this.playerName = playerName;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container = new Table();
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.container.background(this.skin2.getDrawable("container"));
        this.label = new Label("Choose an Egg:", this.skin);
        this.label.setFontScale(1.4f);
        this.egg1 = new EggButton(0, new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("spottedEgg.png")))), this.skin2.getDrawable("container"), new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("selectedEggBackground.png")))));
        this.egg2 = new EggButton(0, new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("spottedEgg.png")))), this.skin2.getDrawable("container"), new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("selectedEggBackground.png")))));
        this.egg3 = new EggButton(0, new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("spottedEgg.png")))), this.skin2.getDrawable("container"), new TextureRegionDrawable(new TextureRegion(new Texture(Gdx.files.internal("selectedEggBackground.png")))));
        this.okayButton = new ImageButton(this.skin2.getDrawable("okayButton"));
        this.container.add(this.label).colspan(3).align(2);
        this.container.row();
        this.container.add(this.egg1).expand();
        this.container.add(this.egg2).expand();
        this.container.add(this.egg3).expand();
        this.container.row();
        this.container.add(this.okayButton).colspan(3).align(16);
        this.uiGroup.addActor(this.container);
        this.vignette = new ReverseVignette(this.skin2);
        this.vignette.tint(1.0f, 0.0f, 0.0f);
        this.vignette.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        addListeners();
    }

    private void addListeners() {
        this.okayButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.newgame.EggChoiceScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (EggChoiceScreen.this.eggId != -1) {
                    EggChoiceScreen.this.uiGroup.addActor(EggChoiceScreen.this.vignette);
                    EggChoiceScreen.this.startGame = true;
                }
            }
        });
        this.egg1.addListener(new ClickListener() { // from class: com.linkmon.view.screens.newgame.EggChoiceScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                EggChoiceScreen.this.eggId = ((EggButton) EggChoiceScreen.this.egg1).eggId;
                ((EggButton) EggChoiceScreen.this.egg1).selected = true;
                ((EggButton) EggChoiceScreen.this.egg2).selected = false;
                ((EggButton) EggChoiceScreen.this.egg3).selected = false;
            }
        });
        this.egg2.addListener(new ClickListener() { // from class: com.linkmon.view.screens.newgame.EggChoiceScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                EggChoiceScreen.this.eggId = ((EggButton) EggChoiceScreen.this.egg2).eggId;
                ((EggButton) EggChoiceScreen.this.egg1).selected = false;
                ((EggButton) EggChoiceScreen.this.egg2).selected = true;
                ((EggButton) EggChoiceScreen.this.egg3).selected = false;
            }
        });
        this.egg3.addListener(new ClickListener() { // from class: com.linkmon.view.screens.newgame.EggChoiceScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                EggChoiceScreen.this.eggId = ((EggButton) EggChoiceScreen.this.egg3).eggId;
                ((EggButton) EggChoiceScreen.this.egg1).selected = false;
                ((EggButton) EggChoiceScreen.this.egg2).selected = false;
                ((EggButton) EggChoiceScreen.this.egg3).selected = true;
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.startGame) {
            this.vignette.play();
            if (this.vignette.isFinished()) {
                Gdx.input.setOnscreenKeyboardVisible(false);
                this.container.remove();
            }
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
        this.vignette.remove();
        this.container.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
