package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.appnext.base.b;
import com.appnext.base.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.receivers.a;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class wfct extends a {
    public static final String he = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfct;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/wfct;-><clinit>()V");
            safedk_wfct_clinit_05805d08a3641a6fada5fa9cb9e5e2df();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/wfct;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wfct() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfct;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/wfct;-><init>()V");
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfct;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/wfct;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_wfct_onReceive_f3c1e2964a37d01dfd14c33d49483d14(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/wfct;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private wfct(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/wfct;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/wfct;-><init>()V")) {
        }
    }

    static void safedk_wfct_clinit_05805d08a3641a6fada5fa9cb9e5e2df() {
        he = wfct.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (hasPermission()) {
                return new IntentFilter("android.net.wifi.WIFI_STATE_CHANGED");
            }
            return null;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return f.g(d.getContext().getApplicationContext(), "android.permission.ACCESS_WIFI_STATE");
    }

    public void safedk_wfct_onReceive_f3c1e2964a37d01dfd14c33d49483d14(Context p0, Intent p1) {
        final boolean z = true;
        try {
            super.onReceive(p0, p1);
            if (hasPermission()) {
                int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, "wifi_state", 4);
                if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 != 3) {
                    if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 1) {
                        z = false;
                    } else {
                        return;
                    }
                }
                new Handler().postDelayed(new Runnable() { // from class: com.appnext.base.receivers.imp.wfct.1
                    @Override // java.lang.Runnable
                    public void run() {
                        wfct.this.b(wfct.he, String.valueOf(z), c.a.Boolean);
                    }
                }, MTGInterstitialActivity.WEB_LOAD_TIME);
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }
}
