package com.adcolony.sdk;

import android.content.Context;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
class bd {
    private static final String a = "INSTALLATION";
    private static String b;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/bd;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/bd;-><clinit>()V");
            safedk_bd_clinit_0ad6f1944830b75132c1eb1d6c1ce4b4();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/bd;-><clinit>()V");
        }
    }

    bd() {
    }

    static void safedk_bd_clinit_0ad6f1944830b75132c1eb1d6c1ce4b4() {
        b = null;
    }

    public static synchronized String a(Context context) {
        if (b == null) {
            File file = new File(context.getFilesDir(), a);
            try {
                if (!AdColonyFilesBridge.fileExists(file)) {
                    b(file);
                }
                b = a(file);
            } catch (Exception e) {
                throw new bb(e.toString());
            }
        }
        return b;
    }

    private static String a(File file) throws IOException {
        RandomAccessFile randomAccessFileRandomAccessFileCtor = AdColonyFilesBridge.randomAccessFileCtor(file, CampaignEx.JSON_KEY_AD_R);
        byte[] bArr = new byte[(int) randomAccessFileRandomAccessFileCtor.length()];
        randomAccessFileRandomAccessFileCtor.readFully(bArr);
        randomAccessFileRandomAccessFileCtor.close();
        return new String(bArr);
    }

    private static void b(File file) throws IOException {
        FileOutputStream fileOutputStreamFileOutputStreamCtor = AdColonyFilesBridge.fileOutputStreamCtor(file);
        AdColonyFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, UUID.randomUUID().toString().getBytes());
        fileOutputStreamFileOutputStreamCtor.close();
    }
}
