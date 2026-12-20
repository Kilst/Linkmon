package com.linkmon.model.components;

import java.util.List;

import com.linkmon.model.gameobject.GameObject;

public interface IRenderingComponent extends IComponent {
	public void update(GameObject object);
	public void update(GameObject object, List<GameObject> objects);
	public void dispose();
}
