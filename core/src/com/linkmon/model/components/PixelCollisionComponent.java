package com.linkmon.model.components;

import java.util.ArrayList;
import java.util.List;

import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

public class PixelCollisionComponent implements ICollisionComponent {
	
	protected List<GameObject> collideList;
	
	public PixelCollisionComponent() {
		collideList = new ArrayList<GameObject>();
	}
	
	public List<GameObject> getCollisionList() {
		return collideList;
	}

	@Override
	public void testCollision(GameObject gameObject, List<GameObject> objects) {
		// TODO Auto-generated method stub
		
		collideList.clear();
		
		for(GameObject object : objects) {
			if(object != gameObject) {
				if(gameObject.getAabb().contains(object.getAabb())) { // Test for AABB collision
					collideList.add(object); // Add object to list to be processed by derived physics class
				}
			}
		}
	}

	@Override
	public void update(GameObject object, World world) {
		// TODO Auto-generated method stub
		testCollision(object, world.getObjects());
	}

	@Override
	public void onAddToWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onRemoveFromWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void dispose(GameObject object) {
		// TODO Auto-generated method stub
		
	}
}
