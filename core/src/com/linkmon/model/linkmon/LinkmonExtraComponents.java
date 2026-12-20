package com.linkmon.model.linkmon;

import com.linkmon.model.World;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.poop.PoopComponent;

public class LinkmonExtraComponents implements IExtraComponents {
	
	private LinkmonTimerComponent timerComponent;
	private LinkmonStatsComponent statsComponent;
	private LinkmonStatusComponent statusComponent;
	private EvolutionComponent evolutionComponent;
	private PoopComponent poopComponent;
	private LinkmonMoveComponent moveComponent;
	
	public LinkmonExtraComponents() {
		timerComponent = new LinkmonTimerComponent();
		statsComponent = new LinkmonStatsComponent();
		statusComponent = new LinkmonStatusComponent(timerComponent);
		evolutionComponent = new EvolutionComponent();
		poopComponent = new PoopComponent();
		moveComponent = new LinkmonMoveComponent();
	}
	
	public LinkmonTimerComponent getTimers() {
		return timerComponent;
	}

	public LinkmonStatsComponent getStats() {
		return statsComponent;
	}
	public LinkmonStatusComponent getStatus() {
		return statusComponent;
	}

	public PoopComponent getPoopComponent() {
		return poopComponent;
	}

	public LinkmonMoveComponent getMoves() {
		// TODO Auto-generated method stub
		return moveComponent;
	}

	@Override
	public void update(GameObject object, World world) {
		// TODO Auto-generated method stub
		timerComponent.update(object, world);
		statsComponent.update(object, world);
		statusComponent.update(object, world);
		evolutionComponent.update(object, world);
		poopComponent.update(object, world);
	}
	
	@Override
	public void onAddToWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		timerComponent.onAddToWorld(object, world);
		statsComponent.onAddToWorld(object, world);
		statusComponent.onAddToWorld(object, world);
		evolutionComponent.onAddToWorld(object, world);
		poopComponent.onAddToWorld(object, world);
		//moveComponent.onAddToWorld(object, world);
	}

	@Override
	public void onRemoveFromWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		timerComponent.onRemoveFromWorld(object, world);
		statsComponent.onRemoveFromWorld(object, world);
		statusComponent.onRemoveFromWorld(object, world);
		evolutionComponent.onRemoveFromWorld(object, world);
		poopComponent.onRemoveFromWorld(object, world);
	}

	@Override
	public void dispose(GameObject object) {
		// TODO Auto-generated method stub
		timerComponent.dispose(object);
		statsComponent.dispose(object);
		statusComponent.dispose(object);
		evolutionComponent.dispose(object);
		poopComponent.dispose(object);
	}
}
