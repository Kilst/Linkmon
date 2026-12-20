package com.linkmon.model.components;

import com.linkmon.model.ILifeCycle;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

public interface IComponent extends ILifeCycle {
	public void update(GameObject object, World world);
}
