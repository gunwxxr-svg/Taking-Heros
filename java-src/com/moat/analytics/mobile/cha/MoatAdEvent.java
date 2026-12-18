package com.moat.analytics.mobile.cha;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MoatAdEvent {
    public static final Double VOLUME_MUTED = null;
    public static final Double VOLUME_UNMUTED = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static final Integer f3 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final Double f4 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Long f5;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Double f6;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    Integer f7;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    MoatAdEventType f8;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private final Double f9;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/MoatAdEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatAdEvent;-><clinit>()V");
            safedk_MoatAdEvent_clinit_932b668f18161ddfa02575e7fd1fc107();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatAdEvent;-><clinit>()V");
        }
    }

    static void safedk_MoatAdEvent_clinit_932b668f18161ddfa02575e7fd1fc107() {
        f3 = Integer.MIN_VALUE;
        f4 = Double.valueOf(Double.NaN);
        VOLUME_MUTED = Double.valueOf(0.0d);
        VOLUME_UNMUTED = Double.valueOf(1.0d);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num, Double d) {
        this.f5 = Long.valueOf(System.currentTimeMillis());
        this.f8 = moatAdEventType;
        this.f6 = d;
        this.f7 = num;
        this.f9 = Double.valueOf(r.m174());
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num) {
        this(moatAdEventType, num, f4);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType) {
        this(moatAdEventType, f3, f4);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final Map<String, Object> m27() {
        HashMap map = new HashMap();
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_AD_VOLUME, this.f6);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_PLAY_HEAD, this.f7);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_TS, this.f5);
        map.put("type", this.f8.toString());
        map.put(Constants.RequestParameters.DEVICE_VOLUME, this.f9);
        return map;
    }
}
