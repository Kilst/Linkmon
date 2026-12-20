package com.linkmon.controller;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.model.World;
import com.linkmon.model.minigames.IMiniGame;
import com.linkmon.model.minigames.duckracing.DuckRacing;
import com.linkmon.model.minigames.ringgrab.RingGrab;

/* JADX INFO: loaded from: classes.dex */
public class MiniGameController implements ScreenListener {
    EventManager eManager;
    IMiniGame miniGame;
    World world;
    WorldController worldController;

    public MiniGameController(EventManager eManager, WorldController worldController) {
        this.eManager = eManager;
        this.worldController = worldController;
        eManager.addScreenListener(this);
    }

    public void setMiniGame(int type) {
        switch (type) {
            case 0:
                this.miniGame = new DuckRacing(this.eManager);
                this.worldController.setWorld(this.miniGame.getWorld());
                this.miniGame.getWorld().setUpdating(true);
                break;
            case 1:
                this.miniGame = new RingGrab(this.eManager);
                this.worldController.setWorld(this.miniGame.getWorld());
                this.miniGame.getWorld().setUpdating(true);
                break;
        }
    }

    public World getWorld() {
        return this.miniGame.getWorld();
    }

    public void update() {
        if (this.miniGame != null) {
            this.miniGame.update();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 200:
                this.miniGame.movePlayer(event.value, 0.0f);
                Gdx.app.log("MiniGameController", "Moving player");
                return false;
            case 201:
            default:
                return false;
            case 202:
                this.miniGame.restart();
                Gdx.app.log("MiniGameController", "Restart");
                return false;
            case 203:
                setMiniGame(event.value);
                return false;
        }
    }
}
