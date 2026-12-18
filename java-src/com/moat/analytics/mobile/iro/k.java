package com.moat.analytics.mobile.iro;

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

/* JADX INFO: loaded from: classes.dex */
final class k implements LocationListener {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static k f347;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f348;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Location f349;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ScheduledFuture<?> f350;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ScheduledFuture<?> f351;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private LocationManager f352;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private ScheduledExecutorService f353;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f354;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/k;-><clinit>()V");
            safedk_k_clinit_4eaa6afafc05d4d08933631420bf3461();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/k;-><clinit>()V");
        }
    }

    static void safedk_k_clinit_4eaa6afafc05d4d08933631420bf3461() {
        f347 = null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static k m318() {
        if (f347 == null) {
            f347 = new k();
        }
        return f347;
    }

    private k() {
        try {
            this.f354 = ((j) MoatAnalytics.getInstance()).f344;
            if (this.f354) {
                b.m225(3, "LocationManager", this, "Moat location services disabled");
            } else {
                this.f353 = Executors.newScheduledThreadPool(1);
                this.f352 = (LocationManager) a.m216().getSystemService(com.my.target.i.LOCATION);
                if (this.f352.getAllProviders().size() == 0) {
                    b.m225(3, "LocationManager", this, "Device has no location providers");
                } else {
                    m320();
                }
            }
        } catch (Exception e) {
            o.m337(e);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final Location m327() {
        if (this.f354 || this.f352 == null) {
            return null;
        }
        return this.f349;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m326() {
        m320();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m325() {
        m315(false);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            b.m225(3, "LocationManager", this, "Received an updated location = " + location.toString());
            float fCurrentTimeMillis = (System.currentTimeMillis() - location.getTime()) / 1000;
            if (location.hasAccuracy() && location.getAccuracy() <= 100.0f && fCurrentTimeMillis < 600.0f) {
                this.f349 = m312(this.f349, location);
                b.m225(3, "LocationManager", this, "fetchCompleted");
                m315(true);
            }
        } catch (Exception e) {
            o.m337(e);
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
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m320() {
        try {
            if (!this.f354 && this.f352 != null) {
                if (this.f348) {
                    b.m225(3, "LocationManager", this, "already updating location");
                }
                b.m225(3, "LocationManager", this, "starting location fetch");
                this.f349 = m312(this.f349, m309());
                if (this.f349 != null) {
                    b.m225(3, "LocationManager", this, "Have a valid location, won't fetch = " + this.f349.toString());
                    m321();
                } else {
                    m324();
                }
            }
        } catch (Exception e) {
            o.m337(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m315(boolean z) {
        try {
            b.m225(3, "LocationManager", this, "stopping location fetch");
            m311();
            m314();
            if (z) {
                m321();
            } else {
                m310();
            }
        } catch (Exception e) {
            o.m337(e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Location m309() {
        Location lastKnownLocation = null;
        try {
            boolean zM317 = m317();
            boolean zM323 = m323();
            if (zM317 && zM323) {
                lastKnownLocation = m312(this.f352.getLastKnownLocation("gps"), this.f352.getLastKnownLocation("network"));
            } else if (zM317) {
                lastKnownLocation = this.f352.getLastKnownLocation("gps");
            } else if (zM323) {
                lastKnownLocation = this.f352.getLastKnownLocation("network");
            }
        } catch (SecurityException e) {
            o.m337(e);
        }
        return lastKnownLocation;
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private void m324() {
        try {
            if (!this.f348) {
                b.m225(3, "LocationManager", this, "Attempting to start update");
                if (m317()) {
                    b.m225(3, "LocationManager", this, "start updating gps location");
                    this.f352.requestLocationUpdates("gps", 0L, 0.0f, this, Looper.getMainLooper());
                    this.f348 = true;
                }
                if (m323()) {
                    b.m225(3, "LocationManager", this, "start updating network location");
                    this.f352.requestLocationUpdates("network", 0L, 0.0f, this, Looper.getMainLooper());
                    this.f348 = true;
                }
                if (this.f348) {
                    m314();
                    this.f351 = this.f353.schedule(new Runnable() { // from class: com.moat.analytics.mobile.iro.k.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                b.m225(3, "LocationManager", this, "fetchTimedOut");
                                k.this.m315(true);
                            } catch (Exception e) {
                                o.m337(e);
                            }
                        }
                    }, 60L, TimeUnit.SECONDS);
                }
            }
        } catch (SecurityException e) {
            o.m337(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m311() {
        boolean z;
        try {
            b.m225(3, "LocationManager", this, "Stopping to update location");
            if (!(ContextCompat.checkSelfPermission(a.m216().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0)) {
                z = ContextCompat.checkSelfPermission(a.m216().getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0;
            }
            if (z && this.f352 != null) {
                this.f352.removeUpdates(this);
                this.f348 = false;
            }
        } catch (SecurityException e) {
            o.m337(e);
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private void m314() {
        if (this.f351 != null && !this.f351.isCancelled()) {
            this.f351.cancel(true);
            this.f351 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m310() {
        if (this.f350 != null && !this.f350.isCancelled()) {
            this.f350.cancel(true);
            this.f350 = null;
        }
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private void m321() {
        float fMax = 600.0f;
        b.m225(3, "LocationManager", this, "Resetting fetch timer");
        m310();
        if (this.f349 != null) {
            fMax = Math.max(600.0f - ((System.currentTimeMillis() - this.f349.getTime()) / 1000), 0.0f);
        }
        this.f350 = this.f353.schedule(new Runnable() { // from class: com.moat.analytics.mobile.iro.k.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    b.m225(3, "LocationManager", this, "fetchTimerCompleted");
                    k.this.m320();
                } catch (Exception e) {
                    o.m337(e);
                }
            }
        }, (long) fMax, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private boolean m317() {
        return (ContextCompat.checkSelfPermission(a.m216().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) && this.f352.getProvider("gps") != null && this.f352.isProviderEnabled("gps");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Location m312(Location location, Location location2) {
        boolean zM316 = m316(location);
        boolean zM317 = m316(location2);
        if (zM316) {
            return (zM317 && location.getAccuracy() >= location.getAccuracy()) ? location2 : location;
        }
        if (!zM317) {
            return null;
        }
        return location2;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m316(Location location) {
        if (location == null) {
            return false;
        }
        return !(location.getLatitude() == 0.0d && location.getLongitude() == 0.0d) && location.getAccuracy() >= 0.0f && ((float) ((System.currentTimeMillis() - location.getTime()) / 1000)) < 600.0f;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static boolean m319(Location location, Location location2) {
        if (location == location2) {
            return true;
        }
        return (location == null || location2 == null || location.getTime() != location2.getTime()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private boolean m323() {
        boolean z;
        if (ContextCompat.checkSelfPermission(a.m216().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            if (ContextCompat.checkSelfPermission(a.m216().getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        return z && this.f352.getProvider("network") != null && this.f352.isProviderEnabled("network");
    }
}
