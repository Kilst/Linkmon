package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class StatWidget extends Table {
    private MyProgressBar pBar;
    private Skin skin;
    private Skin skin2;
    int stat;
    private Label statLabel;

    public StatWidget(Skin skin, Skin skin2, int stat, int statMax, int statType) {
        this.skin = skin;
        this.skin2 = skin2;
        this.stat = stat;
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        findBackground(statType);
        pack();
        this.statLabel = new Label(new StringBuilder().append(stat).toString(), labelStyle);
        this.pBar = new MyProgressBar(skin2, stat, statMax);
        this.pBar.update(stat);
        add(this.statLabel).expand().align(8).padLeft(getWidth() / 1.9f).padTop(getHeight() / 5.0f);
        row();
        add(this.pBar).size(getWidth() / 1.5f, 10.0f).expand().align(12).padLeft(getWidth() / 10.0f).padBottom(getHeight() / 4.5f);
    }

    private void findBackground(int statType) {
        switch (statType) {
            case 0:
                background(this.skin2.getDrawable("healthStatWidget"));
                break;
            case 1:
                background(this.skin2.getDrawable("attackStatWidget"));
                break;
            case 2:
                background(this.skin2.getDrawable("defenseStatWidget"));
                break;
            case 3:
                background(this.skin2.getDrawable("speedStatWidget"));
                break;
        }
    }

    public void setStat(int increaseStat) {
        this.statLabel.setText(new StringBuilder().append(this.stat + increaseStat).toString());
        this.pBar.update(this.stat + increaseStat);
    }

    public int getStat() {
        return this.stat;
    }

    public MyProgressBar getProgressBar() {
        return this.pBar;
    }
}
