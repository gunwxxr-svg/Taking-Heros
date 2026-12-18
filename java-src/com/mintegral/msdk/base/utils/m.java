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

/* JADX INFO: compiled from: GPSLocationManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class m implements LocationListener {
    private static final String a = null;
    private long c;
    private g.a d;
    private Context e;
    private Location g;
    private LocationManager b = null;
    private Handler f = new Handler();

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/m;-><clinit>()V");
            safedk_m_clinit_fd00fe2c6935faabececcfa058b7d407();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/m;-><clinit>()V");
        }
    }

    static /* synthetic */ g.a c(m mVar) {
        mVar.d = null;
        return null;
    }

    static void safedk_m_clinit_fd00fe2c6935faabececcfa058b7d407() {
        a = m.class.getSimpleName();
    }

    public m(Context context) {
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
                if (!this.b.isProviderEnabled("gps")) {
                    h.b(a, "do not support gps provider");
                } else {
                    this.b.requestLocationUpdates("gps", 2000L, 10.0f, this);
                    this.f.postDelayed(new Runnable() { // from class: com.mintegral.msdk.base.utils.m.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (m.this.g == null) {
                                if (m.this.d != null) {
                                    g.a unused = m.this.d;
                                    Location unused2 = m.this.g;
                                    m.c(m.this);
                                }
                                m.this.b();
                            }
                        }
                    }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        } catch (Exception e) {
            h.b(a, "get gps exception");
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
    public void onLocationChanged(Location location) {
        if (location != null) {
            h.a(a, "location = " + location.getLongitude() + "," + location.getLatitude());
            location.getExtras();
            g.a().a(location);
            this.c = System.currentTimeMillis();
            if (this.d != null) {
                this.d = null;
            }
            b();
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }
}
