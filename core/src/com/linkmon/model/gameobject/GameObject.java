package com.linkmon.model.gameobject;

import java.util.ArrayList;
import java.util.List;

import com.linkmon.eventmanager.input.InputListener;
import com.linkmon.model.GameContext;
import com.linkmon.model.ILifeCycle;
import com.linkmon.model.World;
import com.linkmon.model.battles.MovePhysicsComponent;
import com.linkmon.model.components.IComponent;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.components.IInputComponent;
import com.linkmon.model.components.IPhysicsComponent;
import com.linkmon.model.components.IRenderingComponent;
import com.linkmon.model.linkmon.poop.PoopInputComponent;

public class GameObject implements ILifeCycle {
	
	private int id;
	
	private int type;
	
	private World world;
	
	private ArrayList<IComponent> components= new ArrayList<IComponent>();
	
	private float x;
	private float y;
	
	private float width = 0;
	private float height = 0;
	
	private float halfWidth = 0;
	private float halfHeight = 0;
	
	private AABB aabb;
	
	public int direction = Direction.LEFT;
	public boolean isMoving = false;
	
	private String name;
	
	public GameObject(int id, int type) {
		this.id = id;
		this.type = type;
		this.x = 0;
		this.y = 0;
	}
	
	public void addComponent(IComponent component) {
		components.add(component);
	}
	
	public void update(World world) {
		updateComponents(world);
	}
	
	public <T extends IComponent> T getComponent(Class<T> type) {
		for(IComponent component : components) {
			if (type.isInstance(component)) {
			    return type.cast(component);
			}
		}
		
		return null;
	}
	
	private void updateComponents(World world) {
		for(IComponent component : components) {
			component.update(this, world);
		}
	}
	
	public void setPosition(float x, float y) {
		setX(x);
		setY(y);
	}
	
	public float getX() {
		return x;
	}
	
	public void setX(float x) {
		this.x = x;
		if(aabb != null)
			aabb.update(this);
	}
	
	public float getY() {
		return y;
	}
	
	public void setY(float y) {
		this.y = y;
		if(aabb != null)
			aabb.update(this);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setDirection(int direction) {
		// TODO Auto-generated method stub
		this.direction = direction;
	}

	public void addWorld(World world) {
		// TODO Auto-generated method stub
		this.world = world;
	}
	
	public World getWorld() {
		// TODO Auto-generated method stub
		return world;
	}

	public float getWidth() {
		return width;
	}

	public void setWidth(float width) {
		this.width = width;
		halfWidth = width/2;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(float height) {
		this.height = height;
		halfHeight = height/2;
	}

	public AABB getAabb() {
		createAABB();
		return aabb;
	}

	private void createAABB() {
		// TODO Auto-generated method stub
		if(aabb == null)
			aabb = new AABB(x, y, width, height);
	}

	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}
	
	public void setName(String name) {
		// TODO Auto-generated method stub
		this.name = name;
	}

	public int getType() {
		// TODO Auto-generated method stub
		return type;
	}
	
	public float getHalfWidth() {
		// TODO Auto-generated method stub
		return halfWidth;
	}
	
	public float getHalfHeight() {
		// TODO Auto-generated method stub
		return halfHeight;
	}
	
	@Override
	public void onAddToWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		for(IComponent component : components) {
			component.onAddToWorld(object, world);
		}
	}

	@Override
	public void onRemoveFromWorld(GameObject object, World world) {
		// TODO Auto-generated method stub
		for(IComponent component : components) {
			component.onRemoveFromWorld(object, world);
		}
	}

	@Override
	public void dispose(GameObject object) {
		// TODO Auto-generated method stub
	    for (IComponent component : components) {
	        component.dispose(this);
	    }

	    components.clear();
	    world = null;
	}
}
