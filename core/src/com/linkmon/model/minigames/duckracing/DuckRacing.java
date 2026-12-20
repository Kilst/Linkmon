package com.linkmon.model.minigames.duckracing;

import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelEvents;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.helpers.Timer;
import com.linkmon.model.World;
import com.linkmon.model.WorldRenderingComponent;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.gameobject.Direction;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import com.linkmon.model.gameobject.ObjectId;
import com.linkmon.model.gameobject.ObjectType;
import com.linkmon.model.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.minigames.IMiniGame;
import com.linkmon.model.minigames.PlayableInputComponent;
import com.linkmon.model.minigames.PlayablePhysicsComponent;

public class DuckRacing implements IMiniGame, ModelListener, ScreenListener {
	
	public boolean gameEnded = false;
	public boolean gameStarted = false;
	
	private World gameWorld;
	
	GameObject playerDuck;
	GameObject opp1Duck;
	GameObject opp2Duck;
	
	GameObject wave;
	GameObject wave1;
	GameObject wave2;
	
	GameObject finishLine;
	
	EventManager eManager;
	
	public DuckRacing(EventManager eManager) {
		this.eManager = eManager;
		
		gameWorld = new World(eManager, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		gameWorld.addRenderer(new WorldRenderingComponent(gameWorld, "background"));
		
		worldSetup();
		
		eManager.addModelListener(this);
		eManager.addScreenListener(this);
		
	}
	
	private void worldSetup() {
		
		playerDuck = new GameObject(ObjectId.DUCK, ObjectType.PLAYER);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		playerDuck.addComponent(new LibgdxRenderingComponent());
		playerDuck.addComponent(new PlayableInputComponent(eManager));
		playerDuck.addComponent(new DuckPhysicsComponent(new CollisionComponent(), false, true));
		playerDuck.getComponent(LibgdxRenderingComponent.class).setSprite(playerDuck);
		playerDuck.setX(0);
		playerDuck.setY(80);
		playerDuck.direction = Direction.RIGHT;
		
		opp1Duck = new GameObject(ObjectId.DUCK, ObjectType.ITEM);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		opp1Duck.addComponent(new LibgdxRenderingComponent());
		opp1Duck.addComponent(new PlayableInputComponent(eManager));
		opp1Duck.addComponent(new DuckPhysicsComponent(new CollisionComponent(), false, true));
		opp1Duck.addComponent(new DuckAIExtraComponent((int) Math.round((Math.random()*2))));
		opp1Duck.getComponent(LibgdxRenderingComponent.class).setSprite(opp1Duck);
		opp1Duck.setX(0);
		opp1Duck.setY(160);
		opp1Duck.direction = Direction.RIGHT;
		
		opp2Duck = new GameObject(ObjectId.DUCK, ObjectType.ITEM);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		opp2Duck.addComponent(new LibgdxRenderingComponent());
		opp2Duck.addComponent(new PlayableInputComponent(eManager));
		opp2Duck.addComponent(new DuckPhysicsComponent(new CollisionComponent(), false, true));
		opp2Duck.addComponent(new DuckAIExtraComponent((int) Math.round((Math.random()*2))));
		opp2Duck.getComponent(LibgdxRenderingComponent.class).setSprite(opp2Duck);
		opp2Duck.setX(0);
		opp2Duck.setY(240);
		opp2Duck.direction = Direction.RIGHT;
		
		wave2 = new GameObject(ObjectId.WAVE, ObjectType.ITEM);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		wave2.addComponent(new LibgdxRenderingComponent());
		wave2.addComponent(new WavePhysicsComponent());
		wave2.getComponent(LibgdxRenderingComponent.class).setSprite(wave2);
		wave2.setX(-150);
		wave2.setY(0);
		wave2.direction = Direction.RIGHT;
		wave2.getComponent(WavePhysicsComponent.class).setOrigin(wave2.getX(), wave2.getY());
		
		wave1 = new GameObject(ObjectId.WAVE, ObjectType.ITEM);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		wave1.addComponent(new LibgdxRenderingComponent());
		wave1.addComponent(new WavePhysicsComponent());
		wave1.getComponent(LibgdxRenderingComponent.class).setSprite(wave1);
		wave1.setX(-150);
		wave1.setY(-80);
		wave1.direction = Direction.RIGHT;
		wave1.getComponent(WavePhysicsComponent.class).setOrigin(wave1.getX(), wave1.getY());
		
		wave = new GameObject(ObjectId.WAVE, ObjectType.ITEM);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		wave.addComponent(new LibgdxRenderingComponent());
		wave.addComponent(new WavePhysicsComponent());
		wave.getComponent(LibgdxRenderingComponent.class).setSprite(wave);
		wave.setX(-150);
		wave.setY(-160);
		wave.direction = Direction.RIGHT;
		wave.getComponent(WavePhysicsComponent.class).setOrigin(wave.getX(), wave.getY());
		
		finishLine = new GameObject(ObjectId.FINISH_LINE, ObjectType.GOAL);
//		((LibgdxRenderingComponent)linkmon.getRenderer()).setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		finishLine.addComponent(new LibgdxRenderingComponent());
		finishLine.getComponent(LibgdxRenderingComponent.class).setSprite(finishLine);
		finishLine.setX(1280-finishLine.getWidth());
		finishLine.setY(0);
		finishLine.direction = Direction.RIGHT;
		
		gameWorld.addObjectToWorld(opp2Duck);
		gameWorld.addObjectToWorld(wave2);
		gameWorld.addObjectToWorld(opp1Duck);
		gameWorld.addObjectToWorld(wave1);
		gameWorld.addObjectToWorld(playerDuck);
		gameWorld.addObjectToWorld(wave);
		
		gameWorld.addObjectToWorld(finishLine);
	}
	
	public World getWorld() {
		return gameWorld;
	}
	
	public void update() {

	}

	@Override
	public GameObject getPlayer() {
		// TODO Auto-generated method stub
		return playerDuck;
	}

	@Override
	public void movePlayer(float x, float y) {
		// TODO Auto-generated method stub
		if(gameStarted)
			playerDuck.getComponent(PlayablePhysicsComponent.class).addVeloX(3);
	}

	@Override
	public void restart() {
		// TODO Auto-generated method stub
		gameWorld.getObjects().clear();
		worldSetup();
		gameEnded = false;
		gameWorld.setUpdating(true);
	}

	@Override
	public void onNotify(ModelEvent event) {
		// TODO Auto-generated method stub
		switch(event.eventId) {
			case(ModelEvents.MINIGAME_WIN): {
				gameEnded = true;
				gameStarted = false;
				gameWorld.setUpdating(false);
				break;
			}
			case(ModelEvents.MINIGAME_LOSE): {
				gameEnded = true;
				gameStarted = false;
				gameWorld.setUpdating(false);
				break;
			}
		}
	}

	@Override
	public boolean onNotify(ScreenEvent event) {
		// TODO Auto-generated method stub
		switch(event.eventId) {
			case(ScreenEvents.START_MINIGAME) : {
				gameStarted = true;
				opp1Duck.getComponent(DuckAIExtraComponent.class).setBegin(true);
				opp2Duck.getComponent(DuckAIExtraComponent.class).setBegin(true);
				break;
			}
			
			case(ScreenEvents.RETURN_TO_MAIN_GAME): {
				this.dispose();
				return false;
			}
		}
		return false;
	}
	
	@Override
	public void dispose() {
		// TODO Auto-generated method stub
		eManager.removeModelListener(this);
		eManager.removeScreenListener(this);
	}

	@Override
	public void start() {
		// TODO Auto-generated method stub
		worldSetup();
		gameEnded = false;
		gameWorld.setUpdating(true);
	}

	@Override
	public void stop() {
		// TODO Auto-generated method stub
		gameEnded = true;
		gameWorld.setUpdating(false);
	}

}
