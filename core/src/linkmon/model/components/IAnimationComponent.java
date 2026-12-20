package com.linkmon.model.components;

import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.animations.IAnimationState;

/* JADX INFO: loaded from: classes.dex */
public interface IAnimationComponent {
    IAnimationState getState();

    boolean isCurrentAnimationEnded();

    void setState(IAnimationState iAnimationState);

    void update(GameObject gameObject);

    void updateAnimations(GameObject gameObject);
}
