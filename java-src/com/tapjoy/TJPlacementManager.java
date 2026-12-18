package com.tapjoy;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.be;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.fx;
import com.tapjoy.internal.gg;

/* JADX INFO: loaded from: classes2.dex */
public class TJPlacementManager {
    private static final be a = null;
    private static int b;
    private static int c;
    private static int d;
    private static int e;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJPlacementManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJPlacementManager;-><clinit>()V");
            safedk_TJPlacementManager_clinit_b8525e49cc64b9014bef81187c8bd133();
            startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacementManager;-><clinit>()V");
        }
    }

    static void safedk_TJPlacementManager_clinit_b8525e49cc64b9014bef81187c8bd133() {
        a = be.a();
        b = 0;
        c = 0;
        d = 3;
        e = 3;
    }

    public static TJPlacement createPlacement(Context context, String placementName, boolean initiatedBySdk, TJPlacementListener listener) {
        TJCorePlacement tJCorePlacementA = a(placementName, (String) null, (String) null, initiatedBySdk);
        tJCorePlacementA.j = initiatedBySdk;
        tJCorePlacementA.c.setPlacementType("sdk");
        tJCorePlacementA.setContext(context);
        return new TJPlacement(tJCorePlacementA, listener);
    }

    public static TJPlacement a(String str, String str2, String str3, TJPlacementListener tJPlacementListener) {
        TJPlacement tJPlacement;
        synchronized (a) {
            tJPlacement = new TJPlacement(a(str, str2, str3, false), tJPlacementListener);
        }
        return tJPlacement;
    }

    static TJCorePlacement a(String str) {
        TJCorePlacement tJCorePlacement;
        synchronized (a) {
            tJCorePlacement = (TJCorePlacement) a.get(str);
        }
        return tJCorePlacement;
    }

    public static void setCachedPlacementLimit(int limit) {
        d = limit;
    }

    public static void setPreRenderedPlacementLimit(int limit) {
        e = limit;
    }

    public static int getCachedPlacementLimit() {
        return d;
    }

    public static int getPreRenderedPlacementLimit() {
        return e;
    }

    public static int getCachedPlacementCount() {
        return b;
    }

    public static int getPreRenderedPlacementCount() {
        return c;
    }

    public static boolean canCachePlacement() {
        return getCachedPlacementCount() < getCachedPlacementLimit();
    }

    public static boolean canPreRenderPlacement() {
        return getPreRenderedPlacementCount() < getPreRenderedPlacementLimit();
    }

    public static void incrementPlacementCacheCount() {
        int i = b + 1;
        b = i;
        if (i > d) {
            b = d;
        }
        printPlacementCacheInformation();
    }

    public static void decrementPlacementCacheCount() {
        int i = b - 1;
        b = i;
        if (i < 0) {
            b = 0;
        }
        printPlacementCacheInformation();
    }

    public static void incrementPlacementPreRenderCount() {
        int i = c + 1;
        c = i;
        if (i > e) {
            c = e;
        }
    }

    public static void decrementPlacementPreRenderCount() {
        int i = c - 1;
        c = i;
        if (i < 0) {
            c = 0;
        }
    }

    public static void printPlacementCacheInformation() {
        TapjoyLog.i("TJPlacementManager", "Space available in placement cache: " + b + " out of " + d);
    }

    public static void printPlacementPreRenderInformation() {
        TapjoyLog.i("TJPlacementManager", "Space available for placement pre-render: " + c + " out of " + e);
    }

    public static void dismissContentShowing(boolean dismissAd) {
        if (dismissAd) {
            TJAdUnitActivity.a();
        }
        gg.a();
        fx.a();
    }

    static TJCorePlacement a(String str, String str2, String str3, boolean z) {
        TJCorePlacement tJCorePlacementA;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "!SYSTEM!" : "");
        sb.append(!ct.c(str) ? str : "");
        if (ct.c(str2)) {
            str2 = "";
        }
        sb.append(str2);
        if (ct.c(str3)) {
            str3 = "";
        }
        sb.append(str3);
        String string = sb.toString();
        TapjoyLog.d("TJPlacementManager", "TJCorePlacement key=" + string);
        synchronized (a) {
            tJCorePlacementA = a(string);
            if (tJCorePlacementA == null) {
                tJCorePlacementA = new TJCorePlacement(str, string);
                a.put(string, tJCorePlacementA);
                TapjoyLog.d("TJPlacementManager", "Created TJCorePlacement with GUID: " + tJCorePlacementA.d);
            }
        }
        return tJCorePlacementA;
    }
}
