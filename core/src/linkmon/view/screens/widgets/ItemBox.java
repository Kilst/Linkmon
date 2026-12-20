package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class ItemBox extends Image {
    private Texture itemImage;

    public ItemBox() {
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        setDrawable(skin2.getDrawable("itemBox"));
    }

    public void addItemImage(Texture itemImage) {
        this.itemImage = itemImage;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Image, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float parentAlpha) {
        if (this.itemImage != null) {
            batch.draw(this.itemImage, (getWidth() * 0.175f) + getX(), (getHeight() * 0.175f) + getY(), getWidth() * 0.7f, 0.7f * getHeight());
        }
        super.draw(batch, parentAlpha);
    }
}
