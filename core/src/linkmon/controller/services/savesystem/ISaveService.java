package com.linkmon.controller.services.savesystem;

import com.linkmon.model.Player;

/* JADX INFO: loaded from: classes.dex */
public interface ISaveService {
    void load(Player player);

    void save(Player player);
}
