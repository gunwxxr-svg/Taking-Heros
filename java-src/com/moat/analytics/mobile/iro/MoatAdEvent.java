package com.moat.analytics.mobile.iro;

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
    private static final Double f228 = null;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static final Integer f229 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Long f230;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Double f231;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Integer f232;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    Double f233;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    MoatAdEventType f234;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/MoatAdEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/MoatAdEvent;-><clinit>()V");
            safedk_MoatAdEvent_clinit_95dc6ea6df67fb34f440c3d97062efd4();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/MoatAdEvent;-><clinit>()V");
        }
    }

    static void safedk_MoatAdEvent_clinit_95dc6ea6df67fb34f440c3d97062efd4() {
        f229 = Integer.MIN_VALUE;
        f228 = Double.valueOf(Double.NaN);
        VOLUME_MUTED = Double.valueOf(0.0d);
        VOLUME_UNMUTED = Double.valueOf(1.0d);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num, Double d) {
        this.f230 = Long.valueOf(System.currentTimeMillis());
        this.f234 = moatAdEventType;
        this.f233 = d;
        this.f232 = num;
        this.f231 = Double.valueOf(p.m348());
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType, Integer num) {
        this(moatAdEventType, num, f228);
    }

    public MoatAdEvent(MoatAdEventType moatAdEventType) {
        this(moatAdEventType, f229, f228);
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final Map<String, Object> m210() {
        HashMap map = new HashMap();
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_AD_VOLUME, this.f233);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_PLAY_HEAD, this.f232);
        map.put(com.moat.analytics.mobile.tjy.MoatAdEvent.EVENT_TS, this.f230);
        map.put("type", this.f234.toString());
        map.put(Constants.RequestParameters.DEVICE_VOLUME, this.f231);
        return map;
    }
}
