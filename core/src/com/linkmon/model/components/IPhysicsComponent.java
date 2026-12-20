package com.linkmon.model.components;

import java.util.List;

import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

public interface IPhysicsComponent extends IComponent {
	public void update(GameObject object, World world);
	public void move(GameObject object, World world);
	public void setMoveTo(float x, float y);
	public void setMoveToX(float x);
}
