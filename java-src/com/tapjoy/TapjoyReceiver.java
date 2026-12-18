package com.tapjoy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.dy;
import com.tapjoy.internal.eb;
import com.tapjoy.internal.ef;
import com.tapjoy.internal.fy;
import com.tapjoy.internal.ga;
import com.tapjoy.internal.gb;
import com.tapjoy.internal.gd;
import com.tapjoy.internal.gm;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TapjoyReceiver extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public TapjoyReceiver() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TapjoyReceiver;-><init>()V");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.m);
        TapJoyCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TapjoyReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_TapjoyReceiver_onReceive_b534b38f6fff9ace519165cdc47271e3(context, intent);
            startTimeStats.stopMeasure("Lcom/tapjoy/TapjoyReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private TapjoyReceiver(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TapjoyReceiver;-><init>()V")) {
        }
    }

    public void safedk_TapjoyReceiver_onReceive_b534b38f6fff9ace519165cdc47271e3(Context p0, Intent p1) {
        Intent intent;
        gd.b(p0);
        if ("com.tapjoy.PUSH_CLICK".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, "com.tapjoy.PUSH_ID");
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, Tapjoy.INTENT_EXTRA_PUSH_PAYLOAD);
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, "com.tapjoy.PUSH_PLACEMENT");
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null && strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.length() != 0) {
                PackageManager packageManager = p0.getPackageManager();
                String packageName = p0.getPackageName();
                Intent intent2 = new Intent("android.intent.action.MAIN");
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent2, packageName);
                safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent2, "android.intent.category.LAUNCHER");
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 0);
                if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                    intent = null;
                } else {
                    Intent intent3 = new Intent(intent2);
                    safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent3, 268435456);
                    safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent3, listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name);
                    intent = intent3;
                }
                if (intent != null) {
                    if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 != null) {
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, Tapjoy.INTENT_EXTRA_PUSH_PAYLOAD, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                    }
                    gb gbVarA = gb.a(p0);
                    if (gbVarA.f.c(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                        ga gaVar = gbVarA.g;
                        dy.a aVarA = gaVar.a(eb.APP, "push_click");
                        aVarA.s = new ef(null, null, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                        gaVar.a(aVarA);
                    }
                    if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 != null) {
                        gm.a(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
                    }
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(p0, intent);
                } else {
                    fy.b("No intent that can be used to launch the main activity.");
                }
            }
        }
        if (isOrderedBroadcast()) {
            setResult(-1, null, null);
        }
    }
}
