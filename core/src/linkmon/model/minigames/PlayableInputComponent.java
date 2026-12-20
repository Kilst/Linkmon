package com.linkmon.model.minigames;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.model.components.IInputComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class PlayableInputComponent implements IInputComponent {
    private float veloX;
    private float veloY;

    public PlayableInputComponent(EventManager eManager) {
        eManager.addInputListener(this);
    }

    @Override // com.linkmon.eventmanager.input.InputListener
    public boolean onNotify(InputEvent event) {
        switch (event.eventId) {
            case 2:
                Gdx.app.log("PlayableInput", "Heard button press");
                this.veloX += 15.0f;
                break;
        }
        return false;
    }

    @Override // com.linkmon.model.components.IInputComponent
    public void update(GameObject object) {
        ((PlayablePhysicsComponent) object.getPhysicsComponent()).addVeloX(this.veloX);
        this.veloX = 0.0f;
    }
}
