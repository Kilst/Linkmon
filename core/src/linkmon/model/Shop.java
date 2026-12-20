package com.linkmon.model;

import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.gameobject.ObjectFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Shop {
    private List<GameObject> items = new ArrayList();

    public Shop() {
        this.items.add(ObjectFactory.getInstance().getObjectFromId(3));
        this.items.add(ObjectFactory.getInstance().getObjectFromId(5));
        this.items.add(ObjectFactory.getInstance().getObjectFromId(7));
        this.items.add(ObjectFactory.getInstance().getObjectFromId(55));
        this.items.add(ObjectFactory.getInstance().getObjectFromId(12));
        this.items.add(ObjectFactory.getInstance().getObjectFromId(13));
        this.items.add(ObjectFactory.getInstance().getObjectFromId(57));
    }

    public List<GameObject> getItems() {
        return this.items;
    }
}
