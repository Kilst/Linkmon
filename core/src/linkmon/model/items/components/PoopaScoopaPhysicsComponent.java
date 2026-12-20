package com.linkmon.model.items.components;

import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.poop.PoopInputComponent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PoopaScoopaPhysicsComponent extends PhysicsComponent {
    int veloX;

    public PoopaScoopaPhysicsComponent(CollisionComponent collisionComponent) {
        super(collisionComponent);
        this.veloX = -1;
        this.move = true;
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        super.update(object, objects);
        collisionTest(object, objects);
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void move(GameObject object) {
        if (object.getX() + object.getWidth() > object.getWorld().getWidth()) {
            this.veloX = -1;
            object.isMoving = true;
            object.direction = -1;
        } else if (object.getX() < 0.0f) {
            this.veloX = 1;
            object.isMoving = true;
            object.direction = 1;
        }
        object.setX(object.getX() + this.veloX);
    }

    @Override // com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
        if (this.collisionComponent != null) {
            for (GameObject collideObject : this.collisionComponent.getCollisionList()) {
                if (collideObject.getType() == 2) {
                    ((PoopInputComponent) collideObject.getInputComponent()).setClicked(true);
                }
            }
        }
    }
}
