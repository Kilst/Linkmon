package com.linkmon.eventmanager.viewmodel;

import com.linkmon.eventmanager.GameEvent;

public class ViewModelEvent<T> extends GameEvent {
	
	public final T data;

	public ViewModelEvent(int eventId, T data) {
		super(eventId);
		// TODO Auto-generated constructor stub
		this.data = data;
	}
}
