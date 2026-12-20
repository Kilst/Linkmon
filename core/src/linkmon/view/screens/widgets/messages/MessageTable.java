package com.linkmon.view.screens.widgets.messages;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable;
import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.Timer;
import com.linkmon.view.screens.widgets.ScrollingLabel;

/* JADX INFO: loaded from: classes.dex */
public class MessageTable extends Table {
    private TiledDrawable bg;
    private NinePatch border;
    private EventManager eManager;
    private Label heading;
    private boolean isFinished;
    private ScrollingLabel label;
    private String message;
    private Skin skin;
    private Timer timer;
    private Actor window;

    public MessageTable(Skin skin2, EventManager eManager) {
        this.isFinished = false;
        this.window = this;
        this.eManager = eManager;
        this.border = new NinePatch(skin2.getRegion("battleTextWindow"), 12, 12, 12, 12);
        this.bg = new TiledDrawable(skin2.getRegion("battleTextBackground"));
        setWidth(Gdx.graphics.getWidth());
        setHeight(Gdx.graphics.getHeight() / 3.0f);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.window = this;
        setTouchable(Touchable.enabled);
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.messages.MessageTable.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (MessageTable.this.label.isFinished) {
                    if (!MessageTable.this.label.nextMessage()) {
                        MessageTable.this.window.remove();
                        MessageTable.this.isFinished = true;
                        return;
                    }
                    return;
                }
                MessageTable.this.label.instantText();
            }
        });
        this.timer = new Timer(1L, false);
        this.timer.start();
    }

    public MessageTable(Skin skin2, Actor chatMessage, EventManager eManager) {
        this.isFinished = false;
        this.window = this;
        this.eManager = eManager;
        this.border = new NinePatch(skin2.getRegion("battleTextWindow"), 12, 12, 12, 12);
        this.bg = new TiledDrawable(skin2.getRegion("battleTextBackground"));
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.window = chatMessage;
        setTouchable(Touchable.enabled);
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.messages.MessageTable.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                if (MessageTable.this.label.isFinished) {
                    if (!MessageTable.this.label.nextMessage()) {
                        MessageTable.this.window.remove();
                        MessageTable.this.isFinished = true;
                        return;
                    }
                    return;
                }
                MessageTable.this.label.instantText();
            }
        });
        this.timer = new Timer(1L, false);
        this.timer.start();
    }

    public void setText(String message) {
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("medium");
        this.message = message;
        this.label = new ScrollingLabel(message, labelStyle, 0.09f, this.eManager);
        add(this.label).width(getWidth() - 30.0f).align(10).pad(15.0f).expandY();
        this.label.setWrap(true);
    }

    public void setText(String heading, String[] messages) {
        Label.LabelStyle labelStyle1 = new Label.LabelStyle();
        labelStyle1.font = ResourceLoader.getLutFont("medium");
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getLutFont("large");
        this.heading = new Label(heading, labelStyle);
        add(this.heading).align(8).padTop(15.0f).padLeft(15.0f);
        row();
        this.label = new ScrollingLabel(messages, labelStyle1, 0.05f, this.eManager);
        add(this.label).width(getWidth() - 30.0f).align(10).pad(15.0f).expandY();
        this.label.setWrap(true);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        if (this.timer.checkTimer()) {
            this.eManager.notify(new ScreenEvent(ScreenEvents.ADD_PARTICLE_EFFECT, ParticleIds.CHAT_TAP, 1220.0f, 50.0f));
            this.timer.restart();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        batch.setColor(1.0f, 1.0f, 1.0f, 0.95f);
        this.bg.draw(batch, getX() + 11.0f, 11.0f + getY(), getWidth() - 22.0f, getHeight() - 22.0f);
        this.border.draw(batch, getX(), getY(), getWidth(), getHeight());
        batch.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        super.draw(batch, alpha);
    }

    public boolean isFinished() {
        return this.isFinished;
    }

    public void setFinished(boolean isFinished) {
        this.isFinished = isFinished;
    }
}
