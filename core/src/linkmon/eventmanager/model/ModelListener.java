package com.linkmon.eventmanager.model;

import com.linkmon.eventmanager.GameListener;

/* JADX INFO: loaded from: classes.dex */
public interface ModelListener extends GameListener {
    void onNotify(ModelEvent modelEvent);
}
