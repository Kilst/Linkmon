package com.linkmon.controller;

import com.linkmon.controller.services.particlesystem.ParticleRenderer;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.eventmanager.screen.ScreenListener;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxParticleController implements ScreenListener, ModelListener {
    private EventManager eManager;
    private ParticleRenderer pLoaderWorld = new ParticleRenderer();
    private ParticleRenderer pLoaderUI = new ParticleRenderer();

    public LibgdxParticleController(EventManager eManager) {
        eManager.addModelListener(this);
        eManager.addScreenListener(this);
    }

    private void addParticleToWorld(int particleId, float x, float y) {
        this.pLoaderWorld.addParticle(particleId, x, y);
    }

    private void addParticleToUI(int particleId, float x, float y) {
        this.pLoaderUI.addParticle(particleId, x, y);
    }

    public ParticleRenderer getWorldLoader() {
        return this.pLoaderWorld;
    }

    public ParticleRenderer getUILoader() {
        return this.pLoaderUI;
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 100:
                addParticleToWorld(event.value, event.x, event.y);
                break;
        }
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case ScreenEvents.ADD_PARTICLE_EFFECT /* 2000 */:
                addParticleToUI(event.value, event.x, event.y);
                break;
        }
        return false;
    }
}
