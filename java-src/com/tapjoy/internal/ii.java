package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ii {
    public static ii a;
    public String b;
    public Throwable c;
    private Object[] d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ii;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ii;-><clinit>()V");
            safedk_ii_clinit_37ad8e925a6e71600d3bb6e4e51243ed();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ii;-><clinit>()V");
        }
    }

    static void safedk_ii_clinit_37ad8e925a6e71600d3bb6e4e51243ed() {
        a = new ii(null);
    }

    public ii(String str) {
        this(str, null, null);
    }

    public ii(String str, Object[] objArr, Throwable th) {
        this.b = str;
        this.c = th;
        if (th == null) {
            this.d = objArr;
            return;
        }
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.d = objArr2;
    }
}
