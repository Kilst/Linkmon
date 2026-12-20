package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.linkmon.controller.LocalBattleController;
import com.linkmon.controller.OnlineBattleController;
import com.linkmon.helpers.ResourceLoader;

/* JADX INFO: loaded from: classes.dex */
public class BattleItemTable extends Table {
    private int id;
    Image itemImage;
    Label itemName;
    Label itemQuantity;
    int quantity;
    Label text;

    public BattleItemTable(Skin skin2, String name, int quantity, String itemText) {
        this.quantity = quantity;
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = ResourceLoader.getSampleFont("medium");
        this.itemImage = new Image();
        this.itemImage.setDrawable(skin2.getDrawable("type-logo-fire"));
        this.itemImage.setSize(skin2.getDrawable("type-logo-fire").getMinWidth(), skin2.getDrawable("type-logo-fire").getMinHeight());
        this.itemName = new Label(name, labelStyle);
        this.itemQuantity = new Label("X " + quantity, labelStyle);
        this.text = new Label(itemText, labelStyle);
        add(this.itemName).align(8).expand().padLeft(20.0f);
        add(this.itemImage).padRight(20.0f).size(skin2.getDrawable("type-logo-fire").getMinWidth(), skin2.getDrawable("type-logo-fire").getMinHeight());
        row();
        add(this.text).align(8).padLeft(20.0f);
        add(this.itemQuantity).align(16).padRight(20.0f).colspan(2);
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void addClickListener(final Table menuContainer, final Table itemContainer, final LocalBattleController localBattleController, final LocalBattleScreen screen) {
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.BattleItemTable.1
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                menuContainer.setVisible(false);
                itemContainer.setVisible(false);
                localBattleController.useItem(BattleItemTable.this.getId());
                screen.setPlaying(true);
                localBattleController.playRound();
                BattleItemTable.this.quantity--;
                BattleItemTable.this.itemQuantity.setText("X " + BattleItemTable.this.quantity);
                if (BattleItemTable.this.quantity < 1) {
                    BattleItemTable.this.remove();
                }
            }
        });
    }

    public void addClickListener(final Table menuContainer, final Table itemContainer, final OnlineBattleController localBattleController, final OnlineBattleScreen screen) {
        addListener(new ClickListener() { // from class: com.linkmon.view.screens.localbattle.BattleItemTable.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent event, float x, float y) {
                menuContainer.setVisible(false);
                itemContainer.setVisible(false);
                localBattleController.useItem(BattleItemTable.this.getId());
                screen.setPlaying(true);
                localBattleController.playRound();
                BattleItemTable.this.quantity--;
                BattleItemTable.this.itemQuantity.setText("X " + BattleItemTable.this.quantity);
                if (BattleItemTable.this.quantity < 1) {
                    BattleItemTable.this.remove();
                }
            }
        });
    }
}
