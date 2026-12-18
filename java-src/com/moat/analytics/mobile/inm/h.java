package com.moat.analytics.mobile.inm;

import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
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
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/h$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/h$a;-><clinit>()V");
            safedk_h$a_clinit_ce6718623bd4f5edc67e907c57968727();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/h$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_h$a_clinit_ce6718623bd4f5edc67e907c57968727() {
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
        this.o = Double.NaN;
        this.q = 0;
        this.m = a.a;
    }

    private void n() {
        this.h.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.inm.h.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.this.j.get() == null || h.this.i() || !Boolean.valueOf(h.this.m()).booleanValue()) {
                        h.this.h();
                    } else {
                        h.this.h.postDelayed(this, 200L);
                    }
                } catch (Exception e) {
                    h.this.h();
                    m.a(e);
                }
            }
        }, 200L);
    }

    @Override // com.moat.analytics.mobile.inm.c
    protected JSONObject a(MoatAdEvent moatAdEvent) {
        Integer numValueOf;
        if (moatAdEvent.b.equals(MoatAdEvent.a)) {
            try {
                numValueOf = j();
            } catch (Exception e) {
                numValueOf = Integer.valueOf(this.n);
            }
            moatAdEvent.b = numValueOf;
        } else {
            numValueOf = moatAdEvent.b;
        }
        if (moatAdEvent.b.intValue() < 0 || (moatAdEvent.b.intValue() == 0 && moatAdEvent.d == MoatAdEventType.AD_EVT_COMPLETE && this.n > 0)) {
            numValueOf = Integer.valueOf(this.n);
            moatAdEvent.b = numValueOf;
        }
        if (moatAdEvent.d == MoatAdEventType.AD_EVT_COMPLETE) {
            if (numValueOf.intValue() == Integer.MIN_VALUE || this.l == Integer.MIN_VALUE || !a(numValueOf, Integer.valueOf(this.l))) {
                this.m = a.d;
                moatAdEvent.d = MoatAdEventType.AD_EVT_STOPPED;
            } else {
                this.m = a.e;
            }
        }
        return super.a(moatAdEvent);
    }

    @Override // com.moat.analytics.mobile.inm.c
    public boolean a(Map<String, String> map, PlayerOrIMAAd playerorimaad, View view) {
        try {
            if (!this.e) {
                n();
            }
        } catch (Exception e) {
            m.a(e);
        }
        return super.a(map, playerorimaad, view);
    }

    protected abstract Integer j();

    protected abstract boolean k();

    protected abstract Integer l();

    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    boolean m() {
        MoatAdEventType moatAdEventType;
        if (this.j.get() == null || i()) {
            return false;
        }
        try {
            int iIntValue = j().intValue();
            if (this.n >= 0 && iIntValue < 0) {
                return false;
            }
            this.n = iIntValue;
            if (iIntValue == 0) {
                return true;
            }
            int iIntValue2 = l().intValue();
            boolean zK = k();
            double d = ((double) iIntValue2) / 4.0d;
            double dA = s.a();
            if (iIntValue > this.p) {
                this.p = iIntValue;
            }
            if (this.l == Integer.MIN_VALUE) {
                this.l = iIntValue2;
            }
            if (zK) {
                if (this.m == a.a) {
                    moatAdEventType = MoatAdEventType.AD_EVT_START;
                    this.m = a.c;
                } else if (this.m == a.b) {
                    moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
                    this.m = a.c;
                } else {
                    int iFloor = ((int) Math.floor(((double) iIntValue) / d)) - 1;
                    if (iFloor < 0 || iFloor >= 3) {
                        moatAdEventType = null;
                    } else {
                        moatAdEventType = f[iFloor];
                        if (this.g.containsKey(moatAdEventType)) {
                            moatAdEventType = null;
                        } else {
                            this.g.put(moatAdEventType, 1);
                        }
                    }
                }
            } else if (this.m != a.b) {
                moatAdEventType = MoatAdEventType.AD_EVT_PAUSED;
                this.m = a.b;
            } else {
                moatAdEventType = null;
            }
            boolean z = moatAdEventType != null;
            if (!z && !Double.isNaN(this.o) && Math.abs(this.o - dA) > 0.05d) {
                moatAdEventType = MoatAdEventType.AD_EVT_VOLUME_CHANGE;
                z = true;
            }
            if (z) {
                dispatchEvent(new MoatAdEvent(moatAdEventType, Integer.valueOf(iIntValue), Double.valueOf(dA)));
            }
            this.o = dA;
            this.q = 0;
            return true;
        } catch (Exception e) {
            int i = this.q;
            this.q = i + 1;
            return i < 5;
        }
    }

    @Override // com.moat.analytics.mobile.inm.c, com.moat.analytics.mobile.inm.b
    public void stopTracking() {
        try {
            dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_COMPLETE));
            p.a("[SUCCESS] ", a() + " stopTracking succeeded for " + e());
        } catch (Exception e) {
            m.a(e);
        }
    }
}
