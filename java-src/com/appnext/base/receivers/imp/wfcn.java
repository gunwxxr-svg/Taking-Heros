package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.e;
import com.appnext.base.b.f;
import com.appnext.base.b.i;
import com.appnext.base.b.l;
import com.appnext.base.receivers.b;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class wfcn extends b {
    public static final String he = null;
    public static final String iM = "LAST_WIFI_CONNECTION";
    public static final String iN = null;
    private static final String iO = "<unknown ssid>";

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfcn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/wfcn;-><clinit>()V");
            safedk_wfcn_clinit_49ccce534338fc045d94d57dbf287d64();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/wfcn;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wfcn() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfcn;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/wfcn;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Parcelable safedk_Intent_getParcelableExtra_acd47623a925abc5a9160bce2b4941fb(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
        return p0 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p0.getParcelableExtra(p1);
    }

    @Override // com.appnext.base.receivers.b, com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfcn;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/wfcn;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_wfcn_onReceive_52e0dd37b9d98f4c2e2e2df2856fa374(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/wfcn;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private wfcn(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfcn;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/wfcn;-><init>()V")) {
        }
    }

    static void safedk_wfcn_clinit_49ccce534338fc045d94d57dbf287d64() {
        he = wfcn.class.getSimpleName();
        iN = he + "IS_CONNENTED";
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (hasPermission()) {
                return new IntentFilter("android.net.wifi.STATE_CHANGE");
            }
            return null;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return f.g(d.getContext().getApplicationContext(), "android.permission.ACCESS_NETWORK_STATE");
    }

    public void safedk_wfcn_onReceive_52e0dd37b9d98f4c2e2e2df2856fa374(Context p0, Intent p1) {
        c cVarAv;
        Boolean bool;
        final String string;
        try {
            super.onReceive(p0, p1);
            l.k("Receiver", he);
            if (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).equals("android.net.wifi.STATE_CHANGE") && (cVarAv = e.cy().av(he)) != null && !com.appnext.base.b.c.jy.equalsIgnoreCase(cVarAv.ba())) {
                if (!hasPermission()) {
                    l.m(he, "No permission granted android.permission.ACCESS_NETWORK_STATE");
                    return;
                }
                NetworkInfo networkInfo = (NetworkInfo) safedk_Intent_getParcelableExtra_acd47623a925abc5a9160bce2b4941fb(p1, "networkInfo");
                if (networkInfo != null && AppNextNetworkBridge.networkInfoIsConnected(networkInfo) && networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED) {
                    bool = true;
                    String extraInfo = networkInfo.getExtraInfo();
                    if (!TextUtils.isEmpty(extraInfo) && !extraInfo.equals(iO)) {
                        string = extraInfo.replace("\"", "");
                        i.cE().putString(iM, string);
                    } else {
                        return;
                    }
                } else if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.DISCONNECTED) {
                    bool = false;
                    string = i.cE().getString(iM, "");
                } else {
                    return;
                }
                final boolean zBooleanValue = bool.booleanValue();
                i.cE().putBoolean(iN, bool.booleanValue());
                new Handler().postDelayed(new Runnable() { // from class: com.appnext.base.receivers.imp.wfcn.1
                    @Override // java.lang.Runnable
                    public void run() {
                        wfcn.this.b(wfcn.he, wfcn.this.a(Boolean.valueOf(zBooleanValue), string), com.appnext.base.b.c.a.JSONArray);
                    }
                }, MTGInterstitialActivity.WEB_LOAD_TIME);
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }
}
