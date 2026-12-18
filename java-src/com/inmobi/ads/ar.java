package com.inmobi.ads;

import android.media.MediaPlayer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: NativeMediaPlayer.java */
/* JADX INFO: loaded from: classes.dex */
public final class ar extends MediaPlayer {
    private static final Object d = null;
    private static ar e;
    private static int f;
    int a = 0;
    int b = 0;
    private ar c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ar;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ar;-><clinit>()V");
            safedk_ar_clinit_10598e55c4d88ad49068d85c0cc12c0f();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ar;-><clinit>()V");
        }
    }

    static void safedk_ar_clinit_10598e55c4d88ad49068d85c0cc12c0f() {
        d = new Object();
        f = 0;
    }

    public static ar a() {
        synchronized (d) {
            if (e != null) {
                ar arVar = e;
                e = arVar.c;
                arVar.c = null;
                f--;
                return arVar;
            }
            return new ar();
        }
    }

    public final void b() {
        if (!(3 == this.a)) {
            synchronized (d) {
                if (f < 5) {
                    this.c = e;
                    e = this;
                    f++;
                }
            }
        }
    }
}
