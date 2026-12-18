package com.inmobi.ads;

import android.graphics.Movie;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeGifAsset.java */
/* JADX INFO: loaded from: classes.dex */
class am extends ag {
    private static final String A = null;

    @Nullable
    Movie z;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/am;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/am;-><clinit>()V");
            safedk_am_clinit_ace06ac5c019b0023325628ba94d8968();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/am;-><clinit>()V");
        }
    }

    static void safedk_am_clinit_ace06ac5c019b0023325628ba94d8968() {
        A = am.class.getSimpleName();
    }

    am(String str, String str2, ah ahVar, String str3, int i, JSONObject jSONObject) {
        this(str, str2, ahVar, str3, new LinkedList(), i, jSONObject);
    }

    am(String str, String str2, ah ahVar, String str3, List<NativeTracker> list, int i, JSONObject jSONObject) {
        super(str, str2, "GIF", ahVar, list);
        com.inmobi.ads.cache.d.a();
        com.inmobi.ads.cache.a aVarB = com.inmobi.ads.cache.d.b(str3);
        this.e = aVarB == null ? null : aVarB.e;
        if (aVarB != null) {
            try {
                File file = new File(aVarB.e);
                byte[] bArr = new byte[(int) inMobiFilesBridge.fileLength(file)];
                FileInputStream fileInputStreamFileInputStreamCtor = inMobiFilesBridge.fileInputStreamCtor(file);
                int iFileInputStreamRead = inMobiFilesBridge.fileInputStreamRead(fileInputStreamFileInputStreamCtor, bArr);
                fileInputStreamFileInputStreamCtor.close();
                this.z = Movie.decodeByteArray(bArr, 0, iFileInputStreamRead);
            } catch (Exception e) {
                new StringBuilder("Exception in decoding GIF : ").append(e.getMessage());
                this.z = null;
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
        }
        if (jSONObject != null) {
            this.i = i;
            this.f = jSONObject;
        }
    }
}
