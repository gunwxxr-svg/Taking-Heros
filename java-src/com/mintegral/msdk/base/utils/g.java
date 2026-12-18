package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.mintegral.msdk.MIntegralConstans;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CommonLocationUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static boolean a;
    public static boolean b;
    private static g c;
    private Location d;
    private Context e;
    private m f;
    private p g;

    /* JADX INFO: compiled from: CommonLocationUtil.java */
    public interface a {
    }

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/g;-><clinit>()V");
            safedk_g_clinit_7580a9c63526307a2515d830d4284fe9();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/g;-><clinit>()V");
        }
    }

    public static g a() {
        if (c == null) {
            c = new g();
        }
        return c;
    }

    public final void a(Context context) {
        this.e = context;
        try {
            this.f = new m(context);
            this.g = new p(context);
            this.f.a();
            this.g.a();
        } catch (Exception e) {
            h.d("LocationUtil", "LOCATION INIT FAILED");
        }
    }

    static void safedk_g_clinit_7580a9c63526307a2515d830d4284fe9() {
        a = false;
        b = false;
    }

    private Location c() {
        Location lastKnownLocation;
        Location lastKnownLocation2;
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GPS)) {
            return null;
        }
        try {
            LocationManager locationManager = (LocationManager) this.e.getSystemService(com.my.target.i.LOCATION);
            if (a && (lastKnownLocation2 = locationManager.getLastKnownLocation("gps")) != null) {
                h.a("LocationUtil", "get location from gps:" + lastKnownLocation2.getLatitude() + "," + lastKnownLocation2.getLongitude());
                return lastKnownLocation2;
            }
            if (b && (lastKnownLocation = locationManager.getLastKnownLocation("network")) != null) {
                h.a("LocationUtil", "get location from network:" + lastKnownLocation.getLatitude() + "," + lastKnownLocation.getLongitude());
                return lastKnownLocation;
            }
            h.b("LocationUtil", "Could not get loction from GPS or Cell-id, lack ACCESS_COARSE_LOCATION or ACCESS_COARSE_LOCATION permission?");
            return null;
        } catch (Exception e) {
            h.d("LocationUtil", "get location error");
        }
    }

    public final Location b() {
        try {
            if (this.d == null) {
                this.d = c();
            }
        } catch (Exception e) {
            h.d("LocationUtil", "get location error");
        }
        return this.d;
    }

    public final void a(Location location) {
        this.d = location;
    }
}
