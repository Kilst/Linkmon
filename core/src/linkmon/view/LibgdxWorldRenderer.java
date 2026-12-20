package com.linkmon.view;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.linkmon.controller.services.particlesystem.ParticleRenderer;
import com.linkmon.model.World;
import com.linkmon.model.WorldRenderingComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxWorldRenderer {
    private ParticleRenderer pLoader;
    private World world;

    public LibgdxWorldRenderer(World world) {
        this.world = world;
    }

    public void render(Batch batch) {
        if (this.world.getActive()) {
            ((WorldRenderingComponent) this.world.getRenderer()).draw(batch, null);
            for (GameObject object : this.world.getObjects()) {
                if (((LibgdxRenderingComponent) object.getRenderer()) != null) {
                    ((LibgdxRenderingComponent) object.getRenderer()).draw(batch, object);
                }
            }
            this.pLoader.render(batch);
            ((WorldRenderingComponent) this.world.getRenderer()).drawLight(batch, null);
        }
    }

    public void addParticleLoader(ParticleRenderer pLoader) {
        this.pLoader = pLoader;
    }

    public void setWorld(World world) {
        this.pLoader.freeAllParticles();
        this.world = world;
    }

    public World getWorld() {
        return this.world;
    }
}
