package com.linkmon.model.components;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.battles.BattleWorld;
import com.linkmon.model.gameobject.GameObject;

public class InputActionTarget implements IInputAction {

	@Override
	public void doAction(GameObject object) {
		// Set Target
		object.getComponent(BattleExtraComponent.class).getBattle().setPlayerTarget((object.getComponent(BattleExtraComponent.class)).getBattleLinkmon().getTargetId());
		Gdx.app.log("INPUT ACTION TARGET", "Setting target");
	}

}
