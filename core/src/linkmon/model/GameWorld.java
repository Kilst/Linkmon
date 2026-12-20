package com.linkmon.model;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.components.InputComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class GameWorld extends World {
    private GameObject hand;
    private boolean isLightOn;
    private GameObject soap;

    public GameWorld(EventManager eManager, float width, float height) {
        super(eManager, width, height);
        this.isLightOn = true;
    }

    public boolean isLightOn() {
        return this.isLightOn;
    }

    public void setLightOn(boolean isLightOn) {
        this.isLightOn = isLightOn;
    }

    public void addDraggableItems() {
        this.soap = new GameObject(59, 9, new LibgdxRenderingComponent(), null, new DraggableItemPhysicsComponent(new CollisionComponent()), null);
        ((LibgdxRenderingComponent) this.soap.getRenderer()).setSprite(this.soap);
        this.soap.addInputComponent(new InputComponent(this.eManager, this.soap) { // from class: com.linkmon.model.GameWorld.1
            @Override // com.linkmon.model.components.InputComponent
            public void onDrag(float x, float y) {
                if (GameWorld.this.isLightOn) {
                    GameWorld.this.soap.setPosition(x - GameWorld.this.soap.getHalfWidth(), y - GameWorld.this.soap.getHalfHeight());
                }
            }

            @Override // com.linkmon.model.components.InputComponent
            public void onDragStop(float x, float y) {
                GameWorld.this.soap.setPosition(0.0f, 400.0f);
            }
        });
        this.soap.setName("Soap");
        this.soap.setPosition(0.0f, 400.0f);
        addObjectToWorld(this.soap);
        this.hand = new GameObject(60, 10, new LibgdxRenderingComponent(), null, new DraggableItemPhysicsComponent(new CollisionComponent()), null);
        ((LibgdxRenderingComponent) this.hand.getRenderer()).setSprite(this.hand);
        this.hand.addInputComponent(new InputComponent(this.eManager, this.hand) { // from class: com.linkmon.model.GameWorld.2
            @Override // com.linkmon.model.components.InputComponent
            public void onDrag(float x, float y) {
                if (GameWorld.this.isLightOn) {
                    GameWorld.this.hand.setPosition(x - GameWorld.this.hand.getHalfWidth(), y - GameWorld.this.hand.getHalfHeight());
                }
            }

            @Override // com.linkmon.model.components.InputComponent
            public void onDragStop(float x, float y) {
                GameWorld.this.hand.setPosition(0.0f, 300.0f);
            }
        });
        this.hand.setName("Hand");
        this.hand.setPosition(0.0f, 300.0f);
        addObjectToWorld(this.hand);
    }

    public void removePoops() {
        for (GameObject object : getObjects()) {
            if (object.getId() == 2) {
                removeObjectFromWorld(object);
            }
        }
    }
}
