package com.linkmon.model.gameobject.textobject;

import com.linkmon.model.components.IPhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TextPhysicsComponent implements IPhysicsComponent {
    private static double PERIOD = 60.0d;
    private static double SCALE = 10.0d;
    private int pos = 0;
    private int sineNum = 0;
    private float startX;
    private float targetY;

    public void updateSine() {
        this.pos++;
        this.sineNum = (int) ((Math.sin((((double) (this.pos * 2)) * 3.141592653589793d) / PERIOD) * (SCALE / 2.0d)) + (SCALE / 2.0d));
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        updateSine();
        object.setX(this.startX + this.sineNum);
        object.setY(object.getY() + 0.5f);
        if (object.getY() > this.targetY) {
            object.getWorld().removeObjectFromWorld(object);
        }
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void move(GameObject object) {
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveTo(float x, float y) {
        this.targetY = y;
        this.startX = x;
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveToX(float x) {
    }
}
