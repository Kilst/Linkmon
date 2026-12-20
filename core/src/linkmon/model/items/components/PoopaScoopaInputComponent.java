package com.linkmon.model.items.components;

import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.model.components.IInputComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class PoopaScoopaInputComponent implements IInputComponent {
    @Override // com.linkmon.eventmanager.input.InputListener
    public boolean onNotify(InputEvent event) {
        return false;
    }

    @Override // com.linkmon.model.components.IInputComponent
    public void update(GameObject object) {
    }
}
