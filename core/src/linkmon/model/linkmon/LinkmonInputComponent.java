package com.linkmon.model.linkmon;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.components.IInputAction;
import com.linkmon.model.components.InputComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonInputComponent extends InputComponent {
    IInputAction action;

    public LinkmonInputComponent(EventManager eManager, GameObject object, IInputAction action) {
        super(eManager, object);
        this.action = action;
    }

    @Override // com.linkmon.model.components.InputComponent, com.linkmon.model.components.IInputComponent
    public void update(GameObject object) {
        super.update(object);
        if (this.clicked) {
            if (this.action != null && ((BattleExtraComponent) object.getExtraComponents()) != null && !((BattleExtraComponent) object.getExtraComponents()).getBattle().getBattleManager().isPlaying()) {
                this.action.doAction(object);
            }
            this.clicked = false;
        }
    }
}
