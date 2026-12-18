package com.my.target;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: EnvironmentParamsDataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class bl extends bm {
    private boolean gZ = true;
    private boolean ha = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(@NonNull Context context) {
        return h("android.permission.ACCESS_FINE_LOCATION", context) || h("android.permission.ACCESS_COARSE_LOCATION", context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(@NonNull String str, @NonNull Context context) {
        int iCheckCallingOrSelfPermission = -1;
        try {
            iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission(str);
        } catch (Throwable th) {
            g.a("unable to check " + str + " permission! Unexpected throwable in Context.checkCallingOrSelfPermission() method: " + th.getMessage());
        }
        return iCheckCallingOrSelfPermission == 0;
    }

    public boolean aL() {
        return this.ha;
    }

    public boolean aM() {
        return this.gZ;
    }

    public void g(boolean z) {
        this.ha = z;
    }

    public void h(boolean z) {
        this.gZ = z;
    }

    @Override // com.my.target.bm
    public synchronized void collectData(@NonNull Context context) {
        removeAll();
        if (this.gZ) {
            if (h("android.permission.ACCESS_FINE_LOCATION", context) || h("android.permission.ACCESS_COARSE_LOCATION", context)) {
                l(context);
            }
            if (this.ha) {
                if (h("android.permission.ACCESS_WIFI_STATE", context)) {
                    m(context);
                }
                if (h("android.permission.ACCESS_COARSE_LOCATION", context)) {
                    n(context);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    @SuppressLint({"MissingPermission"})
    private void l(@NonNull Context context) {
        float f = Float.MAX_VALUE;
        long j = 0;
        Location location = null;
        String str = null;
        LocationManager locationManager = (LocationManager) context.getSystemService(i.LOCATION);
        if (locationManager != null) {
            for (String str2 : locationManager.getAllProviders()) {
                try {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                    if (lastKnownLocation != null) {
                        g.a("locationProvider: " + str2);
                        float accuracy = lastKnownLocation.getAccuracy();
                        long time = lastKnownLocation.getTime();
                        if (location == null || (time > j && accuracy < f)) {
                            location = lastKnownLocation;
                            j = time;
                            f = accuracy;
                        } else {
                            str2 = str;
                        }
                    } else {
                        str2 = str;
                    }
                } catch (SecurityException e) {
                    g.a("No permissions for get geo data");
                }
                str = str2;
            }
            if (location != null) {
                addParam(i.LOCATION, location.getLatitude() + "," + location.getLongitude() + "," + location.getAccuracy() + "," + location.getSpeed() + "," + (j / 1000));
                addParam(i.aa, str);
                g.a("location: " + location.getLatitude() + ", " + location.getLongitude() + " accuracy = " + location.getAccuracy() + " speed = " + location.getSpeed() + " time = " + (j / 1000) + "  provider: " + str);
            }
        }
    }

    @SuppressLint({"HardwareIds"})
    private void m(@NonNull Context context) {
        c cVar = new c(context);
        if (cVar.hC != null) {
            WifiInfo wifiInfo = cVar.hC;
            String bssid = wifiInfo.getBSSID();
            if (bssid == null) {
                bssid = "";
            }
            int linkSpeed = wifiInfo.getLinkSpeed();
            int networkId = wifiInfo.getNetworkId();
            int rssi = wifiInfo.getRssi();
            String ssid = wifiInfo.getSSID();
            if (ssid == null) {
                ssid = "";
            }
            addParam("wifi", bssid + "," + ssid + "," + rssi + "," + networkId + "," + linkSpeed);
            g.a("mac: " + wifiInfo.getMacAddress());
            g.a("ip: " + wifiInfo.getIpAddress());
            g.a("wifi: " + bssid + "," + ssid + "," + rssi + "," + networkId + "," + linkSpeed);
        }
        if (cVar.hD != null) {
            int i = 1;
            Iterator<ScanResult> it = cVar.hD.iterator();
            while (true) {
                int i2 = i;
                if (it.hasNext()) {
                    ScanResult next = it.next();
                    if (i2 < 6) {
                        g.a(next.level + "");
                        String str = next.BSSID;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = next.SSID;
                        if (str2 == null) {
                            str2 = "";
                        }
                        addParam("wifi" + i2, str + "," + str2 + "," + next.level);
                        g.a("wifi" + i2 + ": " + str + "," + str2 + "," + next.level);
                        i = i2 + 1;
                    } else {
                        i = i2;
                    }
                } else {
                    return;
                }
            }
        }
    }

    private void n(@NonNull Context context) {
        a aVar = new a(context);
        if (aVar.hc != null) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < aVar.hc.size()) {
                    StringBuilder sb = new StringBuilder();
                    b bVar = (b) aVar.hc.get(i2);
                    if (!"cdma".equals(bVar.type)) {
                        sb.append(bVar.type).append(",").append(bVar.hh).append(",").append(bVar.hi).append(",").append(bVar.mcc).append(",").append(bVar.mnc).append(",").append(bVar.level).append(",").append(bVar.hj).append(",").append(bVar.hk).append(",").append(bVar.hl).append(",").append(bVar.hm).append(",").append(bVar.hn).append(",").append(bVar.ho).append(",").append(bVar.hp);
                    } else {
                        sb.append(bVar.hq).append(",").append(bVar.hr).append(",").append(bVar.hs).append(",").append(bVar.ht).append(",").append(bVar.hu).append(",").append(bVar.hv).append(",").append(bVar.level).append(",").append(bVar.hw).append(",").append(bVar.hk).append(",").append(bVar.hx).append(",").append(bVar.hj).append(",").append(bVar.hy).append(",").append(bVar.hz).append(",").append(bVar.hA).append(",").append(bVar.hB);
                    }
                    addParam(i.Y + (i2 != 0 ? Integer.valueOf(i2) : ""), sb.toString());
                    i = i2 + 1;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: EnvironmentParamsDataProvider.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class a {

        @Nullable
        private String hb;

        @Nullable
        private ArrayList<b> hc;

        a(@NonNull Context context) {
            this.hc = null;
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                try {
                    if (Build.VERSION.SDK_INT >= 17 && bl.h("android.permission.ACCESS_COARSE_LOCATION", context)) {
                        this.hc = b(telephonyManager);
                    }
                    if (this.hc == null || this.hc.isEmpty()) {
                        if (bl.h("android.permission.ACCESS_FINE_LOCATION", context) || bl.h("android.permission.ACCESS_COARSE_LOCATION", context)) {
                            this.hc = a(telephonyManager);
                        }
                    }
                } catch (Exception e) {
                    g.a("Environment provider exception " + e.getMessage());
                }
            }
        }

        @SuppressLint({"MissingPermission"})
        @Nullable
        private ArrayList<b> a(@NonNull TelephonyManager telephonyManager) {
            CellLocation cellLocation = telephonyManager.getCellLocation();
            if (cellLocation == null || !(cellLocation instanceof GsmCellLocation)) {
                return null;
            }
            ArrayList<b> arrayList = new ArrayList<>();
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            b bVar = new b("gsm");
            arrayList.add(bVar);
            bVar.hh = gsmCellLocation.getCid();
            bVar.hi = gsmCellLocation.getLac();
            this.hb = telephonyManager.getNetworkOperator();
            if (!TextUtils.isEmpty(this.hb)) {
                try {
                    bVar.mcc = Integer.parseInt(this.hb.substring(0, 3));
                    bVar.mnc = Integer.parseInt(this.hb.substring(3));
                } catch (Exception e) {
                    g.a("unable to substring network operator " + this.hb);
                }
            }
            g.a("current cell: " + bVar.hh + "," + bVar.hi + "," + bVar.mcc + "," + bVar.mnc);
            return arrayList;
        }

        @SuppressLint({"MissingPermission"})
        @TargetApi(17)
        @Nullable
        private ArrayList<b> b(@NonNull TelephonyManager telephonyManager) {
            b bVar;
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null) {
                return null;
            }
            ArrayList<b> arrayList = new ArrayList<>();
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    if (cellInfo instanceof CellInfoLte) {
                        bVar = new b("lte");
                        CellIdentityLte cellIdentity = ((CellInfoLte) cellInfo).getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = ((CellInfoLte) cellInfo).getCellSignalStrength();
                        bVar.hh = cellIdentity.getCi();
                        bVar.hi = Integer.MAX_VALUE;
                        bVar.mcc = cellIdentity.getMcc();
                        bVar.mnc = cellIdentity.getMnc();
                        bVar.level = cellSignalStrength.getLevel();
                        bVar.hj = cellSignalStrength.getDbm();
                        bVar.hk = cellSignalStrength.getAsuLevel();
                        bVar.hl = cellSignalStrength.getTimingAdvance();
                        if (Build.VERSION.SDK_INT >= 24) {
                            bVar.hm = cellIdentity.getEarfcn();
                        }
                        bVar.hn = Integer.MAX_VALUE;
                        bVar.ho = Integer.MAX_VALUE;
                        bVar.hp = cellIdentity.getTac();
                    } else if (cellInfo instanceof CellInfoGsm) {
                        bVar = new b("gsm");
                        CellIdentityGsm cellIdentity2 = ((CellInfoGsm) cellInfo).getCellIdentity();
                        CellSignalStrengthGsm cellSignalStrength2 = ((CellInfoGsm) cellInfo).getCellSignalStrength();
                        bVar.hh = cellIdentity2.getCid();
                        bVar.hi = cellIdentity2.getLac();
                        bVar.mcc = cellIdentity2.getMcc();
                        bVar.mnc = cellIdentity2.getMnc();
                        bVar.level = cellSignalStrength2.getLevel();
                        bVar.hj = cellSignalStrength2.getDbm();
                        bVar.hk = cellSignalStrength2.getAsuLevel();
                        if (Build.VERSION.SDK_INT >= 26) {
                            bVar.hl = cellSignalStrength2.getTimingAdvance();
                        } else {
                            bVar.hl = Integer.MAX_VALUE;
                        }
                        bVar.hm = Integer.MAX_VALUE;
                        if (Build.VERSION.SDK_INT >= 24) {
                            bVar.hn = cellIdentity2.getBsic();
                        }
                        bVar.ho = cellIdentity2.getPsc();
                        bVar.hp = Integer.MAX_VALUE;
                    } else if (Build.VERSION.SDK_INT >= 18 && (cellInfo instanceof CellInfoWcdma)) {
                        bVar = new b("wcdma");
                        CellIdentityWcdma cellIdentity3 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        CellSignalStrengthWcdma cellSignalStrength3 = ((CellInfoWcdma) cellInfo).getCellSignalStrength();
                        bVar.hh = cellIdentity3.getCid();
                        bVar.hi = cellIdentity3.getLac();
                        bVar.mcc = cellIdentity3.getMcc();
                        bVar.mnc = cellIdentity3.getMnc();
                        bVar.level = cellSignalStrength3.getLevel();
                        bVar.hj = cellSignalStrength3.getDbm();
                        bVar.hk = cellSignalStrength3.getAsuLevel();
                        bVar.hl = Integer.MAX_VALUE;
                        if (Build.VERSION.SDK_INT >= 24) {
                            bVar.hm = cellIdentity3.getUarfcn();
                        }
                        bVar.hn = Integer.MAX_VALUE;
                        bVar.ho = cellIdentity3.getPsc();
                        bVar.hp = Integer.MAX_VALUE;
                    } else if (cellInfo instanceof CellInfoCdma) {
                        bVar = new b("cdma");
                        CellIdentityCdma cellIdentity4 = ((CellInfoCdma) cellInfo).getCellIdentity();
                        CellSignalStrengthCdma cellSignalStrength4 = ((CellInfoCdma) cellInfo).getCellSignalStrength();
                        bVar.hq = cellIdentity4.getNetworkId();
                        bVar.hr = cellIdentity4.getSystemId();
                        bVar.hs = cellIdentity4.getBasestationId();
                        bVar.ht = cellIdentity4.getLatitude();
                        bVar.hu = cellIdentity4.getLongitude();
                        bVar.hv = cellSignalStrength4.getCdmaLevel();
                        bVar.level = cellSignalStrength4.getLevel();
                        bVar.hw = cellSignalStrength4.getEvdoLevel();
                        bVar.hk = cellSignalStrength4.getAsuLevel();
                        bVar.hx = cellSignalStrength4.getCdmaDbm();
                        bVar.hj = cellSignalStrength4.getDbm();
                        bVar.hy = cellSignalStrength4.getEvdoDbm();
                        bVar.hz = cellSignalStrength4.getEvdoEcio();
                        bVar.hA = cellSignalStrength4.getCdmaEcio();
                        bVar.hB = cellSignalStrength4.getEvdoSnr();
                    }
                    arrayList.add(bVar);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: EnvironmentParamsDataProvider.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class b {
        static final String hd = "cdma";
        static final String he = "gsm";
        static final String hf = "wcdma";
        static final String hg = "lte";
        public final String type;
        int hh = Integer.MAX_VALUE;
        int hi = Integer.MAX_VALUE;
        int mcc = Integer.MAX_VALUE;
        int mnc = Integer.MAX_VALUE;
        int level = Integer.MAX_VALUE;
        int hj = Integer.MAX_VALUE;
        int hk = Integer.MAX_VALUE;
        int hl = Integer.MAX_VALUE;
        int hm = Integer.MAX_VALUE;
        int hn = Integer.MAX_VALUE;
        int ho = Integer.MAX_VALUE;
        int hp = Integer.MAX_VALUE;
        int hq = Integer.MAX_VALUE;
        int hr = Integer.MAX_VALUE;
        int hs = Integer.MAX_VALUE;
        int ht = Integer.MAX_VALUE;
        int hu = Integer.MAX_VALUE;
        int hv = Integer.MAX_VALUE;
        int hw = Integer.MAX_VALUE;
        int hx = Integer.MAX_VALUE;
        int hy = Integer.MAX_VALUE;
        int hz = Integer.MAX_VALUE;
        int hA = Integer.MAX_VALUE;
        int hB = Integer.MAX_VALUE;

        b(String str) {
            this.type = str;
        }
    }

    /* JADX INFO: compiled from: EnvironmentParamsDataProvider.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class c {
        WifiInfo hC;
        List<ScanResult> hD;

        @SuppressLint({"MissingPermission"})
        c(@NonNull Context context) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    this.hC = wifiManager.getConnectionInfo();
                    if (Build.VERSION.SDK_INT < 24 || bl.k(context)) {
                        this.hD = wifiManager.getScanResults();
                    }
                    if (this.hD != null) {
                        Collections.sort(this.hD, new Comparator<ScanResult>() { // from class: com.my.target.bl.c.1
                            @Override // java.util.Comparator
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(ScanResult scanResult, ScanResult scanResult2) {
                                if (scanResult.level < scanResult2.level) {
                                    return 1;
                                }
                                if (scanResult.level > scanResult2.level) {
                                    return -1;
                                }
                                return 0;
                            }
                        });
                    }
                }
            } catch (SecurityException e) {
                g.a("No permissions for access to wifi state");
            }
        }
    }
}
