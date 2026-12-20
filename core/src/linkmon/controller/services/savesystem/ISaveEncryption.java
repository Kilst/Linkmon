package com.linkmon.controller.services.savesystem;

/* JADX INFO: loaded from: classes.dex */
public interface ISaveEncryption {
    byte[] decrypt(byte[] bArr);

    byte[] encrypt(String str);
}
