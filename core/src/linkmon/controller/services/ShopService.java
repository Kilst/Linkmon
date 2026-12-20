package com.linkmon.controller.services;

import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.model.Player;
import com.linkmon.model.Shop;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.items.components.ItemComponent;
import com.linkmon.view.screens.interfaces.IShop;

/* JADX INFO: loaded from: classes.dex */
public class ShopService implements ScreenListener {
    private Player player;
    private Shop shop;

    public ShopService(Shop shop, Player player) {
        this.shop = shop;
        this.player = player;
    }

    private void getShopItems(IShop window, int type) {
        int quantity = 0;
        for (GameObject itemObject : this.shop.getItems()) {
            ItemComponent item = (ItemComponent) itemObject.getExtraComponents();
            for (GameObject playerItem : this.player.getItems()) {
                if (playerItem.getId() == itemObject.getId()) {
                    quantity = ((ItemComponent) playerItem.getExtraComponents()).getQuantity();
                    break;
                }
                quantity = 0;
            }
            if (type == 0) {
                window.addShopItem(itemObject.getId(), itemObject.getName(), quantity, item.getPrice(), item.getType(), item.getItemText());
            }
        }
    }

    @Override // com.linkmon.eventmanager.screen.ScreenListener
    public boolean onNotify(ScreenEvent event) {
        switch (event.eventId) {
            case 4:
                getShopItems((IShop) event.screen, event.value);
            default:
                return false;
        }
    }
}
