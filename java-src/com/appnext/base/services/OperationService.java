package com.appnext.base.services;

import android.app.IntentService;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import com.appnext.base.a.a.a;
import com.appnext.base.b;
import com.appnext.base.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.e;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class OperationService extends IntentService {
    private static final String TAG = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/OperationService;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/services/OperationService;-><clinit>()V");
            safedk_OperationService_clinit_e8d54a51cd50feba6bf8f57e1309d054();
            startTimeStats.stopMeasure("Lcom/appnext/base/services/OperationService;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OperationService() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/OperationService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/services/OperationService;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
        if (p1 == null) {
            return false;
        }
        return p0.sendBroadcast(p1);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(@Nullable Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/OperationService;->onHandleIntent(Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            stopSelf();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/services/OperationService;->onHandleIntent(Landroid/content/Intent;)V");
        safedk_OperationService_onHandleIntent_467fc5e5bbd37f941eeebd374c2c43c0(intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/services/OperationService;->onHandleIntent(Landroid/content/Intent;)V");
    }

    static void safedk_OperationService_clinit_e8d54a51cd50feba6bf8f57e1309d054() {
        TAG = OperationService.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private OperationService(StartTimeStats p1) {
        super(OperationService.class.getName());
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/OperationService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/services/OperationService;-><init>()V")) {
            super(OperationService.class.getName());
        }
    }

    protected void safedk_OperationService_onHandleIntent_467fc5e5bbd37f941eeebd374c2c43c0(Intent p0) {
        if (b(p0)) {
            d(p0);
        } else {
            c(p0);
        }
    }

    private boolean b(@Nullable Intent intent) {
        Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f;
        String string;
        return (intent == null || (bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent)) == null || (string = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getString(c.jz)) == null || !string.equals(c.jz)) ? false : true;
    }

    private void c(@Nullable Intent intent) {
        String key;
        Bundle bundle;
        com.appnext.base.a.b.c cVarAv;
        try {
            i.cE().init(getApplicationContext());
            d.init(getApplicationContext());
            a.g(getApplicationContext());
            if (k.p(getApplicationContext())) {
                i.cE().putBoolean(i.ki, true);
                return;
            }
            if (intent != null) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, c.jn);
                key = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "action");
                Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent);
                cVarAv = e.cy().av(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                bundle = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f;
            } else {
                key = null;
                bundle = null;
                cVarAv = null;
            }
            if (cVarAv != null) {
                String strBc = cVarAv.bc();
                if (strBc == null || strBc.equalsIgnoreCase(c.jt) || !"interval".equalsIgnoreCase(cVarAv.be()) || System.currentTimeMillis() - i.cE().getLong(cVarAv.getKey() + i.jY, 0L) >= 4000) {
                    com.appnext.base.operations.d dVarBG = com.appnext.base.operations.d.bG();
                    if (key == null) {
                        key = cVarAv.getKey();
                    }
                    dVarBG.a(key, cVarAv, bundle);
                }
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }

    private void d(@Nullable Intent intent) {
        ArrayList arrayList;
        ActivityRecognitionResult activityRecognitionResultExtractResult = ActivityRecognitionResult.extractResult(intent);
        if (activityRecognitionResultExtractResult != null && (arrayList = (ArrayList) activityRecognitionResultExtractResult.getProbableActivities()) != null) {
            Intent intent2 = new Intent(c.jA);
            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent2, c.jB, arrayList);
            safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager.getInstance(this), intent2);
        }
    }
}
