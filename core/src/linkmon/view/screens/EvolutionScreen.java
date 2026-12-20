package com.linkmon.view.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.controller.LinkmonController;
import com.linkmon.controller.services.particlesystem.ParticleEffectActor;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.helpers.AnimationTextureManager;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.AnimationWidget;
import com.linkmon.view.screens.widgets.ReverseVignette;
import com.linkmon.view.screens.widgets.messages.MessageTable;

/* JADX INFO: loaded from: classes.dex */
public class EvolutionScreen implements Screen {
    private static double PERIOD = 60.0d;
    private static double SCALE = 1280.0d;
    private AnimationWidget animation;
    private Image background;
    private MessageTable beginChat;
    private EventManager eManager;
    private MessageTable endChat;
    LinkmonController linkmonController;
    private int newId;
    private int oldId;
    private ParticleEffectActor particle;
    private ParticleEffectActor rainbow;
    private Skin skin;
    private Skin skin2;
    private Group uiGroup;
    private ReverseVignette vign;
    private int pos = 0;
    private int sineNum = 0;

    public void updateSine() {
        this.pos++;
        this.sineNum = (int) ((Math.sin((((double) (this.pos * 2)) * 3.141592653589793d) / PERIOD) * (SCALE / 2.0d)) + (SCALE / 2.0d));
    }

    public EvolutionScreen(Group group, EventManager eManager, int oldId, int newId, LinkmonController linkmonController) throws Throwable {
        this.eManager = eManager;
        this.uiGroup = group;
        this.linkmonController = linkmonController;
        AnimationTextureManager.loadLinkmonAnimation(newId);
        this.skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
        this.skin2 = new Skin();
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.oldId = oldId;
        this.newId = newId;
        ParticleEffect particleEffect = new ParticleEffect();
        particleEffect.load(Gdx.files.internal("Particles/green-star.particles"), Gdx.files.internal("Particles/"));
        ParticleEffect particleEffect2 = new ParticleEffect();
        particleEffect2.load(Gdx.files.internal("Particles/orange-star.particles"), Gdx.files.internal("Particles/"));
        particleEffect.getEmitters().add(particleEffect2.getEmitters().first());
        this.particle = new ParticleEffectActor(particleEffect);
        ParticleEffect particleEffect3 = new ParticleEffect();
        particleEffect3.load(Gdx.files.internal("Particles/rainbow.particles"), Gdx.files.internal("Particles/"));
        this.rainbow = new ParticleEffectActor(particleEffect3);
        this.background = new Image(this.skin2.getDrawable("darkenWorld"));
        this.background.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.animation = new AnimationWidget(oldId, 0.02631579f);
        this.animation.setPosition((Gdx.graphics.getWidth() / 2) - (this.animation.getWidth() / 2.0f), Gdx.graphics.getHeight() / 3);
        this.beginChat = new MessageTable(this.skin2, eManager);
        String[] messages = {"Your Linkmon is evolving!", "I wonder what it will be?"};
        this.beginChat.setText("EVOLUTION", messages);
        this.endChat = new MessageTable(this.skin2, eManager);
        String[] message = {"Your Linkmon has evolved!"};
        this.endChat.setText("EVOLUTION", message);
        this.endChat.setVisible(false);
        this.vign = new ReverseVignette(this.skin2);
    }

    @Override // com.badlogic.gdx.Screen
    public void show() {
        if (ResourceLoader.assetManager.update()) {
            Gdx.app.log("Evolutoion Screen", "Show()");
            this.uiGroup.addActor(this.background);
            this.uiGroup.addActor(this.animation);
            this.uiGroup.addActor(this.vign);
            this.uiGroup.addActor(this.particle);
            this.uiGroup.addActor(this.rainbow);
            this.uiGroup.addActor(this.beginChat);
            this.particle.setPosition(this.animation.getX() + (this.animation.getWidth() / 2.0f), this.animation.getY());
            this.rainbow.setPosition(this.animation.getX() + (this.animation.getWidth() / 2.0f), this.animation.getY() + 100.0f);
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void render(float delta) {
        if (ResourceLoader.assetManager.update() && this.beginChat.isFinished()) {
            updateSine();
            this.rainbow.setPosition(this.sineNum, this.rainbow.getY() + 1.0f);
            if (!this.vign.isFinished()) {
                this.vign.play();
            } else if (!this.endChat.isVisible()) {
                this.rainbow.remove();
                this.particle.remove();
                this.endChat.setVisible(true);
                this.vign.remove();
                this.animation.remove();
                this.animation = new AnimationWidget(this.newId, 0.02631579f);
                this.animation.setPosition((Gdx.graphics.getWidth() / 2) - (this.animation.getWidth() / 2.0f), Gdx.graphics.getHeight() / 3);
                this.uiGroup.addActor(this.animation);
                this.uiGroup.addActor(this.endChat);
            }
            if (this.endChat.isFinished()) {
                this.linkmonController.evolve();
                this.eManager.notify(new ScreenEvent(0, 0));
                this.eManager.notify(new ScreenEvent(0, 4));
            }
        }
    }

    @Override // com.badlogic.gdx.Screen
    public void resize(int width, int height) {
    }

    @Override // com.badlogic.gdx.Screen
    public void pause() {
    }

    @Override // com.badlogic.gdx.Screen
    public void resume() {
    }

    @Override // com.badlogic.gdx.Screen
    public void hide() {
        this.background.remove();
        this.animation.remove();
        this.vign.remove();
        this.endChat.remove();
        this.beginChat.remove();
    }

    @Override // com.badlogic.gdx.Screen
    public void dispose() {
    }
}
