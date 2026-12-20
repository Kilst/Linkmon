package com.linkmon.model.minigames.duckracing;

import com.linkmon.model.components.IPhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WavePhysicsComponent implements IPhysicsComponent {
    private static final double PERIOD1 = 256.0d;
    private static final double PERIOD2 = 128.0d;
    private float originX;
    private float originY;
    private double SCALE = 60.0d;
    private int pos1 = 0;
    private int pos2 = 0;
    private float sineNumSideway = 0.0f;
    private float sineNumUp = 0.0f;

    public void updateSidewaysNumber() {
        this.pos1++;
        this.sineNumSideway = (float) ((Math.sin((((double) (this.pos1 * 2)) * 3.141592653589793d) / PERIOD1) * (this.SCALE / 2.0d)) + (this.SCALE / 2.0d));
    }

    public void updateUpwardsNumber() {
        this.pos2++;
        this.sineNumUp = (float) ((Math.sin((((double) (this.pos2 * 2)) * 3.141592653589793d) / PERIOD2) * (this.SCALE / 8.0d)) + (this.SCALE / 8.0d));
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        updateSidewaysNumber();
        updateUpwardsNumber();
        object.setPosition(this.originX + this.sineNumSideway, this.originY + this.sineNumUp);
    }

    public void setOrigin(float x, float y) {
        this.originX = x;
        this.originY = y;
        this.pos1 = (int) (Math.random() * 100.0d);
        this.pos2 = (int) (Math.random() * 100.0d);
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void move(GameObject object) {
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveTo(float x, float y) {
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveToX(float x) {
    }
}
