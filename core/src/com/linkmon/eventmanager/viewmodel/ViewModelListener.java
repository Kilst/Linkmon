package com.linkmon.eventmanager.viewmodel;

import com.linkmon.eventmanager.GameListener;

public interface ViewModelListener extends GameListener {
	public void onNotify(ViewModelEvent<?> event);
}
