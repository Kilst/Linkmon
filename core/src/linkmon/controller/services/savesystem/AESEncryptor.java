package com.linkmon.controller.services.savesystem;

import com.badlogic.gdx.Gdx;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class AESEncryptor implements ISaveEncryption {
    private final String key = "ab12cd36h97ytv22";

    @Override // com.linkmon.controller.services.savesystem.ISaveEncryption
    public byte[] encrypt(String data) {
        byte[] inputBytes = data.getBytes(StandardCharsets.UTF_8);
        return doCrypto(1, "ab12cd36h97ytv22", inputBytes);
    }

    @Override // com.linkmon.controller.services.savesystem.ISaveEncryption
    public byte[] decrypt(byte[] data) {
        return doCrypto(2, "ab12cd36h97ytv22", data);
    }

    private byte[] doCrypto(int encryptMode, String key, byte[] data) {
        byte[] outputBytes = null;
        Key secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (NoSuchPaddingException e2) {
            e2.printStackTrace();
        }
        try {
            cipher.init(encryptMode, secretKey);
        } catch (InvalidKeyException e3) {
            e3.printStackTrace();
        }
        Gdx.app.log("DOCRYPTO SAVE GAME", "INPUT LENGTH " + data.length);
        try {
            outputBytes = cipher.doFinal(data);
        } catch (BadPaddingException e4) {
            e4.printStackTrace();
        } catch (IllegalBlockSizeException e5) {
            e5.printStackTrace();
        }
        Gdx.app.log("DOCRYPTO SAVE GAME", "OUTPUT LENGTH " + outputBytes.length);
        return outputBytes;
    }
}
