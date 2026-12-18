package com.appnext.base.operations.imp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import com.appnext.base.a.b.c;
import com.appnext.base.b;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.g;
import com.appnext.base.b.h;
import com.appnext.base.b.l;
import com.appnext.base.operations.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class wfpx extends a {
    private String hd;
    private Context mContext;

    public wfpx(c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.mContext = d.getContext();
    }

    @Override // com.appnext.base.operations.a
    @SuppressLint({"MissingPermission"})
    public void bB() {
        try {
            if (!hasPermission()) {
                com.appnext.base.operations.d.bG().a(this);
            } else {
                g.cC().b(new Runnable() { // from class: com.appnext.base.operations.imp.wfpx.1
                    @Override // java.lang.Runnable
                    public void run() {
                        List<ScanResult> scanResults;
                        try {
                            WifiManager wifiManager = (WifiManager) wfpx.this.mContext.getApplicationContext().getSystemService("wifi");
                            if (!wfpx.this.hasPermission() || !wifiManager.isWifiEnabled() || (scanResults = wifiManager.getScanResults()) == null || scanResults.isEmpty()) {
                                wfpx.this.hd = null;
                            } else {
                                HashSet hashSet = new HashSet();
                                JSONArray jSONArray = new JSONArray();
                                for (ScanResult scanResult : scanResults) {
                                    String strA = wfpx.this.a(scanResult);
                                    int iCalculateSignalLevel = WifiManager.calculateSignalLevel(scanResult.level, 100);
                                    if (!hashSet.contains(strA) && wfpx.this.e(iCalculateSignalLevel).booleanValue()) {
                                        l.k(getClass().getSimpleName(), "SSID: " + scanResult.SSID + " BSSID: " + scanResult.BSSID + " Level: " + iCalculateSignalLevel + " Hash: " + h.cD().aA(scanResult.BSSID));
                                        hashSet.add(strA);
                                        jSONArray.put(wfpx.this.al(strA));
                                    }
                                }
                                if (jSONArray.length() == 0) {
                                    wfpx.this.hd = null;
                                }
                                wfpx.this.hd = jSONArray.toString();
                            }
                            wfpx.this.bs();
                        } catch (Throwable th) {
                            b.a(th);
                        }
                    }
                }, 20000L);
            }
        } catch (Throwable th) {
            b.a(th);
            this.hd = null;
        }
    }

    @Override // com.appnext.base.operations.a
    public void bC() {
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        if (Build.VERSION.SDK_INT != 23 || f.g(d.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
            return f.g(this.mContext.getApplicationContext(), "android.permission.ACCESS_WIFI_STATE");
        }
        return false;
    }

    @Override // com.appnext.base.operations.a
    protected com.appnext.base.b.c.a bD() {
        return com.appnext.base.b.c.a.JSONArray;
    }

    protected String a(ScanResult scanResult) {
        return scanResult.SSID;
    }

    protected Object al(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ssid", str);
        } catch (Throwable th) {
            b.a(th);
        }
        return jSONObject;
    }

    protected Boolean e(int i) {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected List<com.appnext.base.a.b.b> getData() {
        if (this.hd.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.appnext.base.a.b.b(bw().getKey(), this.hd, com.appnext.base.b.c.a.JSONArray.getType()));
        return arrayList;
    }
}
