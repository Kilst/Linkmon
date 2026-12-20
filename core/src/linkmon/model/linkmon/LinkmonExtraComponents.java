package com.linkmon.model.linkmon;

import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.poop.PoopComponent;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonExtraComponents implements IExtraComponents {
    private LinkmonTimerComponent timerComponent = new LinkmonTimerComponent();
    private LinkmonStatsComponent statsComponent = new LinkmonStatsComponent();
    private LinkmonStatusComponent statusComponent = new LinkmonStatusComponent();
    private EvolutionComponent evolutionComponent = new EvolutionComponent();
    private PoopComponent poopComponent = new PoopComponent(this.timerComponent.getPoopTimer());
    private LinkmonMoveComponent moveComponent = new LinkmonMoveComponent();

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
        this.timerComponent.update(object);
        this.statsComponent.update(object);
        this.statusComponent.update(object);
        this.evolutionComponent.update(object);
        this.poopComponent.update(object);
    }

    public LinkmonTimerComponent getTimers() {
        return this.timerComponent;
    }

    public LinkmonStatsComponent getStats() {
        return this.statsComponent;
    }

    public LinkmonStatusComponent getStatus() {
        return this.statusComponent;
    }

    public PoopComponent getPoopComponent() {
        return this.poopComponent;
    }

    public LinkmonMoveComponent getMoves() {
        return this.moveComponent;
    }

    public EvolutionComponent getEvolutionComponent() {
        return this.evolutionComponent;
    }
}
