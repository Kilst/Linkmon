package com.linkmon.model.components;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class InputActionTarget implements IInputAction {
    @Override // com.linkmon.model.components.IInputAction
    public void doAction(GameObject object) {
        ((BattleExtraComponent) object.getExtraComponents()).getBattle().setPlayerTarget(((BattleExtraComponent) object.getExtraComponents()).getBattleLinkmon().getTargetId());
        Gdx.app.log("INPUT ACTION TARGET", "Setting target");
    }
}
