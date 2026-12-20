package com.linkmon.view.screens.widgets.messages;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class ChatMessageBox extends Actor {
    private Image characterImage;
    private MessageTable chatTable;
    private Image darken;
    private EventManager eManager;
    private int messageType;
    private Skin skin = new Skin();

    public ChatMessageBox(int id, String[] messages, EventManager eManager) {
        this.eManager = eManager;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin.addRegions(uiAtlas);
        this.characterImage = new Image(ResourceLoader.getRegionFromId(id)) { // from class: com.linkmon.view.screens.widgets.messages.ChatMessageBox.1
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (ChatMessageBox.this.characterImage.getX() + ChatMessageBox.this.characterImage.getWidth() > 1280.0f) {
                    ChatMessageBox.this.characterImage.setX(ChatMessageBox.this.characterImage.getX() - (1000.0f * delta));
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
    }

    public void show() {
    }

    public void addToUI(Group gameUi) {
        gameUi.addActor(this.darken);
        this.darken.toFront();
        gameUi.addActor(this.characterImage);
        this.characterImage.toFront();
        gameUi.addActor(this.chatTable);
        this.chatTable.toFront();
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
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public boolean remove() {
        this.darken.remove();
        this.characterImage.remove();
        this.chatTable.remove();
        this.eManager.notify(new MessageEvent(0, this.messageType));
        return super.remove();
    }
}
