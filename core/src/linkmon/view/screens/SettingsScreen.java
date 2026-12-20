package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.PlayerController;
import com.linkmon.controller.services.savesystem.SettingsSaveService;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class SettingsScreen implements Screen {
    private ImageButton backButton;
    private Table bottomTable;
    private Image darken;
    private EventManager eManager;
    private Image heading;
    private Table leftMiddleTable;
    private Table middleTable;
    private Slider musicSlider;
    private ImageButton notifyButton;
    private PlayerController playerController;
    private Table rightMiddleTable;
    private Table rootTable;
    private ScrollPane scrollPane;
    private Table scrollTable;
    private SettingsSaveService settingsController;
    Skin skin2;
    private Slider soundSlider;
    private ImageButton swapButton;
    private TextField textBox;
    private Table topTable;
    private Group ui;

    public SettingsScreen(Group ui, EventManager eManager, SettingsSaveService settingsController, PlayerController playerController) {
        this.eManager = eManager;
        this.ui = ui;
        this.settingsController = settingsController;
        this.playerController = playerController;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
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
        this.heading = new Image(this.skin2.getDrawable("settingsHeading"));
        this.topTable.add(this.heading).expandX().align(8);
        ImageButton.ImageButtonStyle backButtonStyle = new ImageButton.ImageButtonStyle();
        backButtonStyle.down = this.skin2.getDrawable("backButtonGreen");
        backButtonStyle.up = this.skin2.getDrawable("backButtonRed");
        this.backButton = new ImageButton(backButtonStyle);
        this.swapButton = new ImageButton(backButtonStyle);
        this.swapButton.setVisible(false);
        this.darken = new Image(this.skin2.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        this.scrollTable = new Table();
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        this.scrollPane = new ScrollPane(this.scrollTable, scrollStyle);
        this.scrollPane.setScrollingDisabled(true, false);
        Label volumeLabel = new Label("Sound Volume: ", labelStyle);
        Label musicVolumeLabel = new Label("Music Volume: ", labelStyle);
        Slider.SliderStyle sliderStyle = new Slider.SliderStyle();
        sliderStyle.knob = this.skin2.getDrawable("sliderKnob");
        sliderStyle.background = this.skin2.getDrawable("sliderBackground");
        this.soundSlider = new Slider(0.0f, 100.0f, 1.0f, false, sliderStyle);
        this.soundSlider.setValue(settingsController.getSoundVolume() * 100.0f);
        InputListener stopTouchDown = new InputListener() { // from class: com.linkmon.view.screens.SettingsScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                event.stop();
                return false;
            }
        };
        this.soundSlider.addListener(stopTouchDown);
        this.musicSlider = new Slider(0.0f, 100.0f, 1.0f, false, sliderStyle);
        this.musicSlider.setValue(settingsController.getMusicVolume() * 100.0f);
        this.musicSlider.addListener(stopTouchDown);
        Label label = new Label("Player Name:", labelStyle);
        TextField.TextFieldStyle textFieldStyle = new TextField.TextFieldStyle();
        textFieldStyle.background = skin.getDrawable("textfield");
        textFieldStyle.font = ResourceLoader.getLutFont("medium");
        textFieldStyle.fontColor = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        textFieldStyle.cursor = skin.getDrawable("cursor");
        this.textBox = new TextField(playerController.getPlayerName(), textFieldStyle) { // from class: com.linkmon.view.screens.SettingsScreen.2
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (SettingsScreen.this.textBox.getText().length() > 8) {
                    SettingsScreen.this.textBox.setText(SettingsScreen.this.textBox.getText().substring(0, 8));
                    SettingsScreen.this.textBox.setCursorPosition(SettingsScreen.this.textBox.getText().length());
                }
            }
        };
        Label nameMax = new Label("(Max chars 8)", skin);
        ImageButton.ImageButtonStyle checkBoxStyle = new ImageButton.ImageButtonStyle();
        checkBoxStyle.down = this.skin2.getDrawable("checkBoxPressed");
        checkBoxStyle.up = this.skin2.getDrawable("checkBoxUnChecked");
        checkBoxStyle.checked = this.skin2.getDrawable("checkBoxChecked");
        Label disablePushLabel = new Label("Disable Push Notifications:", labelStyle);
        this.notifyButton = new ImageButton(checkBoxStyle);
        this.notifyButton.setChecked(settingsController.getDisablePushNotifications());
        this.scrollTable.add(volumeLabel).align(8);
        this.scrollTable.add(this.soundSlider).minWidth(400.0f);
        this.scrollTable.row();
        this.scrollTable.add(musicVolumeLabel).padTop(50.0f).align(8);
        this.scrollTable.add(this.musicSlider).minWidth(400.0f).padTop(50.0f);
        this.scrollTable.row();
        this.scrollTable.add(label).padTop(50.0f).align(8);
        this.scrollTable.add(this.textBox).minWidth(400.0f).padTop(50.0f);
        this.scrollTable.add(nameMax).padLeft(15.0f).padTop(50.0f);
        this.scrollTable.row();
        this.scrollTable.add(disablePushLabel).padTop(50.0f);
        this.scrollTable.add(this.notifyButton).padLeft(15.0f).padTop(50.0f);
        this.scrollTable.row();
        this.rightMiddleTable.add(this.scrollPane);
        this.middleTable.add(this.scrollPane).expand();
        this.bottomTable.add(this.backButton).width(this.backButton.getWidth()).height(this.backButton.getHeight()).expandX().align(8);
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
    }

    private void addListeners() {
        this.backButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.SettingsScreen.3
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                SettingsScreen.this.playerController.setName(SettingsScreen.this.textBox.getText());
                SettingsScreen.this.eManager.notify(new ScreenEvent(0, 24));
            }
        });
        this.soundSlider.addListener(new ChangeListener() { // from class: com.linkmon.view.screens.SettingsScreen.4
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ChangeListener
            public void changed(ChangeListener.ChangeEvent event, Actor actor) {
                SettingsScreen.this.settingsController.setSoundVolume(SettingsScreen.this.soundSlider.getValue() / 100.0f);
            }
        });
        this.musicSlider.addListener(new ChangeListener() { // from class: com.linkmon.view.screens.SettingsScreen.5
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ChangeListener
            public void changed(ChangeListener.ChangeEvent event, Actor actor) {
                SettingsScreen.this.settingsController.setMusicVolume(SettingsScreen.this.musicSlider.getValue() / 100.0f);
            }
        });
        this.notifyButton.addListener(new ChangeListener() { // from class: com.linkmon.view.screens.SettingsScreen.6
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ChangeListener
            public void changed(ChangeListener.ChangeEvent event, Actor actor) {
                SettingsScreen.this.settingsController.setDisablePushNotifications(SettingsScreen.this.notifyButton.isChecked());
            }
        });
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
}
