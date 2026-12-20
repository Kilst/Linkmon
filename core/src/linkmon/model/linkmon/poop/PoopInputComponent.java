package com.linkmon.model.linkmon.poop;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.model.components.InputComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class PoopInputComponent extends InputComponent {
    private PoopComponent poopComponent;
    private GameObject poopObject;

    public PoopInputComponent(EventManager eManager, GameObject object, PoopComponent poopComponent) {
        super(eManager, object);
        this.poopComponent = poopComponent;
        this.poopObject = object;
    }

    @Override // com.linkmon.model.components.InputComponent, com.linkmon.model.components.IInputComponent
    public void update(GameObject object) {
        super.update(object);
    }

    @Override // com.linkmon.model.components.InputComponent, com.linkmon.eventmanager.input.InputListener
    public boolean onNotify(InputEvent event) {
        switch (event.eventId) {
            case 0:
                if (this.poopObject.getWorld().getActive() && this.poopObject.getAabb().contains(event.getPosition())) {
                    this.eManager.removeInputListener(this);
                    this.poopComponent.removePoop(this.poopObject);
                    return true;
                }
            default:
                return false;
        }
    }

    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }
}
