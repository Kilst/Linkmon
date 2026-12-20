package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.HelpText;
import com.linkmon.view.screens.widgets.MyProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class BattleStats extends Table {
    private MyProgressBar energyBar;
    private Label energyLabel;
    private Label healthLabel;
    private Label nameLabel;
    private MyProgressBar pBar;
    private int maxHealth = 0;
    Skin skin = new Skin(Gdx.files.internal("Skins/uiskin.json"));
    Skin skin2 = new Skin();

    public BattleStats() {
        TextureAtlas uiAtlas = (TextureAtlas) ResourceLoader.assetManager.get(ResourceLoader.UIAtlas, TextureAtlas.class);
        this.skin2.addRegions(uiAtlas);
        this.nameLabel = new Label(HelpText.MINIGAME_HELP, this.skin);
        this.healthLabel = new Label(HelpText.MINIGAME_HELP, this.skin);
        this.energyLabel = new Label("Energy", this.skin);
        this.pBar = new MyProgressBar(this.skin2, 100, 100);
        this.energyBar = new MyProgressBar(this.skin2, 25, 50);
        this.energyBar.setColor(0.0f, 0.0f, 1.0f, 1.0f);
        background(this.skin2.getDrawable("tableNoHeading"));
        add(this.nameLabel).align(8);
        row();
        add(this.healthLabel).align(8);
        row();
        add(this.pBar).width(200.0f).height(10.0f).align(8);
        row();
        add(this.energyLabel).align(1);
        row();
        add(this.energyBar).width(200.0f).height(10.0f).align(8);
    }

    public void setStats(String name, int health) {
        if (this.maxHealth == 0) {
            this.maxHealth = health;
            this.pBar.setTarget(this.maxHealth);
        }
        this.nameLabel.setText("Name: " + name);
        this.healthLabel.setText("Health: " + health + " / " + this.maxHealth);
        this.pBar.update(health);
        this.energyBar.update(25);
    }

    public void updateHealth(int health) {
        this.pBar.update(health);
        this.healthLabel.setText("Health: " + health + " / " + this.maxHealth);
    }

    public void updateEnergy(int energy) {
        this.energyBar.update(energy);
    }
}
