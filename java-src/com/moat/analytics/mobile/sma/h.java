package com.moat.analytics.mobile.sma;

import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class h<PlayerOrIMAAd> extends c<PlayerOrIMAAd> {
    int l;
    private a m;
    private int n;
    private double o;
    private int p;
    private int q;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    protected static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        private static final /* synthetic */ a[] f = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/h$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/h$a;-><clinit>()V");
            safedk_h$a_clinit_794d15acdd6b8a50943984307bf2a5c2();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/h$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_h$a_clinit_794d15acdd6b8a50943984307bf2a5c2() {
            a = new a("UNINITIALIZED", 0);
            b = new a("PAUSED", 1);
            c = new a("PLAYING", 2);
            d = new a("STOPPED", 3);
            e = new a("COMPLETED", 4);
            f = new a[]{a, b, c, d, e};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f.clone();
        }
    }

    h(String str) {
        super(str);
        this.p = Integer.MIN_VALUE;
        this.l = Integer.MIN_VALUE;
        this.n = Integer.MIN_VALUE;
        this.q = 0;
        this.m = a.a;
        this.o = Double.NaN;
    }

    private void q() {
        this.h.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.sma.h.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.this.j.get() == null || h.this.k() || !Boolean.valueOf(h.this.p()).booleanValue()) {
                        h.this.j();
                    } else {
                        h.this.h.postDelayed(this, 200L);
                    }
                } catch (Exception e) {
                    h.this.j();
                    m.a(e);
                }
            }
        }, 200L);
    }

    @Override // com.moat.analytics.mobile.sma.c
    protected JSONObject a(MoatAdEvent moatAdEvent) {
        Integer numValueOf;
        if (moatAdEvent.b.equals(MoatAdEvent.a)) {
            try {
                numValueOf = m();
            } catch (Exception e) {
                numValueOf = Integer.valueOf(this.n);
            }
            moatAdEvent.b = numValueOf;
        } else {
            numValueOf = moatAdEvent.b;
        }
        if (moatAdEvent.b.intValue() < 0 || (moatAdEvent.b.intValue() == 0 && moatAdEvent.e == MoatAdEventType.AD_EVT_COMPLETE && this.n > 0)) {
            numValueOf = Integer.valueOf(this.n);
            moatAdEvent.b = numValueOf;
        }
        if (moatAdEvent.e == MoatAdEventType.AD_EVT_COMPLETE) {
            if (numValueOf.intValue() == Integer.MIN_VALUE || this.l == Integer.MIN_VALUE || !a(numValueOf, Integer.valueOf(this.l))) {
                this.m = a.d;
                moatAdEvent.e = MoatAdEventType.AD_EVT_STOPPED;
            } else {
                this.m = a.e;
            }
        }
        return super.a(moatAdEvent);
    }

    @Override // com.moat.analytics.mobile.sma.c
    public boolean a(Map<String, String> map, PlayerOrIMAAd playerorimaad, View view) {
        try {
            if (!this.e && l()) {
                q();
            }
        } catch (Exception e) {
            m.a(e);
        }
        return super.a(map, playerorimaad, view);
    }

    protected boolean l() {
        return true;
    }

    protected abstract Integer m();

    protected abstract boolean n();

    protected abstract Integer o();

    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    boolean p() {
        MoatAdEventType moatAdEventType;
        boolean z = false;
        if (this.j.get() == null || k()) {
            return false;
        }
        try {
            int iIntValue = m().intValue();
            if (this.n >= 0 && iIntValue < 0) {
                return false;
            }
            this.n = iIntValue;
            if (iIntValue == 0) {
                return true;
            }
            int iIntValue2 = o().intValue();
            boolean zN = n();
            double d = ((double) iIntValue2) / 4.0d;
            double dDoubleValue = h().doubleValue();
            MoatAdEventType moatAdEventType2 = null;
            if (iIntValue > this.p) {
                this.p = iIntValue;
            }
            if (this.l == Integer.MIN_VALUE) {
                this.l = iIntValue2;
            }
            if (zN) {
                if (this.m == a.a) {
                    moatAdEventType2 = MoatAdEventType.AD_EVT_START;
                    this.m = a.c;
                } else if (this.m == a.b) {
                    moatAdEventType2 = MoatAdEventType.AD_EVT_PLAYING;
                    this.m = a.c;
                } else {
                    int iFloor = ((int) Math.floor(((double) iIntValue) / d)) - 1;
                    if (iFloor <= -1 || iFloor >= 3) {
                        moatAdEventType = null;
                    } else {
                        moatAdEventType = f[iFloor];
                        if (this.g.containsKey(moatAdEventType)) {
                            moatAdEventType = null;
                        } else {
                            this.g.put(moatAdEventType, 1);
                        }
                    }
                    moatAdEventType2 = moatAdEventType;
                }
            } else if (this.m != a.b) {
                moatAdEventType2 = MoatAdEventType.AD_EVT_PAUSED;
                this.m = a.b;
            }
            boolean z2 = moatAdEventType2 != null;
            if (!z2 && !Double.isNaN(this.o) && Math.abs(this.o - dDoubleValue) > 0.05d) {
                moatAdEventType2 = MoatAdEventType.AD_EVT_VOLUME_CHANGE;
                z2 = true;
            }
            if (z2) {
                dispatchEvent(new MoatAdEvent(moatAdEventType2, Integer.valueOf(iIntValue), i()));
            }
            this.o = dDoubleValue;
            this.q = 0;
            z = true;
            return true;
        } catch (Exception e) {
            int i = this.q;
            this.q = i + 1;
            return i < 5 ? true : z;
        }
    }

    @Override // com.moat.analytics.mobile.sma.c
    public void setPlayerVolume(Double d) {
        super.setPlayerVolume(d);
        this.o = h().doubleValue();
    }

    @Override // com.moat.analytics.mobile.sma.c, com.moat.analytics.mobile.sma.b
    public void stopTracking() {
        try {
            dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_COMPLETE));
            p.a("[SUCCESS] ", a() + " stopTracking succeeded for " + e());
        } catch (Exception e) {
            m.a(e);
        }
    }
}
