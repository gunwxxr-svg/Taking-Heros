package com.ironsource.mediationsdk.model;

import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class PlacementCappingType {
    private static final /* synthetic */ PlacementCappingType[] $VALUES = null;
    public static final PlacementCappingType PER_DAY = null;
    public static final PlacementCappingType PER_HOUR = null;
    public String value;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/model/PlacementCappingType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/model/PlacementCappingType;-><clinit>()V");
        safedk_PlacementCappingType_clinit_a0adef9866cef053d0df807094d8bb1b();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/model/PlacementCappingType;-><clinit>()V");
    }

    public static PlacementCappingType valueOf(String name) {
        return (PlacementCappingType) Enum.valueOf(PlacementCappingType.class, name);
    }

    public static PlacementCappingType[] values() {
        return (PlacementCappingType[]) $VALUES.clone();
    }

    static void safedk_PlacementCappingType_clinit_a0adef9866cef053d0df807094d8bb1b() {
        PER_DAY = new PlacementCappingType("PER_DAY", 0, "d");
        PER_HOUR = new PlacementCappingType("PER_HOUR", 1, i.HEIGHT);
        $VALUES = new PlacementCappingType[]{PER_DAY, PER_HOUR};
    }

    private PlacementCappingType(String str, int i, String value) {
        super(str, i);
        this.value = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
