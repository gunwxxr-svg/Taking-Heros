package com.unity3d.ads.purchasing;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class PurchasingError {
    private static final /* synthetic */ PurchasingError[] $VALUES = null;
    public static final PurchasingError PURCHASE_INTERFACE_NULL = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/purchasing/PurchasingError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/purchasing/PurchasingError;-><clinit>()V");
        safedk_PurchasingError_clinit_d0909c46c1b74afda07b79714de1abeb();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/purchasing/PurchasingError;-><clinit>()V");
    }

    private PurchasingError(String str, int i) {
        super(str, i);
    }

    public static PurchasingError valueOf(String name) {
        return (PurchasingError) Enum.valueOf(PurchasingError.class, name);
    }

    public static PurchasingError[] values() {
        return (PurchasingError[]) $VALUES.clone();
    }

    static void safedk_PurchasingError_clinit_d0909c46c1b74afda07b79714de1abeb() {
        PURCHASE_INTERFACE_NULL = new PurchasingError("PURCHASE_INTERFACE_NULL", 0);
        $VALUES = new PurchasingError[]{PURCHASE_INTERFACE_NULL};
    }
}
