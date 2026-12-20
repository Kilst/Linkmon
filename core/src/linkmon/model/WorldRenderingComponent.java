package com.linkmon.model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class WorldRenderingComponent extends LibgdxRenderingComponent {
    private Sprite darkenWorld;
    private World world;

    public WorldRenderingComponent(World world, String backGroundImageName) {
        this.world = world;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.darkenWorld = new Sprite(skin2.getRegion("darkenWorld"));
        this.darkenWorld.setSize(1280.0f, 720.0f);
        this.darkenWorld.setColor(1.0f, 0.0f, 0.0f, 0.7f);
        this.sprite = new Sprite((Texture) ResourceLoader.assetManager.get(String.valueOf(backGroundImageName) + ".png", Texture.class));
        this.sprite.setSize(1280.0f, 720.0f);
    }

    public WorldRenderingComponent(World world, String backgroundTexture, boolean f) {
        this.world = world;
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.darkenWorld = new Sprite(skin2.getRegion("darkenWorld"));
        this.darkenWorld.setSize(1280.0f, 720.0f);
        this.darkenWorld.setColor(1.0f, 0.0f, 0.0f, 0.7f);
        this.sprite = new Sprite((Texture) ResourceLoader.assetManager.get(backgroundTexture, Texture.class));
        this.sprite.setSize(1280.0f, 720.0f);
    }

    public void setBackground() {
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.sprite = new Sprite((Texture) ResourceLoader.assetManager.get("battleBackground.png", Texture.class));
        this.sprite.setSize(1280.0f, 720.0f);
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        if (this.sprite != null) {
            this.sprite.draw(batch);
        }
    }

    public void drawLight(Batch batch, GameObject object) {
        try {
            if (!((GameWorld) this.world).isLightOn()) {
                this.darkenWorld.draw(batch);
            }
        } catch (Exception e) {
        }
    }
}
