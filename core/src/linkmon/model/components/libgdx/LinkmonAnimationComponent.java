package com.linkmon.model.components.libgdx;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.AnimationStateAngry;
import com.linkmon.model.linkmon.animations.AnimationStateCast;
import com.linkmon.model.linkmon.animations.AnimationStateCasting;
import com.linkmon.model.linkmon.animations.AnimationStateDeath;
import com.linkmon.model.linkmon.animations.AnimationStateDodge;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;
import com.linkmon.model.linkmon.animations.AnimationStateSleeping;
import com.linkmon.model.linkmon.animations.AnimationStateTakeDamage;
import com.linkmon.model.linkmon.animations.AnimationStateWalk;
import com.linkmon.model.linkmon.animations.AnimationStateWave;
import com.linkmon.model.linkmon.animations.IAnimationState;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;
import com.linkmon.model.linkmon.animations.battle.AnimationStateDefend;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonAnimationComponent extends LibgdxAnimationComponent {
    Animation angry;
    TextureRegion[] angryAnimationFrames;
    Animation beginCast;
    TextureRegion[] beginCastAnimationFrames;
    Animation casting;
    TextureRegion[] castingAnimationFrames;
    Animation death;
    TextureRegion[] deathAnimationFrames;
    Animation dodge;
    TextureRegion[] dodgeAnimationFrames;
    Animation idle;
    TextureRegion[] idleAnimationFrames;
    Animation sleep;
    TextureRegion[] sleepAnimationFrames;
    Animation sleeping;
    TextureRegion[] sleepingAnimationFrames;
    Animation takeDamage;
    TextureRegion[] takeDamageAnimationFrames;
    Animation walk;
    TextureRegion[] walkAnimationFrames;
    Animation wave;
    TextureRegion[] waveAnimationFrames;

    public LinkmonAnimationComponent(GameObject linkmon) {
        Array<TextureAtlas.AtlasRegion>[] linkmonAnimFromId = ResourceLoader.getLinkmonAnimFromId(linkmon.getId());
        this.idleAnimationFrames = new TextureRegion[linkmonAnimFromId[0].size];
        int i = 0;
        for (TextureAtlas.AtlasRegion region : linkmonAnimFromId[0]) {
            this.idleAnimationFrames[i] = region;
            i++;
        }
        this.idle = new Animation(2.0f / this.idleAnimationFrames.length, this.idleAnimationFrames);
        this.walkAnimationFrames = new TextureRegion[linkmonAnimFromId[1].size];
        int i2 = 0;
        for (TextureAtlas.AtlasRegion region2 : linkmonAnimFromId[1]) {
            this.walkAnimationFrames[i2] = region2;
            i2++;
        }
        this.walk = new Animation(2.0f / this.walkAnimationFrames.length, this.walkAnimationFrames);
        this.waveAnimationFrames = new TextureRegion[linkmonAnimFromId[2].size];
        int i3 = 0;
        for (TextureAtlas.AtlasRegion region3 : linkmonAnimFromId[2]) {
            this.waveAnimationFrames[i3] = region3;
            i3++;
        }
        this.wave = new Animation(2.0f / this.waveAnimationFrames.length, this.waveAnimationFrames);
        this.sleepAnimationFrames = new TextureRegion[linkmonAnimFromId[3].size];
        int i4 = 0;
        for (TextureAtlas.AtlasRegion region4 : linkmonAnimFromId[3]) {
            this.sleepAnimationFrames[i4] = region4;
            i4++;
        }
        this.sleep = new Animation(2.0f / this.sleepAnimationFrames.length, this.sleepAnimationFrames);
        this.angryAnimationFrames = new TextureRegion[linkmonAnimFromId[4].size];
        int i5 = 0;
        for (TextureAtlas.AtlasRegion region5 : linkmonAnimFromId[4]) {
            this.angryAnimationFrames[i5] = region5;
            i5++;
        }
        this.angry = new Animation(2.0f / this.angryAnimationFrames.length, this.angryAnimationFrames);
        this.sleepingAnimationFrames = new TextureRegion[linkmonAnimFromId[5].size];
        int i6 = 0;
        for (TextureAtlas.AtlasRegion region6 : linkmonAnimFromId[5]) {
            this.sleepingAnimationFrames[i6] = region6;
            i6++;
        }
        this.sleeping = new Animation(2.0f / this.sleepingAnimationFrames.length, this.sleepingAnimationFrames);
        this.beginCastAnimationFrames = new TextureRegion[linkmonAnimFromId[6].size];
        int i7 = 0;
        for (TextureAtlas.AtlasRegion region7 : linkmonAnimFromId[6]) {
            this.beginCastAnimationFrames[i7] = region7;
            i7++;
        }
        this.beginCast = new Animation(2.0f / this.beginCastAnimationFrames.length, this.beginCastAnimationFrames);
        this.castingAnimationFrames = new TextureRegion[linkmonAnimFromId[7].size];
        int i8 = 0;
        for (TextureAtlas.AtlasRegion region8 : linkmonAnimFromId[7]) {
            this.castingAnimationFrames[i8] = region8;
            i8++;
        }
        this.casting = new Animation(2.0f / this.castingAnimationFrames.length, this.castingAnimationFrames);
        this.takeDamageAnimationFrames = new TextureRegion[linkmonAnimFromId[8].size];
        int i9 = 0;
        for (TextureAtlas.AtlasRegion region9 : linkmonAnimFromId[8]) {
            this.takeDamageAnimationFrames[i9] = region9;
            i9++;
        }
        this.takeDamage = new Animation(2.0f / this.takeDamageAnimationFrames.length, this.takeDamageAnimationFrames);
        this.deathAnimationFrames = new TextureRegion[linkmonAnimFromId[9].size];
        int i10 = 0;
        for (TextureAtlas.AtlasRegion region10 : linkmonAnimFromId[9]) {
            this.deathAnimationFrames[i10] = region10;
            i10++;
        }
        this.death = new Animation(2.0f / this.deathAnimationFrames.length, this.deathAnimationFrames);
        this.dodgeAnimationFrames = new TextureRegion[linkmonAnimFromId[10].size];
        int i11 = 0;
        for (TextureAtlas.AtlasRegion region11 : linkmonAnimFromId[10]) {
            this.dodgeAnimationFrames[i11] = region11;
            i11++;
        }
        this.dodge = new Animation(2.0f / this.dodgeAnimationFrames.length, this.dodgeAnimationFrames);
        this.currentAnimation = this.idle;
        this.state = new AnimationStateIdle(this);
    }

    public void angry() {
        if (this.currentAnimation != this.angry) {
            this.currentAnimation = this.angry;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void wave() {
        if (this.currentAnimation != this.wave) {
            this.currentAnimation = this.wave;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void walk() {
        if (this.currentAnimation != this.walk) {
            this.currentAnimation = this.walk;
            this.elapsedTime = 0.0f;
            this.looping = true;
        }
    }

    public void idle() {
        if (this.currentAnimation != this.idle) {
            this.currentAnimation = this.idle;
            this.elapsedTime = 0.0f;
            this.looping = true;
        }
    }

    public void death() {
        if (this.currentAnimation != this.death) {
            this.currentAnimation = this.death;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void dodge() {
        if (this.currentAnimation != this.dodge) {
            this.currentAnimation = this.dodge;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void beginCast() {
        if (this.currentAnimation != this.beginCast) {
            this.currentAnimation = this.beginCast;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void casting() {
        if (this.currentAnimation != this.casting) {
            this.currentAnimation = this.casting;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void takeDamage() {
        if (this.currentAnimation != this.takeDamage) {
            this.currentAnimation = this.takeDamage;
            this.elapsedTime = 0.0f;
            this.looping = false;
        }
    }

    public void sleeping() {
        if (this.currentAnimation != this.sleeping) {
            this.currentAnimation = this.sleeping;
            this.elapsedTime = 0.0f;
            this.looping = true;
        }
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxAnimationComponent
    protected void updateCurrentAnimation() {
        if (this.state instanceof AnimationStateWave) {
            wave();
            return;
        }
        if (this.state instanceof AnimationStateAngry) {
            angry();
            return;
        }
        if (this.state instanceof AnimationStateWalk) {
            walk();
            return;
        }
        if (this.state instanceof AnimationStateIdle) {
            idle();
            return;
        }
        if (this.state instanceof AnimationStateAttack) {
            wave();
            return;
        }
        if (this.state instanceof AnimationStateCast) {
            casting();
            return;
        }
        if (this.state instanceof AnimationStateDefend) {
            angry();
            return;
        }
        if (this.state instanceof AnimationStateDodge) {
            dodge();
            return;
        }
        if (this.state instanceof AnimationStateDeath) {
            death();
            return;
        }
        if (this.state instanceof AnimationStateTakeDamage) {
            takeDamage();
            return;
        }
        if (this.state instanceof AnimationStateCast) {
            beginCast();
        } else if (this.state instanceof AnimationStateCasting) {
            casting();
        } else if (this.state instanceof AnimationStateSleeping) {
            sleeping();
        }
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public IAnimationState getState() {
        return this.state;
    }

    @Override // com.linkmon.model.components.IAnimationComponent
    public void updateAnimations(GameObject object) {
        Array<TextureAtlas.AtlasRegion>[] linkmonAnimFromId = ResourceLoader.getLinkmonAnimFromId(object.getId());
        this.idleAnimationFrames = new TextureRegion[linkmonAnimFromId[0].size];
        int i = 0;
        for (TextureAtlas.AtlasRegion region : linkmonAnimFromId[0]) {
            this.idleAnimationFrames[i] = region;
            i++;
        }
        this.idle = new Animation(2.0f / this.idleAnimationFrames.length, this.idleAnimationFrames);
        this.walkAnimationFrames = new TextureRegion[linkmonAnimFromId[1].size];
        int i2 = 0;
        for (TextureAtlas.AtlasRegion region2 : linkmonAnimFromId[1]) {
            this.walkAnimationFrames[i2] = region2;
            i2++;
        }
        this.walk = new Animation(2.0f / this.walkAnimationFrames.length, this.walkAnimationFrames);
        this.waveAnimationFrames = new TextureRegion[linkmonAnimFromId[2].size];
        int i3 = 0;
        for (TextureAtlas.AtlasRegion region3 : linkmonAnimFromId[2]) {
            this.waveAnimationFrames[i3] = region3;
            i3++;
        }
        this.wave = new Animation(2.0f / this.waveAnimationFrames.length, this.waveAnimationFrames);
        this.sleepAnimationFrames = new TextureRegion[linkmonAnimFromId[3].size];
        int i4 = 0;
        for (TextureAtlas.AtlasRegion region4 : linkmonAnimFromId[3]) {
            this.sleepAnimationFrames[i4] = region4;
            i4++;
        }
        this.sleep = new Animation(2.0f / this.sleepAnimationFrames.length, this.sleepAnimationFrames);
        this.angryAnimationFrames = new TextureRegion[linkmonAnimFromId[4].size];
        int i5 = 0;
        for (TextureAtlas.AtlasRegion region5 : linkmonAnimFromId[4]) {
            this.angryAnimationFrames[i5] = region5;
            i5++;
        }
        this.angry = new Animation(2.0f / this.angryAnimationFrames.length, this.angryAnimationFrames);
        this.currentAnimation = this.idle;
        this.state = new AnimationStateWave(this);
        object.setWidth(getCurrentKeyFrame().getRegionWidth());
        object.setHeight(getCurrentKeyFrame().getRegionHeight());
    }
}
