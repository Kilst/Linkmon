package com.linkmon.model.components.libgdx;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.IAnimationState;

/* JADX INFO: loaded from: classes.dex */
public class PoopaScoopaAnimationComponent extends LibgdxAnimationComponent {
    Animation idle;
    TextureRegion[] idleAnimationFrames;

    public PoopaScoopaAnimationComponent(GameObject poopaScoopa) {
        Array<TextureAtlas.AtlasRegion> animationRegions = ResourceLoader.getAnimationFromId(poopaScoopa.getId());
        this.idleAnimationFrames = new TextureRegion[animationRegions.size];
        int i = 0;
        for (TextureAtlas.AtlasRegion region : animationRegions) {
            this.idleAnimationFrames[i] = region;
            i++;
        }
        this.idle = new Animation(0.13333334f, this.idleAnimationFrames);
        this.currentAnimation = this.idle;
        poopaScoopa.setWidth(getCurrentKeyFrame().getRegionWidth());
        poopaScoopa.setHeight(getCurrentKeyFrame().getRegionHeight());
        this.looping = true;
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public void updateAnimations(GameObject object) {
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public IAnimationState getState() {
        return null;
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxAnimationComponent
    protected void updateCurrentAnimation() {
    }
}
