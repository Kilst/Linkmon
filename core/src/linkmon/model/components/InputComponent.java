package com.linkmon.model.components;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.model.MyVector2;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class InputComponent implements IInputComponent {
    protected EventManager eManager;
    GameObject object;
    protected MyVector2 position;
    protected boolean clicked = false;
    protected boolean dragged = false;
    protected boolean touched = false;
    protected boolean updated = false;

    public InputComponent(EventManager eManager, GameObject object) {
        eManager.addInputListener(this);
        this.object = object;
        this.eManager = eManager;
    }

    public void onDrag(float x, float y) {
    }

    public void onDragStop(float x, float y) {
    }

    public void onClick(float x, float y) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // com.linkmon.eventmanager.input.InputListener
    public boolean onNotify(InputEvent event) {
        if (!this.object.getWorld().getActive()) {
            return false;
        }
        switch (event.eventId) {
            case 0:
                if (this.object.getAabb().contains(event.getPosition())) {
                    onClick(event.getPosition().x, event.getPosition().y);
                    this.touched = true;
                    return true;
                }
                if (this.touched) {
                    onDrag(event.getPosition().x, event.getPosition().y);
                    return true;
                }
                if (!this.touched) {
                    return false;
                }
                this.touched = false;
                onDragStop(event.getPosition().x, event.getPosition().y);
                return true;
            case 1:
                if (this.touched) {
                    onDrag(event.getPosition().x, event.getPosition().y);
                    return true;
                }
                if (!this.touched) {
                    return false;
                }
                this.touched = false;
                onDragStop(event.getPosition().x, event.getPosition().y);
                return true;
            case 2:
            default:
                return false;
            case 3:
                if (!this.touched) {
                    return false;
                }
                this.touched = false;
                onDragStop(event.getPosition().x, event.getPosition().y);
                return true;
        }
    }

    @Override // com.linkmon.model.components.IInputComponent
    public void update(GameObject object) {
        this.updated = false;
    }

    public boolean isClicked() {
        return this.clicked;
    }

    public boolean isDragged() {
        return this.dragged;
    }
}
