package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEmitter;
import com.badlogic.gdx.math.Vector2;
import com.linkmon.controller.services.particlesystem.ParticleFactory;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class MoveParticleRenderingComponent extends LibgdxRenderingComponent {
    public float angle;
    private int direction;
    float distance;
    ParticleEffect effect;
    private double gradient;

    public ParticleEffect getEffect() {
        return this.effect;
    }

    public void setAngle(float targetX, float targetY, GameObject move) {
        double inRads;
        this.direction = move.direction;
        double dx = (targetX - move.getX()) + (move.getWidth() / 2.0f);
        double dy = (targetY - move.getY()) - (move.getHeight() / 2.0f);
        double inRads2 = Math.atan2(dy, dx);
        if (inRads2 < 0.0d) {
            inRads = Math.abs(inRads2);
        } else {
            inRads = 6.283185307179586d - inRads2;
        }
        this.angle = (float) Math.toDegrees(inRads);
        this.gradient = dy / dx;
        double grad = Math.tan(inRads);
        this.distance = (float) Math.sqrt(Math.pow((move.getX() + (move.getWidth() / 2.0f)) - targetX, 2.0d) - Math.pow((move.getY() + (move.getHeight() / 2.0f)) - targetY, 2.0d));
        this.distance = Vector2.dst(move.getX(), move.getY(), targetX, targetY);
        Gdx.app.log("BattleLinkmonRendering", "Angle: " + this.angle + "  Gradient: " + this.gradient + "  Gradient: " + grad + " Distance: " + this.distance + " Target Y: " + targetY);
    }

    public void setParticleEffect(int particleId, float x, float y) {
        this.effect = new ParticleEffect();
        ParticleFactory.getParticleFromId(ParticleFactory.getParticleFromMoveType(particleId), this.effect);
        for (ParticleEmitter emitter : this.effect.getEmitters()) {
            emitter.getAngle().setHigh((-this.angle) - 45.0f);
            emitter.getAngle().setHighMax((-this.angle) + 45.0f);
            emitter.getAngle().setLow(-this.angle);
            emitter.getRotation().setLow((-this.angle) + 90.0f);
            int duration = (int) ((this.distance / 300.0f) * 1000.0f);
            emitter.getDuration().setLow(duration);
            emitter.getLife().setLow(0.0f);
            if (emitter.getLife().getHighMin() == 3000.0f) {
                emitter.getLife().setHigh(duration, duration);
            }
        }
        this.effect.setPosition(x, y);
        this.effect.start();
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        super.draw(batch, object);
        if (this.effect != null) {
            this.effect.draw(batch, Gdx.graphics.getDeltaTime());
        }
    }

    public float getAngle() {
        return this.angle;
    }
}
