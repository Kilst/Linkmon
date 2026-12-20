package com.linkmon.model.minigames;

import com.linkmon.model.components.ICollisionComponent;
import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PlayablePhysicsComponent extends PhysicsComponent {
    protected ICollisionComponent collisionComponent;
    boolean frictionEnabled;
    boolean gravityEnabled;
    protected final float gravity = 0.3f;
    protected float friction = 1.1f;
    protected float veloX = 0.0f;
    protected float veloY = 0.0f;
    private float maxVeloX = 5.0f;
    private float maxVeloY = -5.0f;
    protected float delta = 0.0f;
    protected long lastFrame = System.currentTimeMillis();
    private boolean isGrounded = false;

    public PlayablePhysicsComponent(ICollisionComponent collisionComponent, boolean gravity, boolean friction) {
        this.gravityEnabled = false;
        this.frictionEnabled = false;
        this.collisionComponent = collisionComponent;
        this.gravityEnabled = gravity;
        this.frictionEnabled = friction;
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        this.delta = (System.currentTimeMillis() - this.lastFrame) / 10;
        this.lastFrame = System.currentTimeMillis();
        applyVelocity(object);
        applyFriction();
        applyGravity(object);
        collisionTest(object, objects);
    }

    @Override // com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
        if (this.collisionComponent != null) {
            this.collisionComponent.testCollision(object, objects);
            for (GameObject collideObject : this.collisionComponent.getCollisionList()) {
                collideObject.getType();
            }
        }
    }

    protected void applyVelocity(GameObject object) {
        object.setX(object.getX() + this.veloX);
    }

    protected void applyGravity(GameObject object) {
        if (this.gravityEnabled) {
            if (object.getY() > 50.0f) {
                if (this.veloY > this.maxVeloY) {
                    this.veloY -= 0.3f;
                }
                object.setY(object.getY() + this.veloY);
                this.isGrounded = false;
                return;
            }
            if (object.getY() < 50.0f) {
                object.setY(50.0f);
                this.isGrounded = true;
            }
        }
    }

    protected void applyFriction() {
        if (this.frictionEnabled) {
            this.veloX /= this.friction;
        }
    }

    public void addVeloX(float veloX2) {
        this.veloX += veloX2;
    }

    public void addVeloY(float veloY2) {
        this.veloY += veloY2;
    }
}
