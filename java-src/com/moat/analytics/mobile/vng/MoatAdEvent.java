package com.moat.analytics.mobile.vng;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MoatAdEvent {
    public static final Double VOLUME_MUTED = null;
    public static final Double VOLUME_UNMUTED = null;
    static final Integer a = null;
    private static final Double e = null;
    Integer b;
    Double c;
    MoatAdEventType d;
    private final Long f;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/MoatAdEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEvent;-><clinit>()V");
            safedk_MoatAdEvent_clinit_4ae23efc5b14f4142032db28a6fb57c5();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEvent;-><clinit>()V");
        }
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType) {
        this(moatAdEventType, a, e);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num) {
        this(moatAdEventType, num, e);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num, Double d) {
        this.f = Long.valueOf(System.currentTimeMillis());
        this.d = moatAdEventType;
        this.c = d;
        this.b = num;
    }

    static void safedk_MoatAdEvent_clinit_4ae23efc5b14f4142032db28a6fb57c5() {
        a = Integer.MIN_VALUE;
        e = Double.valueOf(Double.NaN);
        VOLUME_MUTED = Double.valueOf(0.0d);
        VOLUME_UNMUTED = Double.valueOf(1.0d);
    }

    Map<String, Object> a() {
        HashMap map = new HashMap();
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_AD_VOLUME, this.c);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_PLAY_HEAD, this.b);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_TS, this.f);
        map.put("type", this.d.toString());
        return map;
    }
}
