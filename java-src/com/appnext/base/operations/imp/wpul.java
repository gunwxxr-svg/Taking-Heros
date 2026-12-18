package com.appnext.base.operations.imp;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.appnext.base.a.b.c;
import com.appnext.base.b;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.g;
import com.appnext.base.b.h;
import com.appnext.base.b.i;
import com.appnext.base.b.j;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.appnext.base.operations.a;
import com.appnext.base.receivers.imp.wfcn;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.my.target.be;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class wpul extends a implements j.c {
    private static final String hA = "ext_range";
    private static final long hB = 600000;
    private static final String he = null;
    private static WifiManager ho = null;
    private static final String hq = null;
    private static final String hs = null;
    private static final String hw = "level";
    private static final String hx = "level_local";
    private static final String hy = "level_local_con";
    private static final String hz = "level_local_ext";
    private j gZ;
    private List<ScanResult> hC;
    private boolean hD;
    private String hd;
    private WifiScanAvailable hp;
    private boolean hr;
    private final String ht;
    private final String hu;
    private final String hv;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/wpul;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/operations/imp/wpul;-><clinit>()V");
            safedk_wpul_clinit_bb65d3f4c1c2a71b424dedef45b183c2();
            startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/wpul;-><clinit>()V");
        }
    }

    static void safedk_wpul_clinit_bb65d3f4c1c2a71b424dedef45b183c2() {
        he = wpul.class.getSimpleName();
        hq = he + "LocationCurrentLocation";
        hs = he + "DB_Semaphore";
    }

    public wpul(c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.hd = null;
        this.hr = false;
        this.gZ = null;
        this.ht = he + "_last_scan_results";
        this.hu = he + "_last_sent_scan_results";
        this.hv = he + "_is_in_place";
        this.hD = false;
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return (Build.VERSION.SDK_INT != 23 || f.g(d.getContext(), "android.permission.ACCESS_FINE_LOCATION")) && f.g(d.getContext().getApplicationContext(), "android.permission.ACCESS_WIFI_STATE") && f.g(d.getContext().getApplicationContext(), "android.permission.CHANGE_WIFI_STATE");
    }

    @Override // com.appnext.base.operations.a
    @SuppressLint({bj.gw})
    public void bB() {
        try {
            l.k(he, "strart operation");
            if (hasPermission()) {
                Object objA = k.a(hs, com.appnext.base.b.c.a.Boolean);
                if (objA != null && (objA instanceof Boolean) && ((Boolean) objA).booleanValue()) {
                    bC();
                } else {
                    k.e(hs, String.valueOf(true), com.appnext.base.b.c.a.Boolean);
                    ho = (WifiManager) d.getContext().getApplicationContext().getSystemService("wifi");
                    if (!ho.isWifiEnabled()) {
                        bC();
                    } else {
                        this.hp = new WifiScanAvailable(this, (AnonymousClass1) null);
                        d.getContext().registerReceiver(this.hp, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
                        new SimpleDateFormat("HH:mm:ss", Locale.US);
                        new Date();
                        ho.startScan();
                    }
                }
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Location location) {
        try {
            if (bY()) {
                bC();
                return;
            }
            d(true);
            a(location, this.hC, false, false);
            if (location != null) {
                a(location, hq);
            }
            c(f(this.hC));
            bC();
        } catch (Throwable th) {
            b.a(th);
            bC();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Location location) {
        if (location != null) {
            try {
                if (!a(new LocationModel(location.getLatitude(), location.getLongitude()), an(hq))) {
                    Set<String> setAm = am(this.hu);
                    Set<String> setF = f(this.hC);
                    a(location, this.hC, false, true);
                    if (setAm != null) {
                        Iterator<String> it = setAm.iterator();
                        while (it.hasNext()) {
                            setF.add(it.next());
                        }
                        c(setF);
                    }
                    bC();
                    return;
                }
            } catch (Throwable th) {
                b.a(th);
                bC();
                return;
            }
        }
        d(false);
        a(location, this.hC, true, false);
        bC();
    }

    private Boolean bV() {
        try {
            Object objA = k.a(com.appnext.base.b.c.jN, com.appnext.base.b.c.a.Boolean);
            if (objA != null && (objA instanceof Boolean)) {
                return (Boolean) objA;
            }
        } catch (Throwable th) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bW() {
        try {
            this.hC = ho.getScanResults();
            if (this.hC == null) {
                bC();
                return;
            }
            boolean zBY = bY();
            int iB = bw().b(hx, 70);
            if (i.cE().getBoolean(wfcn.iN, false)) {
                if (zBY) {
                    bC();
                    return;
                }
                iB = bw().b(hy, 50);
            }
            int iB2 = zBY ? bw().b(hz, 25) : iB;
            ListIterator<ScanResult> listIterator = this.hC.listIterator();
            while (listIterator.hasNext()) {
                if (WifiManager.calculateSignalLevel(listIterator.next().level, 100) <= iB2) {
                    listIterator.remove();
                }
            }
            if (this.hC.size() == 0) {
                bC();
                return;
            }
            Set<String> setF = f(this.hC);
            if (zBY) {
                if (b(setF, this.hu)) {
                    if (bX()) {
                        Location locationCG = j.cG();
                        if (d(locationCG)) {
                            j jVar = new j();
                            jVar.a(this);
                            jVar.init();
                            return;
                        }
                        c(locationCG);
                        return;
                    }
                    c((Location) null);
                    return;
                }
                bC();
                return;
            }
            if (bV().booleanValue()) {
                bC();
                return;
            }
            l.k(he, "Searching for new location");
            boolean zA = a(setF, this.ht);
            b(setF);
            if (zA) {
                if (bX()) {
                    Location locationCG2 = j.cG();
                    if (d(locationCG2)) {
                        j jVar2 = new j();
                        jVar2.a(this);
                        jVar2.init();
                        return;
                    }
                    b(locationCG2);
                    return;
                }
                b((Location) null);
                return;
            }
            bC();
        } catch (Throwable th) {
            k.e(hs, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
            l.k(he, th.getMessage());
        }
    }

    private boolean bX() {
        try {
            if (f.g(d.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                return ((LocationManager) d.getContext().getSystemService(com.my.target.i.LOCATION)).isProviderEnabled("gps");
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    private Set<String> am(String str) {
        try {
            Object objA = k.a(str, com.appnext.base.b.c.a.Set);
            if (objA == null || !(objA instanceof Set)) {
                return null;
            }
            return (Set) objA;
        } catch (Throwable th) {
            return null;
        }
    }

    private String a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        int i = 1;
        while (it.hasNext()) {
            sb.append(it.next());
            if (i != set.size()) {
                sb.append(",");
                i++;
            }
        }
        return sb.toString();
    }

    private void b(Set<String> set) {
        k.e(this.ht, a(set), com.appnext.base.b.c.a.Set);
    }

    private void c(Set<String> set) {
        k.e(this.hu, a(set), com.appnext.base.b.c.a.Set);
    }

    private void d(boolean z) {
        k.e(this.hv, String.valueOf(z), com.appnext.base.b.c.a.Boolean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bY() {
        try {
            Object objA = k.a(this.hv, com.appnext.base.b.c.a.Boolean);
            if (objA == null || !(objA instanceof Boolean)) {
                return false;
            }
            return ((Boolean) objA).booleanValue();
        } catch (Throwable th) {
            return false;
        }
    }

    private void a(Location location, String str) {
        k.e(str + "Lat", String.valueOf(location.getLatitude()), com.appnext.base.b.c.a.Double);
        k.e(str + "Long", String.valueOf(location.getLongitude()), com.appnext.base.b.c.a.Double);
    }

    private LocationModel an(String str) {
        try {
            Object objA = k.a(str + "Long", com.appnext.base.b.c.a.Double);
            if (objA == null || !(objA instanceof Double)) {
                return null;
            }
            double dDoubleValue = ((Double) objA).doubleValue();
            Object objA2 = k.a(str + "Lat", com.appnext.base.b.c.a.Double);
            if (objA2 == null || !(objA2 instanceof Double)) {
                return null;
            }
            return new LocationModel(((Double) objA2).doubleValue(), dDoubleValue);
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    private Set<String> f(List<ScanResult> list) {
        if (list == null) {
            return null;
        }
        try {
            HashSet hashSet = new HashSet();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = list.get(i).SSID;
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    private boolean a(Set<String> set, String str) {
        if (set != null) {
            try {
                if (set.size() != 0) {
                    Set<String> setAm = am(str);
                    if (setAm == null || setAm.size() == 0) {
                        return false;
                    }
                    Iterator<String> it = set.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        i = setAm.contains(it.next().trim()) ? i + 1 : i;
                    }
                    if (i != 0) {
                        if (i / setAm.size() < 0.75d) {
                            return false;
                        }
                    }
                    return true;
                }
            } catch (Throwable th) {
                return false;
            }
        }
        return false;
    }

    private boolean b(Set<String> set, String str) {
        if (set != null) {
            try {
                if (set.size() != 0) {
                    Set<String> setAm = am(str);
                    if (setAm == null || setAm.size() == 0) {
                        return false;
                    }
                    Iterator<String> it = set.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        i = setAm.contains(it.next().trim()) ? i + 1 : i;
                    }
                    if (i != 0) {
                        if (i / setAm.size() >= 0.15d) {
                            return false;
                        }
                    }
                    return true;
                }
            } catch (Throwable th) {
                return false;
            }
        }
        return false;
    }

    private void a(Location location, List<ScanResult> list, boolean z, boolean z2) {
        try {
            int iB = bw().b("level", 6);
            JSONArray jSONArray = new JSONArray();
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                for (ScanResult scanResult : list) {
                    String strB = b(scanResult);
                    if (!hashSet.contains(strB) && WifiManager.calculateSignalLevel(scanResult.level, 100) >= iB) {
                        hashSet.add(strB);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("bssid", scanResult.BSSID);
                        jSONObject.put("ssid", scanResult.SSID);
                        jSONObject.put("strength", scanResult.level);
                        if (Build.VERSION.SDK_INT >= 17) {
                            jSONObject.put(IronSourceSegment.AGE, (int) (((SystemClock.elapsedRealtime() * 1000) - scanResult.timestamp) / 1000000));
                        }
                        jSONArray.put(jSONObject);
                    }
                }
            }
            this.hd = a(location, jSONArray, z, z2);
            bs();
        } catch (Throwable th) {
        }
    }

    @Override // com.appnext.base.operations.a
    public void bC() {
        try {
            synchronized (this) {
                try {
                    if (this.gZ != null) {
                        this.gZ.a((j.c) null);
                        this.gZ.cF();
                        this.gZ = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            b.a(th2);
        } finally {
            k.e(hs, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
        }
    }

    @Override // com.appnext.base.operations.a
    protected List<com.appnext.base.a.b.b> getData() {
        if (TextUtils.isEmpty(this.hd)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.appnext.base.a.b.b(wpul.class.getSimpleName(), this.hd, com.appnext.base.b.c.a.JSONObject.getType()));
        return arrayList;
    }

    @Override // com.appnext.base.operations.a
    protected com.appnext.base.b.c.a bD() {
        return com.appnext.base.b.c.a.JSONObject;
    }

    private String a(Location location, JSONArray jSONArray, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(i.ki, location != null ? location.getLatitude() : 1000.1d);
            jSONObject.put(SchemaSymbols.ATTVAL_LONG, location != null ? location.getLongitude() : 1000.1d);
            jSONObject.put("acc", location != null ? (int) location.getAccuracy() : 0);
            if (z2) {
                jSONObject.put("dnv", 1);
            }
            jSONObject.put("wl", jSONArray);
            jSONObject.put("wpxt", z ? 1 : 0);
            return jSONObject.toString();
        } catch (Throwable th) {
            b.a(th);
            return "";
        }
    }

    private String b(ScanResult scanResult) {
        try {
            return h.cD().aA(scanResult.BSSID);
        } catch (Throwable th) {
            return "";
        }
    }

    private boolean a(LocationModel locationModel, LocationModel locationModel2) {
        if (locationModel != null && locationModel2 == null) {
            return true;
        }
        try {
            float[] fArr = new float[3];
            int iB = bw().b(hA, 150);
            Location.distanceBetween(locationModel2.ca(), locationModel2.cb(), locationModel.ca(), locationModel.cb(), fArr);
            if (Math.abs(fArr[0]) > iB) {
                return true;
            }
        } catch (Throwable th) {
            b.a(th);
        }
        return false;
    }

    @Override // com.appnext.base.b.j.c
    public void a(final Location location) {
        try {
            if (!this.hr) {
                this.hr = true;
                if (this.gZ != null) {
                    this.gZ.a((j.c) null);
                    this.gZ.cF();
                    this.gZ = null;
                }
                g.cC().b(new Runnable() { // from class: com.appnext.base.operations.imp.wpul.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (wpul.this.bY()) {
                                wpul.this.c(location);
                            } else {
                                wpul.this.b(location);
                            }
                        } catch (Throwable th) {
                            k.e(wpul.hs, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            k.e(hs, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
        }
    }

    @Override // com.appnext.base.b.j.c
    public void onError(String str) {
        try {
            g.cC().b(new Runnable() { // from class: com.appnext.base.operations.imp.wpul.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (wpul.this.bY()) {
                            wpul.this.c((Location) null);
                        } else {
                            wpul.this.b((Location) null);
                        }
                    } catch (Throwable th) {
                        k.e(wpul.hs, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
                    }
                }
            });
        } catch (Throwable th) {
        }
    }

    private boolean d(Location location) {
        return location == null || location.getAccuracy() > 70.0f || System.currentTimeMillis() - location.getTime() > bw().a(be.a.eD, hB);
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class LocationModel {
        private double hF;
        private double hG;

        public LocationModel(double d, double d2) {
            this.hF = d;
            this.hG = d2;
        }

        public double ca() {
            return this.hF;
        }

        public double cb() {
            return this.hG;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class WifiScanAvailable extends BroadcastReceiver {
        final /* synthetic */ wpul hE;

        /* JADX WARN: Illegal instructions before constructor call */
        private WifiScanAvailable(wpul wpulVar) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(wpulVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* synthetic */ WifiScanAvailable(wpul wpulVar, AnonymousClass1 anonymousClass1) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;Lcom/appnext/base/operations/imp/wpul$1;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(wpulVar, anonymousClass1, startTimeStats);
            startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;Lcom/appnext/base/operations/imp/wpul$1;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.appnext")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_wpul$WifiScanAvailable_onReceive_f44551ba170028b90cb8b810b4f69d81(context, intent);
                startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private WifiScanAvailable(wpul p1, AnonymousClass1 p2, StartTimeStats p3) {
            this(p1);
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;Lcom/appnext/base/operations/imp/wpul$1;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;Lcom/appnext/base/operations/imp/wpul$1;)V")) {
                this(p1);
            }
        }

        private WifiScanAvailable(wpul p1, StartTimeStats p2) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/operations/imp/wpul$WifiScanAvailable;-><init>(Lcom/appnext/base/operations/imp/wpul;)V")) {
                this.hE = p1;
            } else {
                this.hE = p1;
            }
        }

        public void safedk_wpul$WifiScanAvailable_onReceive_f44551ba170028b90cb8b810b4f69d81(Context p0, Intent p1) {
            try {
                d.getContext().unregisterReceiver(this.hE.hp);
                if (!this.hE.hD) {
                    this.hE.hD = true;
                    g.cC().b(new Runnable() { // from class: com.appnext.base.operations.imp.wpul.WifiScanAvailable.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                WifiScanAvailable.this.hE.bW();
                            } catch (Throwable th) {
                                k.e(wpul.hs, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
                                b.a(th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                b.a(th);
            }
        }
    }
}
