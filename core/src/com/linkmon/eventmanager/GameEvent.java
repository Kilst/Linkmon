package com.linkmon.eventmanager;

public abstract class GameEvent {
	
	public final int eventId;
	
	public GameEvent(int eventId) {
		this.eventId = eventId;
	}
}