package com.chartboost.sdk.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class bh {
    public static final BigInteger a = null;
    public static final BigInteger b = null;
    public static final BigInteger c = null;
    public static final BigInteger d = null;
    public static final BigInteger e = null;
    public static final BigInteger f = null;
    public static final BigInteger g = null;
    public static final BigInteger h = null;
    public static final File[] i = null;
    private static final Charset j = null;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bh;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bh;-><clinit>()V");
            safedk_bh_clinit_8fe883b800edfdb2af0b473577725688();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bh;-><clinit>()V");
        }
    }

    static void safedk_bh_clinit_8fe883b800edfdb2af0b473577725688() {
        a = BigInteger.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        b = a.multiply(a);
        c = a.multiply(b);
        d = a.multiply(c);
        e = a.multiply(d);
        f = a.multiply(e);
        g = BigInteger.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID).multiply(BigInteger.valueOf(1152921504606846976L));
        h = a.multiply(g);
        i = new File[0];
        j = Charset.forName("UTF-8");
    }

    public static FileInputStream a(File file) throws IOException {
        if (ChartboostFilesBridge.fileExists(file)) {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!ChartboostFilesBridge.fileCanRead(file)) {
                throw new IOException("File '" + file + "' cannot be read");
            }
            return ChartboostFilesBridge.fileInputStreamCtor(file);
        }
        throw new FileNotFoundException("File '" + file + "' does not exist");
    }

    public static byte[] b(File file) throws IOException {
        FileInputStream fileInputStreamA = null;
        try {
            fileInputStreamA = a(file);
            return bi.a(fileInputStreamA, ChartboostFilesBridge.fileLength(file));
        } finally {
            bi.a((InputStream) fileInputStreamA);
        }
    }
}
