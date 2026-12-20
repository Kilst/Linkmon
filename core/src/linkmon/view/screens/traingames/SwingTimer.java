package com.linkmon.view.screens.traingames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class SwingTimer extends Table {
    private static final double PERIOD = 256.0d;
    private static double SCALE = 800.0d;
    private TextureRegion stick;
    private Table targetTable;
    private int pos = 0;
    private int sineNum = 0;
    private boolean finished = false;

    public void updateNumber() {
        this.pos++;
        this.sineNum = (int) ((Math.sin((((double) (this.pos * 2)) * 3.141592653589793d) / PERIOD) * (SCALE / 2.0d)) + (SCALE / 2.0d));
    }

    public int getSineNum() {
        this.finished = true;
        Gdx.app.log("SWING", "Clicked");
        return this.sineNum;
    }

    public SwingTimer(int width) {
        SCALE = width;
        setWidth(width);
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        new Skin(Gdx.files.internal("Skins/uiskin.json"));
        setBackground(skin2.getDrawable("tableNoHeading"));
        this.stick = new TextureRegion(skin2.getRegion("pointer"));
        this.targetTable = new Table();
        this.targetTable.setBackground(skin2.getDrawable("tableNoHeading"));
        add(this.targetTable).width(100.0f).expandY();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        super.draw(batch, alpha);
        if (this.sineNum > 350 && this.sineNum < 450) {
            this.targetTable.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        } else {
            this.targetTable.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
        batch.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        if (!this.finished) {
            updateNumber();
        }
        batch.draw(this.stick, (getX() + this.sineNum) - (this.stick.getRegionWidth() / 2), getY());
    }
}
