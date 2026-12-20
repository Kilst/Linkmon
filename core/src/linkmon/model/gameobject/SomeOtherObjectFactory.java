package com.linkmon.model.gameobject;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.battles.LocalBattleLinkmon;
import com.linkmon.model.linkmon.poop.PoopComponent;

/* JADX INFO: loaded from: classes.dex */
public class SomeOtherObjectFactory implements IGameObjectFactory {
    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public GameObject createLinkmon(int id) {
        return null;
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public GameObject getObjectFromId(int id) {
        return null;
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public void setEventManager(EventManager eManager) {
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public LocalBattleLinkmon createLocalBattleLinkmon(int rank, int targetId) {
        return null;
    }

    @Override // com.linkmon.model.gameobject.IGameObjectFactory
    public GameObject getPoop(PoopComponent poopComponent) {
        return null;
    }
}
