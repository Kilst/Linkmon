package com.linkmon.model.battles;

import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BattlePhysicsComponent extends PhysicsComponent {
    private GameObject linkmon;

    public BattlePhysicsComponent() {
        this.moveY = 65.0f;
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        super.update(object, objects);
        if (this.linkmon == null) {
            this.linkmon = object;
        }
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void move(GameObject object) {
        if (object.getX() > this.moveX) {
            object.setX(object.getX() - 1.0f);
            object.isMoving = true;
            object.direction = -1;
        } else if (object.getX() < this.moveX) {
            object.setX(object.getX() + 1.0f);
            object.isMoving = true;
            object.direction = 1;
        }
        if (object.getY() > this.moveY) {
            object.setY(object.getY() - 1.0f);
            object.isMoving = true;
        } else if (object.getY() < this.moveY) {
            object.setY(object.getY() + 1.0f);
            object.isMoving = true;
        }
        if (this.moveY == object.getY() && this.moveX == object.getX()) {
            this.move = false;
            object.isMoving = false;
        }
    }

    @Override // com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
    }
}
