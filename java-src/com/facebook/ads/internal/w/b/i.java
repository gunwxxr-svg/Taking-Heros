package com.facebook.ads.internal.w.b;

import android.support.annotation.Nullable;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    @Nullable
    public static String a(File file) throws Exception {
        int i;
        try {
            FileInputStream fileInputStreamFileInputStreamCtor = FacebookAudienceNetworkFilesBridge.fileInputStreamCtor(file);
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
                    byte[] bArr = new byte[1024];
                    do {
                        i = fileInputStreamFileInputStreamCtor.read(bArr);
                        if (i > 0) {
                            messageDigest.update(bArr, 0, i);
                        }
                    } while (i != -1);
                    String strB = b(messageDigest.digest());
                    try {
                        fileInputStreamFileInputStreamCtor.close();
                    } catch (IOException e) {
                    }
                    return strB;
                } catch (Throwable th) {
                    try {
                        fileInputStreamFileInputStreamCtor.close();
                    } catch (IOException e2) {
                    }
                    throw th;
                }
            } catch (IOException e3) {
                throw new Exception("IO exception.");
            } catch (NoSuchAlgorithmException e4) {
                throw new Exception("No such algorithm.");
            }
        } catch (FileNotFoundException e5) {
            throw new Exception("File not found or not accessible.");
        }
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            int i = 0;
            int i2 = (b >>> 4) & 15;
            while (true) {
                sb.append((i2 < 0 || i2 > 9) ? (char) ((i2 - 10) + 97) : (char) (i2 + 48));
                i2 = b & 15;
                int i3 = i + 1;
                if (i >= 1) {
                    break;
                }
                i = i3;
            }
        }
        return sb.toString();
    }

    private static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
        }
        return sb.toString();
    }
}
