package com.tapjoy.internal;

import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class el {
    public static final el a = null;
    public final long b;
    public long c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/el;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/el;-><clinit>()V");
            safedk_el_clinit_88433e1b07f5023fc7817c34a22f6cff();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/el;-><clinit>()V");
        }
    }

    static void safedk_el_clinit_88433e1b07f5023fc7817c34a22f6cff() {
        a = new el(-1L);
    }

    public el(long j) {
        this.b = j;
        this.c = SystemClock.elapsedRealtime();
    }

    public el() {
        this.b = 3600000L;
        try {
            this.c = SystemClock.elapsedRealtime() - 3600000;
        } catch (NullPointerException e) {
            this.c = -1L;
        }
    }

    public final boolean a() {
        try {
            return SystemClock.elapsedRealtime() - this.c > this.b;
        } catch (NullPointerException e) {
            return true;
        }
    }

    public final boolean a(long j) {
        try {
            return (SystemClock.elapsedRealtime() - this.c) + j > this.b;
        } catch (NullPointerException e) {
            return true;
        }
    }
}
