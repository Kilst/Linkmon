package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class EggButton extends ImageButton {
    private Drawable backImage;
    public int eggId;
    private Drawable selectImage;
    public boolean selected;

    public EggButton(int eggId, Drawable imageUp, Drawable backImage, Drawable selectImage) {
        super(imageUp);
        this.selected = false;
        this.eggId = eggId;
        this.backImage = backImage;
        this.selectImage = selectImage;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ImageButton, com.badlogic.gdx.scenes.scene2d.ui.Button, com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        this.backImage.draw(batch, getX(), getY(), getWidth(), getHeight());
        if (this.selected) {
            this.selectImage.draw(batch, getX(), getY(), getWidth(), getHeight());
        }
        super.draw(batch, alpha);
    }
}
