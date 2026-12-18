package com.appnext.base.b;

import android.text.TextUtils;
import android.util.Base64;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.zip.CRC32;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private static final String TAG = "Generator";
    private static final String gk = "fqJfdzGDvfwbedsKSUGty3VZ9taXxMVw";
    private static final h jW = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/h;-><clinit>()V");
            safedk_h_clinit_3b23e2559e4a76ce01d8b6f8decaddc8();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_3b23e2559e4a76ce01d8b6f8decaddc8() {
        jW = new h();
    }

    private h() {
        init();
    }

    public static h cD() {
        return jW;
    }

    private void init() {
    }

    public Long az(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            CRC32 crc32 = new CRC32();
            crc32.update(str.getBytes());
            return Long.valueOf(crc32.getValue());
        } catch (Throwable th) {
            return null;
        }
    }

    public String aA(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            CRC32 crc32 = new CRC32();
            crc32.update(str.getBytes());
            return Long.toHexString(crc32.getValue());
        } catch (Throwable th) {
            return null;
        }
    }

    public byte[] h(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return null;
            }
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, new SecretKeySpec(Base64.decode(str2, 2), "AES"), new IvParameterSpec(bArr));
            return a(bArr, cipher.doFinal(str.getBytes("UTF-8")));
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    public String aB(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, new SecretKeySpec(gk.getBytes(AudienceNetworkActivity.WEBVIEW_ENCODING), "AES"), new IvParameterSpec(bArr));
            return Base64.encodeToString(a(bArr, cipher.doFinal(str.getBytes(AudienceNetworkActivity.WEBVIEW_ENCODING))), 2);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    public String aC(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 0, 16);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrDecode, 16, bArrDecode.length);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(gk.getBytes(AudienceNetworkActivity.WEBVIEW_ENCODING), "AES"), new IvParameterSpec(bArrCopyOfRange));
            return new String(cipher.doFinal(bArrCopyOfRange2), AudienceNetworkActivity.WEBVIEW_ENCODING);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    private byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        int i = 0;
        while (i < bArr3.length) {
            bArr3[i] = i < bArr.length ? bArr[i] : bArr2[i - bArr.length];
            i++;
        }
        return bArr3;
    }

    public String aD(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            return a(messageDigest.digest());
        } catch (Throwable th) {
            return null;
        }
    }

    private String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append('0');
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }
}
