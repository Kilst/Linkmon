package com.linkmon.view.screens.traingames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.Timer;
import com.linkmon.view.screens.widgets.ExpandingTextWidget;

/* JADX INFO: loaded from: classes.dex */
public class DefenseTrainWindow implements Screen {
    private Table actorTable;
    private Image background;
    private Table container;
    private EventManager eManager;
    private Skin skin2;
    private Button stopButton;
    private SwingTimer swing;
    private ExpandingTextWidget text;
    private Timer timer;
    private int trainingBagHealth = 20;
    private Group uiGroup;

    public DefenseTrainWindow(Group group, EventManager eManager) {
        this.eManager = eManager;
        this.uiGroup = group;
        Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.container = new Table(skin);
        this.container.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.background = new Image(this.skin2.getDrawable("trainingBackground"));
        this.background.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.actorTable = new Table();
        this.actorTable.setBackground(skin.getDrawable("default-rect"));
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.checked = this.skin2.getDrawable("button");
        buttonStyle.down = this.skin2.getDrawable("button");
        buttonStyle.up = this.skin2.getDrawable("button");
        buttonStyle.font = skin.getFont("default-font");
        this.stopButton = new TextButton("Stop", buttonStyle);
        this.swing = new SwingTimer(800);
        this.actorTable.add(this.swing).size(800.0f, 60.0f).expand().align(4);
        this.actorTable.row();
        this.actorTable.add(this.stopButton);
        this.container.add(this.actorTable).expand().fillX().align(4);
        addListeners();
    }

    private void addListeners() {
        this.stopButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.traingames.DefenseTrainWindow.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (DefenseTrainWindow.this.swing.getSineNum() > 350 && DefenseTrainWindow.this.swing.getSineNum() < 450) {
                    DefenseTrainWindow.this.eManager.notify(new ScreenEvent(7, 2));
                    DefenseTrainWindow.this.text = new ExpandingTextWidget(DefenseTrainWindow.this.skin2.getDrawable("winImage"));
                } else {
                    DefenseTrainWindow.this.text = new ExpandingTextWidget(DefenseTrainWindow.this.skin2.getDrawable("loseImage"));
                }
                DefenseTrainWindow.this.text.setPosition((Gdx.graphics.getWidth() / 2) - (DefenseTrainWindow.this.text.getWidth() / 2.0f), (Gdx.graphics.getHeight() / 2) - (DefenseTrainWindow.this.text.getHeight() / 2.0f));
                DefenseTrainWindow.this.uiGroup.addActor(DefenseTrainWindow.this.text);
                DefenseTrainWindow.this.timer = new Timer(7L, false);
                DefenseTrainWindow.this.timer.start();
                DefenseTrainWindow.this.stopButton.setTouchable(Touchable.disabled);
                return true;
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.uiGroup.addActor(this.background);
        this.uiGroup.addActor(this.container);
        this.uiGroup.toFront();
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (this.timer != null && this.timer.checkTimer()) {
            this.eManager.notify(new ScreenEvent(0, 0));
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
        this.text.remove();
        this.container.remove();
        this.background.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
