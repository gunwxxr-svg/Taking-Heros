package com.mopub.mraid;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class PlacementType {
    private static final /* synthetic */ PlacementType[] $VALUES = null;
    public static final PlacementType INLINE = null;
    public static final PlacementType INTERSTITIAL = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/PlacementType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/PlacementType;-><clinit>()V");
        safedk_PlacementType_clinit_df7d80d48cc2aaacbd75a7c484756fda();
        startTimeStats.stopMeasure("Lcom/mopub/mraid/PlacementType;-><clinit>()V");
    }

    private PlacementType(String str, int i) {
        super(str, i);
    }

    public static PlacementType valueOf(String name) {
        return (PlacementType) Enum.valueOf(PlacementType.class, name);
    }

    public static PlacementType[] values() {
        return (PlacementType[]) $VALUES.clone();
    }

    static void safedk_PlacementType_clinit_df7d80d48cc2aaacbd75a7c484756fda() {
        INLINE = new PlacementType("INLINE", 0);
        INTERSTITIAL = new PlacementType("INTERSTITIAL", 1);
        $VALUES = new PlacementType[]{INLINE, INTERSTITIAL};
    }

    String toJavascriptString() {
        return toString().toLowerCase(Locale.US);
    }
}
