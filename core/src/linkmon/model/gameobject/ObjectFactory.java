package com.linkmon.model.gameobject;

import com.linkmon.eventmanager.EventManager;

/* JADX INFO: loaded from: classes.dex */
public class ObjectFactory {
    private static IGameObjectFactory factory;

    public static void init(IGameObjectFactory objectFactory, EventManager eManager) {
        factory = objectFactory;
        factory.setEventManager(eManager);
    }

    public static IGameObjectFactory getInstance() {
        return factory;
    }
}
