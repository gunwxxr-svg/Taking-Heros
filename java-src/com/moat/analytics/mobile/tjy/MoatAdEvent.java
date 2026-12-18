package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MoatAdEvent {
    public static final String EVENT_AD_VOLUME = "adVolume";
    public static final String EVENT_PLAY_HEAD = "playhead";
    public static final String EVENT_TS = "aTimeStamp";
    public static final String EVENT_TYPE = "type";
    public static final Integer TIME_UNAVAILABLE = null;
    public static final Double VOLUME_UNAVAILABLE = null;
    private Long a;
    public Integer adPlayhead;
    public Double adVolume;
    public MoatAdEventType eventType;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/MoatAdEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEvent;-><clinit>()V");
            safedk_MoatAdEvent_clinit_08cbbc2eb9a5a58e504ea77ef0927371();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEvent;-><clinit>()V");
        }
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType) {
        this(moatAdEventType, TIME_UNAVAILABLE, VOLUME_UNAVAILABLE);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num) {
        this(moatAdEventType, num, VOLUME_UNAVAILABLE);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num, Double d) {
        this.a = Long.valueOf(System.currentTimeMillis());
        this.eventType = moatAdEventType;
        this.adVolume = d;
        this.adPlayhead = num;
    }

    static void safedk_MoatAdEvent_clinit_08cbbc2eb9a5a58e504ea77ef0927371() {
        TIME_UNAVAILABLE = Integer.MIN_VALUE;
        VOLUME_UNAVAILABLE = Double.valueOf(Double.NaN);
    }

    public long getTimeStamp() {
        return this.a.longValue();
    }

    public Map toMap() {
        HashMap map = new HashMap();
        map.put(EVENT_AD_VOLUME, this.adVolume);
        map.put(EVENT_PLAY_HEAD, this.adPlayhead);
        map.put(EVENT_TS, this.a);
        map.put("type", this.eventType.toString());
        return map;
    }
}
