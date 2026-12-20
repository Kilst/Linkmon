package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.components.IPhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MovePhysicsComponent implements IPhysicsComponent {
    public float angle;
    private int direction;
    private double gradient;
    private float moveX;
    private float moveY;
    public boolean running = true;
    private float yIntersect;

    public float getAngle() {
        return this.angle;
    }

    public void setAngle(float x, float y, GameObject move, GameObject object) {
        double inRads;
        this.direction = object.direction;
        if (this.direction == 1) {
            this.yIntersect = move.getY();
        } else {
            this.yIntersect = y - (move.getHeight() / 2.0f);
        }
        double dx = x - move.getX();
        double dy = (y - move.getY()) - (move.getHeight() / 2.0f);
        double inRads2 = Math.atan2(dy, dx);
        if (inRads2 < 0.0d) {
            inRads = Math.abs(inRads2);
        } else {
            inRads = 6.283185307179586d - inRads2;
        }
        this.angle = (float) Math.toDegrees(inRads);
        this.gradient = dy / dx;
        double grad = Math.tan(inRads);
        Gdx.app.log("MovePhysics", "Angle: " + this.angle + "  Gradient: " + this.gradient + "  Gradient: " + grad);
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        if (this.running) {
            if ((object.getX() + (object.getWidth() / 2.0f)) * this.direction > this.moveX * this.direction) {
                object.getWorld().removeObjectFromWorld(object);
                this.running = false;
            }
            object.direction = this.direction;
            move(object);
        }
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void move(GameObject object) {
        float newX = object.getX() + (object.direction * 10);
        float newY = (float) ((this.gradient * ((double) object.getX())) + ((double) this.yIntersect));
        object.setX(newX);
        object.setY(newY);
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveTo(float x, float y) {
        this.moveX = x;
        this.moveY = y;
        Gdx.app.log("MovePhysics", "MoveX: " + x + "  MoveY: " + y);
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void setMoveToX(float x) {
    }
}
