package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PixelCollisionComponent implements ICollisionComponent {
    protected List<GameObject> collideList = new ArrayList();

    @Override // com.linkmon.model.components.ICollisionComponent
    public List<GameObject> getCollisionList() {
        return this.collideList;
    }

    @Override // com.linkmon.model.components.ICollisionComponent
    public void testCollision(GameObject gameObject, List<GameObject> objects) {
        this.collideList.clear();
        for (GameObject object : objects) {
            if (object != gameObject && gameObject.getAabb().contains(object.getAabb())) {
                this.collideList.add(object);
            }
        }
    }
}
