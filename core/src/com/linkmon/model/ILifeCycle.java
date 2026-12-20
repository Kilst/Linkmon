package com.linkmon.model;

import com.linkmon.model.gameobject.GameObject;

public interface ILifeCycle {

    public void onAddToWorld(GameObject object, World world);

    public void onRemoveFromWorld(GameObject object, World world);

    public void dispose(GameObject object);
}
