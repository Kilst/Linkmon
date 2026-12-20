package com.linkmon.model.gameobject;

import com.badlogic.gdx.Input;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.aonevonebattle.moves.MoveRenderingComponent;
import com.linkmon.model.battles.LocalBattleLinkmon;
import com.linkmon.model.components.CircleCollisionComponent;
import com.linkmon.model.components.CollisionComponent;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.components.libgdx.LinkmonRenderingComponent;
import com.linkmon.model.components.libgdx.PoopaScoopaAnimationComponent;
import com.linkmon.model.items.actions.AddToWorldItemAction;
import com.linkmon.model.items.actions.EnergyPotionItemAction;
import com.linkmon.model.items.actions.FeedItemAction;
import com.linkmon.model.items.actions.HealthPotionItemAction;
import com.linkmon.model.items.actions.MedicineItemAction;
import com.linkmon.model.items.actions.ReviveItemAction;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.model.items.components.PoopaScoopaPhysicsComponent;
import com.linkmon.model.linkmon.LinkmonElementalType;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.model.linkmon.LinkmonInputComponent;
import com.linkmon.model.linkmon.LinkmonPhysicsComponent;
import com.linkmon.model.linkmon.poop.PoopComponent;
import com.linkmon.model.linkmon.poop.PoopInputComponent;
import com.linkmon.model.minigames.ringgrab.RingGrabItemPhysicsComponent;

