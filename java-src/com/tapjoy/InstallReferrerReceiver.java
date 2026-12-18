package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.gb;
import com.tapjoy.internal.l;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes4.dex */
public class InstallReferrerReceiver extends l {
    /* JADX WARN: Illegal instructions before constructor call */
    public InstallReferrerReceiver() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/InstallReferrerReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/InstallReferrerReceiver;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    @Override // com.tapjoy.internal.l, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/InstallReferrerReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/InstallReferrerReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_InstallReferrerReceiver_onReceive_a5242519a23bcff7ddc8aeb8087dc816(context, intent);
        startTimeStats.stopMeasure("Lcom/tapjoy/InstallReferrerReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private InstallReferrerReceiver(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/InstallReferrerReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/InstallReferrerReceiver;-><init>()V")) {
        }
    }

    public void safedk_InstallReferrerReceiver_onReceive_a5242519a23bcff7ddc8aeb8087dc816(Context p0, Intent p1) {
        String strA = gb.a(p0, p1);
        int iA = a(p0, p1);
        if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(p1, "fiverocks:verify", false) && isOrderedBroadcast()) {
            setResultCode(iA + 1);
            if (strA != null) {
                try {
                    setResultData("http://play.google.com/store/apps/details?id=" + p0.getPackageName() + "&referrer=" + URLEncoder.encode(strA, "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                }
            }
        }
    }
}
