package com.linkmon.controller.services.particlesystem;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.utils.Pool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParticlePool {
    private int id;
    public List<ParticleEffect> activeParticles = new ArrayList();
    public final Pool<ParticleEffect> particlePool = new Pool<ParticleEffect>() { // from class: com.linkmon.controller.services.particlesystem.ParticlePool.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.utils.Pool
        public ParticleEffect newObject() throws Throwable {
            ParticleEffect pe = new ParticleEffect();
            ParticleFactory.getParticleFromId(ParticlePool.this.id, pe);
            return pe;
        }
    };

    public ParticlePool(int id) {
        this.id = id;
    }

    public void freeCompletedParticles() {
        Iterator<ParticleEffect> iter = this.activeParticles.iterator();
        while (iter.hasNext()) {
            ParticleEffect pe = iter.next();
            if (pe.isComplete()) {
                pe.reset();
                this.particlePool.free(pe);
                iter.remove();
            }
        }
    }

    public void render(Batch batch) {
        for (ParticleEffect pe : this.activeParticles) {
            pe.update(Gdx.graphics.getDeltaTime());
            pe.draw(batch);
        }
        freeCompletedParticles();
    }
}
