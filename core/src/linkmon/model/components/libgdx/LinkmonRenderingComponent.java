package com.linkmon.model.components.libgdx;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.linkmon.controller.services.particlesystem.ParticleFactory;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.Timer;
import com.linkmon.model.components.IParticleRenderer;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.linkmon.LinkmonExtraComponents;
import com.linkmon.view.GrayScaleShader;

/* JADX INFO: loaded from: classes.dex */
public class LinkmonRenderingComponent extends LibgdxRenderingComponent implements IParticleRenderer {
    private ParticleEffect effect;
    private GrayScaleShader shader;
    private int bubbleSwapCounter = -1;
    private Sprite[] thoughtBubble = new Sprite[4];
    private Timer thoughtTimer = new Timer(2, true);

    public LinkmonRenderingComponent() {
        this.thoughtTimer.start();
        this.shader = new GrayScaleShader();
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent, com.linkmon.model.components.IRenderingComponent
    public void update(GameObject linkmon) {
        super.update(linkmon);
        checkThoughts(linkmon);
    }

    public void updateThoughtBubble() {
        if (this.thoughtTimer.checkTimer()) {
            this.bubbleSwapCounter++;
            while (this.bubbleSwapCounter < this.thoughtBubble.length && this.thoughtBubble[this.bubbleSwapCounter] == null) {
                this.bubbleSwapCounter++;
            }
            if (this.bubbleSwapCounter == this.thoughtBubble.length) {
                this.bubbleSwapCounter = -1;
            }
        }
    }

    private void checkThoughts(GameObject linkmon) {
        try {
            if (((LinkmonExtraComponents) linkmon.getExtraComponents()) != null) {
                if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isHungry()) {
                    if (this.thoughtBubble[0] == null) {
                        this.thoughtBubble[0] = new Sprite(ResourceLoader.getRegionFromId(4003));
                    }
                } else {
                    this.thoughtBubble[0] = null;
                }
                if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isPoopy()) {
                    if (this.thoughtBubble[1] == null) {
                        this.thoughtBubble[1] = new Sprite(ResourceLoader.getRegionFromId(4002));
                    }
                } else {
                    this.thoughtBubble[1] = null;
                }
                if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isSleepy()) {
                    if (this.thoughtBubble[2] == null) {
                        this.thoughtBubble[2] = new Sprite(ResourceLoader.getRegionFromId(4001));
                    }
                } else {
                    this.thoughtBubble[2] = null;
                }
                if (((LinkmonExtraComponents) linkmon.getExtraComponents()).getStatus().isDirty()) {
                    if (this.thoughtBubble[3] == null) {
                        this.thoughtBubble[3] = new Sprite(ResourceLoader.getRegionFromId(4000));
                        return;
                    }
                    return;
                }
                this.thoughtBubble[3] = null;
            }
        } catch (Exception e) {
        }
    }

    @Override // com.linkmon.model.components.IParticleRenderer
    public void setParticleEffect(int particleId, float x, float y) throws Throwable {
        this.effect = new ParticleEffect();
        ParticleFactory.getParticleFromId(particleId, this.effect);
        this.effect.setPosition(x, y);
        this.effect.start();
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        if (((LinkmonExtraComponents) object.getExtraComponents()).getStatus().isDirty()) {
            batch.setShader(this.shader.getGrayscaleShader());
        }
        super.draw(batch, object);
        batch.setShader(null);
        updateThoughtBubble();
        if (this.bubbleSwapCounter != -1 && this.thoughtBubble[this.bubbleSwapCounter] != null) {
            batch.draw(this.thoughtBubble[this.bubbleSwapCounter], (object.getWidth() / 1.3f) + object.getX(), (object.getHeight() / 1.2f) + object.getY(), this.thoughtBubble[this.bubbleSwapCounter].getWidth(), this.thoughtBubble[this.bubbleSwapCounter].getHeight());
        }
        if (this.effect != null) {
            this.effect.draw(batch, Gdx.graphics.getDeltaTime());
        }
    }
}
