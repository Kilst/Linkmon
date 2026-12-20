package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.helpers.Timer;

/* JADX INFO: loaded from: classes.dex */
public class BattleIntroWidget extends Actor {
    private Image background;
    private Image opponent;
    private Image player;
    private Skin skin2 = new Skin();
    private Timer timer1;
    private Timer timer2;
    private Timer timer3;
    private Timer timer4;
    private Group uiGroup;
    private Image vsImage;

    public BattleIntroWidget(Group group, int playerLinkmonId, int opponentLinkmonId) {
        this.uiGroup = group;
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.background = new Image((Texture) ResourceLoader.assetManager.get("battleIntroBackground.png", Texture.class));
        this.background.setTouchable(Touchable.enabled);
        this.vsImage = new Image(this.skin2.getDrawable("vsImage"));
        this.vsImage.setPosition(640.0f - (this.vsImage.getWidth() / 2.0f), 360.0f - (this.vsImage.getHeight() / 2.0f));
        this.vsImage.setScale(10.0f);
        this.vsImage.setVisible(false);
        TextureRegion playerTex = new TextureRegion(ResourceLoader.getLinkmonAnimFromId(playerLinkmonId)[0].first());
        playerTex.flip(true, false);
        this.player = new Image(playerTex);
        this.player.setPosition(0.0f - this.player.getWidth(), 360.0f - (this.player.getHeight() / 2.0f));
        this.opponent = new Image(ResourceLoader.getLinkmonAnimFromId(opponentLinkmonId)[0].first());
        this.opponent.setPosition(1280.0f + this.opponent.getWidth(), 360.0f - (this.opponent.getHeight() / 2.0f));
        this.timer1 = new Timer(1L, false);
        this.timer2 = new Timer(3L, false);
        this.timer3 = new Timer(4L, false);
        this.timer4 = new Timer(8L, false);
        this.timer1.start();
        this.timer2.start();
        this.timer3.start();
        this.timer4.start();
        this.uiGroup.addActor(this.background);
        this.uiGroup.addActor(this.vsImage);
        this.uiGroup.addActor(this.player);
        this.uiGroup.addActor(this.opponent);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        this.background.toFront();
        this.player.toFront();
        this.opponent.toFront();
        this.vsImage.toFront();
        if (this.timer1.checkTimer() && this.player.getX() < 0.0f) {
            this.player.setX(this.player.getX() + 15.0f);
        }
        if (this.timer2.checkTimer()) {
            this.vsImage.setVisible(true);
            if (this.vsImage.getScaleX() > 1.0f) {
                this.vsImage.setScale(this.vsImage.getScaleX() - 0.5f, this.vsImage.getScaleY() - 0.5f);
            }
        }
        if (this.timer3.checkTimer() && this.opponent.getX() + this.opponent.getWidth() > 1280.0f) {
            this.opponent.setX(this.opponent.getX() - 15.0f);
        }
        if (this.timer4.checkTimer()) {
            this.background.remove();
            this.vsImage.remove();
            this.player.remove();
            this.opponent.remove();
            remove();
        }
    }
}
