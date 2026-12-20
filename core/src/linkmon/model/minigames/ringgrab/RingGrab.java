package com.linkmon.model.minigames.ringgrab;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.model.World;
import com.linkmon.model.WorldRenderingComponent;
import com.linkmon.model.components.CircleCollisionComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.minigames.IMiniGame;
import com.linkmon.model.minigames.PlayableInputComponent;
import com.linkmon.model.minigames.PlayablePhysicsComponent;

/* JADX INFO: loaded from: classes.dex */
public class RingGrab implements IMiniGame, ModelListener, ScreenListener {
    EventManager eManager;
    public boolean gameEnded = false;
    public boolean gameStarted = false;
    private World gameWorld;
    GameObject linkmon;
    ObjectSpawner spawner;

    public RingGrab(EventManager eManager) {
        this.eManager = eManager;
        this.gameWorld = new World(eManager, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.gameWorld.addRenderer(new WorldRenderingComponent(this.gameWorld, "UI/ringGrabBackground.png", true));
        worldSetup();
        eManager.addModelListener(this);
        eManager.addScreenListener(this);
    }

    private void worldSetup() {
        this.linkmon = new GameObject(7, 1, new LibgdxRenderingComponent(), new PlayableInputComponent(this.eManager), new RingGrabLinkmonPhysicsComponent(new CircleCollisionComponent(), false, true), null);
        ((LibgdxRenderingComponent) this.linkmon.getRenderer()).setSprite(this.linkmon);
        this.linkmon.setX(0.0f);
        this.linkmon.setY(80.0f);
        this.gameWorld.addObjectToWorld(this.linkmon);
        this.linkmon.direction = 1;
        this.spawner = new ObjectSpawner(this.gameWorld);
        this.gameWorld.setUpdating(true);
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public World getWorld() {
        return this.gameWorld;
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public void update() {
        if (!this.gameEnded && this.gameStarted) {
            this.spawner.update();
        }
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public GameObject getPlayer() {
        return this.linkmon;
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public void movePlayer(float x, float y) {
        if (this.gameStarted) {
            ((PlayablePhysicsComponent) this.linkmon.getPhysicsComponent()).addVeloX(x);
        }
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public void restart() {
        this.gameWorld.getObjects().clear();
        worldSetup();
        this.gameEnded = false;
        this.gameWorld.setUpdating(true);
    }

    @Override // com.linkmon.eventmanager.model.ModelListener
    public void onNotify(ModelEvent event) {
        switch (event.eventId) {
            case 30:
                this.gameEnded = true;
                this.gameStarted = false;
                this.gameWorld.setUpdating(false);
                break;
            case 31:
                this.gameEnded = true;
                this.gameStarted = false;
                this.gameWorld.setUpdating(false);
                break;
        }
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 201:
                this.gameStarted = true;
                break;
        }
        return false;
    }
}
