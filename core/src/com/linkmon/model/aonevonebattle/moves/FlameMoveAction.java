package com.linkmon.model.aonevonebattle.moves;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.GameContext;
import com.linkmon.eventmanager.model.ModelEvents;
import com.linkmon.helpers.Timer;
import com.linkmon.model.aonevonebattle.OneVBattlePhysicsComponent;
import com.linkmon.model.aonevonebattle.OneVOneBattleComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectId;
import com.linkmon.model.libgdx.LinkmonAnimationComponent;
import com.linkmon.model.linkmon.animations.battle.AnimationStateAttack;
import com.linkmon.view.particles.ParticleIds;

public class FlameMoveAction implements IMoveAction {

	private boolean running = false;
	
	private GameObject throwObject;
	private Timer timer;
	private Timer timer2;

	@Override
	public boolean doAction(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp, OneVMove move) {
		// TODO Auto-generated method stub
		
		if(running) {
			
			// update animation
			if(!(animComp.getState() instanceof AnimationStateAttack))
				animComp.setState(new AnimationStateAttack(animComp));
			
			// Check if move has hit its target
			if(throwObject.getX() == (int)(target.getX()+(target.getWidth()/2)) && throwObject.getY() == (int)(target.getY()) && timer.stopped) {
				timer.start(); // Start timer once move hits target (gives the particles a little time to run)
			}
			else if(timer.ended)
					player.getWorld().geteManager().notify(new ModelEvent(ModelEvents.ADD_PARTICLE_EFFECT, player.getComponent(OneVOneBattleComponent.class).getCurrentMove().getParticleId(), throwObject.getX(), throwObject.getY()));
			
			if(timer.checkTimer()) {
				timer2.start();
				// apply damage (damage is pre-calculated in OneVBattle.playRound();)
				target.getComponent(OneVOneBattleComponent.class).updateHealth();
				// Play damage particles
				player.getWorld().geteManager().notify(new ModelEvent(ModelEvents.ADD_PARTICLE_EFFECT, ParticleIds.DAMAGED, target.getX()+target.getWidth()/2, target.getY()+target.getHeight()/2));
				player.getWorld().geteManager().notify(new ModelEvent(ModelEvents.ADD_PARTICLE_EFFECT, ParticleIds.GREEN_STAR, target.getX()+target.getWidth()/2, target.getY()+target.getHeight()/2));
				// Update energy
				player.getComponent(OneVOneBattleComponent.class).setEnergy(energy);
				
				// Remove object
				player.getWorld().removeObjectFromWorld(throwObject);
				throwObject = null;
				// Stop running this if()
				running = false;
			}
		}
		else if(timer2.checkTimer()) {
			// Stop updating
			player.getComponent(OneVOneBattleComponent.class).setMoveEnded(true);
		}
		
		return false;
	}

	@Override
	public void setRunning(boolean value) {
		// TODO Auto-generated method stub
		running = value;
		
	}

	@Override
	public boolean start(GameObject player, GameObject target, int energy, LinkmonAnimationComponent animComp) {
		// TODO Auto-generated method stub
		if(throwObject == null)
			createParticleAttack(player, target);
		
		running = true;
		timer = new Timer(1, false);
		timer2 = new Timer(2, false);
		
		return false;
	}
	
	private void createParticleAttack(GameObject player, GameObject target) {
		throwObject = new GameObject(ObjectId.MEAT, 0);
		throwObject.addComponent(new MoveRenderingComponent());
		throwObject.addComponent(new OneVBattlePhysicsComponent());
		throwObject.direction = player.direction;
		throwObject.setPosition(player.getX()+player.getHalfWidth()+(player.getHalfWidth()*player.direction), player.getY());
		
//		((MoveRenderingComponent)throwObject.getRenderer()).setSprite(throwObject);
		
		player.getWorld().addObjectToWorld(throwObject);
		
		throwObject.getComponent(OneVBattlePhysicsComponent.class).update(target, null);;
		
		throwObject.getComponent(OneVBattlePhysicsComponent.class).dashTo((int)(target.getX()+(target.getWidth()/2)), (int)(target.getY()), throwObject, 20);
		
		//((MoveRenderingComponent)throwObject.getRenderer()).setParticleEffect(((OneVOneBattleComponent)player.getExtraComponents()).getCurrentMove().getId(), throwObject.getX()+throwObject.getWidth()/2, throwObject.getY()+throwObject.getHeight()/2);
	}
}
