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
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.ScrollingBackground;

/* JADX INFO: loaded from: classes.dex */
public class MiniGameSelectScreen implements Screen {
    private Button backButton;
    private Table buttonsTable;
    private Table container;
    private Button duckRacingButton;
    private Label duckRacingHeading;
    private Image duckRacingImage;
    private Label duckRacingInfo;
    EventManager eManager;
    private Table infoTable;
    private TextButton play;
    private Button ringGrabButton;
    private Label ringGrabHeading;
    private Image ringGrabImage;
    private Label ringGrabInfo;
    private ScrollingBackground scrolling;
    private int selectedGameId;
    private int selectedGameUi;
    private Group uiGroup;

    public MiniGameSelectScreen(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        Texture texture = new Texture(Gdx.files.internal("UI/shopBackground.png"));
        texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.scrolling = new ScrollingBackground(texture);
        this.container = new Table();
        this.container.setSize(1280.0f, 720.0f);
        this.buttonsTable = new Table();
        this.buttonsTable.setBackground(skin2.getDrawable("menuContainerPatch"));
        this.duckRacingButton = new ImageButton(skin2.getDrawable("duckRacingButton"));
        this.ringGrabButton = new ImageButton(skin2.getDrawable("ringGrabButton"));
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = skin2.getDrawable("blankButton");
        buttonStyle.down = skin2.getDrawable("blankButtonRed");
        buttonStyle.up = skin2.getDrawable("blankButtonGreen");
        buttonStyle.font = labelStyle.font;
        this.play = new TextButton("Play!", buttonStyle);
        this.infoTable = new Table();
        this.infoTable.setBackground(skin2.getDrawable("menuContainerInnerPatch"));
        this.duckRacingImage = new Image(skin2.getDrawable("duckRacingPreview"));
        this.ringGrabImage = new Image(skin2.getDrawable("ringGrabPreview"));
        Label.LabelStyle style = new Label.LabelStyle();
        style.font = ResourceLoader.getLutFont("large");
        Label.LabelStyle smallStyle = new Label.LabelStyle();
        smallStyle.font = ResourceLoader.getLutFont("medium");
        this.duckRacingHeading = new Label("Duck Racing", style);
        this.ringGrabHeading = new Label("Ring Grab", style);
        this.duckRacingInfo = new Label("Just keep tapping the screen to move the duck.\nCross the finish line first to win.", smallStyle);
        this.ringGrabInfo = new Label("Tap the side of the screen you wish to move to.\nOne tap per velocity change.\nAvoid fireballs, collect rings.", smallStyle);
        this.buttonsTable.add(this.duckRacingButton).expandX();
        this.buttonsTable.add(this.ringGrabButton).expandX();
        this.buttonsTable.row();
        this.buttonsTable.add(this.infoTable).colspan(2).expand().fill();
        this.container.add(this.buttonsTable).expand().fill();
        this.container.row();
        this.container.add(this.backButton).align(12);
        addListeners();
        buildInfoTable(this.ringGrabHeading, this.ringGrabInfo, this.ringGrabImage);
        this.selectedGameId = 1;
        this.selectedGameUi = 27;
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MiniGameSelectScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameSelectScreen.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.play.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MiniGameSelectScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameSelectScreen.this.eManager.notify(new ScreenEvent(203, MiniGameSelectScreen.this.selectedGameId));
                MiniGameSelectScreen.this.eManager.notify(new ScreenEvent(0, MiniGameSelectScreen.this.selectedGameUi));
            }
        });
        this.ringGrabButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MiniGameSelectScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameSelectScreen.this.buildInfoTable(MiniGameSelectScreen.this.ringGrabHeading, MiniGameSelectScreen.this.ringGrabInfo, MiniGameSelectScreen.this.ringGrabImage);
                MiniGameSelectScreen.this.selectedGameId = 1;
                MiniGameSelectScreen.this.selectedGameUi = 27;
            }
        });
        this.duckRacingButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.MiniGameSelectScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MiniGameSelectScreen.this.buildInfoTable(MiniGameSelectScreen.this.duckRacingHeading, MiniGameSelectScreen.this.duckRacingInfo, MiniGameSelectScreen.this.duckRacingImage);
                MiniGameSelectScreen.this.selectedGameId = 0;
                MiniGameSelectScreen.this.selectedGameUi = 26;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildInfoTable(Label heading, Label info, Image image) {
        this.infoTable.clearChildren();
        Table textTable = new Table();
        textTable.add(heading).colspan(2).padBottom(30.0f);
        textTable.row();
        textTable.add(info);
        this.infoTable.add(image);
        this.infoTable.add(textTable).expand().align(2);
        this.infoTable.row();
        this.infoTable.add(this.play).expandX().colspan(2).align(16);
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.scrolling);
        this.uiGroup.addActor(this.container);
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
        this.scrolling.remove();
        this.container.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
