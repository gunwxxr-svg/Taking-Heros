package com.moat.analytics.mobile.sma;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MoatAdEvent {
    public static final Double VOLUME_MUTED = null;
    public static final Double VOLUME_UNMUTED = null;
    static final Integer a = null;
    private static final Double f = null;
    Integer b;
    Double c;
    Double d;
    MoatAdEventType e;
    private final Long g;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/MoatAdEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatAdEvent;-><clinit>()V");
            safedk_MoatAdEvent_clinit_5c2c0b2aac2d7a553ce8360af6db92aa();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatAdEvent;-><clinit>()V");
        }
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType) {
        this(moatAdEventType, a, f);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num) {
        this(moatAdEventType, num, f);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num, Double d) {
        this.g = Long.valueOf(System.currentTimeMillis());
        this.e = moatAdEventType;
        this.c = d;
        this.b = num;
        this.d = Double.valueOf(s.a());
    }

    static void safedk_MoatAdEvent_clinit_5c2c0b2aac2d7a553ce8360af6db92aa() {
        a = Integer.MIN_VALUE;
        f = Double.valueOf(Double.NaN);
        VOLUME_MUTED = Double.valueOf(0.0d);
        VOLUME_UNMUTED = Double.valueOf(1.0d);
    }

    Map<String, Object> a() {
        HashMap map = new HashMap();
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_AD_VOLUME, this.c);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_PLAY_HEAD, this.b);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_TS, this.g);
        map.put("type", this.e.toString());
        map.put(Constants.RequestParameters.DEVICE_VOLUME, this.d);
        return map;
    }
}
