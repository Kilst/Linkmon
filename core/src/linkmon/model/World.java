package com.linkmon.model;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.components.IRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class World {
    EventManager eManager;
    private float height;
    private boolean isActive = true;
    private boolean isUpdating = true;
    private List<GameObject> objectQueueAdd;
    private List<GameObject> objectQueueRemove;
    private List<GameObject> objects;
    IRenderingComponent renderer;
    private float width;

    public World(EventManager eManager, float width, float height) {
        this.eManager = eManager;
        setWidth(width);
        setHeight(height);
        this.objects = new ArrayList();
        this.objectQueueAdd = new ArrayList();
        this.objectQueueRemove = new ArrayList();
    }

    public void addRenderer(IRenderingComponent renderer) {
        this.renderer = renderer;
    }

    public void addObjectToWorld(GameObject object) {
        if (!this.objects.contains(object)) {
            this.objectQueueAdd.add(object);
            object.addWorld(this);
        }
    }

    public void removeObjectFromWorld(GameObject object) {
        if (this.objects.contains(object)) {
            this.objectQueueRemove.add(object);
            if (object.getInputComponent() != null) {
                this.eManager.removeInputListener(object.getInputComponent());
            }
            Gdx.app.log("World", "Removed!");
        }
    }

    protected void updateQueues() {
        Iterator<GameObject> it = this.objectQueueRemove.iterator();
        while (it.hasNext()) {
            this.objects.remove(it.next());
        }
        this.objectQueueRemove.clear();
        for (GameObject object : this.objectQueueAdd) {
            if (object.getType() == 1) {
                this.objects.add(0, object);
            } else {
                this.objects.add(object);
            }
        }
        this.objectQueueAdd.clear();
    }

    public void update() {
        updateQueues();
        for (GameObject object : this.objects) {
            object.update(this.objects);
        }
    }

    public List<GameObject> getObjects() {
        return this.objects;
    }

    public EventManager geteManager() {
        return this.eManager;
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public float getHeight() {
        return this.height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public IRenderingComponent getRenderer() {
        return this.renderer;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public boolean getActive() {
        return this.isActive;
    }

    public void setUpdating(boolean updating) {
        this.isUpdating = updating;
    }

    public boolean isUpdating() {
        return this.isUpdating;
    }
}
