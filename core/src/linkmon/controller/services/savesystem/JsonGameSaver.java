package com.linkmon.controller.services.savesystem;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.linkmon.model.Player;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class JsonGameSaver extends BaseSaver {
    @Override // com.linkmon.controller.services.savesystem.BaseSaver
    public /* bridge */ /* synthetic */ byte[] decryptSave(byte[] bArr) {
        return super.decryptSave(bArr);
    }

    @Override // com.linkmon.controller.services.savesystem.BaseSaver
    public /* bridge */ /* synthetic */ byte[] encryptSave(String str) {
        return super.encryptSave(str);
    }

    public JsonGameSaver(ISaveEncryption encryptor) {
        super(encryptor);
    }

    @Override // com.linkmon.controller.services.savesystem.ISaveService
    public void save(Player player) {
        GameSave save = new GameSave(player);
        new String();
        Json json = new Json();
        String jsonText = json.toJson(save);
        Gdx.app.log("SAVE GAME", jsonText);
        byte[] encryptedBytes = encryptSave(jsonText);
        FileHandle file = Gdx.files.local("playerSave.sav");
        file.writeBytes(encryptedBytes, false);
    }

    @Override // com.linkmon.controller.services.savesystem.ISaveService
    public void load(Player player) {
        FileHandle file = Gdx.files.local("playerSave.sav");
        byte[] decryptedBytes = decryptSave(file.readBytes());
        String saveString = new String(decryptedBytes, StandardCharsets.UTF_8);
        Gdx.app.log("LOAD GAME", saveString);
        Json json = new Json();
        GameSave save = (GameSave) json.fromJson(GameSave.class, saveString);
        save.getSavedPlayer(player);
    }
}
