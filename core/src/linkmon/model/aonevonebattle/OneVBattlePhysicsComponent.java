package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.linkmon.model.components.IPhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OneVBattlePhysicsComponent implements IPhysicsComponent {
    public float angle;
    private int dashToX;
    private int dashToY;
    private int directionX;
    private int directionY;
    float distance;
    private double gradient;
    private GameObject object;
    private int homeX = -1;
    private int homeY = -1;
    private float velocity = 20.0f;
    private float veloX = 0.0f;
    private float veloY = 0.0f;
    private float targetX = 0.0f;
    private float targetY = 0.0f;
    private float gravity = 0.9f;
    private boolean useGravity = false;
    private boolean updating = true;
    private boolean dashing = false;

    public void setGravity(boolean useGravity) {
        this.useGravity = useGravity;
    }

    public float getAngle() {
        return this.angle;
    }

    public void setAngle(float targetX, float targetY, GameObject move) {
        double inRads;
        double dx = targetX - move.getX();
        double dy = targetY - move.getY();
        double inRads2 = Math.atan2(dy, dx);
        if (inRads2 < 0.0d) {
            inRads = Math.abs(inRads2);
        } else {
            inRads = 6.283185307179586d - inRads2;
        }
        this.angle = (float) Math.toDegrees(inRads);
        this.gradient = dy / dx;
        double grad = Math.tan(inRads);
        this.distance = (float) Math.sqrt(Math.pow((move.getX() + (move.getWidth() / 2.0f)) - targetX, 2.0d) - Math.pow((move.getY() + (move.getHeight() / 2.0f)) - targetY, 2.0d));
        this.distance = Vector2.dst(move.getX(), move.getY(), targetX, targetY);
        Gdx.app.log("OneVBattlePhysics", "Angle: " + this.angle + "  Gradient: " + this.gradient + "  Gradient: " + grad + " Distance: " + this.distance + " Target Y: " + targetY);
    }

    public void applyTrajectory(float distanceX, float trajectoryAngle) {
        Gdx.app.log("OneVBattlePhysics", "Distance: " + distanceX);
        this.angle = trajectoryAngle;
        this.velocity = (float) Math.sqrt(((double) (this.gravity * distanceX)) / Math.sin(2.0f * this.angle));
        this.veloX = (float) (((double) this.velocity) * Math.cos(Math.toRadians(this.angle)));
        this.veloY = (float) (((double) (this.velocity * (-1.0f))) * Math.sin(Math.toRadians(this.angle)));
    }

    public void setTarget(float x, float y) {
        this.targetX = x;
        this.targetY = y;
    }

    public void setHomePositions(GameObject object) {
        this.homeX = (int) object.getX();
        this.homeY = (int) object.getY();
    }

    private void checkDashPosition(GameObject object) {
        if (this.dashing) {
            object.setX((float) (((double) object.getX()) + (((double) this.velocity) * Math.cos(Math.toRadians(this.angle)))));
            object.setY((float) (((double) object.getY()) + (((double) (this.velocity * (-1.0f))) * Math.sin(Math.toRadians(this.angle)))));
            Gdx.app.log("BattleLinkmonRendering", "Angle: " + this.angle);
            if (object.getX() * this.directionX >= this.dashToX * this.directionX) {
                object.setX(this.dashToX);
            }
            if (object.getY() * this.directionY >= this.dashToY * this.directionY) {
                object.setY(this.dashToY);
            }
            if (object.getY() == this.dashToY && object.getX() == this.dashToX) {
                this.dashing = false;
                Gdx.app.log("BattleLinkmonRendering", "Ended");
            }
        }
    }

    public void dashTo(int x, int y, GameObject object, int velocity) {
        this.velocity = velocity;
        this.dashToX = x;
        this.dashToY = y;
        this.dashing = true;
        if (x < object.getX()) {
            this.directionX = -1;
        } else {
            this.directionX = 1;
        }
        if (y < object.getY()) {
            this.directionY = -1;
        } else {
            this.directionY = 1;
        }
        setAngle(this.dashToX, this.dashToY, object);
    }

    public int getDashToX() {
        return this.dashToX;
    }

    public int getHomeX() {
        return this.homeX;
    }

    public int getHomeY() {
        return this.homeY;
    }

    @Override // com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        this.object = object;
        checkDashPosition(object);
        if (this.useGravity) {
            applyVelocity();
        }
    }

    public void applyVelocity() {
        if (this.updating) {
            if (this.targetX == this.object.getX() || this.targetY >= this.object.getY()) {
                this.updating = false;
            }
            this.object.setX(this.object.getX() + this.veloX);
            this.object.setY(this.object.getY() + this.veloY);
            if (this.useGravity) {
                this.veloY -= this.gravity;
            }
        }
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
