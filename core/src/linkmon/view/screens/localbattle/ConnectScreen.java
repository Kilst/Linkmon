package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.controller.ControllerEvent;
import com.linkmon.eventmanager.network.NetworkEvent;
import com.linkmon.eventmanager.network.NetworkListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.view.screens.interfaces.IOnlineScreen;
import com.linkmon.view.screens.widgets.AnimationWidget;

/* JADX INFO: loaded from: classes.dex */
public class ConnectScreen implements Screen, IOnlineScreen, NetworkListener {
    private Button cancelButton;
    private boolean connected;
    private Table container;
    EventManager eManager;
    private Label label;
    AnimationWidget load;
    private Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    private Group uiGroup;

    public ConnectScreen(Group group, EventManager eManager) {
        this.connected = false;
        this.eManager = eManager;
        this.uiGroup = group;
        this.connected = false;
        eManager.addNetworkListener(this);
    }

    public void updateLabel(String text) {
        this.label.setText(text);
    }

    private void addListeners() {
        this.cancelButton.addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.ConnectScreen.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                ConnectScreen.this.eManager.notify(new ControllerEvent(99));
                ConnectScreen.this.eManager.notify(new ScreenEvent(0, 0));
            }
        });
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        this.container = new Table(this.skin);
        this.container.setSize(1280.0f, 720.0f);
        this.container.setBackground(this.skin.getDrawable("default-rect"));
        this.label = new Label("Connecting..", this.skin);
        this.label.setSize(1280.0f, 720.0f);
        this.cancelButton = new TextButton("Cancel", this.skin);
        this.load = new AnimationWidget(Gdx.files.internal("Animations/Loading/loading.pack"), 0.5f);
        this.load.setPosition(640.0f - (this.load.getWidth() / 2.0f), 0.0f);
        this.container.add(this.label);
        this.container.row();
        this.container.add(this.cancelButton);
        this.container.row();
        this.uiGroup.addActor(this.container);
        this.uiGroup.addActor(this.load);
        addListeners();
        this.eManager.notify(new ScreenEvent(100));
        Gdx.app.log("ConnectScreen", "Connecting!");
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        this.load.act(delta);
        if (this.connected) {
            this.eManager.notify(new ScreenEvent(0, 3));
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
        this.label.remove();
        this.load.remove();
        this.container.remove();
        this.eManager.removeNetworkListener(this);
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }

    public boolean isConnected() {
        return this.connected;
    }

    public void setConnected(boolean connected) {
        this.connected = connected;
    }

    @Override // com.linkmon.eventmanager.network.NetworkListener
    public boolean onNotify(NetworkEvent event) {
        switch (event.eventId) {
            case 55:
                setConnected(true);
                break;
        }
        return false;
    }
}
