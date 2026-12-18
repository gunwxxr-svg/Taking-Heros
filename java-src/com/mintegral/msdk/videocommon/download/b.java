package com.mintegral.msdk.videocommon.download;

import com.mintegral.msdk.MIntegralConstans;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: DownLoadH5SourceListener.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements g.b {
    private static String a;
    private ConcurrentMap<String, b> b;
    private j c;
    private g.c d;
    private String e;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/b;-><clinit>()V");
            safedk_b_clinit_52273062cac68ee5516b764b33a22e6d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_52273062cac68ee5516b764b33a22e6d() {
        a = "DownLoadH5SourceListener";
    }

    public b(ConcurrentMap<String, b> concurrentMap, j jVar, g.c cVar, String str) {
        this.b = concurrentMap;
        this.c = jVar;
        this.d = cVar;
        this.e = str;
    }

    public final void a(g.c cVar) {
        this.d = cVar;
    }

    @Override // com.mintegral.msdk.videocommon.download.g.b
    public final void a(byte[] bArr, String str) {
        String message = "";
        try {
            if (this.b == null) {
                if (this.d != null) {
                    this.d.a("mResDownloadingMap  is null", str);
                    return;
                }
                return;
            }
            if (this.b.containsKey(str)) {
                this.b.remove(str);
            }
            if (bArr != null && bArr.length > 0) {
                if (this.c.a(str, bArr)) {
                    if (this.d != null) {
                        this.d.a(str);
                        return;
                    }
                } else {
                    message = "data save failed";
                }
            } else {
                message = "response data is error";
            }
            if (this.d != null) {
                this.d.a(message, str);
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
            try {
                message = e.getMessage();
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c(a, th.getMessage(), th);
            }
        }
    }

    @Override // com.mintegral.msdk.videocommon.download.g.b
    public final void a(String str) {
        try {
            if (this.b == null) {
                if (this.d != null) {
                    this.d.a("mResDownloadingMap  is null", this.e);
                }
            } else {
                if (this.b.containsKey(this.e)) {
                    this.b.remove(this.e);
                }
                if (this.d != null) {
                    this.d.a(str, this.e);
                }
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
            try {
                str = e.getMessage();
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c(a, th.getMessage(), th);
            }
        }
    }
}
