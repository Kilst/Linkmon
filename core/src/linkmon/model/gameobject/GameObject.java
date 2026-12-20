package com.linkmon.model.gameobject;

import com.linkmon.model.World;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.components.IInputComponent;
import com.linkmon.model.components.IPhysicsComponent;
import com.linkmon.model.components.IRenderingComponent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GameObject {
    private AABB aabb;
    private IExtraComponents extraComponents;
    private int id;
    private IInputComponent inputComponent;
    private String name;
    private IPhysicsComponent physicsComponent;
    private IRenderingComponent renderingComponent;
    private int type;
    private World world;
    private float width = 0.0f;
    private float height = 0.0f;
    private float halfWidth = 0.0f;
    private float halfHeight = 0.0f;
    public int direction = -1;
    public boolean isMoving = false;
    private float x = 0.0f;
    private float y = 0.0f;

    public GameObject(int id, int type, IRenderingComponent renderingComponent, IInputComponent inputComponent, IPhysicsComponent physicsComponent, IExtraComponents extraComponents) {
        this.id = id;
        this.type = type;
        this.renderingComponent = renderingComponent;
        this.inputComponent = inputComponent;
        this.physicsComponent = physicsComponent;
        this.extraComponents = extraComponents;
    }

    public void update(List<GameObject> objects) {
        updateInput();
        updatePhysics(objects);
        updateRendering();
        updateExtras();
    }

    public void updateInput() {
        if (this.inputComponent != null) {
            this.inputComponent.update(this);
        }
    }

    public void updatePhysics(List<GameObject> objects) {
        if (this.physicsComponent != null) {
            this.physicsComponent.update(this, objects);
            if (this.aabb != null) {
                this.aabb.update(this);
            }
        }
    }

    public void updateRendering() {
        if (this.renderingComponent != null) {
            this.renderingComponent.update(this);
        }
    }

    public void updateExtras() {
        if (this.extraComponents != null) {
            this.extraComponents.update(this);
        }
    }

    public IRenderingComponent getRenderer() {
        return this.renderingComponent;
    }

    public void setRenderer(IRenderingComponent renderer) {
        this.renderingComponent = renderer;
    }

    public IExtraComponents getExtraComponents() {
        return this.extraComponents;
    }

    public void setPosition(float x, float y) {
        setX(x);
        setY(y);
        if (this.aabb != null) {
            this.aabb.update(this);
        }
    }

    public float getX() {
        return this.x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return this.y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public IPhysicsComponent getPhysicsComponent() {
        return this.physicsComponent;
    }

    public void addWorld(World world) {
        this.world = world;
    }

    public World getWorld() {
        return this.world;
    }

    public IInputComponent getInputComponent() {
        return this.inputComponent;
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(float width) {
        this.width = width;
        this.halfWidth = width / 2.0f;
    }

    public float getHeight() {
        return this.height;
    }

    public void setHeight(float height) {
        this.height = height;
        this.halfHeight = height / 2.0f;
    }

    public AABB getAabb() {
        createAABB();
        return this.aabb;
    }

    private void createAABB() {
        if (this.aabb == null) {
            this.aabb = new AABB(this.x, this.y, this.width, this.height);
        }
    }

    public void addInputComponent(IInputComponent inputComponent) {
        this.inputComponent = inputComponent;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getType() {
        return this.type;
    }

    public void setPhysicsComponent(IPhysicsComponent physicsComponent) {
        this.physicsComponent = physicsComponent;
    }

    public float getHalfWidth() {
        return this.halfWidth;
    }

    public float getHalfHeight() {
        return this.halfHeight;
    }

    public void setAABB() {
        this.aabb = new AABB(this.x, this.y, this.width, this.height);
    }
}
