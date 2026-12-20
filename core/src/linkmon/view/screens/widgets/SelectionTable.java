package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SelectionTable extends Table {
    private ISelectable selectedItem;
    private boolean updated = false;
    private List<ISelectable> items = new ArrayList();

    public ISelectable getSelectedItem() {
        return this.selectedItem;
    }

    public void setSelectedItem(ISelectable selectedItem) {
        Gdx.app.log("tableItems - Table", "UPDATED");
        for (ISelectable item : this.items) {
            item.setSelected(false);
        }
        if (selectedItem != null) {
            selectedItem.setSelected(true);
        }
        this.selectedItem = selectedItem;
        this.updated = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addItem(ISelectable iSelectable) {
        add((Table) iSelectable).expandX();
        row();
        this.items.add(iSelectable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addItem(ISelectable iSelectable, float pad) {
        add((Table) iSelectable).expandX().padBottom(pad);
        row();
        this.items.add(iSelectable);
    }

    public boolean isUpdated() {
        return this.updated;
    }

    public void setUpdated(boolean updated) {
        this.updated = updated;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table
    public void reset() {
        setSelectedItem(null);
        setUpdated(false);
        clear();
    }

    public void removeItem(SelectableItemButton item) {
        this.items.remove(item);
    }
}
