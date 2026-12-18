package com.moat.analytics.mobile.sup;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MoatAdEvent {
    public static final Double VOLUME_MUTED = null;
    public static final Double VOLUME_UNMUTED = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final Double f447 = null;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static final Integer f448 = null;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Long f449;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Double f450;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Double f451;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    MoatAdEventType f452;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    Integer f453;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/MoatAdEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEvent;-><clinit>()V");
            safedk_MoatAdEvent_clinit_ba817310d33e9eb9511d581cf9fd9f4f();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEvent;-><clinit>()V");
        }
    }

    static void safedk_MoatAdEvent_clinit_ba817310d33e9eb9511d581cf9fd9f4f() {
        f448 = Integer.MIN_VALUE;
        f447 = Double.valueOf(Double.NaN);
        VOLUME_MUTED = Double.valueOf(0.0d);
        VOLUME_UNMUTED = Double.valueOf(1.0d);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num, Double d) {
        this.f449 = Long.valueOf(System.currentTimeMillis());
        this.f452 = moatAdEventType;
        this.f451 = d;
        this.f453 = num;
        this.f450 = Double.valueOf(s.m547());
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num) {
        this(moatAdEventType, num, f447);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType) {
        this(moatAdEventType, f448, f447);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Map<String, Object> m391() {
        HashMap map = new HashMap();
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_AD_VOLUME, this.f451);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_PLAY_HEAD, this.f453);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_TS, this.f449);
        map.put("type", this.f452.toString());
        map.put(Constants.RequestParameters.DEVICE_VOLUME, this.f450);
        return map;
    }
}
