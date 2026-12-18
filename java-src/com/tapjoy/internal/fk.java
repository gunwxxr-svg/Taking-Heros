package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class fk {
    public static final fk a = null;
    public final long b;
    public final long c;
    public final double d;
    public long e;
    private final long f;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fk;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fk;-><clinit>()V");
            safedk_fk_clinit_8263bc5614bb6ccac209da19ce90c28d();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/fk;-><clinit>()V");
        }
    }

    static void safedk_fk_clinit_8263bc5614bb6ccac209da19ce90c28d() {
        a = new fk(0L, 0L, 0L, 0.0d);
    }

    public fk(long j, long j2, long j3, double d) {
        this.f = j;
        this.b = j2;
        this.c = j3;
        this.d = d;
        this.e = j;
    }

    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        fk fkVar = (fk) o;
        return this.f == fkVar.f && this.b == fkVar.b && this.c == fkVar.c && this.d == fkVar.d && this.e == fkVar.e;
    }
}
