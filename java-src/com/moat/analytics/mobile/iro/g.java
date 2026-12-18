package com.moat.analytics.mobile.iro;

import android.support.annotation.CallSuper;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
abstract class g extends d {

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private int f308;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private double f309;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private int f310;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private int f311;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private int f312;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private int f313;

    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    abstract Integer mo281();

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    abstract Integer mo283();

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    abstract boolean mo284();

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    abstract boolean mo285();

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public static final int f315 = 0;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final int f316 = 0;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public static final int f317 = 0;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final int f318 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public static final int f319 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/g$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/g$a;-><clinit>()V");
                safedk_g$a_clinit_248a804ace1bae053d3c79994f349adc();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/g$a;-><clinit>()V");
            }
        }

        static void safedk_g$a_clinit_248a804ace1bae053d3c79994f349adc() {
            f317 = 1;
            f319 = 2;
            f315 = 3;
            f316 = 4;
            f318 = 5;
            int[] iArr = {1, 2, 3, 4, 5};
        }
    }

    g(String str) {
        super(str);
        this.f308 = Integer.MIN_VALUE;
        this.f312 = Integer.MIN_VALUE;
        this.f310 = Integer.MIN_VALUE;
        this.f313 = 0;
        this.f311 = a.f317;
        this.f309 = Double.NaN;
    }

    @Override // com.moat.analytics.mobile.iro.d
    /* JADX INFO: renamed from: ˋ */
    public final boolean mo246(Map<String, String> map, View view) {
        try {
            boolean zMo246 = super.mo246(map, view);
            if (!zMo246) {
                return zMo246;
            }
            this.f271.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.iro.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (g.this.mo284() && !g.this.m248() && Boolean.valueOf(g.this.m282()).booleanValue()) {
                            g.this.f271.postDelayed(this, 200L);
                        } else {
                            g.this.m249();
                        }
                    } catch (Exception e) {
                        g.this.m249();
                        o.m337(e);
                    }
                }
            }, 200L);
            return zMo246;
        } catch (Exception e) {
            b.m225(3, "IntervalVideoTracker", this, "Problem with video loop");
            m239("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.iro.d, com.moat.analytics.mobile.iro.c
    public void stopTracking() {
        try {
            dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_COMPLETE));
            super.stopTracking();
        } catch (Exception e) {
            o.m337(e);
        }
    }

    @Override // com.moat.analytics.mobile.iro.d
    public void setPlayerVolume(Double d) {
        super.setPlayerVolume(d);
        this.f309 = m250().doubleValue();
    }

    @Override // com.moat.analytics.mobile.iro.d
    /* JADX INFO: renamed from: ˋ */
    final JSONObject mo245(MoatAdEvent moatAdEvent) {
        Integer numValueOf;
        if (!moatAdEvent.f232.equals(MoatAdEvent.f229)) {
            numValueOf = moatAdEvent.f232;
        } else {
            try {
                numValueOf = mo283();
            } catch (Exception e) {
                numValueOf = Integer.valueOf(this.f310);
            }
            moatAdEvent.f232 = numValueOf;
        }
        if (moatAdEvent.f232.intValue() < 0 || (moatAdEvent.f232.intValue() == 0 && moatAdEvent.f234 == MoatAdEventType.AD_EVT_COMPLETE && this.f310 > 0)) {
            numValueOf = Integer.valueOf(this.f310);
            moatAdEvent.f232 = numValueOf;
        }
        if (moatAdEvent.f234 == MoatAdEventType.AD_EVT_COMPLETE) {
            if (numValueOf.intValue() == Integer.MIN_VALUE || this.f312 == Integer.MIN_VALUE || !m242(numValueOf, Integer.valueOf(this.f312))) {
                this.f311 = a.f316;
                moatAdEvent.f234 = MoatAdEventType.AD_EVT_STOPPED;
            } else {
                this.f311 = a.f318;
            }
        }
        return super.mo245(moatAdEvent);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    @CallSuper
    /* JADX INFO: renamed from: ʼॱ, reason: contains not printable characters */
    final boolean m282() throws o {
        MoatAdEventType moatAdEventType;
        if (!mo284() || m248()) {
            return false;
        }
        try {
            int iIntValue = mo283().intValue();
            if (this.f310 >= 0 && iIntValue < 0) {
                return false;
            }
            this.f310 = iIntValue;
            if (iIntValue == 0) {
                return true;
            }
            int iIntValue2 = mo281().intValue();
            boolean zMo285 = mo285();
            double d = ((double) iIntValue2) / 4.0d;
            double dDoubleValue = m250().doubleValue();
            if (iIntValue > this.f308) {
                this.f308 = iIntValue;
            }
            if (this.f312 == Integer.MIN_VALUE) {
                this.f312 = iIntValue2;
            }
            if (zMo285) {
                if (this.f311 == a.f317) {
                    moatAdEventType = MoatAdEventType.AD_EVT_START;
                    this.f311 = a.f315;
                } else if (this.f311 == a.f319) {
                    moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
                    this.f311 = a.f315;
                } else {
                    int iFloor = ((int) Math.floor(((double) iIntValue) / d)) - 1;
                    if (iFloor < 0 || iFloor >= 3) {
                        moatAdEventType = null;
                    } else {
                        moatAdEventType = f268[iFloor];
                        if (this.f269.containsKey(moatAdEventType)) {
                            moatAdEventType = null;
                        } else {
                            this.f269.put(moatAdEventType, 1);
                        }
                    }
                }
            } else if (this.f311 == a.f319) {
                moatAdEventType = null;
            } else {
                moatAdEventType = MoatAdEventType.AD_EVT_PAUSED;
                this.f311 = a.f319;
            }
            boolean z = moatAdEventType != null;
            if (!z && !Double.isNaN(this.f309) && Math.abs(this.f309 - dDoubleValue) > 0.05d) {
                moatAdEventType = MoatAdEventType.AD_EVT_VOLUME_CHANGE;
                z = true;
            }
            if (z) {
                dispatchEvent(new MoatAdEvent(moatAdEventType, Integer.valueOf(iIntValue), m247()));
            }
            this.f309 = dDoubleValue;
            this.f313 = 0;
            return true;
        } catch (Exception e) {
            int i = this.f313;
            this.f313 = i + 1;
            return i < 5;
        }
    }
}
