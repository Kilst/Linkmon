package com.linkmon.eventmanager;

import com.linkmon.eventmanager.input.InputListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InputStack<object> {
    private List<InputListener> items = new ArrayList();

    public int size() {
        return this.items.size();
    }

    public void push(InputListener item) {
        this.items.add(item);
    }

    public InputListener pop() {
        if (this.items.size() <= 0) {
            return null;
        }
        InputListener temp = this.items.get(this.items.size() - 1);
        this.items.remove(this.items.size() - 1);
        return temp;
    }

    public InputListener search(InputListener search) {
        for (InputListener inputListener : this.items) {
        }
        return null;
    }

    public void remove(int index) {
        this.items.remove(index);
    }
}
