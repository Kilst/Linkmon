package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CircleCollisionComponent implements ICollisionComponent {
    protected List<GameObject> collideList = new ArrayList();

    @Override // com.linkmon.model.components.ICollisionComponent
    public List<GameObject> getCollisionList() {
        return this.collideList;
    }

    public boolean circlesColliding(int x1, int y1, int radius1, int x2, int y2, int radius2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        int radii = radius1 + radius2;
        return (dx * dx) + (dy * dy) < radii * radii;
    }

    @Override // com.linkmon.model.components.ICollisionComponent
    public void testCollision(GameObject gameObject, List<GameObject> objects) {
        this.collideList.clear();
        for (GameObject object : objects) {
            if (object != gameObject && circlesColliding((int) (gameObject.getX() + gameObject.getHalfWidth()), (int) (gameObject.getY() + gameObject.getHalfHeight()), (int) gameObject.getHalfWidth(), (int) (object.getX() + object.getHalfWidth()), (int) (object.getY() + object.getHalfHeight()), (int) object.getHalfWidth()) && !this.collideList.contains(object)) {
                this.collideList.add(object);
            }
        }
    }
}
