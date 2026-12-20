package com.linkmon.model.gameobject;

import com.linkmon.eventmanager.EventManager;
import com.linkmon.model.battles.LocalBattleLinkmon;
import com.linkmon.model.linkmon.poop.PoopComponent;

/* JADX INFO: loaded from: classes.dex */
public interface IGameObjectFactory {
    GameObject createLinkmon(int i);

    LocalBattleLinkmon createLocalBattleLinkmon(int i, int i2);

    GameObject getObjectFromId(int i);

    GameObject getPoop(PoopComponent poopComponent);

    void setEventManager(EventManager eventManager);
}
