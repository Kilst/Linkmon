package com.linkmon.model.battles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.model.components.libgdx.LibgdxRenderingComponent;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.view.shaders.ScrollShader;
import com.linkmon.view.shaders.WaveShader;

/* JADX INFO: loaded from: classes.dex */
public class BeamAttackRenderingComponent extends LibgdxRenderingComponent {
    private Sprite beam;
    ParticleEffect effect;
    private WaveShader shader = new WaveShader();
    private ScrollShader scrollShader = new ScrollShader();

    public BeamAttackRenderingComponent() throws Throwable {
        Skin skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        skin2.addRegions(uiAtlas);
        this.beam = new Sprite(skin2.getRegion("healthBarWhite"));
        this.beam.getTexture().setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        this.effect = new ParticleEffect();
        this.effect.load(Gdx.files.internal("Particles/rainbow.particles"), Gdx.files.internal("Particles/"));
    }

    public void setBeamPosition(GameObject object) {
        this.beam = new Sprite(ResourceLoader.getRegionFromId(101));
        this.beam.setColor(0.0f, 1.0f, 0.0f, 1.0f);
        this.beam.setSize(this.beam.getWidth() / 2.0f, this.beam.getHeight() / 2.0f);
        if (object.direction == 1) {
            this.beam.setX(object.getX() - (this.beam.getWidth() / 2.0f));
        } else {
            this.beam.setX((object.getX() + (object.getWidth() / 2.0f)) - (this.beam.getWidth() / 2.0f));
        }
        this.beam.setY((object.getY() + (object.getHeight() / 2.0f)) - (this.beam.getHeight() / 2.0f));
        this.effect.setPosition(object.getX(), object.getY());
        this.effect.start();
        this.effect.getEmitters().first().getAngle().setHigh((-((MovePhysicsComponent) object.getPhysicsComponent()).getAngle()) - 45.0f);
        this.effect.getEmitters().first().getAngle().setHighMax((-((MovePhysicsComponent) object.getPhysicsComponent()).getAngle()) + 45.0f);
        this.effect.getEmitters().first().getAngle().setLow(-((MovePhysicsComponent) object.getPhysicsComponent()).getAngle());
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent
    public void draw(Batch batch, GameObject object) {
        batch.end();
        batch.begin();
        batch.end();
        this.shader.updateWave();
        this.shader.setShader(batch);
        batch.enableBlending();
        batch.setBlendFunction(GL20.GL_SRC_ALPHA, 1);
        batch.begin();
        batch.setShader(null);
        batch.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        batch.setBlendFunction(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        this.effect.draw(batch, Gdx.graphics.getDeltaTime());
    }

    @Override // com.linkmon.model.components.libgdx.LibgdxRenderingComponent, com.linkmon.model.components.IRenderingComponent
    public void update(GameObject gameObject) {
    }

    private void drawBeam(Batch batch, GameObject object) {
        double dx;
        if (object.direction == 1) {
            dx = Math.pow((this.beam.getX() - object.getX()) - object.getWidth(), 2.0d);
        } else {
            dx = Math.pow(this.beam.getX() - object.getX(), 2.0d);
        }
        double dy = Math.pow((this.beam.getY() - object.getY()) - (object.getHeight() / 2.0f), 2.0d);
        float distance = (float) Math.sqrt(dx - dy);
        batch.draw(this.beam, (object.getWidth() / 2.0f) + object.getX(), (object.getY() + (object.getHeight() / 2.0f)) - (this.beam.getHeight() / 2.0f), this.beam.getWidth() / 2.0f, this.beam.getHeight() / 2.0f, -distance, this.beam.getHeight(), 1.0f, 1.0f, -((MovePhysicsComponent) object.getPhysicsComponent()).getAngle());
    }
}
