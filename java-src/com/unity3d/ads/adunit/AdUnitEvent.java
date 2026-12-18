package com.unity3d.ads.adunit;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class AdUnitEvent {
    private static final /* synthetic */ AdUnitEvent[] $VALUES = null;
    public static final AdUnitEvent KEY_DOWN = null;
    public static final AdUnitEvent ON_CREATE = null;
    public static final AdUnitEvent ON_DESTROY = null;
    public static final AdUnitEvent ON_FOCUS_GAINED = null;
    public static final AdUnitEvent ON_FOCUS_LOST = null;
    public static final AdUnitEvent ON_PAUSE = null;
    public static final AdUnitEvent ON_RESTORE = null;
    public static final AdUnitEvent ON_RESUME = null;
    public static final AdUnitEvent ON_START = null;
    public static final AdUnitEvent ON_STOP = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitEvent;-><clinit>()V");
        safedk_AdUnitEvent_clinit_f17f37a9ace118c91bc8b86dc093eed2();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitEvent;-><clinit>()V");
    }

    private AdUnitEvent(String str, int i) {
        super(str, i);
    }

    public static AdUnitEvent valueOf(String name) {
        return (AdUnitEvent) Enum.valueOf(AdUnitEvent.class, name);
    }

    public static AdUnitEvent[] values() {
        return (AdUnitEvent[]) $VALUES.clone();
    }

    static void safedk_AdUnitEvent_clinit_f17f37a9ace118c91bc8b86dc093eed2() {
        ON_START = new AdUnitEvent("ON_START", 0);
        ON_CREATE = new AdUnitEvent("ON_CREATE", 1);
        ON_RESUME = new AdUnitEvent("ON_RESUME", 2);
        ON_DESTROY = new AdUnitEvent("ON_DESTROY", 3);
        ON_PAUSE = new AdUnitEvent("ON_PAUSE", 4);
        KEY_DOWN = new AdUnitEvent("KEY_DOWN", 5);
        ON_RESTORE = new AdUnitEvent("ON_RESTORE", 6);
        ON_STOP = new AdUnitEvent("ON_STOP", 7);
        ON_FOCUS_GAINED = new AdUnitEvent("ON_FOCUS_GAINED", 8);
        ON_FOCUS_LOST = new AdUnitEvent("ON_FOCUS_LOST", 9);
        $VALUES = new AdUnitEvent[]{ON_START, ON_CREATE, ON_RESUME, ON_DESTROY, ON_PAUSE, KEY_DOWN, ON_RESTORE, ON_STOP, ON_FOCUS_GAINED, ON_FOCUS_LOST};
    }
}
