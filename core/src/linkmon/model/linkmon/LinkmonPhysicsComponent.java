package com.linkmon.model.linkmon;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonPhysicsComponent extends PhysicsComponent {
    private GameObject linkmon;
    private Random rnd;
    private LinkmonStatusComponent status;
    private LinkmonTimerComponent timers;

    public LinkmonPhysicsComponent() {
        this.moveY = 65.0f;
        this.rnd = new Random();
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        super.update(object, objects);
        if (this.linkmon == null) {
            this.linkmon = object;
            this.timers = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getTimers();
            this.status = ((LinkmonExtraComponents) this.linkmon.getExtraComponents()).getStatus();
        }
        if (this.timers.getWalkTimer().checkTimer()) {
            this.moveX = this.rnd.nextInt((int) (this.linkmon.getWorld().getWidth() - this.linkmon.getWidth()));
            Gdx.app.log("LinkmonPhyicsComponent", "getWalkTimer timer ended");
            this.move = true;
        }
        if (this.status.isAsleep()) {
            this.move = false;
            this.moveX = this.linkmon.getX();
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
