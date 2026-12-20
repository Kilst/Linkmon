package com.linkmon.model.linkmon;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelEvents;
import com.linkmon.helpers.Timer;
import com.linkmon.model.GameContext;
import com.linkmon.model.World;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;

public class LinkmonStatusComponent implements IExtraComponents {
	
	private static final int MIN_HUNGER = 0;
	private static final int MAX_HUNGER = 100;
	private static final int HUNGER_THRESHOLD = 30;
	
	private static final int MIN_EXHAUSTION = 0;
	private static final int MAX_EXHAUSTION = 100;
	private static final int EXHAUSTION_THRESHOLD = 11;
	
	private boolean isDead;
	
	private BirthDate birthDate;
	private int hungerLevel = 100;
	private boolean isSleepy = false; // Check phone clock
	private int exhaustionLevel = 100;
	private boolean isSick; // From not cleaning poops, making pet exhausted, staying hungry too long etc
	private int careMistakes; // From not cleaning poops, making pet exhausted, staying hungry too long etc
	//private int happiness = 100; // Not sure what to do with this, just an idea
	
	private int growthStage = 0;

	private LinkmonTimerComponent timers;
	
	private GameContext context;
	
	public LinkmonStatusComponent(LinkmonTimerComponent timers) {
		birthDate = new BirthDate();
		this.timers = timers;
	}
	
	private void updateExhaustion(Timer exhaustionTimer) {
		if(exhaustionTimer.checkTimer()) {
			addExhaustionLevel(1);
		}
	}
	
	public void addExhaustionLevel(int amount) {
		this.exhaustionLevel += amount;
		this.exhaustionLevel = Math.max(MIN_EXHAUSTION, Math.min(MAX_EXHAUSTION, exhaustionLevel));

		context.geteManager().notify(new ModelEvent(ModelEvents.UPDATE_EXHAUSTION_LEVEL, exhaustionLevel));
	}

	public boolean isHungry() {
		return this.hungerLevel < HUNGER_THRESHOLD;
	}
	
	public boolean isExhausted() {
		return this.exhaustionLevel < EXHAUSTION_THRESHOLD;
	}
	
	public boolean isSleepy() {
		return isSleepy;
	}
	
	public boolean isSick() {
		return isSick;
	}
	
	public int getCareMistakes() {
		return careMistakes;
	}
	
	private void updateHunger(Timer hungerTimer) {
		if(hungerTimer.checkTimer()) {
			Gdx.app.log("LinkmonStatusComponent", "Hunger timer ended");
			addHungerLevel(-1);
		}
	}

	public void addHungerLevel(int amount) {
		this.hungerLevel += amount;
		this.hungerLevel = Math.max(MIN_HUNGER, Math.min(MAX_HUNGER, hungerLevel));
	}

	public int getHungerLevel() {
		return this.hungerLevel;
	}
	
	public int getExhaustionLevel() {
		return exhaustionLevel;
	}

	public BirthDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate() {
		this.birthDate = new BirthDate();
	}
	
	public void setBirthDate(BirthDate birthDate) {
		this.birthDate = birthDate;
	}

	public int getGrowthStage() {
		return growthStage;
	}

	public void updateGrowthStage() {
		growthStage += 1;
	}

	public void setHungerLevel(int hungerLevel) {
		this.hungerLevel = Math.max(MIN_HUNGER, Math.min(MAX_HUNGER, hungerLevel));
	}

	public void setExhaustionLevel(int exhaustionLevel) {
		this.exhaustionLevel = Math.max(MIN_EXHAUSTION, Math.min(MAX_EXHAUSTION, exhaustionLevel));
	}
	
	public void setSick(boolean isSick) {
		this.isSick = isSick;
	}

	public void setCareMistakes(int careMistakes) {
		this.careMistakes = careMistakes;
	}

	public boolean isDead() {
		return isDead;
	}

	public void setDead(boolean isDead) {
		this.isDead = isDead;
	}

	@Override
	public void update(GameObject object, World world) {
		updateHunger(timers.getHungerTimer());
		updateExhaustion(timers.getExhaustionTimer());
	}

	@Override
	public void onAddToWorld(GameObject object, World world) {
		this.context = world.getGameContext();
		context.geteManager().notify(new ModelEvent(ModelEvents.UPDATE_EXHAUSTION_LEVEL, exhaustionLevel));
		context.geteManager().notify(new ModelEvent(ModelEvents.UPDATE_HUNGER_LEVEL, hungerLevel));
	}

	@Override
	public void onRemoveFromWorld(GameObject object, World world) {
		context = null;
	}

	@Override
	public void dispose(GameObject object) {
	    context = null;
	    timers = null;
	}
}
