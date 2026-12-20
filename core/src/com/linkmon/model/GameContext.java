package com.linkmon.model;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.gamesave.AESEncryptor;
import com.linkmon.model.gamesave.JsonSaver;
import com.linkmon.view.UIRenderer;

public class GameContext {
	
	private World world;
	private Player player;
	private Shop shop;
	
	private EventManager eManager;
	
	private JsonSaver jsonSaver;
	
	public GameContext(EventManager eManager) {
		this.eManager = eManager;
		jsonSaver = new JsonSaver(new AESEncryptor());
		load();
	}

	private void load() {
		
		try {
			player = jsonSaver.load();
			player.addeManager(eManager);
			initializeRuntime(player);
		}
		catch(Exception e) {
			newGame(0);
		}
	}
	
	public void saveGame() {
		jsonSaver.save(player);
	}
	
	private void newGame(int eggChoice) {
		player = new Player(eManager, eggChoice);
		initializeRuntime(player);
	}
	
	private void initializeRuntime(Player player) {
		world = new World(eManager, UIRenderer.WIDTH, UIRenderer.HEIGHT);
		world.addRenderer(new WorldRenderingComponent(world, "trainingBackground"));
		world.setGameContext(this);
		player.setWorld(world);
		world.addObjectToWorld(player.getLinkmon());
		shop = new Shop();
	}
	
	public EventManager geteManager() {
		return eManager;
	}

	public World getWorld() {
		return world;
	}

	public Player getPlayer() {
		// TODO Auto-generated method stub
		return player;
	}
	
	public Shop getShop() {
		// TODO Auto-generated method stub
		return shop;
	}
}
