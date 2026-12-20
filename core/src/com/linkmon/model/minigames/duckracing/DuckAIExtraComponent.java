package com.linkmon.model.minigames.duckracing;

import com.linkmon.model.World;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.minigames.PlayablePhysicsComponent;
import com.linkmon.model.minigames.coinroll.CoinRollItemPhysicsComponent;

public class DuckAIExtraComponent implements IExtraComponents {
	
	private float delta = 0;
	private long lastFrame = System.currentTimeMillis();
	private float timer = 0;
	
	private boolean begin = false;
	
	private int difficulty;
	
	public DuckAIExtraComponent(int difficulty) {
		this.difficulty = difficulty;
	}

	public void setBegin(boolean begin) {
		this.begin = begin;
	}

	@Override
	public void update(GameObject object, World world) {
		// TODO Auto-generated method stub
		if(begin) {
			delta = (System.currentTimeMillis() - lastFrame)/10;		
			lastFrame = System.currentTimeMillis();
			timer+=delta;
			if(timer + (Math.random()*difficulty*1.5f) > 15f) {
				object.getComponent(PlayablePhysicsComponent.class).addVeloX((float) (3 + (Math.random()*difficulty)));
				timer = 0;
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
