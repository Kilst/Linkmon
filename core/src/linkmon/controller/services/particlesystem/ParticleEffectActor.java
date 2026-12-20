package com.linkmon.controller.services.particlesystem;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEmitter;
import com.badlogic.gdx.scenes.scene2d.Actor;

/* JADX INFO: loaded from: classes.dex */
public class ParticleEffectActor extends Actor {
    ParticleEffect effect;

    public ParticleEffectActor(ParticleEffect effect) {
        this.effect = effect;
        for (ParticleEmitter emitter : effect.getEmitters()) {
            emitter.setContinuous(true);
        }
        effect.start();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float parentAlpha) {
        this.effect.draw(batch);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void setPosition(float x, float y) {
        super.setPosition(x, y);
        this.effect.setPosition(x, y);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        super.act(delta);
        this.effect.update(delta);
    }

    public ParticleEffect getEffect() {
        return this.effect;
    }
}
