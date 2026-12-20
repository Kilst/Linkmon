package com.linkmon.model.linkmon;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelEvents;
import com.linkmon.eventmanager.view.ViewEvent;
import com.linkmon.eventmanager.view.ViewEvents;
import com.linkmon.model.World;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;

public class EvolutionComponent implements IExtraComponents {
	
	private void evolve(GameObject linkmon, int newId) {
		linkmon.getWorld().geteManager().notify(new ModelEvent(ModelEvents.EVOLVE, (int)linkmon.getId(), (int)newId));
		linkmon.setId(newId);
		linkmon.getComponent(LinkmonExtraComponents.class).getStatus().updateGrowthStage();
		linkmon.getComponent(LinkmonExtraComponents.class).getTimers().updateTimers(linkmon.getComponent(LinkmonExtraComponents.class).getStatus().getGrowthStage());
	}
	
	private int evolutionCheck(GameObject linkmon) {
		
		switch(linkmon.getComponent(LinkmonExtraComponents.class).getStatus().getGrowthStage()) {
			case(GrowthStages.BABY) : {
				return babyCheck(linkmon);
			}
			case(GrowthStages.ROOKIE) : {
				return rookieCheck(linkmon);
			}
		}
		
		return linkmon.getId();
	}
	
	private int babyCheck(GameObject linkmon) {
		switch(linkmon.getId()) {
			case(LinkmonIds.FIRE_BABY) : {
				return EvolutionConditions.fireBoy(linkmon);
			}
		}
		return linkmon.getId();
	}
	
	private int rookieCheck(GameObject linkmon) {
		switch(linkmon.getId()) {
			case(LinkmonIds.FIRE_BOY) : {
				return EvolutionConditions.fireChampion(linkmon);
			}
		}
		return linkmon.getId();
	}

	@Override
	public void update(GameObject object, World world) {
		// TODO Auto-generated method stub
		if(object.getComponent(LinkmonExtraComponents.class).getTimers().getEvolutionTimer().checkTimer()) {
			int newId = evolutionCheck(object);
			if(object.getId() != newId) {
				evolve(object, newId);
			}
		}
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
