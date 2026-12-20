package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.Move;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MoveTable extends Table {
    private List<MoveTable> buttonList;
    private int id;
    private boolean isPlayerMove;
    private Move screen;
    private boolean selected = false;

    public MoveTable(Skin skin2, int id, String name, int damage, int energy, int type, String effect, List<MoveTable> buttonList, Move screen, boolean isPlayerMove) {
        this.id = id;
        this.buttonList = buttonList;
        this.screen = screen;
        this.isPlayerMove = isPlayerMove;
        setBackground(skin2.getDrawable("attackMenuButton"));
        setSize(skin2.getDrawable("attackMenuButton").getMinWidth(), skin2.getDrawable("attackMenuButton").getMinHeight());
        setTouchable(Touchable.enabled);
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        Label name1 = new Label(name, labelStyle);
        Label pow1 = new Label("Power: " + damage, labelStyle);
        Label energy1 = new Label("Energy: " + energy, labelStyle);
        Label type1 = new Label("Type: ", labelStyle);
        Label status1 = new Label("Effect: " + effect, labelStyle);
        Image type1Image = new Image();
        if (type == 5) {
            type1Image.setDrawable(skin2.getDrawable("type-logo-fire"));
            type1Image.setSize(skin2.getDrawable("type-logo-fire").getMinWidth(), skin2.getDrawable("type-logo-fire").getMinHeight());
        } else if (type == 6) {
            type1Image.setDrawable(skin2.getDrawable("type-logo-water"));
            type1Image.setSize(skin2.getDrawable("type-logo-water").getMinWidth(), skin2.getDrawable("type-logo-water").getMinHeight());
        } else if (type == 7) {
            type1Image.setDrawable(skin2.getDrawable("type-logo-grass"));
            type1Image.setSize(skin2.getDrawable("type-logo-grass").getMinWidth(), skin2.getDrawable("type-logo-grass").getMinHeight());
        }
        add(name1).align(8).expand().padLeft(20.0f).padTop(-15.0f);
        add(type1).align(16).padRight(20.0f).padTop(-15.0f);
        add(type1Image).padRight(20.0f).size(skin2.getDrawable("type-logo-fire").getMinWidth(), skin2.getDrawable("type-logo-fire").getMinHeight()).padTop(-15.0f);
        row();
        add(pow1).align(8).padLeft(20.0f).padTop(-15.0f);
        add(energy1).align(16).padRight(20.0f).padTop(-15.0f).colspan(2);
        row();
        add(status1).expandX().padTop(-10.0f).colspan(3);
    }

    public void addMoveSwapListener() {
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.widgets.MoveTable.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                MoveTable.this.setSelected(true);
                MoveTable.this.setColor(0.0f, 1.0f, 0.0f, 1.0f);
                if (MoveTable.this.isPlayerMove()) {
                    MoveTable.this.getScreen().setPlayerMove(MoveTable.this.getId());
                } else {
                    MoveTable.this.getScreen().setNewMove(MoveTable.this.getId());
                }
                for (MoveTable move : MoveTable.this.getButtons()) {
                    if (MoveTable.this.getId() != move.getId()) {
                        move.setSelected(false);
                        move.setColor(1.0f, 1.0f, 1.0f, 1.0f);
                    }
                }
            }
        });
    }

    public Move getScreen() {
        return this.screen;
    }

    public List<MoveTable> getButtons() {
        return this.buttonList;
    }

    public int getId() {
        return this.id;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public boolean isPlayerMove() {
        return this.isPlayerMove;
    }

    public void setPlayerMove(boolean isPlayerMove) {
        this.isPlayerMove = isPlayerMove;
    }
}
