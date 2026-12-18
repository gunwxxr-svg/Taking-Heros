package com.tapjoy.internal;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;

/* JADX INFO: loaded from: classes2.dex */
public final class eu {
    private static final fc a = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eu;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eu;-><clinit>()V");
            safedk_eu_clinit_899ad37d0812df91766ec94473ec948f();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/eu;-><clinit>()V");
        }
    }

    static void safedk_eu_clinit_899ad37d0812df91766ec94473ec948f() {
        a = new fc() { // from class: com.tapjoy.internal.eu.1
            @Override // com.tapjoy.internal.fc
            protected final /* bridge */ /* synthetic */ String a(Object obj) {
                return "InsufficientCurrency";
            }

            @Override // com.tapjoy.internal.fc
            protected final /* synthetic */ TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj) {
                return TJPlacementManager.createPlacement(context, "InsufficientCurrency", true, tJPlacementListener);
            }
        };
    }

    public static void a() {
        a.c(null);
    }
}
