package com.linkmon.model.linkmon.animations;

import com.linkmon.controller.services.particlesystem.ParticleIds;
import com.linkmon.helpers.Timer;
import com.linkmon.model.components.IAnimationComponent;
import com.linkmon.model.components.IParticleRenderer;
import com.linkmon.model.components.libgdx.LinkmonRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;

/* JADX INFO: loaded from: classes.dex */
public class AnimationStateSleeping extends BaseAnimationState {
    private Timer timer;

    public AnimationStateSleeping(IAnimationComponent animComp) {
        super(animComp);
        this.timer = new Timer(1L, false);
        this.timer.start();
    }

    @Override // com.linkmon.model.linkmon.animations.IAnimationState
    public void update(IAnimationComponent animationComp, GameObject object) {
        if (this.timer.checkTimer()) {
            this.timer = new Timer(3L, true);
            this.timer.start();
            ((IParticleRenderer) object.getRenderer()).setParticleEffect(ParticleIds.SLEEP, object.getX() + object.getHalfWidth(), object.getY() + object.getHalfHeight());
        }
        try {
            if (!((LinkmonExtraComponents) object.getExtraComponents()).getStatus().isAsleep()) {
                ((LinkmonRenderingComponent) object.getRenderer()).getAnimationComponent().setState(new AnimationStateWave(((LinkmonRenderingComponent) object.getRenderer()).getAnimationComponent()));
            }
        } catch (Exception e) {
        }
    }
}
