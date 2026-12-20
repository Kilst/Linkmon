package com.linkmon.model.items.components;

import java.util.List;

import com.badlogic.gdx.Gdx;
import com.linkmon.model.World;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.components.ICollisionComponent;
import com.linkmon.model.components.PhysicsComponent;
import com.linkmon.model.gameobject.Direction;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectType;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.poop.PoopComponent;
import com.linkmon.model.linkmon.poop.PoopInputComponent;

public class PoopaScoopaPhysicsComponent extends PhysicsComponent {
	
	public PoopaScoopaPhysicsComponent(CollisionComponent collisionComponent) {
		super(collisionComponent);
		// TODO Auto-generated constructor stub
		move = true;
	}

	int veloX = -1;
	
	@Override
	public void move(GameObject object, World world) {
		// Move X
		if(object.getX()+object.getWidth() > world.getWidth()) {
			veloX = -1;
			object.isMoving = true;
			object.direction = Direction.LEFT;
		}
		else if(object.getX() < 0) {
			veloX = 1;
			object.isMoving = true;
			object.direction = Direction.RIGHT;
		}
		
		object.setX(object.getX() + veloX);
	}

	@Override
	protected void collisionTest(GameObject object, List<GameObject> objects) {
		// TODO Auto-generated method stub
		if(collisionComponent != null) {
			//Gdx.app.log("PoopaScoopa", "Collision comp check passed!");
			for(GameObject collideObject : collisionComponent.getCollisionList()) {
				//Gdx.app.log("PoopaScoopa", "Collision!");
				if(collideObject.getType() == ObjectType.POOP) {
					// Setting clicked removes the poop completely next frame when PoopComonent updates.
					collideObject.getComponent(PoopInputComponent.class).setClicked(true);
				}
			}
		}
	}

	@Override
	public void update(GameObject object, World world) {
		// TODO Auto-generated method stub
		//Gdx.app.log("PoopaScoopa", "Update!");
		move(object, world);
		collisionComponent.update(object, world);
		collisionTest(object, world.getObjects());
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
