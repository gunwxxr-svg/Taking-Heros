package com.moat.analytics.mobile.cha;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class n implements LocationListener {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static n f134;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Location f135;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ScheduledExecutorService f136;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private boolean f137;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ScheduledFuture<?> f138;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ScheduledFuture<?> f139;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private LocationManager f140;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f141;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/n;-><clinit>()V");
            safedk_n_clinit_0b742e970626b6da4b6add4ed7a491df();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_0b742e970626b6da4b6add4ed7a491df() {
        f134 = null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static n m135() {
        if (f134 == null) {
            f134 = new n();
        }
        return f134;
    }

    private n() {
        try {
            this.f137 = ((f) MoatAnalytics.getInstance()).f61;
            if (this.f137) {
                a.m33(3, "LocationManager", this, "Moat location services disabled");
            } else {
                this.f136 = Executors.newScheduledThreadPool(1);
                this.f140 = (LocationManager) c.m54().getSystemService(com.my.target.i.LOCATION);
                if (this.f140.getAllProviders().size() == 0) {
                    a.m33(3, "LocationManager", this, "Device has no location providers");
                } else {
                    m133();
                }
            }
        } catch (Exception e) {
            o.m153(e);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final Location m144() {
        if (this.f137 || this.f140 == null) {
            return null;
        }
        return this.f135;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m145() {
        m133();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m146() {
        m140(false);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            a.m33(3, "LocationManager", this, "Received an updated location = " + location.toString());
            float fCurrentTimeMillis = (System.currentTimeMillis() - location.getTime()) / 1000;
            if (location.hasAccuracy() && location.getAccuracy() <= 100.0f && fCurrentTimeMillis < 600.0f) {
                this.f135 = m138(this.f135, location);
                a.m33(3, "LocationManager", this, "fetchCompleted");
                m140(true);
            }
        } catch (Exception e) {
            o.m153(e);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m133() {
        try {
            if (!this.f137 && this.f140 != null) {
                if (this.f141) {
                    a.m33(3, "LocationManager", this, "already updating location");
                }
                a.m33(3, "LocationManager", this, "starting location fetch");
                this.f135 = m138(this.f135, m130());
                if (this.f135 != null) {
                    a.m33(3, "LocationManager", this, "Have a valid location, won't fetch = " + this.f135.toString());
                    m136();
                } else {
                    m128();
                }
            }
        } catch (Exception e) {
            o.m153(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public void m140(boolean z) {
        try {
            a.m33(3, "LocationManager", this, "stopping location fetch");
            m129();
            m132();
            if (z) {
                m136();
            } else {
                m143();
            }
        } catch (Exception e) {
            o.m153(e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Location m130() {
        Location lastKnownLocation = null;
        try {
            boolean zM137 = m137();
            boolean zM142 = m142();
            if (zM137 && zM142) {
                lastKnownLocation = m138(this.f140.getLastKnownLocation("gps"), this.f140.getLastKnownLocation("network"));
            } else if (zM137) {
                lastKnownLocation = this.f140.getLastKnownLocation("gps");
            } else if (zM142) {
                lastKnownLocation = this.f140.getLastKnownLocation("network");
            }
        } catch (SecurityException e) {
            o.m153(e);
        }
        return lastKnownLocation;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m128() {
        try {
            if (!this.f141) {
                a.m33(3, "LocationManager", this, "Attempting to start update");
                if (m137()) {
                    a.m33(3, "LocationManager", this, "start updating gps location");
                    this.f140.requestLocationUpdates("gps", 0L, 0.0f, this, Looper.getMainLooper());
                    this.f141 = true;
                }
                if (m142()) {
                    a.m33(3, "LocationManager", this, "start updating network location");
                    this.f140.requestLocationUpdates("network", 0L, 0.0f, this, Looper.getMainLooper());
                    this.f141 = true;
                }
                if (this.f141) {
                    m132();
                    this.f139 = this.f136.schedule(new Runnable() { // from class: com.moat.analytics.mobile.cha.n.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                a.m33(3, "LocationManager", this, "fetchTimedOut");
                                n.this.m140(true);
                            } catch (Exception e) {
                                o.m153(e);
                            }
                        }
                    }, 60L, TimeUnit.SECONDS);
                }
            }
        } catch (SecurityException e) {
            o.m153(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m129() {
        boolean z;
        try {
            a.m33(3, "LocationManager", this, "Stopping to update location");
            if (!(ContextCompat.checkSelfPermission(c.m54().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0)) {
                z = ContextCompat.checkSelfPermission(c.m54().getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0;
            }
            if (z && this.f140 != null) {
                this.f140.removeUpdates(this);
                this.f141 = false;
            }
        } catch (SecurityException e) {
            o.m153(e);
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private void m132() {
        if (this.f139 != null && !this.f139.isCancelled()) {
            this.f139.cancel(true);
            this.f139 = null;
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private void m143() {
        if (this.f138 != null && !this.f138.isCancelled()) {
            this.f138.cancel(true);
            this.f138 = null;
        }
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private void m136() {
        float fMax = 600.0f;
        a.m33(3, "LocationManager", this, "Resetting fetch timer");
        m143();
        if (this.f135 != null) {
            fMax = Math.max(600.0f - ((System.currentTimeMillis() - this.f135.getTime()) / 1000), 0.0f);
        }
        this.f138 = this.f136.schedule(new Runnable() { // from class: com.moat.analytics.mobile.cha.n.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.m33(3, "LocationManager", this, "fetchTimerCompleted");
                    n.this.m133();
                } catch (Exception e) {
                    o.m153(e);
                }
            }
        }, (long) fMax, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private boolean m137() {
        return (ContextCompat.checkSelfPermission(c.m54().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) && this.f140.getProvider("gps") != null && this.f140.isProviderEnabled("gps");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Location m138(Location location, Location location2) {
        boolean zM141 = m141(location);
        boolean zM142 = m141(location2);
        if (zM141) {
            return (zM142 && location.getAccuracy() >= location.getAccuracy()) ? location2 : location;
        }
        if (!zM142) {
            return null;
        }
        return location2;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean m141(Location location) {
        if (location == null) {
            return false;
        }
        return !(location.getLatitude() == 0.0d && location.getLongitude() == 0.0d) && location.getAccuracy() >= 0.0f && ((float) ((System.currentTimeMillis() - location.getTime()) / 1000)) < 600.0f;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static boolean m134(Location location, Location location2) {
        if (location == location2) {
            return true;
        }
        return (location == null || location2 == null || location.getTime() != location2.getTime()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private boolean m142() {
        boolean z;
        if (ContextCompat.checkSelfPermission(c.m54().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            if (ContextCompat.checkSelfPermission(c.m54().getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        return z && this.f140.getProvider("network") != null && this.f140.isProviderEnabled("network");
    }
}
