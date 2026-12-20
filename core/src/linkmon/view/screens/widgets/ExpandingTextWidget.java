package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class ExpandingTextWidget extends Image {
    private static final double PERIOD = 128.0d;
    private static double SCALE = 0.20000000298023224d;
    private boolean finished;
    private int pos;
    private float scaleHeight;
    private float scaleWidth;
    private float sineNum;
    private int xPos;
    private int yPos;

    public ExpandingTextWidget(Drawable drawable) {
        super(drawable);
        this.pos = 0;
        this.sineNum = 0.0f;
        this.finished = false;
        this.xPos = -1;
        this.yPos = -1;
        this.scaleWidth = getWidth();
        this.scaleHeight = getHeight();
    }

    public ExpandingTextWidget(Drawable drawable, int xPos, int yPos) {
        super(drawable);
        this.pos = 0;
        this.sineNum = 0.0f;
        this.finished = false;
        this.xPos = -1;
        this.yPos = -1;
        this.scaleWidth = getWidth();
        this.scaleHeight = getHeight();
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void updateNumber() {
        this.pos++;
        this.sineNum = 1.0f + ((float) ((Math.sin((((double) (this.pos * 2)) * 3.141592653589793d) / PERIOD) * (SCALE / 2.0d)) + (SCALE / 2.0d)));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        updateNumber();
        setSize(this.scaleWidth * this.sineNum, this.scaleHeight * this.sineNum);
        if (this.xPos != -1) {
            setPosition(this.xPos - (getWidth() / 2.0f), this.yPos - (getHeight() / 2.0f));
        } else {
            setPosition((Gdx.graphics.getWidth() / 2) - (getWidth() / 2.0f), (Gdx.graphics.getHeight() / 2) - (getHeight() / 2.0f));
        }
    }
}
