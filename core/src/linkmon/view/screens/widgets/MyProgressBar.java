package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

/* JADX INFO: loaded from: classes.dex */
public class MyProgressBar extends Table {
    private Image full;
    private float progress;
    private float targetProgress;
    private final int patchNinePixelPad = 3;
    private boolean updated = false;

    public MyProgressBar(Skin skin, int progress, int targetProgress) {
        setBackground(skin.getDrawable("progressBarBorder"));
        this.full = new Image(skin.getDrawable("progressBarFill"));
        this.progress = progress;
        this.targetProgress = targetProgress;
        add(this.full).expand().fillY().align(8);
    }

    public void update(int progress) {
        this.progress = progress;
        this.updated = true;
    }

    public void setTarget(int targetProgress) {
        this.targetProgress = targetProgress;
        this.updated = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        super.draw(batch, alpha);
        if (this.updated) {
            this.full.setWidth((this.progress / this.targetProgress) * (getWidth() - 6.0f));
            this.updated = false;
        }
    }

    public float getProgress() {
        return this.progress;
    }
}
