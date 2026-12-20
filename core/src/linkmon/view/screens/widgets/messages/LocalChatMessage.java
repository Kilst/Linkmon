package com.linkmon.view.screens.widgets.messages;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.Timer;

/* JADX INFO: loaded from: classes.dex */
public class LocalChatMessage extends Actor {
    private Image characterImage;
    private MessageTable chatTable;
    private Image darken;
    private EventManager eManager;
    private Group gameUi;
    private int messageType;
    private Skin skin = new Skin();
    private Timer timer;

    public LocalChatMessage(int id, int messageType, String[] messages, Group gameUi, EventManager eManager) {
        this.gameUi = gameUi;
        this.eManager = eManager;
        this.messageType = messageType;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin.addRegions(uiAtlas);
        this.characterImage = new Image(ResourceLoader.getRegionFromId(id)) { // from class: com.linkmon.view.screens.widgets.messages.LocalChatMessage.1
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (LocalChatMessage.this.characterImage.getX() + LocalChatMessage.this.characterImage.getWidth() > 1280.0f) {
                    LocalChatMessage.this.characterImage.setX(LocalChatMessage.this.characterImage.getX() - (1000.0f * delta));
                }
            }
        };
        this.characterImage.setPosition(1280.0f, 180.0f);
        this.darken = new Image(this.skin.getDrawable("darkenWorld"));
        this.darken.setSize(1280.0f, 720.0f);
        this.darken.getColor().a = 0.7f;
        this.chatTable = new MessageTable(this.skin, this, eManager);
        this.chatTable.setSize(1280.0f, 240.0f);
        this.chatTable.setText("Tinmon", messages);
        this.timer = new Timer(1L, false);
        this.timer.start();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        if (this.timer.checkTimer()) {
            this.eManager.notify(new ScreenEvent(ScreenEvents.ADD_PARTICLE_EFFECT, ParticleIds.CHAT_TAP, 1220.0f, 50.0f));
            this.timer.restart();
        }
    }

    public void show() {
        this.gameUi.addActor(this.darken);
        this.darken.toFront();
        this.gameUi.addActor(this.characterImage);
        this.characterImage.toFront();
        this.gameUi.addActor(this.chatTable);
        this.chatTable.toFront();
        this.gameUi.addActor(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void toFront() {
        super.toFront();
        this.darken.toFront();
        this.characterImage.toFront();
        this.chatTable.toFront();
    }

    public void hide() {
        this.darken.remove();
        this.characterImage.remove();
        this.chatTable.remove();
        remove();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public boolean remove() {
        this.darken.remove();
        this.characterImage.remove();
        this.chatTable.remove();
        return super.remove();
    }
}
