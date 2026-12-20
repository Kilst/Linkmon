package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class LabelWithBg extends Label {
    private Image bgImage;

    public LabelWithBg(CharSequence text, Skin skin, Drawable drawable) {
        super(text, skin);
        this.bgImage = new Image(drawable);
        setAlignment(1);
    }

    public void update() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Label, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        if (this.bgImage != null) {
            this.bgImage.getDrawable().draw(batch, getX(), getY(), getWidth(), getHeight());
        }
        super.draw(batch, alpha);
    }
}
