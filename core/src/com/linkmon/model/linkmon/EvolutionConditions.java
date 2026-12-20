package com.linkmon.model.linkmon;

import com.linkmon.model.gameobject.GameObject;

public class EvolutionConditions {
	
	public static int fireBoy(GameObject linkmon) {
		if(System.nanoTime() - linkmon.getComponent(LinkmonExtraComponents.class).getStatus().getBirthDate().getNano() > 1800000000000L/180000000) // 30 mins
			return LinkmonIds.FIRE_BOY;
		else
			return linkmon.getId();
	}
	
	public static int fireChampion(GameObject linkmon) {
		if(System.nanoTime() - linkmon.getComponent(LinkmonExtraComponents.class).getStatus().getBirthDate().getNano() > 86400000000000L + 1800000000000L) { // 1 Day + 30mins
			if(linkmon.getComponent(LinkmonExtraComponents.class).getStats().getAttack() > 10 
					&& linkmon.getComponent(LinkmonExtraComponents.class).getStats().getDefense() > 10)
				return LinkmonIds.FIRE_CHAMPION;
			else
				return linkmon.getId();
		}
		else
			return linkmon.getId();
	}

}
