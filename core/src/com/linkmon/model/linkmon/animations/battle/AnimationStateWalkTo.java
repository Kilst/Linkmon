package com.linkmon.model.linkmon.animations.battle;

import com.linkmon.model.battles.BattleExtraComponent;
import com.linkmon.model.battles.BattleLinkmonRenderingComponent;
import com.linkmon.model.battles.BeamAttackRenderingComponent;
import com.linkmon.model.battles.MoveParticleRenderingComponent;
import com.linkmon.model.battles.MovePhysicsComponent;
import com.linkmon.model.battles.MoveRenderingComponent;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectId;
import com.linkmon.model.gameobject.ObjectType;
import com.linkmon.model.linkmon.animations.AnimationStateIdle;
import com.linkmon.model.linkmon.animations.AnimationStateWalk;
import com.linkmon.model.linkmon.animations.BaseAnimationState;
import com.linkmon.view.particles.ParticleIds;

public class AnimationStateWalkTo extends BaseAnimationState {
	
	float moveToX;
	float moveToY;
	
	boolean returningHome;

	public AnimationStateWalkTo(IAnimationComponent animComp, float moveToX, float moveToY, boolean returningHome) {
		super(animComp);
		// TODO Auto-generated constructor stub
		this.moveToX = moveToX;
		this.moveToY = moveToY;
		
		this.returningHome = returningHome;
	}

	@Override
	public void update(IAnimationComponent animationComp, GameObject object) {
		// TODO Auto-generated method stub
		BattleExtraComponent battleComponent = object.getComponent(BattleExtraComponent.class);
		MoveParticleRenderingComponent movePComponent = object.getComponent(MoveParticleRenderingComponent.class);
		// Update energy once we start walking home
		if(returningHome)
			battleComponent.updateEnergy(battleComponent.getBattleLinkmon().getEnergy());
		
		// If we get to our target position, create attack and addToWorld
		if(!returningHome && (object.getX() == moveToX && object.getY() == moveToY) || battleComponent.getStatus().isDefending()){
			// If attacking
			if(battleComponent.getStatus().isAttacking()) {
				// Attack animation
				animationComp.setState(new AnimationStateAttack(animationComp));
				// Create new move gameobject
				GameObject move = new GameObject(ObjectId.ATTACK_BEAM, ObjectType.MOVE);
				move.addComponent(new MoveParticleRenderingComponent());
				move.addComponent(new MovePhysicsComponent());
				move.setPosition(object.getX() + object.getWidth()/2, object.getY() + object.getHeight()/2);
				
				// Get angle and distance from position, to enemy position
				movePComponent.setAngle(battleComponent.getTarget().getX()+(battleComponent.getTarget().getWidth()/2), battleComponent.getTarget().getY()+(battleComponent.getTarget().getHeight()/2), move);
				// Create particle effect
				movePComponent.setParticleEffect(battleComponent.getCurrentMove().getType(), object.getX()+(object.getWidth()/2), object.getY()+(object.getHeight()/2));
				// Add to World
				object.getWorld().addObjectToWorld(move);
			}
			// Check and create new casting, defending or idle animations
			else if(battleComponent.getStatus().isCasting())
				animationComp.setState(new AnimationStateCast(animationComp));
			else if(battleComponent.getStatus().isDefending())
				animationComp.setState(new AnimationStateDefend(animationComp));
			else
				animationComp.setState(new AnimationStateIdle(animationComp));
		}
		else if(returningHome && (object.getX() == moveToX && object.getY() == moveToY)) {
			// Called once the object is back at its home position
			
			 // Idle
			animationComp.setState(new AnimationStateIdle(animationComp));
			 // Turn ended
			battleComponent.setPlayingTurn(false);
			// Update Health (poison only)
			battleComponent.getBattle().updatePoison(battleComponent);
			battleComponent.updatePoisonDamage();
			// Reset direction since we are facing the opposite way now
			object.direction = object.direction*-1;
		}
	}

}
