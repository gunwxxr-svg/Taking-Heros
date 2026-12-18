package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Observable;

/* JADX INFO: loaded from: classes2.dex */
public final class ev {
    public static final a a = null;
    public static final a b = null;
    public static final a c = null;
    public static final a d = null;
    public static final a e = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ev;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ev;-><clinit>()V");
            safedk_ev_clinit_282f55806e8bd7a0766de4feddaaf40e();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ev;-><clinit>()V");
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class a extends Observable {
        @Override // java.util.Observable
        public final void notifyObservers() {
            setChanged();
            super.notifyObservers();
        }

        @Override // java.util.Observable
        public final void notifyObservers(Object data) {
            setChanged();
            super.notifyObservers(data);
        }
    }

    static void safedk_ev_clinit_282f55806e8bd7a0766de4feddaaf40e() {
        a = new a();
        b = new a();
        c = new a();
        d = new a();
        e = new a();
    }
}
