package com.linkmon.model.minigames.duckracing;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.model.World;
import com.linkmon.model.WorldRenderingComponent;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.minigames.IMiniGame;
import com.linkmon.model.minigames.PlayableInputComponent;
import com.linkmon.model.minigames.PlayablePhysicsComponent;

/* JADX INFO: loaded from: classes.dex */
public class DuckRacing implements IMiniGame, ModelListener, ScreenListener {
    EventManager eManager;
    GameObject finishLine;
    public boolean gameEnded = false;
    public boolean gameStarted = false;
    private World gameWorld;
    GameObject opp1Duck;
    GameObject opp2Duck;
    GameObject playerDuck;
    GameObject wave;
    GameObject wave1;
    GameObject wave2;

    public DuckRacing(EventManager eManager) {
        this.eManager = eManager;
        this.gameWorld = new World(eManager, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.gameWorld.addRenderer(new WorldRenderingComponent(this.gameWorld, "background"));
        worldSetup();
        eManager.addModelListener(this);
        eManager.addScreenListener(this);
    }

    private void worldSetup() {
        this.playerDuck = new GameObject(88, 7, new LibgdxRenderingComponent(), new PlayableInputComponent(this.eManager), new DuckPhysicsComponent(new CollisionComponent(), false, true), null);
        ((LibgdxRenderingComponent) this.playerDuck.getRenderer()).setSprite(this.playerDuck);
        this.playerDuck.setX(0.0f);
        this.playerDuck.setY(80.0f);
        this.playerDuck.direction = 1;
        this.opp1Duck = new GameObject(88, 3, new LibgdxRenderingComponent(), new PlayableInputComponent(this.eManager), new DuckPhysicsComponent(new CollisionComponent(), false, true), new DuckAIExtraComponent((int) Math.round(Math.random() * 2.0d)));
        ((LibgdxRenderingComponent) this.opp1Duck.getRenderer()).setSprite(this.opp1Duck);
        this.opp1Duck.setX(0.0f);
        this.opp1Duck.setY(160.0f);
        this.opp1Duck.direction = 1;
        this.opp2Duck = new GameObject(88, 3, new LibgdxRenderingComponent(), new PlayableInputComponent(this.eManager), new DuckPhysicsComponent(new CollisionComponent(), false, true), new DuckAIExtraComponent((int) Math.round(Math.random() * 2.0d)));
        ((LibgdxRenderingComponent) this.opp2Duck.getRenderer()).setSprite(this.opp2Duck);
        this.opp2Duck.setX(0.0f);
        this.opp2Duck.setY(240.0f);
        this.opp2Duck.direction = 1;
        this.wave2 = new GameObject(87, 3, new LibgdxRenderingComponent(), null, new WavePhysicsComponent(), null);
        ((LibgdxRenderingComponent) this.wave2.getRenderer()).setSprite(this.wave2);
        this.wave2.setX(-150.0f);
        this.wave2.setY(0.0f);
        this.wave2.direction = 1;
        ((WavePhysicsComponent) this.wave2.getPhysicsComponent()).setOrigin(this.wave2.getX(), this.wave2.getY());
        this.wave1 = new GameObject(87, 3, new LibgdxRenderingComponent(), null, new WavePhysicsComponent(), null);
        ((LibgdxRenderingComponent) this.wave1.getRenderer()).setSprite(this.wave1);
        this.wave1.setX(-150.0f);
        this.wave1.setY(-80.0f);
        this.wave1.direction = 1;
        ((WavePhysicsComponent) this.wave1.getPhysicsComponent()).setOrigin(this.wave1.getX(), this.wave1.getY());
        this.wave = new GameObject(87, 5, new LibgdxRenderingComponent(), null, new WavePhysicsComponent(), null);
        ((LibgdxRenderingComponent) this.wave.getRenderer()).setSprite(this.wave);
        this.wave.setX(-150.0f);
        this.wave.setY(-160.0f);
        this.wave.direction = 1;
        ((WavePhysicsComponent) this.wave.getPhysicsComponent()).setOrigin(this.wave.getX(), this.wave.getY());
        this.finishLine = new GameObject(86, 6, new LibgdxRenderingComponent(), null, null, null);
        ((LibgdxRenderingComponent) this.finishLine.getRenderer()).setSprite(this.finishLine);
        this.finishLine.setX(1280.0f - this.finishLine.getWidth());
        this.finishLine.setY(0.0f);
        this.finishLine.direction = 1;
        this.gameWorld.addObjectToWorld(this.opp2Duck);
        this.gameWorld.addObjectToWorld(this.wave2);
        this.gameWorld.addObjectToWorld(this.opp1Duck);
        this.gameWorld.addObjectToWorld(this.wave1);
        this.gameWorld.addObjectToWorld(this.playerDuck);
        this.gameWorld.addObjectToWorld(this.wave);
        this.gameWorld.addObjectToWorld(this.finishLine);
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public World getWorld() {
        return this.gameWorld;
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public void update() {
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public GameObject getPlayer() {
        return this.playerDuck;
    }

    @Override // com.linkmon.model.minigames.IMiniGame
    public void movePlayer(float x, float y) {
        if (this.gameStarted) {
            ((PlayablePhysicsComponent) this.playerDuck.getPhysicsComponent()).addVeloX(30.0f);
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
                ((DuckAIExtraComponent) this.opp1Duck.getExtraComponents()).setBegin(true);
                ((DuckAIExtraComponent) this.opp2Duck.getExtraComponents()).setBegin(true);
                break;
        }
        return false;
    }
}
