package com.unity3d.ads.adunit;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class AdUnitError {
    private static final /* synthetic */ AdUnitError[] $VALUES = null;
    public static final AdUnitError ACTIVITY_ID = null;
    public static final AdUnitError ADUNIT_NULL = null;
    public static final AdUnitError CORRUPTED_KEYEVENTLIST = null;
    public static final AdUnitError CORRUPTED_VIEWLIST = null;
    public static final AdUnitError GENERIC = null;
    public static final AdUnitError LAYOUT_NULL = null;
    public static final AdUnitError MAX_MOTION_EVENT_COUNT_REACHED = null;
    public static final AdUnitError ORIENTATION = null;
    public static final AdUnitError SCREENVISIBILITY = null;
    public static final AdUnitError SYSTEM_UI_VISIBILITY = null;
    public static final AdUnitError UNKNOWN_VIEW = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitError;-><clinit>()V");
        safedk_AdUnitError_clinit_a881b4833a7c38c406dfe6b3830477f0();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitError;-><clinit>()V");
    }

    private AdUnitError(String str, int i) {
        super(str, i);
    }

    public static AdUnitError valueOf(String name) {
        return (AdUnitError) Enum.valueOf(AdUnitError.class, name);
    }

    public static AdUnitError[] values() {
        return (AdUnitError[]) $VALUES.clone();
    }

    static void safedk_AdUnitError_clinit_a881b4833a7c38c406dfe6b3830477f0() {
        ADUNIT_NULL = new AdUnitError("ADUNIT_NULL", 0);
        ACTIVITY_ID = new AdUnitError("ACTIVITY_ID", 1);
        GENERIC = new AdUnitError("GENERIC", 2);
        ORIENTATION = new AdUnitError("ORIENTATION", 3);
        SCREENVISIBILITY = new AdUnitError("SCREENVISIBILITY", 4);
        CORRUPTED_VIEWLIST = new AdUnitError("CORRUPTED_VIEWLIST", 5);
        CORRUPTED_KEYEVENTLIST = new AdUnitError("CORRUPTED_KEYEVENTLIST", 6);
        SYSTEM_UI_VISIBILITY = new AdUnitError("SYSTEM_UI_VISIBILITY", 7);
        UNKNOWN_VIEW = new AdUnitError("UNKNOWN_VIEW", 8);
        LAYOUT_NULL = new AdUnitError("LAYOUT_NULL", 9);
        MAX_MOTION_EVENT_COUNT_REACHED = new AdUnitError("MAX_MOTION_EVENT_COUNT_REACHED", 10);
        $VALUES = new AdUnitError[]{ADUNIT_NULL, ACTIVITY_ID, GENERIC, ORIENTATION, SCREENVISIBILITY, CORRUPTED_VIEWLIST, CORRUPTED_KEYEVENTLIST, SYSTEM_UI_VISIBILITY, UNKNOWN_VIEW, LAYOUT_NULL, MAX_MOTION_EVENT_COUNT_REACHED};
    }
}
