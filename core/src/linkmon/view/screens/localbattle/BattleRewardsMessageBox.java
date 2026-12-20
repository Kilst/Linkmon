package com.linkmon.view.screens.localbattle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.linkmon.controller.OnlineBattleController;
import com.linkmon.controller.PlayerController;
import com.linkmon.eventmanager.EventManager;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenEvents;
import com.linkmon.helpers.ResourceLoader;
import com.linkmon.view.screens.widgets.LocalMessageBox;

/* JADX INFO: loaded from: classes.dex */
public class BattleRewardsMessageBox {
    EventManager eManager;
    int gold;
    int itemAmount;
    int itemId;
    LocalMessageBox messageBox;

    public BattleRewardsMessageBox(Group ui, Skin skin, EventManager eManager2, OnlineBattleController onlineBattleController, PlayerController playerController) {
        this.itemId = 1;
        this.itemAmount = 1;
        this.gold = 1;
        this.eManager = eManager2;
        this.eManager.notify(new ScreenEvent(ScreenEvents.PLAY_DING));
        if (onlineBattleController.getWin()) {
            this.messageBox = new LocalMessageBox("Win!", "Rewards:", ui) { // from class: com.linkmon.view.screens.localbattle.BattleRewardsMessageBox.1
                @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                public void onOkay() {
                    Gdx.app.log("OnlineBattleScreen", "render: battleEnded   Swap Screen and Return to game");
                    BattleRewardsMessageBox.this.eManager.notify(new ScreenEvent(0, 3));
                    BattleRewardsMessageBox.this.eManager.notify(new ScreenEvent(47));
                }
            };
            this.itemId = 3;
            this.itemAmount = 5;
            this.gold = 100;
        } else {
            this.messageBox = new LocalMessageBox("Lose :(", "Rewards:", ui) { // from class: com.linkmon.view.screens.localbattle.BattleRewardsMessageBox.2
                @Override // com.linkmon.view.screens.widgets.LocalMessageBox
                public void onOkay() {
                    Gdx.app.log("OnlineBattleScreen", "render: battleEnded   Swap Screen and Return to game");
                    BattleRewardsMessageBox.this.eManager.notify(new ScreenEvent(0, 3));
                    BattleRewardsMessageBox.this.eManager.notify(new ScreenEvent(47));
                }
            };
            this.itemId = 3;
            this.itemAmount = 1;
            this.gold = 15;
        }
        Table messagetable = this.messageBox.getMessageTable();
        Label.LabelStyle style = new Label.LabelStyle();
        style.font = ResourceLoader.getLutFont("medium");
        Table goldTable = new Table();
        goldTable.add(new Image(skin.getDrawable("coins"))).expand();
        goldTable.add(new Label(": " + this.gold + "g", style)).expand();
        messagetable.row();
        Table itemTable = new Table();
        itemTable.add(new Image(ResourceLoader.getItemRegionFromId(this.itemId))).expand();
        itemTable.add(new Label(" x1", style)).expand();
        messagetable.row();
        messagetable.add(goldTable).expand();
        messagetable.row();
        messagetable.add(itemTable).expand();
        messagetable.row();
        playerController.addGold(this.gold);
        playerController.addItem(this.itemId, this.itemAmount);
    }
}
