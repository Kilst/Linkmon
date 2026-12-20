package com.linkmon.model;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.model.components.ICollisionComponent;
import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DraggableItemPhysicsComponent extends PhysicsComponent {
    private static final float triggerDistance = 5.0f;
    private ICollisionComponent collisionComponent;
    private float deltaX;
    private float deltaY;
    private float lastX;
    private float lastY;
    private long timer;
    private final float gravity = 0.3f;
    private float veloX = 0.0f;
    private float veloY = 0.0f;
    private float maxVeloX = triggerDistance;
    private float maxVeloY = -5.0f;
    private float delta = 0.0f;
    private long lastFrame = System.currentTimeMillis();
    private int counter = 0;
    private boolean started = false;

    public DraggableItemPhysicsComponent(ICollisionComponent collisionComponent) {
        this.collisionComponent = collisionComponent;
    }

    @Override // com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        this.deltaX = this.lastX - object.getX();
        this.deltaY = this.lastY - object.getY();
        this.delta = (System.currentTimeMillis() - this.lastFrame) / 10;
        this.lastFrame = System.currentTimeMillis();
        this.timer = (long) (this.timer + this.delta);
        collisionTest(object, objects);
        this.lastX = object.getX();
        this.lastY = object.getY();
    }

    @Override // com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
        if (this.collisionComponent != null) {
            this.collisionComponent.testCollision(object, objects);
            for (GameObject collideObject : this.collisionComponent.getCollisionList()) {
                if (collideObject.getType() == 1 && this.timer > 15 && Math.abs(this.deltaX) + Math.abs(this.deltaY) > triggerDistance) {
                    if (object.getType() == 9 && ((LinkmonExtraComponents) collideObject.getExtraComponents()).getStatus().isDirty()) {
                        ((LinkmonExtraComponents) collideObject.getExtraComponents()).getStatus().removeDirt();
                        object.getWorld().geteManager().notify(new ModelEvent(100, 500, object.getX() + object.getHalfWidth(), object.getY() + object.getHalfHeight()));
                        object.getWorld().geteManager().notify(new ScreenEvent(ScreenEvents.PLAY_SOAP_SOUND));
                    } else if (object.getType() == 10) {
                        if (this.counter >= 7) {
                            ((LinkmonExtraComponents) collideObject.getExtraComponents()).getStatus().addHappyLevel(10);
                            this.counter = 0;
                        } else {
                            object.getWorld().geteManager().notify(new ScreenEvent(ScreenEvents.PLAY_PAT_SOUND));
                            collideObject.getPhysicsComponent().setMoveTo(collideObject.getX(), collideObject.getY());
                        }
                    }
                    this.timer = 0L;
                    this.counter++;
                }
            }
        }
    }

    public void reset() {
        this.started = false;
        this.veloY = 0.0f;
    }
}
