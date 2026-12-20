package com.linkmon.model.linkmon.animations;

import com.linkmon.model.components.IAnimationComponent;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAnimationState implements IAnimationState {
    public BaseAnimationState(IAnimationComponent animComp) {
        animComp.setState(this);
    }
}
