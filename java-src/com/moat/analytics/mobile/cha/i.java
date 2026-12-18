package com.moat.analytics.mobile.cha;

import android.support.annotation.CallSuper;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class i extends b {

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private int f86;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private int f87;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private int f88;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private double f89;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private int f90;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private int f91;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    abstract boolean mo93();

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    abstract Integer mo94();

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    abstract boolean mo95();

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    abstract Integer mo96();

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes5.dex */
    static final class c {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public static final int f93 = 0;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final int f94 = 0;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public static final int f95 = 0;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final int f96 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public static final int f97 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/i$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/i$c;-><clinit>()V");
                safedk_i$c_clinit_5ddc046a44d996a1b6833eb4409906b8();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/i$c;-><clinit>()V");
            }
        }

        static void safedk_i$c_clinit_5ddc046a44d996a1b6833eb4409906b8() {
            f96 = 1;
            f93 = 2;
            f95 = 3;
            f94 = 4;
            f97 = 5;
            int[] iArr = {1, 2, 3, 4, 5};
        }
    }

    i(String str) {
        super(str);
        this.f90 = Integer.MIN_VALUE;
        this.f88 = Integer.MIN_VALUE;
        this.f87 = Integer.MIN_VALUE;
        this.f91 = 0;
        this.f86 = c.f96;
        this.f89 = Double.NaN;
    }

    @Override // com.moat.analytics.mobile.cha.b
    /* JADX INFO: renamed from: ॱ */
    public final boolean mo48(Map<String, String> map, View view) {
        try {
            boolean zMo48 = super.mo48(map, view);
            if (!zMo48) {
                return zMo48;
            }
            this.f35.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.cha.i.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (i.this.mo93() && !i.this.m44() && Boolean.valueOf(i.this.m92()).booleanValue()) {
                            i.this.f35.postDelayed(this, 200L);
                        } else {
                            i.this.m47();
                        }
                    } catch (Exception e) {
                        i.this.m47();
                        o.m153(e);
                    }
                }
            }, 200L);
            return zMo48;
        } catch (Exception e) {
            a.m33(3, "IntervalVideoTracker", this, "Problem with video loop");
            m67("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.cha.b, com.moat.analytics.mobile.cha.d
    public void stopTracking() {
        try {
            dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_COMPLETE));
            super.stopTracking();
        } catch (Exception e) {
            o.m153(e);
        }
    }

    @Override // com.moat.analytics.mobile.cha.b
    public void setPlayerVolume(Double d) {
        super.setPlayerVolume(d);
        this.f89 = m42().doubleValue();
    }

    @Override // com.moat.analytics.mobile.cha.b
    /* JADX INFO: renamed from: ˎ */
    final JSONObject mo45(MoatAdEvent moatAdEvent) {
        Integer numValueOf;
        if (!moatAdEvent.f7.equals(MoatAdEvent.f3)) {
            numValueOf = moatAdEvent.f7;
        } else {
            try {
                numValueOf = mo94();
            } catch (Exception e) {
                numValueOf = Integer.valueOf(this.f87);
            }
            moatAdEvent.f7 = numValueOf;
        }
        if (moatAdEvent.f7.intValue() < 0 || (moatAdEvent.f7.intValue() == 0 && moatAdEvent.f8 == MoatAdEventType.AD_EVT_COMPLETE && this.f87 > 0)) {
            numValueOf = Integer.valueOf(this.f87);
            moatAdEvent.f7 = numValueOf;
        }
        if (moatAdEvent.f8 == MoatAdEventType.AD_EVT_COMPLETE) {
            if (numValueOf.intValue() == Integer.MIN_VALUE || this.f88 == Integer.MIN_VALUE || !m40(numValueOf, Integer.valueOf(this.f88))) {
                this.f86 = c.f94;
                moatAdEvent.f8 = MoatAdEventType.AD_EVT_STOPPED;
            } else {
                this.f86 = c.f97;
            }
        }
        return super.mo45(moatAdEvent);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    @CallSuper
    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    final boolean m92() throws o {
        MoatAdEventType moatAdEventType;
        if (!mo93() || m44()) {
            return false;
        }
        try {
            int iIntValue = mo94().intValue();
            if (this.f87 >= 0 && iIntValue < 0) {
                return false;
            }
            this.f87 = iIntValue;
            if (iIntValue == 0) {
                return true;
            }
            int iIntValue2 = mo96().intValue();
            boolean zMo95 = mo95();
            double d = ((double) iIntValue2) / 4.0d;
            double dDoubleValue = m42().doubleValue();
            if (iIntValue > this.f90) {
                this.f90 = iIntValue;
            }
            if (this.f88 == Integer.MIN_VALUE) {
                this.f88 = iIntValue2;
            }
            if (zMo95) {
                if (this.f86 == c.f96) {
                    moatAdEventType = MoatAdEventType.AD_EVT_START;
                    this.f86 = c.f95;
                } else if (this.f86 == c.f93) {
                    moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
                    this.f86 = c.f95;
                } else {
                    int iFloor = ((int) Math.floor(((double) iIntValue) / d)) - 1;
                    if (iFloor < 0 || iFloor >= 3) {
                        moatAdEventType = null;
                    } else {
                        moatAdEventType = f25[iFloor];
                        if (this.f26.containsKey(moatAdEventType)) {
                            moatAdEventType = null;
                        } else {
                            this.f26.put(moatAdEventType, 1);
                        }
                    }
                }
            } else if (this.f86 == c.f93) {
                moatAdEventType = null;
            } else {
                moatAdEventType = MoatAdEventType.AD_EVT_PAUSED;
                this.f86 = c.f93;
            }
            boolean z = moatAdEventType != null;
            if (!z && !Double.isNaN(this.f89) && Math.abs(this.f89 - dDoubleValue) > 0.05d) {
                moatAdEventType = MoatAdEventType.AD_EVT_VOLUME_CHANGE;
                z = true;
            }
            if (z) {
                dispatchEvent(new MoatAdEvent(moatAdEventType, Integer.valueOf(iIntValue), m49()));
            }
            this.f89 = dDoubleValue;
            this.f91 = 0;
            return true;
        } catch (Exception e) {
            int i = this.f91;
            this.f91 = i + 1;
            return i < 5;
        }
    }
}
