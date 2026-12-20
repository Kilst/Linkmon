package com.linkmon.model.aonevonebattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.controller.services.particlesystem.ParticleFactory;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.IParticleRenderer;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class OneVBattleRenderingComponent extends LibgdxRenderingComponent implements IParticleRenderer {
    ParticleEffect continuousEffect;
    private float damageX;
    private float damageY;
    ParticleEffect effect;
    private float energy;
    private Sprite energyBar;
    private Sprite energyBarContainer;
    private float health;
    private Sprite healthBar;
    private Sprite healthBarContainer;
    private float maxHealth = 0.0f;
    private float maxEnergy = 50.0f;
    private BitmapFont font = ResourceLoader.getLutFont("large");
    private String damage = null;

    public OneVBattleRenderingComponent() {
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.healthBarContainer = new Sprite(skin2.getRegion("healthBarContainer"));
        this.healthBar = new Sprite(skin2.getRegion("healthBarWhite"));
        this.healthBar.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        this.energyBarContainer = new Sprite(skin2.getRegion("healthBarContainer"));
        this.energyBar = new Sprite(skin2.getRegion("healthBarWhite"));
        this.energyBar.setColor(0.0f, 1.0f, 0.0f, 1.0f);
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent, com.linkmon.model.components.IRenderingComponent
    public void update(GameObject linkmon) {
        super.update(linkmon);
        if (this.maxHealth == 0.0f) {
            this.maxHealth = ((OneVOneBattleComponent) linkmon.getExtraComponents()).getHealth();
        }
        this.health = ((OneVOneBattleComponent) linkmon.getExtraComponents()).getHealth();
        this.energy = ((OneVOneBattleComponent) linkmon.getExtraComponents()).getEnergy();
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        super.draw(batch, object);
        if (this.health / this.maxHealth < 0.15f) {
            batch.setColor(1.0f, 0.0f, 0.0f, 1.0f);
        } else if (this.health / this.maxHealth < 0.5f) {
            batch.setColor(1.0f, 1.0f, 0.5f, 1.0f);
        } else {
            batch.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        }
        batch.draw(this.healthBar, ((this.healthBarContainer.getWidth() - object.getWidth()) / 2.0f) + object.getX(), (object.getHeight() / 1.2f) + object.getY(), (this.health / this.maxHealth) * 150.0f, 20.0f);
        batch.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        batch.draw(this.healthBarContainer, ((this.healthBarContainer.getWidth() - object.getWidth()) / 2.0f) + object.getX(), (object.getHeight() / 1.2f) + object.getY(), 150.0f, 20.0f);
        batch.draw(this.energyBar, ((this.energyBarContainer.getWidth() - object.getWidth()) / 2.0f) + object.getX(), (object.getY() + (object.getHeight() / 1.2f)) - 10.0f, (this.energy / this.maxEnergy) * 150.0f, 10.0f);
        batch.draw(this.energyBarContainer, ((this.energyBarContainer.getWidth() - object.getWidth()) / 2.0f) + object.getX(), (object.getY() + (object.getHeight() / 1.2f)) - 10.0f, 150.0f, 10.0f);
        if (this.effect != null) {
            this.effect.draw(batch, Gdx.graphics.getDeltaTime());
        }
        if (this.continuousEffect != null) {
            this.continuousEffect.draw(batch, Gdx.graphics.getDeltaTime());
        }
    }

    public void setContinuousParticleEffect(int particleId, float x, float y) {
        this.continuousEffect = new ParticleEffect();
        ParticleFactory.getParticleFromId(particleId, this.continuousEffect);
        this.continuousEffect.setPosition(x, y);
        this.continuousEffect.start();
    }

    public void clearContinuousEffect() {
        this.continuousEffect = null;
    }

    @Override // com.linkmon.model.components.IParticleRenderer
    public void setParticleEffect(int particleId, float x, float y) throws Throwable {
        this.effect = new ParticleEffect();
        ParticleFactory.getParticleFromId(particleId, this.effect);
        this.effect.setPosition(x, y);
        this.effect.start();
    }
}
