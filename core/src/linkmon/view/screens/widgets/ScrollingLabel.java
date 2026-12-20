package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.view.HelpText;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingLabel extends Label {
    private int counter;
    private EventManager eManager;
    private float elapsedTime;
    private int i;
    public boolean isFinished;
    private ScrollingLabel label;
    private String[] messages;
    private CharSequence scrollText;
    private float textSpeed;

    public ScrollingLabel(CharSequence text, Skin skin, float textSpeed, EventManager eManager) {
        super(HelpText.MINIGAME_HELP, skin);
        this.elapsedTime = 0.0f;
        this.counter = 0;
        this.isFinished = false;
        this.label = this;
        this.i = 0;
        this.scrollText = text;
        this.textSpeed = textSpeed;
        this.i++;
        this.eManager = eManager;
    }

    public ScrollingLabel(String[] messages, Skin skin, float textSpeed, EventManager eManager) {
        super(HelpText.MINIGAME_HELP, skin);
        this.elapsedTime = 0.0f;
        this.counter = 0;
        this.isFinished = false;
        this.label = this;
        this.i = 0;
        this.messages = messages;
        this.textSpeed = textSpeed;
        this.scrollText = messages[this.i];
        this.i++;
        this.eManager = eManager;
    }

    public ScrollingLabel(String message, Label.LabelStyle labelStyle, float textSpeed, EventManager eManager) {
        super(HelpText.MINIGAME_HELP, labelStyle);
        this.elapsedTime = 0.0f;
        this.counter = 0;
        this.isFinished = false;
        this.label = this;
        this.i = 0;
        this.scrollText = message;
        this.textSpeed = textSpeed;
        this.i++;
        this.eManager = eManager;
    }

    public ScrollingLabel(String[] messages, Label.LabelStyle labelStyle, float textSpeed, EventManager eManager) {
        super(HelpText.MINIGAME_HELP, labelStyle);
        this.elapsedTime = 0.0f;
        this.counter = 0;
        this.isFinished = false;
        this.label = this;
        this.i = 0;
        this.messages = messages;
        this.textSpeed = textSpeed;
        this.scrollText = messages[this.i];
        this.i++;
        this.eManager = eManager;
    }

    public void instantText() {
        if (!this.isFinished) {
            this.label.setText(this.scrollText);
            this.counter = this.scrollText.length();
        }
    }

    public boolean nextMessage() {
        if (this.i >= this.messages.length) {
            return false;
        }
        this.scrollText = this.messages[this.i];
        this.i++;
        this.isFinished = false;
        setText(HelpText.MINIGAME_HELP);
        this.counter = 0;
        return true;
    }

    private void updateText() {
        if (this.counter < this.scrollText.length() && !this.isFinished) {
            this.elapsedTime += Gdx.graphics.getDeltaTime();
            if (this.elapsedTime > this.textSpeed) {
                setText(new StringBuilder().append((Object) getText()).append((Object) this.scrollText.subSequence(this.counter, this.counter + 1)).toString());
                this.elapsedTime = 0.0f;
                this.counter++;
                this.eManager.notify(new ScreenEvent(ScreenEvents.TEXT_TICK));
                return;
            }
            return;
        }
        this.isFinished = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Label, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        super.draw(batch, alpha);
        updateText();
    }
}
