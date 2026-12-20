package com.linkmon.model;

import com.badlogic.gdx.Gdx;
import com.linkmon.controller.services.savesystem.AESEncryptor;
import com.linkmon.controller.services.savesystem.JsonGameSaver;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class MService {
    private EventManager eManager;
    JsonGameSaver jsonSaver;
    private Player player;
    private Shop shop;
    private GameWorld world;

    public MService(EventManager eManager) {
        this.eManager = eManager;
        load();
    }

    private void load() {
        try {
            this.world = new GameWorld(this.eManager, 1280.0f, 720.0f);
            this.world.addRenderer(new WorldRenderingComponent(this.world, "trainingBackground"));
            this.shop = new Shop();
            this.jsonSaver = new JsonGameSaver(new AESEncryptor());
            this.player = new Player();
            this.player.addeManager(this.eManager);
            this.player.setWorld(this.world);
            this.jsonSaver.load(this.player);
            this.world.addObjectToWorld(this.player.getLinkmon());
            for (GameObject poop : ((LinkmonExtraComponents) this.player.getLinkmon().getExtraComponents()).getPoopComponent().getPoopList()) {
                this.world.addObjectToWorld(poop);
            }
        } catch (Exception e) {
            Gdx.app.log("MService", "FAILED to load save!");
        }
    }

    public void saveGame() {
        this.jsonSaver = new JsonGameSaver(new AESEncryptor());
        this.jsonSaver.save(this.player);
    }

    public void newGame(int eggChoice) {
        this.world = new GameWorld(this.eManager, 1280.0f, 720.0f);
        this.world.addRenderer(new WorldRenderingComponent(this.world, "trainingBackground"));
        this.player = new Player(this.eManager, eggChoice, this.world);
        this.shop = new Shop();
        this.world.addObjectToWorld(this.player.getLinkmon());
    }

    public GameWorld getWorld() {
        return this.world;
    }

    public Player getPlayer() {
        return this.player;
    }

    public Shop getShop() {
        return this.shop;
    }
}
