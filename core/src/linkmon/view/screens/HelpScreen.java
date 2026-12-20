package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class HelpScreen implements Screen {
    private Button backButton;
    private Image backgroundImage;
    private Button battleHelpButton;
    private Button cleanAndPatHelpButton;
    private EventManager eManager;
    private Button evolutionHelpButton;
    private Button feedHelpButton;
    private Button miniGameHelpButton;
    private Button poopHelpButton;
    private Table rootTable;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Skin skin2 = new Skin();
    private Button sleepHelpButton;
    private Table table;
    private Table textTable;
    private Button thoughtHelpButton;
    private Button trainingHelpButton;
    private Group uiGroup;

    public HelpScreen(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("blankButton");
        buttonStyle.down = this.skin2.getDrawable("blankButtonRed");
        buttonStyle.up = this.skin2.getDrawable("blankButton");
        buttonStyle.font = ResourceLoader.getLutFont("large");
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.backgroundImage = new Image((Texture) ResourceLoader.assetManager.get("statsBackground.png", Texture.class));
        this.backgroundImage.setSize(1280.0f, 720.0f);
        this.rootTable = new Table();
        this.rootTable.setSize(1280.0f, 720.0f);
        Table heading = new Table();
        heading.setBackground(this.skin2.getDrawable("title"));
        heading.setSize(250.0f, 136.0f);
        new Label("ITEMS", this.skin);
        this.table = new Table();
        Table middleTable = new Table();
        Table middleLeftTable = new Table();
        middleLeftTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        Table middleRightTable = new Table();
        middleRightTable.setBackground(this.skin2.getDrawable("menuContainerPatch"));
        Table buttonTable = new Table();
        buttonTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        this.textTable = new Table();
        this.textTable.setBackground(this.skin2.getDrawable("menuContainerInnerPatch"));
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        ScrollPane scrollPane = new ScrollPane(buttonTable, scrollStyle);
        scrollPane.setScrollingDisabled(true, false);
        ScrollPane scrollPaneRight = new ScrollPane(this.textTable, scrollStyle);
        scrollPane.setScrollingDisabled(true, false);
        this.thoughtHelpButton = new TextButton("Needs", buttonStyle);
        this.feedHelpButton = new TextButton("Feeding", buttonStyle);
        this.poopHelpButton = new TextButton("Poops", buttonStyle);
        this.cleanAndPatHelpButton = new TextButton("Cleaning/Patting", buttonStyle);
        this.miniGameHelpButton = new TextButton("Mini Games", buttonStyle);
        this.evolutionHelpButton = new TextButton("Evolution", buttonStyle);
        this.battleHelpButton = new TextButton("Battle", buttonStyle);
        this.sleepHelpButton = new TextButton("Sleep", buttonStyle);
        this.trainingHelpButton = new TextButton("Training", buttonStyle);
        this.backButton = new ImageButton(backButtonStyle);
        buttonTable.add(this.thoughtHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.feedHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.poopHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.cleanAndPatHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.evolutionHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.battleHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.sleepHelpButton).expandX().fillX();
        buttonTable.row();
        buttonTable.add(this.trainingHelpButton).expandX().fillX();
        middleLeftTable.add(scrollPane).expand().fill();
        middleRightTable.add(scrollPaneRight).expand().fill();
        middleTable.add(middleLeftTable);
        middleTable.add(middleRightTable).expand().fill();
        Table bottomTable = new Table();
        bottomTable.add(this.backButton).expandX().align(12);
        this.table.add(heading).expandX().fill().height(110.0f);
        this.table.row();
        this.table.add(middleTable).expandX().fill().height(500.0f);
        this.table.row();
        this.table.add(bottomTable).expandX().fill().height(110.0f);
        this.rootTable.add(this.table).expand().fill();
        addListeners();
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.thoughtHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Needs Help", HelpText.THOUGHT_HELP);
            }
        });
        this.feedHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Feed Help", HelpText.FEED_HELP);
            }
        });
        this.poopHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Poop Help", HelpText.POOP_HELP);
            }
        });
        this.cleanAndPatHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Cleaning and Patting Help", HelpText.PATTING_AND_CLEANING_HELP);
            }
        });
        this.miniGameHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Mini Game Help", HelpText.MINIGAME_HELP);
            }
        });
        this.evolutionHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.7
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Evolution Help", HelpText.EVOLUTION_HELP);
            }
        });
        this.battleHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.8
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Battle Help", HelpText.BATTLE_HELP);
            }
        });
        this.sleepHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.9
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Sleep Help", HelpText.SLEEP_HELP);
            }
        });
        this.trainingHelpButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.HelpScreen.10
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                HelpScreen.this.updateTextTable("Training Help", HelpText.TRAINING_HELP);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextTable(String heading, String text) {
        this.textTable.clear();
        Label.LabelStyle style = new Label.LabelStyle();
        style.font = ResourceLoader.getLutFont("large");
        Label headingLabel = new Label(heading, style);
        headingLabel.setColor(0.96062994f, 0.9527559f, 0.2519685f, 1.0f);
        this.textTable.add(headingLabel).expandX();
        this.textTable.row();
        style.font = ResourceLoader.getLutFont("medium");
        Label helpText = new Label(text, style);
        helpText.setWrap(true);
        this.textTable.add(helpText).expand().fill().align(8);
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.backgroundImage);
        this.uiGroup.addActor(this.rootTable);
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
        this.backgroundImage.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
