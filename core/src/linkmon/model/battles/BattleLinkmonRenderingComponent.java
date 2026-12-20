package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.controller.services.particlesystem.ParticleFactory;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;

/* JADX INFO: loaded from: classes.dex */
public class BattleLinkmonRenderingComponent extends LibgdxRenderingComponent {
    private static final double PERIOD = 60.0d;
    private static double SCALE = 10.0d;
    public float angle;
    private float damageX;
    private float damageY;
    private int direction;
    float distance;
    ParticleEffect effect;
    private float energy;
    private Sprite energyBar;
    private Sprite energyBarContainer;
    private double gradient;
    private float health;
    private Sprite healthBar;
    private Sprite healthBarContainer;
    private float moveX;
    private float moveY;
    private Sprite targetPointer;
    private boolean targeted;
    private float yIntersect;
    private float maxHealth = 0.0f;
    private float maxEnergy = 50.0f;
    private int pos = 0;
    private int sineNum = 0;
    private BitmapFont font = ResourceLoader.getLutFont("large");
    private String damage = null;

    public void updateNumber() {
        this.pos++;
        this.sineNum = (int) ((Math.sin((((double) (this.pos * 2)) * 3.141592653589793d) / PERIOD) * (SCALE / 2.0d)) + (SCALE / 2.0d));
    }

    public void setAngle(float x, float y, GameObject linkmon) {
        double inRads;
        this.direction = linkmon.direction;
        if (this.direction == 1) {
            this.yIntersect = linkmon.getY();
        } else {
            this.yIntersect = y - (linkmon.getHeight() / 2.0f);
        }
        double dx = (x - linkmon.getX()) + (linkmon.getWidth() / 2.0f);
        double dy = (y - linkmon.getY()) - (linkmon.getHeight() / 2.0f);
        double inRads2 = Math.atan2(dy, dx);
        if (inRads2 < 0.0d) {
            inRads = Math.abs(inRads2);
        } else {
            inRads = 6.283185307179586d - inRads2;
        }
        this.angle = (float) Math.toDegrees(inRads);
        this.gradient = dy / dx;
        double grad = Math.tan(inRads);
        this.distance = (float) Math.sqrt(Math.pow((linkmon.getX() + (linkmon.getWidth() / 2.0f)) - x, 2.0d) - Math.pow((linkmon.getY() - (linkmon.getHeight() / 2.0f)) - y, 2.0d));
        Gdx.app.log("BattleLinkmonRendering", "Angle: " + this.angle + "  Gradient: " + this.gradient + "  Gradient: " + grad + " Distance: " + this.distance);
    }

    public void setParticleEffect(int particleId, float x, float y) {
        this.effect = new ParticleEffect();
        ParticleFactory.getParticleFromId(particleId, this.effect);
        this.effect.setPosition(x, y);
        this.effect.start();
    }

    public BattleLinkmonRenderingComponent() {
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.healthBarContainer = new Sprite(skin2.getRegion("healthBarContainer"));
        this.healthBar = new Sprite(skin2.getRegion("healthBarWhite"));
        this.healthBar.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        this.energyBarContainer = new Sprite(skin2.getRegion("healthBarContainer"));
        this.energyBar = new Sprite(skin2.getRegion("healthBarWhite"));
        this.energyBar.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        this.targetPointer = new Sprite(skin2.getRegion("pointer"));
        this.targetPointer.setFlip(false, true);
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent, com.linkmon.model.components.IRenderingComponent
    public void update(GameObject linkmon) {
        super.update(linkmon);
        if (this.maxHealth == 0.0f) {
            this.maxHealth = ((BattleExtraComponent) linkmon.getExtraComponents()).getStats().getHealth();
            Gdx.app.log("BattleRenderer", "MaxHealth: " + this.maxHealth);
        }
        this.health = ((BattleExtraComponent) linkmon.getExtraComponents()).getStats().getHealth();
        this.energy = ((BattleExtraComponent) linkmon.getExtraComponents()).getEnergy();
        updateNumber();
        if (this.damage != null) {
            this.damageY += 0.5f;
            this.damageX = this.sineNum;
            if (this.damageY > 50.0f) {
                this.damage = null;
            }
        }
    }

    public void setDamage(String damage) {
        this.damage = damage;
        this.damageX = 0.0f;
        this.damageY = 0.0f;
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
        if (this.targeted) {
            batch.draw(this.targetPointer, (object.getX() + (object.getWidth() / 2.0f)) - (this.targetPointer.getWidth() / 2.0f), object.getY() + object.getHeight() + 10.0f + this.sineNum);
        }
        if (this.damage != null) {
            this.font.draw(batch, this.damage, object.getX() + (object.getWidth() / 1.3f) + this.damageX, object.getY() + (object.getHeight() / 1.2f) + this.damageY);
        }
        if (this.effect != null) {
            this.effect.draw(batch, Gdx.graphics.getDeltaTime());
        }
    }

    public void setTargeted(boolean targeted) {
        this.targeted = targeted;
    }
}
