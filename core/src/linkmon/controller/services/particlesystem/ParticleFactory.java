package com.linkmon.controller.services.particlesystem;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEmitter;

/* JADX INFO: loaded from: classes.dex */
public class ParticleFactory {
    public static int getParticleFromMoveType(int type) {
        switch (type) {
            case 0:
                return 108;
            case 1:
                return 101;
            case 2:
                return 106;
            case 3:
                return 100;
            case 4:
                return 110;
            case 5:
                return 111;
            default:
                return -1;
        }
    }

    public static void getParticleFromId(int id, ParticleEffect particleEffect) throws Throwable {
        switch (id) {
            case 0:
                particleEffect.load(Gdx.files.internal("Particles/star.particles"), Gdx.files.internal("Particles/"));
                break;
            case 1:
                particleEffect.load(Gdx.files.internal("Particles/flame.particles"), Gdx.files.internal("Particles/"));
                break;
            case 2:
                particleEffect.load(Gdx.files.internal("Particles/rock-smash.particles"), Gdx.files.internal("Particles/"));
                break;
            case 3:
                particleEffect.load(Gdx.files.internal("Particles/green-star.particles"), Gdx.files.internal("Particles/"));
                break;
            case 4:
                particleEffect.load(Gdx.files.internal("Particles/orange-star.particles"), Gdx.files.internal("Particles/"));
                break;
            case 5:
                particleEffect.load(Gdx.files.internal("Particles/green-star.particles"), Gdx.files.internal("Particles/"));
                ParticleEffect particleEffect2 = new ParticleEffect();
                particleEffect2.load(Gdx.files.internal("Particles/orange-star.particles"), Gdx.files.internal("Particles/"));
                particleEffect.getEmitters().add(particleEffect2.getEmitters().first());
                break;
            case 6:
                particleEffect.load(Gdx.files.internal("Particles/meat.particles"), Gdx.files.internal("Particles/"));
                break;
            case 7:
                particleEffect.load(Gdx.files.internal("Particles/tap.particles"), Gdx.files.internal("Particles/"));
                break;
            case 100:
                particleEffect.load(Gdx.files.internal("Particles/lightning-attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 101:
                particleEffect.load(Gdx.files.internal("Particles/fire-attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 103:
                particleEffect.load(Gdx.files.internal("Particles/death.particles"), Gdx.files.internal("Particles/"));
                break;
            case 104:
                particleEffect.load(Gdx.files.internal("Particles/greenAttack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 105:
                particleEffect.load(Gdx.files.internal("Particles/heal.particles"), Gdx.files.internal("Particles/"));
                break;
            case 106:
                particleEffect.load(Gdx.files.internal("Particles/ice-attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 107:
                particleEffect.load(Gdx.files.internal("Particles/defend.particles"), Gdx.files.internal("Particles/"));
                break;
            case 108:
                particleEffect.load(Gdx.files.internal("Particles/physical-attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 109:
                particleEffect.load(Gdx.files.internal("Particles/attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 110:
                particleEffect.load(Gdx.files.internal("Particles/earth-attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 111:
                particleEffect.load(Gdx.files.internal("Particles/poison-attack.particles"), Gdx.files.internal("Particles/"));
                break;
            case 112:
                particleEffect.load(Gdx.files.internal("Particles/poisoned.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.BUBBLES /* 113 */:
                particleEffect.load(Gdx.files.internal("Particles/bubbles.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.FIREBALL /* 114 */:
                particleEffect.load(Gdx.files.internal("Particles/fireBall.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.TORNADO /* 115 */:
                particleEffect.load(Gdx.files.internal("Particles/evolution.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.FAST_ICE /* 116 */:
                particleEffect.load(Gdx.files.internal("Particles/fast-ice.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.WATER_JET /* 117 */:
                particleEffect.load(Gdx.files.internal("Particles/waterJet.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.LEAF_BOMB /* 118 */:
                particleEffect.load(Gdx.files.internal("Particles/leafBomb.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.SEED_CANNON /* 119 */:
                particleEffect.load(Gdx.files.internal("Particles/seedCannon.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.BOUNCE /* 120 */:
                particleEffect.load(Gdx.files.internal("Particles/bounce.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.SLEEP /* 121 */:
                particleEffect.load(Gdx.files.internal("Particles/sleep.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.DARKNESS /* 122 */:
                particleEffect.load(Gdx.files.internal("Particles/darkness.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.CHAT_TAP /* 123 */:
                particleEffect.load(Gdx.files.internal("Particles/chatTap.particles"), Gdx.files.internal("Particles/"));
                break;
            case ParticleIds.HEARTS /* 124 */:
                particleEffect.load(Gdx.files.internal("Particles/heart.particles"), Gdx.files.internal("Particles/"));
                break;
            case 400:
                particleEffect.load(Gdx.files.internal("Particles/fireBallLight.particles"), Gdx.files.internal("Particles/"));
                break;
            case 500:
                particleEffect.load(Gdx.files.internal("Particles/bubbles.particles"), Gdx.files.internal("Particles/"));
                for (ParticleEmitter emitter : particleEffect.getEmitters()) {
                    emitter.setContinuous(false);
                }
                break;
        }
    }
}
