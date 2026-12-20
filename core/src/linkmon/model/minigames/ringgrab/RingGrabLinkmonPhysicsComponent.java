package com.linkmon.model.minigames.ringgrab;

import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.components.ICollisionComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.minigames.PlayablePhysicsComponent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RingGrabLinkmonPhysicsComponent extends PlayablePhysicsComponent {
    private float rotation;

    public RingGrabLinkmonPhysicsComponent(ICollisionComponent collisionComponent, boolean gravity, boolean friction) {
        super(collisionComponent, gravity, friction);
        this.rotation = 0.0f;
        this.friction = 1.005f;
    }

    @Override // com.linkmon.model.minigames.PlayablePhysicsComponent, com.linkmon.model.components.PhysicsComponent, com.linkmon.model.components.IPhysicsComponent
    public void update(GameObject object, List<GameObject> objects) {
        applyVelocity(object);
        applyFriction();
        applyGravity(object);
        collisionTest(object, objects);
        calculateRotation(object);
    }

    @Override // com.linkmon.model.minigames.PlayablePhysicsComponent, com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
        if (this.collisionComponent != null) {
            this.collisionComponent.testCollision(object, objects);
            for (GameObject collideObject : this.collisionComponent.getCollisionList()) {
                if (collideObject.getType() == 8) {
                    object.getWorld().geteManager().notify(new ModelEvent(30));
                } else {
                    object.getWorld().geteManager().notify(new ModelEvent(32));
                    collideObject.getWorld().removeObjectFromWorld(collideObject);
                }
            }
            if (object.getX() < 0.0f) {
                object.setX(0.0f);
                this.veloX *= -0.9f;
                object.getWorld().geteManager().notify(new ModelEvent(100, ParticleIds.BOUNCE, 0.0f, object.getY() + object.getHalfHeight()));
            } else if (object.getX() > 1280.0f - object.getWidth()) {
                object.setX(1280.0f - object.getWidth());
                this.veloX *= -0.9f;
                object.getWorld().geteManager().notify(new ModelEvent(100, ParticleIds.BOUNCE, 1280.0f, object.getY() + object.getHalfHeight()));
            }
        }
    }

    private void calculateRotation(GameObject object) {
        float circumference = (float) (6.283185307179586d * ((double) (object.getWidth() / 2.0f)));
        this.rotation = (circumference / 360.0f) * this.veloX;
        ((LibgdxRenderingComponent) object.getRenderer()).getSprite().rotate(-this.rotation);
    }
}
