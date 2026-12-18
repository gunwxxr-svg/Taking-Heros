package com.inmobi.signals;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: LocationInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public class n implements LocationListener {
    static boolean a;
    static Object d;
    static a e;
    private static final String f = null;
    private static n g;
    private static Object h;
    private static boolean i;
    LocationManager b;
    HandlerThread c = new HandlerThread("LThread");

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/n;-><clinit>()V");
            safedk_n_clinit_86a738f7a975eee9fe1086e168174ec4();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_86a738f7a975eee9fe1086e168174ec4() {
        f = n.class.getSimpleName();
        h = new Object();
        a = false;
        d = null;
        e = null;
        i = false;
    }

    public static n a() {
        n nVar = g;
        if (nVar == null) {
            synchronized (h) {
                nVar = g;
                if (nVar == null) {
                    nVar = new n();
                    g = nVar;
                }
            }
        }
        return nVar;
    }

    private n() {
        inMobiThreadBridge.threadStart(this.c);
        this.b = (LocationManager) com.inmobi.commons.a.a.b().getSystemService(com.my.target.i.LOCATION);
    }

    static boolean b() {
        try {
            return com.inmobi.commons.core.utilities.e.a(com.inmobi.commons.a.a.b(), "signals", "android.permission.ACCESS_FINE_LOCATION") || com.inmobi.commons.core.utilities.e.a(com.inmobi.commons.a.a.b(), "signals", "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception e2) {
            return false;
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location != null) {
            try {
                new StringBuilder("location changed. ts:").append(location.getTime()).append(" lat:").append(location.getLatitude()).append(":").append(location.getLongitude()).append(" accu:").append(location.getAccuracy());
            } catch (Exception e2) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                return;
            }
        }
        if (b()) {
            this.b.removeUpdates(this);
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i2, Bundle bundle) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationInfo.java */
    static class a implements InvocationHandler {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr != null) {
                if (method.getName().equals("onConnected")) {
                    String unused = n.f;
                    boolean unused2 = n.i = true;
                    return null;
                }
                if (method.getName().equals("onConnectionSuspended")) {
                    boolean unused3 = n.i = false;
                    String unused4 = n.f;
                    return null;
                }
            }
            return method.invoke(this, objArr);
        }
    }

    public final synchronized HashMap<String, Object> c() {
        return a(h(), true);
    }

    public final HashMap<String, String> d() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        if (b() && f()) {
            str = "AUTHORISED";
        } else {
            str = "DENIED";
        }
        map.put("loc-consent-status", str.toLowerCase(Locale.ENGLISH));
        return map;
    }

    public final synchronized HashMap<String, String> e() {
        HashMap<String, String> map;
        HashMap<String, Object> mapA;
        map = new HashMap<>();
        Location locationH = h();
        if (locationH != null) {
            mapA = a(locationH, true);
        } else {
            mapA = a(com.inmobi.commons.core.utilities.b.g.c(), false);
        }
        for (Map.Entry<String, Object> entry : mapA.entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    public static void a(boolean z) {
        a = z;
    }

    @TargetApi(19)
    final boolean f() {
        int i2;
        boolean zIsProviderEnabled;
        boolean zIsProviderEnabled2;
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                i2 = Settings.Secure.getInt(contextB.getContentResolver(), "location_mode");
            } catch (Settings.SettingNotFoundException e2) {
                i2 = 0;
            }
            return i2 != 0;
        }
        if (this.b == null) {
            return false;
        }
        if (com.inmobi.commons.core.utilities.e.a(contextB, "signals", "android.permission.ACCESS_FINE_LOCATION")) {
            zIsProviderEnabled = this.b.isProviderEnabled("gps");
            zIsProviderEnabled2 = false;
        } else if (com.inmobi.commons.core.utilities.e.a(contextB, "signals", "android.permission.ACCESS_COARSE_LOCATION")) {
            zIsProviderEnabled2 = this.b.isProviderEnabled("network");
            zIsProviderEnabled = false;
        } else {
            zIsProviderEnabled = false;
            zIsProviderEnabled2 = false;
        }
        return zIsProviderEnabled2 || zIsProviderEnabled;
    }

    private Location h() {
        Location locationJ;
        Location locationI;
        try {
            if (a && f()) {
                locationJ = i ? j() : null;
                try {
                    locationI = this.b != null ? i() : null;
                } catch (Exception e2) {
                    e = e2;
                    new StringBuilder("SDK encountered unexpected error in getting a location fix; ").append(e.getMessage());
                }
            } else {
                locationI = null;
                locationJ = null;
            }
        } catch (Exception e3) {
            e = e3;
            locationJ = null;
        }
        return a(locationJ, locationI);
    }

    private static Location a(Location location, Location location2) {
        if (location == null && location2 == null) {
            try {
                com.inmobi.commons.core.e.b.a().a(new com.inmobi.commons.core.e.f("signals", "LocationFixFailed"));
            } catch (Exception e2) {
                new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
            }
            return null;
        }
        if (location == null) {
            new StringBuilder("Location info provided by Android Api client:").append(location2).append(" ts : ").append(location2.getTime());
            return location2;
        }
        if (location2 == null) {
            new StringBuilder("Location info provided by Google Api client:").append(location).append(" ts : ").append(location.getTime());
            return location;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            new StringBuilder("Location info provided by Google Api client:").append(location).append(" ts : ").append(location.getTime());
            return location;
        }
        if (z2) {
            new StringBuilder("Location info provided by Android Api client:").append(location2).append(" ts : ").append(location2.getTime());
            return location2;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        if (z5 || (z3 && (!z4 || !z6))) {
            new StringBuilder("Location info provided by Google Api client:").append(location).append(" ts : ").append(location.getTime());
            return location;
        }
        new StringBuilder("Location info provided by Android Api client:").append(location2).append(" ts : ").append(location2.getTime());
        return location2;
    }

    private Location i() {
        Location locationK = null;
        Criteria criteria = new Criteria();
        if (com.inmobi.commons.core.utilities.e.a(com.inmobi.commons.a.a.b(), "signals", "android.permission.ACCESS_FINE_LOCATION")) {
            criteria.setAccuracy(1);
        } else if (com.inmobi.commons.core.utilities.e.a(com.inmobi.commons.a.a.b(), "signals", "android.permission.ACCESS_COARSE_LOCATION")) {
            criteria.setAccuracy(2);
        }
        criteria.setCostAllowed(false);
        String bestProvider = this.b.getBestProvider(criteria, true);
        if (bestProvider != null) {
            try {
                locationK = this.b.getLastKnownLocation(bestProvider);
            } catch (Exception e2) {
                try {
                    HashMap map = new HashMap();
                    map.put("type", "SecurityException");
                    map.put("message", e2.getMessage());
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a("signals", "ExceptionCaught", map);
                } catch (Exception e3) {
                    new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
                }
            }
            if (locationK == null) {
                locationK = k();
            }
        }
        new StringBuilder("Location info provided by Location manager:").append(locationK != null);
        return locationK;
    }

    private static Location j() {
        try {
            Field declaredField = Class.forName("com.google.android.gms.location.LocationServices").getDeclaredField("FusedLocationApi");
            return (Location) Class.forName("com.google.android.gms.location.FusedLocationProviderApi").getMethod("getLastLocation", Class.forName("com.google.android.gms.common.api.GoogleApiClient")).invoke(declaredField.get(null), d);
        } catch (ClassNotFoundException e2) {
            return null;
        } catch (IllegalAccessException e3) {
            return null;
        } catch (NoSuchFieldException e4) {
            return null;
        } catch (NoSuchMethodException e5) {
            return null;
        } catch (InvocationTargetException e6) {
            return null;
        }
    }

    private Location k() {
        Location lastKnownLocation;
        if (this.b == null) {
            return null;
        }
        List<String> providers = this.b.getProviders(true);
        int size = providers.size() - 1;
        Location location = null;
        while (size >= 0) {
            String str = providers.get(size);
            if (this.b.isProviderEnabled(str)) {
                try {
                    lastKnownLocation = this.b.getLastKnownLocation(str);
                } catch (SecurityException e2) {
                    try {
                        HashMap map = new HashMap();
                        map.put("type", "SecurityException");
                        map.put("message", e2.getMessage());
                        com.inmobi.commons.core.e.b.a();
                        com.inmobi.commons.core.e.b.a("signals", "ExceptionCaught", map);
                        lastKnownLocation = location;
                    } catch (Exception e3) {
                        new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
                        lastKnownLocation = location;
                    }
                }
                if (lastKnownLocation != null) {
                    return lastKnownLocation;
                }
            } else {
                lastKnownLocation = location;
            }
            size--;
            location = lastKnownLocation;
        }
        return location;
    }

    private HashMap<String, Object> a(Location location, boolean z) {
        HashMap<String, Object> map = new HashMap<>();
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return map;
        }
        if (location != null) {
            if (location.getTime() > 0) {
                map.put("u-ll-ts", Long.valueOf(location.getTime()));
            }
            map.put("u-latlong-accu", location.getLatitude() + "," + location.getLongitude() + "," + ((int) location.getAccuracy()));
            map.put("sdk-collected", Integer.valueOf(z ? 1 : 0));
        }
        if (a) {
            map.put("loc-allowed", Integer.valueOf(f() ? 1 : 0));
        }
        if (f() && b()) {
            if (com.inmobi.commons.core.utilities.e.a(contextB, "signals", "android.permission.ACCESS_COARSE_LOCATION")) {
                map.put("loc-granularity", "coarse");
            }
            if (com.inmobi.commons.core.utilities.e.a(contextB, "signals", "android.permission.ACCESS_FINE_LOCATION")) {
                map.put("loc-granularity", "fine");
            }
        } else {
            map.put("loc-granularity", "none");
        }
        return map;
    }
}
