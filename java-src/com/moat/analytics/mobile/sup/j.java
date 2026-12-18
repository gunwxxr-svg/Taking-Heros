package com.moat.analytics.mobile.sup;

import android.support.annotation.CallSuper;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
abstract class j extends a {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private int f557;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private double f558;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private int f559;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private int f560;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private int f561;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private int f562;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    abstract boolean mo484();

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    abstract Integer mo485();

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    abstract boolean mo486();

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    abstract Integer mo487();

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    static final class b {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public static final int f564 = 0;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final int f565 = 0;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public static final int f566 = 0;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final int f567 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public static final int f568 = 0;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static final /* synthetic */ int[] f569 = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/j$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/j$b;-><clinit>()V");
                safedk_j$b_clinit_7443722fca76706ca89f388aad4754e4();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/j$b;-><clinit>()V");
            }
        }

        public static int[] values$378bf95e() {
            return (int[]) f569.clone();
        }

        static void safedk_j$b_clinit_7443722fca76706ca89f388aad4754e4() {
            f567 = 1;
            f565 = 2;
            f564 = 3;
            f566 = 4;
            f568 = 5;
            f569 = new int[]{1, 2, 3, 4, 5};
        }
    }

    j(String str) {
        super(str);
        this.f557 = Integer.MIN_VALUE;
        this.f559 = Integer.MIN_VALUE;
        this.f560 = Integer.MIN_VALUE;
        this.f562 = 0;
        this.f561 = b.f567;
        this.f558 = Double.NaN;
    }

    @Override // com.moat.analytics.mobile.sup.a
    /* JADX INFO: renamed from: ॱ */
    public final boolean mo403(Map<String, String> map, View view) {
        try {
            boolean zMo403 = super.mo403(map, view);
            if (!zMo403) {
                return zMo403;
            }
            this.f462.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.sup.j.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (j.this.mo484() && !j.this.m404() && j.this.m483()) {
                            j.this.f462.postDelayed(this, 200L);
                        } else {
                            j.this.m400();
                        }
                    } catch (Exception e) {
                        j.this.m400();
                        l.m495(e);
                    }
                }
            }, 200L);
            return zMo403;
        } catch (Exception e) {
            a.AnonymousClass5.m408(3, "IntervalVideoTracker", this, "Problem with video loop");
            m431("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.sup.a, com.moat.analytics.mobile.sup.e
    public void stopTracking() {
        try {
            dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_COMPLETE));
            super.stopTracking();
        } catch (Exception e) {
            l.m495(e);
        }
    }

    @Override // com.moat.analytics.mobile.sup.a
    public void setPlayerVolume(Double d) {
        super.setPlayerVolume(d);
        this.f558 = m397().doubleValue();
    }

    @Override // com.moat.analytics.mobile.sup.a
    /* JADX INFO: renamed from: ˋ */
    final JSONObject mo399(MoatAdEvent moatAdEvent) {
        Integer numValueOf;
        if (!moatAdEvent.f453.equals(MoatAdEvent.f448)) {
            numValueOf = moatAdEvent.f453;
        } else {
            try {
                numValueOf = mo485();
            } catch (Exception e) {
                numValueOf = Integer.valueOf(this.f560);
            }
            moatAdEvent.f453 = numValueOf;
        }
        if (moatAdEvent.f453.intValue() < 0 || (moatAdEvent.f453.intValue() == 0 && moatAdEvent.f452 == MoatAdEventType.AD_EVT_COMPLETE && this.f560 > 0)) {
            numValueOf = Integer.valueOf(this.f560);
            moatAdEvent.f453 = numValueOf;
        }
        if (moatAdEvent.f452 == MoatAdEventType.AD_EVT_COMPLETE) {
            if (numValueOf.intValue() == Integer.MIN_VALUE || this.f559 == Integer.MIN_VALUE || !m395(numValueOf, Integer.valueOf(this.f559))) {
                this.f561 = b.f566;
                moatAdEvent.f452 = MoatAdEventType.AD_EVT_STOPPED;
            } else {
                this.f561 = b.f568;
            }
        }
        return super.mo399(moatAdEvent);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    @CallSuper
    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    final boolean m483() throws l {
        MoatAdEventType moatAdEventType;
        if (!mo484() || m404()) {
            return false;
        }
        try {
            int iIntValue = mo485().intValue();
            if (this.f560 >= 0 && iIntValue < 0) {
                return false;
            }
            this.f560 = iIntValue;
            if (iIntValue == 0) {
                return true;
            }
            int iIntValue2 = mo487().intValue();
            boolean zMo486 = mo486();
            double d = ((double) iIntValue2) / 4.0d;
            double dDoubleValue = m397().doubleValue();
            if (iIntValue > this.f557) {
                this.f557 = iIntValue;
            }
            if (this.f559 == Integer.MIN_VALUE) {
                this.f559 = iIntValue2;
            }
            if (zMo486) {
                if (this.f561 == b.f567) {
                    moatAdEventType = MoatAdEventType.AD_EVT_START;
                    this.f561 = b.f564;
                } else if (this.f561 == b.f565) {
                    moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
                    this.f561 = b.f564;
                } else {
                    int iFloor = ((int) Math.floor(((double) iIntValue) / d)) - 1;
                    if (iFloor < 0 || iFloor >= 3) {
                        moatAdEventType = null;
                    } else {
                        moatAdEventType = f460[iFloor];
                        if (this.f461.containsKey(moatAdEventType)) {
                            moatAdEventType = null;
                        } else {
                            this.f461.put(moatAdEventType, 1);
                        }
                    }
                }
            } else if (this.f561 == b.f565) {
                moatAdEventType = null;
            } else {
                moatAdEventType = MoatAdEventType.AD_EVT_PAUSED;
                this.f561 = b.f565;
            }
            boolean z = moatAdEventType != null;
            if (!z && !Double.isNaN(this.f558) && Math.abs(this.f558 - dDoubleValue) > 0.05d) {
                moatAdEventType = MoatAdEventType.AD_EVT_VOLUME_CHANGE;
                z = true;
            }
            if (z) {
                dispatchEvent(new MoatAdEvent(moatAdEventType, Integer.valueOf(iIntValue), m401()));
            }
            this.f558 = dDoubleValue;
            this.f562 = 0;
            return true;
        } catch (Exception e) {
            int i = this.f562;
            this.f562 = i + 1;
            return i < 5;
        }
    }
}
