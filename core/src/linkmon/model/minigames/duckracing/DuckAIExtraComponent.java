package com.linkmon.model.minigames.duckracing;

import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.minigames.PlayablePhysicsComponent;

/* JADX INFO: loaded from: classes.dex */
public class DuckAIExtraComponent implements IExtraComponents {
    private int difficulty;
    private float delta = 0.0f;
    private long lastFrame = System.currentTimeMillis();
    private float timer = 0.0f;
    private boolean begin = false;

    public DuckAIExtraComponent(int difficulty) {
        this.difficulty = difficulty;
    }

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
        if (this.begin) {
            this.delta = (System.currentTimeMillis() - this.lastFrame) / 10;
            this.lastFrame = System.currentTimeMillis();
            this.timer += this.delta;
            if (((double) this.timer) + (Math.random() * ((double) this.difficulty) * 1.5d) > 15.0d) {
                ((PlayablePhysicsComponent) object.getPhysicsComponent()).addVeloX((float) (30.0d + (Math.random() * ((double) this.difficulty))));
                this.timer = 0.0f;
            }
        }
    }

    public void setBegin(boolean begin) {
        this.begin = begin;
    }
}
