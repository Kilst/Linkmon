package com.linkmon.model.aonevonebattle;

import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectType;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonIds;

public class OpponentFactory {
	
	public static int[] getIds(int id) {
		int[] ids = new int[4];
		switch(id) {
			case(OpponentId.levelOne) : {
				ids[0] = OpponentId.levelOneOne;
				ids[1] = OpponentId.levelOneTwo;
				ids[2] = OpponentId.levelOneThree;
				ids[3] = OpponentId.levelOneFour;
				return ids;
			}
			case(OpponentId.levelTwo) : {
				ids[0] = OpponentId.levelTwoOne;
				ids[1] = OpponentId.levelTwoTwo;
				ids[2] = OpponentId.levelTwoThree;
				ids[3] = OpponentId.levelTwoFour;
				return ids;
			}
			case(OpponentId.levelThree) : {
				ids[0] = OpponentId.levelThreeOne;
				ids[1] = OpponentId.levelThreeTwo;
				ids[2] = OpponentId.levelThreeThree;
				ids[3] = OpponentId.levelThreeFour;
				return ids;
			}
		
		}
		return ids;
	}
	
	public static GameObject getOpponentFromId(int id) {
		
		GameObject opponent = null;
		
		switch(id) {
			case(OpponentId.levelOneOne) : {
				opponent = new GameObject(LinkmonIds.FIRE_BABY, ObjectType.LINKMON);
				opponent.addComponent(new LinkmonExtraComponents());
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setHealth(100);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setAttack(10);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setDefense(10);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setSpeed(10);
				
				return opponent;
			}
			case(OpponentId.levelOneTwo) : {
				opponent = new GameObject(LinkmonIds.FIRE_BOY, ObjectType.LINKMON);
				opponent.addComponent(new LinkmonExtraComponents());
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setHealth(200);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setAttack(22);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setDefense(16);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setSpeed(33);
				
				return opponent;
			}
			case(OpponentId.levelOneThree) : {
				opponent = new GameObject(LinkmonIds.FIRE_BABY, ObjectType.LINKMON);
				opponent.addComponent(new LinkmonExtraComponents());
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setHealth(300);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setAttack(50);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setDefense(50);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setSpeed(29);
				
				return opponent;
			}
			case(OpponentId.levelOneFour) : {
				opponent = new GameObject(LinkmonIds.FIRE_BOY, ObjectType.LINKMON);
				opponent.addComponent(new LinkmonExtraComponents());
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setHealth(500);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setAttack(80);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setDefense(60);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setSpeed(26);
				
				return opponent;
			}
			case(OpponentId.levelTwo) : {
				opponent = new GameObject(LinkmonIds.FIRE_BOY, ObjectType.LINKMON);
				opponent.addComponent(new LinkmonExtraComponents());
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setHealth(500);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setAttack(85);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setDefense(15);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setSpeed(45);
				
				return opponent;
			}
			case(OpponentId.levelThree) : {
				opponent = new GameObject(LinkmonIds.FIRE_CHAMPION, ObjectType.LINKMON);
				opponent.addComponent(new LinkmonExtraComponents());
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setHealth(400);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setAttack(120);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setDefense(220);
				opponent.getComponent(LinkmonExtraComponents.class).getStats().setSpeed(180);
				
				return opponent;
			}
		}
		
		return opponent;
	}

}
