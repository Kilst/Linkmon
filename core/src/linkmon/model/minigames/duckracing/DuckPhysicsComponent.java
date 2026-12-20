package com.linkmon.model.minigames.duckracing;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.minigames.PlayablePhysicsComponent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DuckPhysicsComponent extends PlayablePhysicsComponent {
    public DuckPhysicsComponent(CollisionComponent collisionComponent, boolean gravity, boolean friction) {
        super(collisionComponent, gravity, friction);
    }

    @Override // com.linkmon.model.minigames.PlayablePhysicsComponent, com.linkmon.model.components.PhysicsComponent
    protected void collisionTest(GameObject object, List<GameObject> objects) {
        if (this.collisionComponent != null) {
            this.collisionComponent.testCollision(object, objects);
            for (GameObject collideObject : this.collisionComponent.getCollisionList()) {
                if (collideObject.getType() == 6) {
                    if (object.getType() == 7) {
                        object.getWorld().geteManager().notify(new ModelEvent(30));
                    } else {
                        object.getWorld().geteManager().notify(new ModelEvent(31));
                    }
                    Gdx.app.log("DuckPhysics", "Hit Finish Line!");
                }
            }
        }
    }
}
