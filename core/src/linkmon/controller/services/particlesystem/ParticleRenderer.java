package com.linkmon.controller.services.particlesystem;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParticleRenderer {
    private List<ParticlePool> particleList = new ArrayList();
    private ParticlePool starPool = new ParticlePool(0);
    private ParticlePool greenOrangeStarPool = new ParticlePool(5);
    private ParticlePool greenStarPool = new ParticlePool(3);
    private ParticlePool orangeStarPool = new ParticlePool(4);
    private ParticlePool flamePool = new ParticlePool(1);
    private ParticlePool rockPool = new ParticlePool(2);
    private ParticlePool meatPool = new ParticlePool(6);
    private ParticlePool electricAttackPool = new ParticlePool(100);
    private ParticlePool fireAttackPool = new ParticlePool(101);
    private ParticlePool attackPool = new ParticlePool(109);
    private ParticlePool greenAttackPool = new ParticlePool(104);
    private ParticlePool healPool = new ParticlePool(105);
    private ParticlePool deathPool = new ParticlePool(103);
    private ParticlePool tapPool = new ParticlePool(7);
    private ParticlePool bubblesPool = new ParticlePool(ParticleIds.BUBBLES);
    private ParticlePool fireBallPool = new ParticlePool(ParticleIds.FIREBALL);
    private ParticlePool tornadoPool = new ParticlePool(ParticleIds.TORNADO);
    private ParticlePool fastIcePool = new ParticlePool(ParticleIds.FAST_ICE);
    private ParticlePool waterJetPool = new ParticlePool(ParticleIds.WATER_JET);
    private ParticlePool leafBomb = new ParticlePool(ParticleIds.LEAF_BOMB);
    private ParticlePool seedCannonPool = new ParticlePool(ParticleIds.SEED_CANNON);
    private ParticlePool bouncePool = new ParticlePool(ParticleIds.BOUNCE);
    private ParticlePool sleepPool = new ParticlePool(ParticleIds.SLEEP);
    private ParticlePool darknessPool = new ParticlePool(ParticleIds.DARKNESS);
    private ParticlePool chatTapPool = new ParticlePool(ParticleIds.CHAT_TAP);
    private ParticlePool soapBubblesPool = new ParticlePool(500);
    private ParticlePool heartsPool = new ParticlePool(ParticleIds.HEARTS);

    public ParticleRenderer() {
        this.particleList.add(this.starPool);
        this.particleList.add(this.greenOrangeStarPool);
        this.particleList.add(this.greenStarPool);
        this.particleList.add(this.orangeStarPool);
        this.particleList.add(this.flamePool);
        this.particleList.add(this.rockPool);
        this.particleList.add(this.meatPool);
        this.particleList.add(this.electricAttackPool);
        this.particleList.add(this.fireAttackPool);
        this.particleList.add(this.attackPool);
        this.particleList.add(this.greenAttackPool);
        this.particleList.add(this.healPool);
        this.particleList.add(this.deathPool);
        this.particleList.add(this.tapPool);
        this.particleList.add(this.bubblesPool);
        this.particleList.add(this.fireBallPool);
        this.particleList.add(this.tornadoPool);
        this.particleList.add(this.fastIcePool);
        this.particleList.add(this.waterJetPool);
        this.particleList.add(this.leafBomb);
        this.particleList.add(this.seedCannonPool);
        this.particleList.add(this.bouncePool);
        this.particleList.add(this.sleepPool);
        this.particleList.add(this.darknessPool);
        this.particleList.add(this.chatTapPool);
        this.particleList.add(this.soapBubblesPool);
        this.particleList.add(this.heartsPool);
    }

    public void freeAllParticles() {
        for (ParticlePool pool : this.particleList) {
            freeParticles(pool);
        }
    }

    private void freeParticles(ParticlePool pool) {
        Iterator<ParticleEffect> iter = pool.activeParticles.iterator();
        while (iter.hasNext()) {
            ParticleEffect pe = iter.next();
            pe.reset();
            pool.particlePool.free(pe);
            iter.remove();
        }
    }

    private ParticlePool getPoolFromId(int id) {
        switch (id) {
            case 0:
                return this.starPool;
            case 1:
                return this.flamePool;
            case 2:
                return this.rockPool;
            case 3:
                return this.greenStarPool;
            case 4:
                return this.orangeStarPool;
            case 5:
                return this.greenOrangeStarPool;
            case 6:
                return this.meatPool;
            case 7:
                return this.tapPool;
            case 100:
                return this.electricAttackPool;
            case 101:
                return this.fireAttackPool;
            case 103:
                return this.deathPool;
            case 104:
                return this.greenAttackPool;
            case 105:
                return this.healPool;
            case 109:
                return this.attackPool;
            case ParticleIds.BUBBLES /* 113 */:
                return this.bubblesPool;
            case ParticleIds.FIREBALL /* 114 */:
                return this.fireBallPool;
            case ParticleIds.TORNADO /* 115 */:
                return this.tornadoPool;
            case ParticleIds.FAST_ICE /* 116 */:
                return this.fastIcePool;
            case ParticleIds.WATER_JET /* 117 */:
                return this.waterJetPool;
            case ParticleIds.LEAF_BOMB /* 118 */:
                return this.leafBomb;
            case ParticleIds.SEED_CANNON /* 119 */:
                return this.seedCannonPool;
            case ParticleIds.BOUNCE /* 120 */:
                return this.bouncePool;
            case ParticleIds.SLEEP /* 121 */:
                return this.sleepPool;
            case ParticleIds.CHAT_TAP /* 123 */:
                return this.chatTapPool;
            case ParticleIds.HEARTS /* 124 */:
                return this.heartsPool;
            case 500:
                return this.soapBubblesPool;
            default:
                return null;
        }
    }

    public void addParticle(int particleId, float x, float y) {
        ParticlePool pool = getPoolFromId(particleId);
        ParticleEffect particleEffect = pool.particlePool.obtain();
        particleEffect.setPosition(x, y);
        particleEffect.start();
        pool.activeParticles.add(particleEffect);
    }

    public void render(Batch batch) {
        for (ParticlePool pool : this.particleList) {
            pool.render(batch);
        }
    }
}
