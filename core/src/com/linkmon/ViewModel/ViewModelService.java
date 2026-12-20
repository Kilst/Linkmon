package com.linkmon.ViewModel;

import com.linkmon.eventmanager.EventManager;

public class ViewModelService {

	public PlayerViewModel playerViewModel;
	
	public ViewModelService(EventManager eManager) {
		playerViewModel = new PlayerViewModel(eManager);
	}
}
