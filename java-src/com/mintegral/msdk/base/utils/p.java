package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: compiled from: NetworkLocationManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements LocationListener {
    private static final String a = null;
    private long c;
    private g.a d;
    private Context e;
    private Location g;
    private LocationManager b = null;
    private Handler f = new Handler();

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/p;-><clinit>()V");
            safedk_p_clinit_46ec80eb45b8eb590d1b933fd519a5a4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/p;-><clinit>()V");
        }
    }

    static /* synthetic */ g.a c(p pVar) {
        pVar.d = null;
        return null;
    }

    static void safedk_p_clinit_46ec80eb45b8eb590d1b933fd519a5a4() {
        a = m.class.getSimpleName();
    }

    public p(Context context) {
        this.e = context;
    }

    public final void a() {
        try {
            this.d = null;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.g == null || this.c == 0 || jCurrentTimeMillis - this.c >= TapjoyConstants.PAID_APP_TIME) {
                if (this.b == null) {
                    this.b = (LocationManager) this.e.getSystemService(com.my.target.i.LOCATION);
                }
                if (!this.b.isProviderEnabled("network")) {
                    h.b(a, "do not support network provider");
                } else {
                    this.b.requestLocationUpdates("network", 2000L, 10.0f, this);
                    this.f.postDelayed(new Runnable() { // from class: com.mintegral.msdk.base.utils.p.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (p.this.g == null) {
                                if (p.this.d != null) {
                                    g.a unused = p.this.d;
                                    Location unused2 = p.this.g;
                                    p.c(p.this);
                                }
                                p.this.b();
                            }
                        }
                    }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        } catch (Exception e) {
            h.b(a, "GET NETWORK LOCATION EXCEPTION");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.b != null) {
            this.b.removeUpdates(this);
        }
        this.b = null;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location != null) {
            h.a(a, "location = " + location.getLongitude() + "," + location.getLatitude());
            Bundle extras = location.getExtras();
            String string = "";
            if (extras != null) {
                string = extras.getString("citycode");
            }
            h.a(a, "cityCode = " + string);
            g.a().a(location);
            this.c = System.currentTimeMillis();
            if (this.d != null) {
                this.d = null;
            }
            b();
        }
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }
}
