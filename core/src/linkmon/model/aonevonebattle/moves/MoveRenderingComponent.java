package com.linkmon.model.aonevonebattle.moves;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.linkmon.controller.services.particlesystem.ParticleFactory;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class MoveRenderingComponent extends LibgdxRenderingComponent {
    int particleId = -1;
    ParticleEffect effect = new ParticleEffect();

    public ParticleEffect getEffect() {
        return this.effect;
    }

    public void setParticleEffect(int particleId, float x, float y) {
        ParticleFactory.getParticleFromId(particleId, this.effect);
        this.effect.setPosition(x, y);
        this.particleId = particleId;
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        if (this.particleId != -1) {
            this.effect.setPosition(object.getX() + object.getHalfWidth(), object.getY() + object.getHalfHeight());
            this.effect.draw(batch, Gdx.graphics.getDeltaTime());
        }
        super.draw(batch, object);
    }
}
