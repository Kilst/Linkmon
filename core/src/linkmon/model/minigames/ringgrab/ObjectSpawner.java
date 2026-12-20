package com.linkmon.model.minigames.ringgrab;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.linkmon.helpers.Timer;
import com.linkmon.model.World;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class ObjectSpawner {
    private List<GameObject> fireballPool;
    private World gameWorld;
    private List<GameObject> objectQueue;
    private List<GameObject> ringPool;
    private Timer spawnTimer = new Timer(1, true);

    public ObjectSpawner(World gameWorld) {
        this.gameWorld = gameWorld;
        this.spawnTimer.start();
        this.objectQueue = new ArrayList();
        this.fireballPool = new ArrayList();
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.fireballPool.add(ObjectFactory.getInstance().getObjectFromId(56));
        this.ringPool = new ArrayList();
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
        this.ringPool.add(ObjectFactory.getInstance().getObjectFromId(11));
    }

    public void update() {
        while (!this.objectQueue.isEmpty()) {
            addObject(this.objectQueue.get(0));
            this.objectQueue.remove(0);
            Gdx.app.log("ObjectSpawner", "ObjectQueue objects: " + this.objectQueue.size() + "   FireBallPool: " + this.fireballPool.size());
        }
        if (this.spawnTimer.checkTimer()) {
            spawnObject();
        }
    }

    private GameObject spawnFireBall() {
        GameObject object = null;
        boolean newFireball = false;
        for (GameObject gameObject : this.fireballPool) {
            if (!this.gameWorld.getObjects().contains(gameObject) && !this.objectQueue.contains(gameObject)) {
                object = gameObject;
                newFireball = false;
                Gdx.app.log("ObjectSpawner", "Found object in pool!");
                break;
            }
            newFireball = true;
        }
        if (newFireball) {
            GameObject object2 = ObjectFactory.getInstance().getObjectFromId(56);
            this.fireballPool.add(object2);
            Gdx.app.log("ObjectSpawner", "Did not find object! Creating a new one");
            return object2;
        }
        return object;
    }

    private GameObject spawnRing() {
        GameObject object = null;
        boolean newRing = false;
        for (GameObject gameObject : this.ringPool) {
            if (!this.gameWorld.getObjects().contains(gameObject) && !this.objectQueue.contains(gameObject)) {
                object = gameObject;
                ((RingGrabItemPhysicsComponent) object.getPhysicsComponent()).reset();
                newRing = false;
                break;
            }
            newRing = true;
        }
        if (newRing) {
            GameObject object2 = ObjectFactory.getInstance().getObjectFromId(11);
            this.ringPool.add(object2);
            return object2;
        }
        return object;
    }

    private void addObject(GameObject object) {
        if (object != null) {
            Random rnd = new Random();
            object.setX(rnd.nextInt((int) (this.gameWorld.getWidth() - object.getWidth())) + Input.Keys.NUMPAD_6);
            object.setY(this.gameWorld.getHeight());
            ((LibgdxRenderingComponent) object.getRenderer()).update(object);
            this.gameWorld.addObjectToWorld(object);
        }
    }

    private void spawnObject() {
        if (Math.random() > 0.8999999761581421d) {
            spawnLots();
        } else if (Math.random() > 0.5d) {
            this.objectQueue.add(spawnFireBall());
        } else {
            this.objectQueue.add(spawnRing());
        }
    }

    private void spawnLots() {
        Random rnd = new Random();
        for (int i = 0; i < rnd.nextInt(11); i++) {
            this.objectQueue.add(spawnFireBall());
        }
    }
}
