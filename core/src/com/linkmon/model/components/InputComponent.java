package com.linkmon.model.components;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.model.MyVector2;
import com.linkmon.model.World;
import com.linkmon.model.gameobject.GameObject;

public class InputComponent implements IInputComponent {
	
	protected boolean clicked = false;
	protected boolean dragged = false;
	
	protected MyVector2 position;
	
	protected boolean updated = false;
	
	protected EventManager eManager;
	
	private GameObject object;
	
	public InputComponent(EventManager eManager, GameObject object) {
		
		this.object = object;
		
		this.eManager = eManager;
	}

	@Override
	public boolean onNotify(InputEvent event) {
		// TODO Auto-generated method stub
		switch(event.eventId) {
			case(InputType.CLICKED) : {
				if(object.getAabb().contains(event.getPosition())) {
					return true;
				}
			}
		}
		return false;
	}

	public void update(GameObject object) {
		// TODO Auto-generated method stub
		updated = false;
	}

	public boolean isClicked() {
		return clicked;
	}

	public boolean isDragged() {
		return dragged;
	}

	@Override
	public void update(GameObject object, World world) {
		// TODO Auto-generated method stub
		updated = false;
	}

	@Override
	public void onAddToWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		eManager.addInputListener(this);
	}

	@Override
	public void onRemoveFromWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		eManager.removeInputListener(this);
	}

	@Override
	public void dispose(GameObject object) {
		// TODO Auto-generated method stub
		if (eManager != null) {
	        eManager.removeInputListener(this);
	        eManager = null;
	    }
	
		this.object = null;
	}

}
