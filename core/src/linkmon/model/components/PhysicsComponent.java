package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PhysicsComponent implements IPhysicsComponent {
    protected CollisionComponent collisionComponent;
    protected float moveX = 0.0f;
    protected float moveY = 0.0f;
    protected boolean move = false;

    protected abstract void collisionTest(GameObject gameObject, List<GameObject> list);

    public PhysicsComponent() {
    }

    public PhysicsComponent(CollisionComponent collisionComponent) {
        this.collisionComponent = collisionComponent;
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        if (this.collisionComponent != null) {
            this.collisionComponent.testCollision(object, objects);
        }
        if (this.move) {
            move(object);
        }
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveTo(float x, float y) {
        this.moveX = x;
        this.moveY = y;
        this.move = true;
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveToX(float x) {
        this.moveX = x;
        this.move = true;
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void move(GameObject object) {
        this.move = false;
    }
}
