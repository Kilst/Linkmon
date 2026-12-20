package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.linkmon.view.UIRenderer;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingBackground extends Actor {
    private Texture texture;
    private int updatedX = 0;
    private int updatedY = 0;
    private float speedX = 80.0f;
    private float speedY = 80.0f;

    public ScrollingBackground(Texture tex) {
        this.texture = tex;
    }

    public void setScrollSpeed(float speedX, float speedY) {
        this.speedX = speedX;
        this.speedY = speedY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        super.act(delta);
        if (this.updatedX <= this.texture.getWidth()) {
            this.updatedX = (int) (this.updatedX + (this.speedX * delta));
        } else if (this.updatedX > this.texture.getWidth()) {
            this.updatedX -= this.texture.getWidth();
        }
        if (this.updatedY <= this.texture.getHeight()) {
            this.updatedY = (int) (this.updatedY + (this.speedY * delta));
        } else if (this.updatedY > this.texture.getHeight()) {
            this.updatedY -= this.texture.getHeight();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float parentAlpha) {
        super.draw(batch, parentAlpha);
        batch.draw(this.texture, 0.0f, 0.0f, 1280.0f, 720.0f, this.updatedX, this.updatedY, 1280, UIRenderer.HEIGHT, false, false);
    }
}
