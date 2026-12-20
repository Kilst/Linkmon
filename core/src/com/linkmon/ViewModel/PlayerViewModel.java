package com.linkmon.ViewModel;

import java.util.ArrayList;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelEvents;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.viewmodel.ViewModelEvent;
import com.linkmon.eventmanager.viewmodel.ViewModelEvents;
import com.linkmon.model.CryoLinkmon;
import com.linkmon.model.gameobject.GameObject;

public class PlayerViewModel implements ModelListener {

	private int gold;
	private ArrayList<GameObject> items;
	private CryoLinkmon[] cryoLinkmons;
	private int[] battleTowerFlags;
	private int[] helpFlags;
	private int trainingPoints = 0;
	private int trainingPointsSpent = 0;
	private long lastRewardTime = 0;
	private int yesterdaysCareMistakes = 0;
	
	private EventManager eManager;
	
	public PlayerViewModel(EventManager eManager) {
		this.eManager = eManager;
		this.eManager.addModelListener(this);
	}
	
	public int getPlayerGold() {
		return gold;
	}
	
	public ArrayList<GameObject> getPlayerItems() {
		return items;
	}
	
	public CryoLinkmon[] getCyroLinkmons() {
		return cryoLinkmons;
	}
	
	public int[] getBattleTowerFlags() {
		return battleTowerFlags;
	}
	
	public int[] getHelpFlags() {
		return helpFlags;
	}
	
	public int getTrainingPoints() {
		return trainingPoints;
	}
	
	public int getTrainingPointsSpent() {
		return trainingPointsSpent;
	}
	
	public long getLastRewardTime() {
		return lastRewardTime;
	}
	
	public int getYesterdaysCareMistakes() {
		return yesterdaysCareMistakes;
	}

	@Override
	public void onNotify(ModelEvent<?> event) {
		// TODO Auto-generated method stub
		switch(event.eventId) {
			case(ModelEvents.UPDATE_GOLD): {
				this.gold = (int) event.data;
				eManager.notify(new ViewModelEvent<>(ViewModelEvents.UPDATE_GOLD, this.gold));
				break;
			}
		}
	}
}