/* JADX INFO: loaded from: classes.dex */
public class LibgdxObjectFactory implements IGameObjectFactory {
    private EventManager eManager;

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public GameObject createLinkmon(int id) {
        GameObject linkmon = new GameObject(id, 1, new LinkmonRenderingComponent(), null, new LinkmonPhysicsComponent(), new LinkmonExtraComponents());
        ((LibgdxRenderingComponent) linkmon.getRenderer()).setUpdated(true);
        ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().setBirthDate();
        ((LinkmonExtraComponents) linkmon.getExtraComponents()).getStats().setElementalType(LinkmonElementalType.getType(id));
        linkmon.addInputComponent(new LinkmonInputComponent(this.eManager, linkmon, null));
        linkmon.setX(50.0f);
        linkmon.setY(65.0f);
        linkmon.setName("Linkmon");
        return linkmon;
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public LocalBattleLinkmon createLocalBattleLinkmon(int rank, int targetId) {
        int statPoints = 0;
        switch (rank) {
            case 1:
                statPoints = 40;
                break;
        }
        int health = statPoints * 10;
        int attack = 0;
        int defense = 0;
        int speed = 0;
        while (statPoints > 1) {
            int newAttack = (int) Math.ceil(Math.random() * 5.0d);
            attack += newAttack;
            int newDefense = (int) Math.ceil(Math.random() * 5.0d);
            defense += newDefense;
            int statPoints2 = (statPoints - newAttack) - newDefense;
            int newSpeed = (int) Math.ceil(Math.random() * 5.0d);
            speed += newSpeed;
            statPoints = statPoints2 - newSpeed;
        }
        LocalBattleLinkmon linkmon = new LocalBattleLinkmon(1, attack + 1, defense + 1, speed + 1, 11, 12, health, "opponent", false, targetId);
        return linkmon;
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public GameObject getPoop(PoopComponent poopComp) {
        GameObject poop = new GameObject(2, 2, new LibgdxRenderingComponent(), null, null, null);
        ((LibgdxRenderingComponent) poop.getRenderer()).setSprite(poop);
        poop.addInputComponent(new PoopInputComponent(this.eManager, poop, poopComp));
        poop.setName("Poop");
        poop.setY(65.0f);
        return poop;
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public GameObject getObjectFromId(int id) {
        switch (id) {
            case 3:
                ItemComponent foodComp = new ItemComponent(new FeedItemAction(100), 1, 50, 1, "Makes your Linkmon full!");
                GameObject meat = new GameObject(id, 3, null, null, null, foodComp);
                meat.setName("Meat");
                return meat;
            case 5:
                ItemComponent foodComp2 = new ItemComponent(new AddToWorldItemAction(), 1, 500, 2, "Automatically cleans poop!\n(Lasts 24hours)");
                GameObject poopaScoopa2001 = new GameObject(5, 3, new LibgdxRenderingComponent(), null, new PoopaScoopaPhysicsComponent(new CollisionComponent()), foodComp2);
                poopaScoopa2001.setName("PoopaScoopa2001");
                poopaScoopa2001.setY(65.0f);
                ((LibgdxRenderingComponent) poopaScoopa2001.getRenderer()).setAnimation(new PoopaScoopaAnimationComponent(poopaScoopa2001), poopaScoopa2001);
                return poopaScoopa2001;
            case 6:
                ItemComponent itemComp = new ItemComponent(new ReviveItemAction(), 1, 5000, 3, "Revives your Linkmon if it is dead");
                GameObject revive = new GameObject(id, 3, null, null, null, itemComp);
                revive.setName("Revive Potion");
                return revive;
            case 7:
                ItemComponent itemComp2 = new ItemComponent(new MedicineItemAction(), 1, Input.Keys.F7, 3, "Use this if your Linkmon is sick.");
                GameObject medicine = new GameObject(id, 3, null, null, null, itemComp2);
                medicine.setName("Medicine");
                return medicine;
            case 11:
                GameObject ring = new GameObject(id, 3, new LibgdxRenderingComponent(), null, new RingGrabItemPhysicsComponent(new CircleCollisionComponent()), null);
                ring.setName("Ring");
                ((LibgdxRenderingComponent) ring.getRenderer()).setSprite(ring);
                return ring;
            case 12:
                ItemComponent itemComp3 = new ItemComponent(new HealthPotionItemAction(500), 1, 1000, 4, "Heals 500hp");
                GameObject majorHealthPot = new GameObject(id, 3, new LibgdxRenderingComponent(), null, null, itemComp3);
                majorHealthPot.setName("Major Health Potion");
                ((LibgdxRenderingComponent) majorHealthPot.getRenderer()).setSprite(majorHealthPot);
                return majorHealthPot;
            case 13:
                ItemComponent itemComp4 = new ItemComponent(new HealthPotionItemAction(1000), 1, 1500, 4, "Heals 1000hp");
                GameObject superHealthPot = new GameObject(id, 3, new LibgdxRenderingComponent(), null, null, itemComp4);
                superHealthPot.setName("Super Health Potion");
                ((LibgdxRenderingComponent) superHealthPot.getRenderer()).setSprite(superHealthPot);
                return superHealthPot;
            case 55:
                ItemComponent itemComp5 = new ItemComponent(new HealthPotionItemAction(100), 1, 500, 4, "Heals 100hp");
                GameObject healthPot = new GameObject(id, 3, new LibgdxRenderingComponent(), null, null, itemComp5);
                healthPot.setName("Health Potion");
                ((LibgdxRenderingComponent) healthPot.getRenderer()).setSprite(healthPot);
                return healthPot;
            case 56:
                GameObject fallingPoop = new GameObject(id, 8, new MoveRenderingComponent(), null, new RingGrabItemPhysicsComponent(new CircleCollisionComponent()), null);
                fallingPoop.setName("FireBall");
                ((MoveRenderingComponent) fallingPoop.getRenderer()).setSprite(fallingPoop);
                return fallingPoop;
            case 57:
                ItemComponent itemComp6 = new ItemComponent(new EnergyPotionItemAction(25), 1, 1000, 4, "Adds 25 energy");
                GameObject healthPot2 = new GameObject(id, 3, new LibgdxRenderingComponent(), null, null, itemComp6);
                healthPot2.setName("Energy Potion");
                ((LibgdxRenderingComponent) healthPot2.getRenderer()).setSprite(healthPot2);
                return healthPot2;
            default:
                return null;
        }
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public void setEventManager(EventManager eManager) {
        this.eManager = eManager;
    }
}
