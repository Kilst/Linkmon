package com.linkmon.view.screens.widgets;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;

/* JADX INFO: loaded from: classes.dex */
public class FireworksWidget {
    EventManager eManager;
    float delta = 0.0f;
    long lastFrame = System.currentTimeMillis();
    float timer = 0.0f;

    public FireworksWidget(EventManager eManager) {
        this.eManager = eManager;
    }

    public void update() {
        this.delta = System.currentTimeMillis() - this.lastFrame;
        this.lastFrame = System.currentTimeMillis();
        this.timer += this.delta;
        if (this.timer > 100.0f) {
            this.timer = 0.0f;
            this.eManager.notify(new ScreenEvent(ScreenEvents.ADD_PARTICLE_EFFECT, 0, 490.0f, 550.0f));
            this.eManager.notify(new ScreenEvent(ScreenEvents.ADD_PARTICLE_EFFECT, 3, 640.0f, 600.0f));
            this.eManager.notify(new ScreenEvent(ScreenEvents.ADD_PARTICLE_EFFECT, 0, 790.0f, 550.0f));
        }
    }
}
