package com.moat.analytics.mobile.sup;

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

/* JADX INFO: loaded from: classes4.dex */
final class m implements LocationListener {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static m f582;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f583;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f584;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ScheduledFuture<?> f585;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private LocationManager f586;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ScheduledFuture<?> f587;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private ScheduledExecutorService f588;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private Location f589;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/m;-><clinit>()V");
            safedk_m_clinit_e4ec322481e0ab8621942cbc2798438d();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/m;-><clinit>()V");
        }
    }

    static void safedk_m_clinit_e4ec322481e0ab8621942cbc2798438d() {
        f582 = null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static m m503() {
        if (f582 == null) {
            f582 = new m();
        }
        return f582;
    }

    private m() {
        try {
            this.f583 = ((i) MoatAnalytics.getInstance()).f552;
            if (this.f583) {
                a.AnonymousClass5.m408(3, "LocationManager", this, "Moat location services disabled");
            } else {
                this.f588 = Executors.newScheduledThreadPool(1);
                this.f586 = (LocationManager) c.m417().getSystemService(com.my.target.i.LOCATION);
                if (this.f586.getAllProviders().size() == 0) {
                    a.AnonymousClass5.m408(3, "LocationManager", this, "Device has no location providers");
                } else {
                    m507();
                }
            }
        } catch (Exception e) {
            l.m495(e);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final Location m512() {
        if (this.f583 || this.f586 == null) {
            return null;
        }
        return this.f589;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m513() {
        m507();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m514() {
        m500(false);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            a.AnonymousClass5.m408(3, "LocationManager", this, new StringBuilder("Received an updated location = ").append(location.toString()).toString());
            float fCurrentTimeMillis = (System.currentTimeMillis() - location.getTime()) / 1000;
            if (location.hasAccuracy() && location.getAccuracy() <= 100.0f && fCurrentTimeMillis < 600.0f) {
                this.f589 = m509(this.f589, location);
                a.AnonymousClass5.m408(3, "LocationManager", this, "fetchCompleted");
                m500(true);
            }
        } catch (Exception e) {
            l.m495(e);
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
    public void m507() {
        try {
            if (!this.f583 && this.f586 != null) {
                if (this.f584) {
                    a.AnonymousClass5.m408(3, "LocationManager", this, "already updating location");
                }
                a.AnonymousClass5.m408(3, "LocationManager", this, "starting location fetch");
                this.f589 = m509(this.f589, m496());
                if (this.f589 != null) {
                    a.AnonymousClass5.m408(3, "LocationManager", this, new StringBuilder("Have a valid location, won't fetch = ").append(this.f589.toString()).toString());
                    m506();
                } else {
                    m511();
                }
            }
        } catch (Exception e) {
            l.m495(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m500(boolean z) {
        try {
            a.AnonymousClass5.m408(3, "LocationManager", this, "stopping location fetch");
            m497();
            m498();
            if (z) {
                m506();
            } else {
                m510();
            }
        } catch (Exception e) {
            l.m495(e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Location m496() {
        Location lastKnownLocation = null;
        try {
            boolean zM502 = m502();
            boolean zM508 = m508();
            if (zM502 && zM508) {
                lastKnownLocation = m509(this.f586.getLastKnownLocation("gps"), this.f586.getLastKnownLocation("network"));
            } else if (zM502) {
                lastKnownLocation = this.f586.getLastKnownLocation("gps");
            } else if (zM508) {
                lastKnownLocation = this.f586.getLastKnownLocation("network");
            }
        } catch (SecurityException e) {
            l.m495(e);
        }
        return lastKnownLocation;
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private void m511() {
        try {
            if (!this.f584) {
                a.AnonymousClass5.m408(3, "LocationManager", this, "Attempting to start update");
                if (m502()) {
                    a.AnonymousClass5.m408(3, "LocationManager", this, "start updating gps location");
                    this.f586.requestLocationUpdates("gps", 0L, 0.0f, this, Looper.getMainLooper());
                    this.f584 = true;
                }
                if (m508()) {
                    a.AnonymousClass5.m408(3, "LocationManager", this, "start updating network location");
                    this.f586.requestLocationUpdates("network", 0L, 0.0f, this, Looper.getMainLooper());
                    this.f584 = true;
                }
                if (this.f584) {
                    m498();
                    this.f585 = this.f588.schedule(new Runnable() { // from class: com.moat.analytics.mobile.sup.m.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                a.AnonymousClass5.m408(3, "LocationManager", this, "fetchTimedOut");
                                m.this.m500(true);
                            } catch (Exception e) {
                                l.m495(e);
                            }
                        }
                    }, 60L, TimeUnit.SECONDS);
                }
            }
        } catch (SecurityException e) {
            l.m495(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m497() {
        boolean z;
        try {
            a.AnonymousClass5.m408(3, "LocationManager", this, "Stopping to update location");
            if (!(ContextCompat.checkSelfPermission(c.m417().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0)) {
                z = ContextCompat.checkSelfPermission(c.m417().getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0;
            }
            if (z && this.f586 != null) {
                this.f586.removeUpdates(this);
                this.f584 = false;
            }
        } catch (SecurityException e) {
            l.m495(e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m498() {
        if (this.f585 != null && !this.f585.isCancelled()) {
            this.f585.cancel(true);
            this.f585 = null;
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private void m510() {
        if (this.f587 != null && !this.f587.isCancelled()) {
            this.f587.cancel(true);
            this.f587 = null;
        }
    }

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private void m506() {
        float fMax = 600.0f;
        a.AnonymousClass5.m408(3, "LocationManager", this, "Resetting fetch timer");
        m510();
        if (this.f589 != null) {
            fMax = Math.max(600.0f - ((System.currentTimeMillis() - this.f589.getTime()) / 1000), 0.0f);
        }
        this.f587 = this.f588.schedule(new Runnable() { // from class: com.moat.analytics.mobile.sup.m.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.AnonymousClass5.m408(3, "LocationManager", this, "fetchTimerCompleted");
                    m.this.m507();
                } catch (Exception e) {
                    l.m495(e);
                }
            }
        }, (long) fMax, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private boolean m502() {
        return (ContextCompat.checkSelfPermission(c.m417().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) && this.f586.getProvider("gps") != null && this.f586.isProviderEnabled("gps");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Location m509(Location location, Location location2) {
        boolean zM505 = m505(location);
        boolean zM506 = m505(location2);
        if (zM505) {
            return (zM506 && location.getAccuracy() >= location.getAccuracy()) ? location2 : location;
        }
        if (!zM506) {
            return null;
        }
        return location2;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m505(Location location) {
        if (location == null) {
            return false;
        }
        return !(location.getLatitude() == 0.0d && location.getLongitude() == 0.0d) && location.getAccuracy() >= 0.0f && ((float) ((System.currentTimeMillis() - location.getTime()) / 1000)) < 600.0f;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static boolean m501(Location location, Location location2) {
        if (location == location2) {
            return true;
        }
        return (location == null || location2 == null || location.getTime() != location2.getTime()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private boolean m508() {
        boolean z;
        if (ContextCompat.checkSelfPermission(c.m417().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            if (ContextCompat.checkSelfPermission(c.m417().getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        return z && this.f586.getProvider("network") != null && this.f586.isProviderEnabled("network");
    }
}
