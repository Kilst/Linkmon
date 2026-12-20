package com.linkmon.eventmanager.model;

import com.linkmon.eventmanager.GameEvent;

public class ModelEvent<T> extends GameEvent {
	
	public float x;
	public float y;
	
	public int value;
	public int value2;
	
	public T data;

	public ModelEvent(int eventId) {
		super(eventId);
		// TODO Auto-generated constructor stub
	}
	
	public ModelEvent(int eventId, T data) {
		super(eventId);
		// TODO Auto-generated constructor stub
		this.data = data;
	}
	
	public ModelEvent(int eventId, float x, float y) {
		super(eventId);
		// TODO Auto-generated constructor stub
		this.x = x;
		this.y = y;
	}
	
	public ModelEvent(int eventId, int value, float x, float y) {
		super(eventId);
		// TODO Auto-generated constructor stub
		this.value = value;
		this.x = x;
		this.y = y;
	}

	public ModelEvent(int eventId, int value, int value2) {
		super(eventId);
		// TODO Auto-generated constructor stub
		this.value = value;
		this.value2 = value2;
	}
}