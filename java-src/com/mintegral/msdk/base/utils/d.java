package com.mintegral.msdk.base.utils;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: CommonFileMD5.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    protected static char[] a;
    protected static MessageDigest b;
    private static String c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/d;-><clinit>()V");
            safedk_d_clinit_f73fd5f9400e8dd3be789c8c28dd65e4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_f73fd5f9400e8dd3be789c8c28dd65e4() {
        c = "CommonFileMD5";
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        b = null;
        try {
            b = MessageDigest.getInstance(CommonMD5.TAG);
        } catch (NoSuchAlgorithmException e) {
            System.err.println(d.class.getName() + "初始化失败，MessageDigest不支持MD5Util.");
            e.printStackTrace();
        }
    }

    public static String a(File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStreamFileInputStreamCtor = MintegralFilesBridge.fileInputStreamCtor(file);
            try {
                b.update(fileInputStreamFileInputStreamCtor.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, MintegralFilesBridge.fileLength(file)));
                byte[] bArrDigest = b.digest();
                String strA = a(bArrDigest, bArrDigest.length);
                fileInputStreamFileInputStreamCtor.close();
                return strA;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStreamFileInputStreamCtor;
                fileInputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String a(byte[] bArr, int i) {
        StringBuffer stringBuffer = new StringBuffer(i * 2);
        int i2 = i + 0;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b2 = bArr[i3];
            char c2 = a[(b2 & 240) >> 4];
            char c3 = a[b2 & 15];
            stringBuffer.append(c2);
            stringBuffer.append(c3);
        }
        return stringBuffer.toString();
    }
}
