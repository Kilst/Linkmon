package com.linkmon.model.items.components;

import com.linkmon.helpers.CompleteMessage;
import com.linkmon.model.World;
import com.linkmon.model.components.IExtraComponents;
import com.linkmon.model.gameobject.GameObject;
import com.linkmon.model.items.actions.IItemAction;

/* JADX INFO: loaded from: classes.dex */
public class ItemComponent implements IExtraComponents {
    private IItemAction action;
    private String itemText;
    private int price;
    private int quantity;
    private int type;

    public ItemComponent(IItemAction action, int quantity, int price, int type, String itemText) {
        this.action = action;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
        this.itemText = itemText;
    }

    @Override // com.linkmon.model.components.IExtraComponents
    public void update(GameObject object) {
    }

    public CompleteMessage use(GameObject item, GameObject linkmon, World world) {
        return this.action.use(item, linkmon, world);
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void add(int quantity) {
        this.quantity += quantity;
    }

    public void remove(int quantity) {
        this.quantity -= quantity;
        if (this.quantity < 1) {
            this.quantity = 0;
        }
    }

    public int getPrice() {
        return this.price;
    }

    public void setQuantity(int amount) {
        this.quantity = amount;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getItemText() {
        return this.itemText;
    }

    public void setItemText(String itemText) {
        this.itemText = itemText;
    }
}
