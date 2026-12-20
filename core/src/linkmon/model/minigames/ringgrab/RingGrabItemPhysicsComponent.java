package com.linkmon.model.minigames.ringgrab;

import com.linkmon.model.components.ICollisionComponent;
import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RingGrabItemPhysicsComponent extends PhysicsComponent {
    private ICollisionComponent collisionComponent;
    private boolean started;
    private final float gravity = 0.3f;
    private float veloX = 0.0f;
    private float veloY = 0.0f;
    private float maxVeloX = 5.0f;
    private float maxVeloY = -5.0f;
    private float delta = 0.0f;
    private long lastFrame = System.currentTimeMillis();

    public RingGrabItemPhysicsComponent(ICollisionComponent collisionComponent) {
        this.started = false;
        this.collisionComponent = collisionComponent;
        this.started = true;
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        if (this.started) {
            applyGravity();
            object.setY(object.getY() + this.veloY);
            if (object.getY() + object.getHeight() < -150.0f) {
                object.getWorld().removeObjectFromWorld(object);
                this.started = false;
            }
        }
    }

    private void applyGravity() {
        if (this.veloY > this.maxVeloY) {
            this.veloY -= 0.3f;
        }
        if (this.veloY < this.maxVeloY) {
            this.veloY = this.maxVeloY;
        }
    }

    @Override // com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
    }

    public void reset() {
        this.started = true;
    }
}
