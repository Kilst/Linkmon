package com.linkmon.model;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.components.IRenderingComponent;
import com.linkmon.model.components.InputComponent;
import com.linkmon.model.gameobject.GameObject;

public class World {
	
	private GameContext context;
	
	private List<GameObject> objects;
	
	// These queues are needed incase 2+ objects are removed/added on the same frame
	private List<GameObject> objectQueueAdd;
	private List<GameObject> objectQueueRemove;
	
	IRenderingComponent renderer;
	
	EventManager eManager;
	
	private boolean isActive = true;
	
	private float width;
	private float height;
	
	private boolean isLightOn = true;
	
	private boolean isUpdating = true;
	
	private boolean pendingDispose = false;
	
	public World(EventManager eManager, float width, float height) {
		
		this.eManager = eManager;
		
		this.setWidth(width);
		this.setHeight(height);
		
		objects = new ArrayList<GameObject>();
		objectQueueAdd = new ArrayList<GameObject>();
		objectQueueRemove = new ArrayList<GameObject>();
	}
	
	public void setGameContext(GameContext context) {
		this.context = context;
	}
	
	public GameContext getGameContext() {
		return context;
	}
	
	public void addRenderer(IRenderingComponent renderer) {
		this.renderer = renderer;
	}
	
	public void addObjectToWorld(GameObject object) {
		if(!objects.contains(object)) {
			objectQueueAdd.add(object);
			
		}
	}
	
	public void removeObjectFromWorld(GameObject object) {
		if(objects.contains(object)) {
			objectQueueRemove.add(object);
			Gdx.app.log("World", "Removed!");
		}
	}
	
	protected void updateQueues() {
		for(GameObject object : objectQueueRemove) {
			objects.remove(object);
			object.onRemoveFromWorld(object, this);
			object.addWorld(null);
		}
		objectQueueRemove.clear();
		
		for(GameObject object : objectQueueAdd) {
			objects.add(object);
			object.addWorld(this);
			object.onAddToWorld(object, this);
			Gdx.app.log("World", "Object added: " + object.getName());
		}
		objectQueueAdd.clear();
	}
	
	public void update() {
		
		updateQueues();
		if(pendingDispose) {
			dispose();
			return;
		}
		
		for(GameObject object : objects) {
			object.update(this);
		}
	}

	public List<GameObject> getObjects() {
		// TODO Auto-generated method stub
		//return Collections.unmodifiableList(objects);   WE WANt thiS one
		return objects;
	}

	public EventManager geteManager() {
		// TODO Auto-generated method stub
		return eManager;
	}

	public float getWidth() {
		return width;
	}

	public void setWidth(float width) {
		this.width = width;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(float height) {
		this.height = height;
	}

	public boolean isLightOn() {
		return isLightOn;
	}

	public void setLightOn(boolean isLightOn) {
		this.isLightOn = isLightOn;
	}

	public IRenderingComponent getRenderer() {
		// TODO Auto-generated method stub
		return renderer;
	}

	public void setActive(boolean active) {
		// TODO Auto-generated method stub
		isActive = active;
	}
	
	public boolean getActive() {
		// TODO Auto-generated method stub
		return isActive;
	}
	
	public void setUpdating(boolean updating) {
		isUpdating = updating;
	}
	
	public boolean isUpdating() {
		return isUpdating;
	}
	
	public void dispose() {
		if(objectQueueAdd.isEmpty()	&& objectQueueRemove.isEmpty()) {
			for(GameObject object : objects) {
				object.dispose(object);
			}
			objects.clear();
			pendingDispose = false;
		}
		else {
			// Skip this frame, as there are currently objects in the add/remove queues. These mwill be removed onS next WSframe
			pendingDispose = true;
		}
	}
}