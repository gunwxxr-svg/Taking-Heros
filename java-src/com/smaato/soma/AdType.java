package com.smaato.soma;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class AdType {
    private static final /* synthetic */ AdType[] $VALUES = null;
    public static final AdType ALL = null;

    @Deprecated
    public static final AdType IMAGE = null;

    @Deprecated
    public static final AdType MEDIATION = null;
    public static final AdType NATIVE = null;
    public static final AdType REWARDED = null;

    @Deprecated
    public static final AdType RICHMEDIA = null;
    public static final AdType VAST = null;
    public static final AdType VIDEO = null;
    private final String type;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/AdType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdType;-><clinit>()V");
        safedk_AdType_clinit_5c41d03a305ca72d091d39108d260750();
        startTimeStats.stopMeasure("Lcom/smaato/soma/AdType;-><clinit>()V");
    }

    public static AdType valueOf(String name) {
        return (AdType) Enum.valueOf(AdType.class, name);
    }

    public static AdType[] values() {
        return (AdType[]) $VALUES.clone();
    }

    static void safedk_AdType_clinit_5c41d03a305ca72d091d39108d260750() {
        ALL = new AdType(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 0, NetstatsParserPatterns.TYPE_BOTH_PATTERN);
        IMAGE = new AdType("IMAGE", 1, "IMG");
        VIDEO = new AdType("VIDEO", 2, "video");
        REWARDED = new AdType("REWARDED", 3, Values.VIDEO_TYPE_REWARDED);
        VAST = new AdType(bj.fE, 4, bj.fE);
        NATIVE = new AdType("NATIVE", 5, "NATIVE");
        MEDIATION = new AdType("MEDIATION", 6, "");
        RICHMEDIA = new AdType("RICHMEDIA", 7, "RICHMEDIA");
        $VALUES = new AdType[]{ALL, IMAGE, VIDEO, REWARDED, VAST, NATIVE, MEDIATION, RICHMEDIA};
    }

    private AdType(String str, int i, String type) {
        super(str, i);
        this.type = type;
    }

    public String getRequestString() {
        return (this == RICHMEDIA || this == IMAGE) ? ALL.type : this.type;
    }

    public boolean isVideo() {
        return this == VIDEO || this == REWARDED || this == VAST;
    }

    public static AdType getValueForString(String string) {
        for (int i = 0; i < values().length; i++) {
            AdType value = values()[i];
            if (value.type.equalsIgnoreCase(string)) {
                return value;
            }
        }
        return null;
    }
}
