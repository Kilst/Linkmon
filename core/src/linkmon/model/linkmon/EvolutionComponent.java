package com.linkmon.model.linkmon;

import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class EvolutionComponent implements IExtraComponents {
    private int newId;

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject linkmon) {
        if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getTimers().getEvolutionTimer().checkTimer()) {
            this.newId = evolutionCheck(linkmon);
            if (linkmon.getId() != this.newId) {
                linkmon.getWorld().geteManager().notify(new ModelEvent(3, linkmon.getId(), this.newId));
            }
        }
    }

    public void evolve(GameObject linkmon) {
        linkmon.setId(this.newId);
        ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().updateGrowthStage();
        ((LinkmonExtraComponents) linkmon.getExtraComponents()).getTimers().updateTimers(((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getGrowthStage());
    }

    private int evolutionCheck(GameObject linkmon) {
        switch (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().getGrowthStage()) {
            case 0:
                return babyCheck(linkmon);
            case 1:
                return rookieCheck(linkmon);
            default:
                return linkmon.getId();
        }
    }

    private int babyCheck(GameObject linkmon) {
        switch (linkmon.getId()) {
            case 5:
                if (linkmon.getId() != EvolutionConditions.fireBaby(linkmon)) {
                    return EvolutionConditions.fireBaby(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.robotBaby(linkmon)) {
                    return EvolutionConditions.robotBaby(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.redBlob(linkmon)) {
                    return EvolutionConditions.redBlob(linkmon);
                }
                break;
            case 6:
                if (linkmon.getId() != EvolutionConditions.fireBaby(linkmon)) {
                    return EvolutionConditions.fireBaby(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.robotBaby(linkmon)) {
                    return EvolutionConditions.robotBaby(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.redBlob(linkmon)) {
                    return EvolutionConditions.redBlob(linkmon);
                }
                break;
            case 7:
                if (linkmon.getId() != EvolutionConditions.fireBaby(linkmon)) {
                    return EvolutionConditions.fireBaby(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.robotBaby(linkmon)) {
                    return EvolutionConditions.robotBaby(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.redBlob(linkmon)) {
                    return EvolutionConditions.redBlob(linkmon);
                }
                break;
        }
        return linkmon.getId();
    }

    private int rookieCheck(GameObject linkmon) {
        switch (linkmon.getId()) {
            case 0:
                if (linkmon.getId() != EvolutionConditions.fireBoy(linkmon)) {
                    return EvolutionConditions.fireBoy(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.eyeGuyGreen(linkmon)) {
                    return EvolutionConditions.eyeGuyGreen(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.wormRed(linkmon)) {
                    return EvolutionConditions.wormRed(linkmon);
                }
                break;
            case 10:
                if (linkmon.getId() != EvolutionConditions.fireBoy(linkmon)) {
                    return EvolutionConditions.fireBoy(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.eyeGuyGreen(linkmon)) {
                    return EvolutionConditions.eyeGuyGreen(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.wormRed(linkmon)) {
                    return EvolutionConditions.wormRed(linkmon);
                }
                break;
            case 11:
                if (linkmon.getId() != EvolutionConditions.fireBoy(linkmon)) {
                    return EvolutionConditions.fireBoy(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.eyeGuyGreen(linkmon)) {
                    return EvolutionConditions.eyeGuyGreen(linkmon);
                }
                if (linkmon.getId() != EvolutionConditions.wormRed(linkmon)) {
                    return EvolutionConditions.wormRed(linkmon);
                }
                break;
        }
        return linkmon.getId();
    }
}
