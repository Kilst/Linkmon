package com.linkmon.model.gameobject;

import com.badlogic.gdx.Gdx;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.aonevonebattle.moves.MoveRenderingComponent;
import com.linkmon.model.battles.LocalBattleLinkmon;
import com.linkmon.model.components.CircleCollisionComponent;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.items.ItemType;
import com.linkmon.model.items.actions.AddToWorldItemAction;
import com.linkmon.model.items.actions.EnergyPotionItemAction;
import com.linkmon.model.items.actions.FeedItemAction;
import com.linkmon.model.items.actions.HealthPotionItemAction;
import com.linkmon.model.items.actions.MedicineItemAction;
import com.linkmon.model.items.actions.ReviveItemAction;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.model.items.components.PoopaScoopaPhysicsComponent;
import com.linkmon.model.libgdx.LibgdxAnimationComponent;
import com.linkmon.model.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.libgdx.LinkmonRenderingComponent;
import com.linkmon.model.libgdx.PoopaScoopaAnimationComponent;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonInputComponent;
import com.linkmon.model.linkmon.LinkmonPhysicsComponent;
import com.linkmon.model.linkmon.RankIds;
import com.linkmon.model.linkmon.poop.PoopComponent;
import com.linkmon.model.linkmon.poop.PoopInputComponent;
import com.linkmon.model.minigames.coinroll.CoinRollItemPhysicsComponent;
import com.linkmon.view.particles.ParticleIds;

public class LibgdxObjectFactory implements IGameObjectFactory {
	
	// This is a Libgdx Factory. As you can see, we pass in a specific renderer and set sprites and animations here.
	// Different frameworks will pass in their own rendering component and create their versions of sprites and animations.
	
	private EventManager eManager;
	
	public GameObject createLinkmon(int id) {
		
		GameObject linkmon = new GameObject(id, ObjectType.LINKMON);
		
		LinkmonRenderingComponent renderer = new LinkmonRenderingComponent();
		renderer.setAnimation(new LinkmonAnimationComponent(linkmon.getId()));
		
		linkmon.addComponent(renderer);
		linkmon.addComponent(new LinkmonPhysicsComponent());
		linkmon.addComponent(new LinkmonExtraComponents());
		linkmon.addComponent(new LinkmonInputComponent(eManager, linkmon, null));
		
		linkmon.setX(0);
		linkmon.setY(65);
		//linkmon.getPhysicsComponent().setMoveToX(700);
		linkmon.setName("Linkmon");
		
		return linkmon;
	}
	
	public LocalBattleLinkmon createLocalBattleLinkmon(int rank, int targetId) {
		int statPoints = 0;
		
		switch(rank) {
			case(RankIds.E) : {
				//statPoints = (int) (Math.random()*40 +1);
				statPoints = 40;
				break;
			}
		}
		
		int health = statPoints*10;
		
		int attack = 0;
		int defense = 0;
		int speed = 0;
		
		while(statPoints> 1) {
			int newAttack = (int) Math.ceil((Math.random()*5));
			attack += newAttack;
			statPoints-= newAttack;
			int newDefense = (int) Math.ceil((Math.random()*5));
			defense += newDefense;
			statPoints-= newDefense;
			int newSpeed = (int) Math.ceil((Math.random()*5));
			speed += newSpeed;
			statPoints-= newSpeed;
		}
		
		LocalBattleLinkmon linkmon = new LocalBattleLinkmon(1, attack+1, defense+1, speed+1, 11, 12, health, "opponent", false, targetId);
		return linkmon;
	}
	
