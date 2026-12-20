package com.linkmon.model.gameobject;

import com.linkmon.model.MyVector2;

/* JADX INFO: loaded from: classes.dex */
public class AABB {
    private float height;
    private float width;
    private float x;
    private float y;

    public AABB(float x, float y, float width, float height) {
        this.width = 0.0f;
        this.height = 0.0f;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void update(GameObject object) {
        this.x = object.getX();
        this.y = object.getY();
        this.width = object.getWidth();
        this.height = object.getHeight();
    }

    public boolean contains(float x, float y) {
        return x > this.x && x < this.x + this.width && y > this.y && y < this.y + this.height;
    }

    public boolean contains(MyVector2 position) {
        return contains(position.x, position.y);
    }

    public boolean contains(AABB aabb) {
        return this.x + this.width >= aabb.x && this.y + this.height >= aabb.y && this.x <= aabb.x + aabb.width && this.y <= aabb.y + aabb.height;
    }
}
