package com.nullx.app.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.nullx.app.NativeBridge;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class PulseCrypto {
    public static final String TAG = "NullCrypto";

    public static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("null_prefs", Context.MODE_PRIVATE);
    }

    public static void seedPrefs(Context c) {
        SharedPreferences sp = prefs(c);
        if (!sp.contains("key_part_b")) {
            sp.edit().putString("key_part_b", "Z9Y_B_4f8e").apply();
        }
    }

    public static byte[] deriveKey(Context c) throws Exception {
        String a = NativeBridge.keyPartA();
        String b = prefs(c).getString("key_part_b", "");
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        return md.digest((a + b).getBytes("UTF-8"));
    }

    public static String encrypt(Context c, String plain) throws Exception {
        byte[] key = deriveKey(c);
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        Cipher ci = Cipher.getInstance("AES/CBC/PKCS5Padding");
        ci.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"), new IvParameterSpec(iv));
        byte[] ct = ci.doFinal(plain.getBytes("UTF-8"));
        Log.d(TAG, "encrypt iv=" + toHex(iv));
        return Base64.encodeToString(ct, Base64.NO_WRAP);
    }

    private static String toHex(byte[] b) {
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x", x));
        return sb.toString();
    }
}