	public GameObject getObjectFromId(int id) {
		GameObject object = null;
		switch(id) {
			case (ObjectId.POOP) : {
				object = new GameObject(id, ObjectType.POOP);
				object.addComponent(new LibgdxRenderingComponent());
				object.getComponent(LibgdxRenderingComponent.class).setSprite(object);
				//object.addComponent(new PoopInputComponent(eManager, object));
				object.setName("Poop");
				break;
			}
			case (ObjectId.MEAT) : {
				ItemComponent foodComp = new ItemComponent(new FeedItemAction(100), 1, 50, ItemType.FOOD, "Adds to Linkmons fullness");
				object = new GameObject(id, ObjectType.ITEM);
				object.addComponent(foodComp);
				object.setName("Meat");
				break;
			}
			case (ObjectId.REVIVE_POTION) : {
				ItemComponent itemComp = new ItemComponent(new ReviveItemAction(), 1, 5000, ItemType.POTION, "Revives your Linkmon if dead.");
				object = new GameObject(id, ObjectType.ITEM);
				object.addComponent(itemComp);
				object.setName("Revive Potion");
				break;
			}
			case (ObjectId.HEALTH_POTION) : {
				ItemComponent itemComp = new ItemComponent(new HealthPotionItemAction(100), 1, 500, ItemType.RECOVERY, "Heals 100hp.");
				object = new GameObject(id, ObjectType.ITEM);
				object.addComponent(new LibgdxRenderingComponent());
				object.addComponent(itemComp);
				object.setName("Health Potion");
				object.getComponent(LibgdxRenderingComponent.class).setSprite(object);
				break;
			}
			case (ObjectId.ENERGY_POTION) : {
				ItemComponent itemComp = new ItemComponent(new EnergyPotionItemAction(25), 1, 500, ItemType.RECOVERY, "Adds 25 energy.");
				object = new GameObject(id, ObjectType.ITEM);
				object.addComponent(new LibgdxRenderingComponent());
				object.addComponent(itemComp);
				object.setName("Energy Potion");
				object.getComponent(LibgdxRenderingComponent.class).setSprite(object);
				break;
			}
			case (ObjectId.POOPA_SCOOPA) : {
				ItemComponent foodComp = new ItemComponent(new AddToWorldItemAction(), 1, 500, ItemType.PLACEABLE, "Automatically cleans poop!");
				object = new GameObject(ObjectId.POOPA_SCOOPA, ObjectType.ITEM);
				object.addComponent(new LibgdxRenderingComponent());
				object.addComponent(new PoopaScoopaPhysicsComponent(new CollisionComponent()));
				object.addComponent(foodComp);
				object.setName("Poopa Scoopa 5000");
				object.setY(65);
				//((LibgdxRenderingComponent)object.getRenderer()).setSprite(object);
				object.getComponent(LibgdxRenderingComponent.class).setAnimation(new PoopaScoopaAnimationComponent(object));
				break;
			}
			case (ObjectId.MEDICINE) : {
				ItemComponent itemComp = new ItemComponent(new MedicineItemAction(), 1, 250, ItemType.POTION, "Use this if your Linkmon is sick.");
				object = new GameObject(id, ObjectType.ITEM);
				object.addComponent(itemComp);
				object.setName("Medicine");
				break;
			}
			case (ObjectId.FIREBALL) : {
				object = new GameObject(id, ObjectType.FIREBALL);
				object.addComponent(new MoveRenderingComponent());
				object.addComponent(new CoinRollItemPhysicsComponent(new CircleCollisionComponent()));
				object.setName("FireBall");
				object.getComponent(LibgdxRenderingComponent.class).setSprite(object);
				object.getComponent(MoveRenderingComponent.class).setParticleEffect(ParticleIds.FIREBALL, object.getX()+object.getWidth(), object.getY()+object.getHeight()/2);
				break;
			}
			case (ObjectId.RING) : {
				object = new GameObject(id, ObjectType.ITEM);
				object.addComponent(new LibgdxRenderingComponent());
				object.addComponent(new CoinRollItemPhysicsComponent(new CircleCollisionComponent()));
				object.setName("Ring");
				object.getComponent(LibgdxRenderingComponent.class).setSprite(object);
				break;
			}
		}

		return object;
	}

	@Override
	public void setEventManager(EventManager eManager) {
		// TODO Auto-generated method stub
		this.eManager = eManager;
	}
}
