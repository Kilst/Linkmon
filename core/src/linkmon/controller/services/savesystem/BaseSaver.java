package com.linkmon.controller.services.savesystem;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseSaver implements ISaveService {
    private ISaveEncryption encryptor;

    public BaseSaver(ISaveEncryption encryptor) {
        this.encryptor = encryptor;
    }

    public byte[] encryptSave(String fileData) {
        return this.encryptor.encrypt(fileData);
    }

    public byte[] decryptSave(byte[] fileData) {
        return this.encryptor.decrypt(fileData);
    }
}
