package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

/* JADX INFO: loaded from: classes.dex */
public class ReverseVignette extends Actor {
    private boolean finishedLoading = false;
    private Image lighten;
    private Image vignette;

    public ReverseVignette(Skin skin2) {
        this.vignette = new Image(skin2.getDrawable("whiteReverseVignette")) { // from class: com.linkmon.view.screens.widgets.ReverseVignette.1
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (ReverseVignette.this.vignette.getColor().a <= 1.0f) {
                    Color color = ReverseVignette.this.vignette.getColor();
                    color.a = (float) (((double) color.a) + 0.003d);
                }
            }
        };
        this.vignette.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.vignette.getColor().a = 0.3f;
        this.lighten = new Image(skin2.getDrawable("lighten")) { // from class: com.linkmon.view.screens.widgets.ReverseVignette.2
            @Override // com.badlogic.gdx.scenes.scene2d.Actor
            public void act(float delta) {
                if (ReverseVignette.this.lighten.getColor().a <= 1.0f) {
                    Color color = ReverseVignette.this.lighten.getColor();
                    color.a = (float) (((double) color.a) + 0.003d);
                } else {
                    ReverseVignette.this.finishedLoading = true;
                }
            }
        };
        this.lighten.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.lighten.getColor().a = 0.0f;
    }

    public void tint(float r, float g, float b) {
        this.lighten.setColor(r, g, b, this.lighten.getColor().a);
        this.vignette.setColor(r, g, b, this.vignette.getColor().a);
    }

    public boolean isFinished() {
        return this.finishedLoading;
    }

    public void play() {
        this.vignette.act(Gdx.graphics.getDeltaTime());
        this.lighten.act(Gdx.graphics.getDeltaTime());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        this.lighten.draw(batch, alpha);
        this.vignette.draw(batch, alpha);
    }
}
