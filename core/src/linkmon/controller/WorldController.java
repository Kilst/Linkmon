package com.linkmon.controller;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.helpers.Timer;
import com.linkmon.model.GameWorld;
import com.linkmon.model.World;
import com.linkmon.model.WorldRenderingComponent;
import com.linkmon.model.battles.BattleWorld;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WorldController implements ScreenListener {
    private EventManager eManager;
    private GameWorld gameWorld;
    private Timer objectSpawner;
    private World world;

    public WorldController(GameWorld world, EventManager eManager) {
        this.eManager = eManager;
        this.gameWorld = world;
        this.gameWorld.setActive(true);
        this.gameWorld.addDraggableItems();
        this.world = world;
    }

    public void update() {
        this.gameWorld.update();
        if (this.world.isUpdating() && this.world != this.gameWorld) {
            this.world.update();
        }
        if (this.objectSpawner != null && this.objectSpawner.checkTimer()) {
            GameObject object = ObjectFactory.getInstance().getObjectFromId(5);
            Random rnd = new Random();
            object.setY(rnd.nextInt((int) (this.gameWorld.getHeight() - 100.0f)) + 50);
            this.gameWorld.addObjectToWorld(object);
        }
    }

    public World getWorld() {
        return this.world;
    }

    public void swapLight() {
        if (this.gameWorld.isLightOn()) {
            this.gameWorld.setLightOn(false);
        } else {
            this.gameWorld.setLightOn(true);
        }
    }

    private void startObjectSpawner() {
        this.objectSpawner = new Timer(1L, true);
        this.objectSpawner.start();
    }

    private void stopObjectSpawner() {
        this.objectSpawner.stop();
    }

    private void setBattleWorld() {
        this.world = new BattleWorld(this.eManager, 1280.0f, 720.0f);
        this.world.addRenderer(new WorldRenderingComponent(this.world, "battleBackground"));
        ((WorldRenderingComponent) this.world.getRenderer()).setBackground();
        this.gameWorld.setActive(false);
    }

    private void setGameWorld() {
        this.world = this.gameWorld;
        this.gameWorld.setActive(true);
    }

    private void setMiniGameWorld() {
        this.world = this.gameWorld;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 46:
                setBattleWorld();
                return false;
            case 47:
                setGameWorld();
                return false;
            case 99:
                swapLight();
                return false;
            case 110:
                setBattleWorld();
                return false;
            case ScreenEvents.DEBUGGING_SPAWNER /* 1002 */:
                startObjectSpawner();
                return false;
            default:
                return false;
        }
    }

    public GameWorld getGameWorld() {
        return this.gameWorld;
    }

    public void setWorld(World world) {
        this.world = world;
        this.gameWorld.setActive(false);
    }
}
