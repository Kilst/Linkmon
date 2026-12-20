package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.Array;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class AnimationWidget extends Actor {
    Animation animation;
    TextureRegion currentFrame;
    float elapsedTime = 0.0f;

    public AnimationWidget(FileHandle file, float frameDuration) {
        TextureAtlas atlas = new TextureAtlas(file);
        Array<TextureAtlas.AtlasRegion> regions = atlas.getRegions();
        TextureRegion[] loadingAnimationFrames = new TextureRegion[regions.size];
        int i = 0;
        for (TextureAtlas.AtlasRegion region : regions) {
            loadingAnimationFrames[i] = region;
            i++;
        }
        this.animation = new Animation(frameDuration, loadingAnimationFrames);
        setSize(loadingAnimationFrames[0].getRegionWidth(), loadingAnimationFrames[0].getRegionHeight());
    }

    public AnimationWidget(int linkmonId, float frameDuration) {
        new TextureAtlas();
        Array<TextureAtlas.AtlasRegion>[] linkmonAnimFromId = ResourceLoader.getLinkmonAnimFromId(linkmonId);
        TextureRegion[] loadingAnimationFrames = new TextureRegion[linkmonAnimFromId[0].size];
        int i = 0;
        for (TextureAtlas.AtlasRegion region : linkmonAnimFromId[0]) {
            loadingAnimationFrames[i] = region;
            i++;
        }
        this.animation = new Animation(frameDuration, loadingAnimationFrames);
        setSize(loadingAnimationFrames[0].getRegionWidth(), loadingAnimationFrames[0].getRegionHeight());
    }

    private void getCurrentFrame() {
        this.elapsedTime += Gdx.graphics.getDeltaTime();
        this.currentFrame = this.animation.getKeyFrame(this.elapsedTime, true);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float alpha) {
        getCurrentFrame();
        batch.draw(this.currentFrame, getX(), getY(), this.currentFrame.getRegionWidth(), this.currentFrame.getRegionHeight());
    }
}
