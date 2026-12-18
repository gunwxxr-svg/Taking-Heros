package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.appnext.base.b;
import com.appnext.base.b.c;
import com.appnext.base.b.f;
import com.appnext.base.b.l;
import com.appnext.base.receivers.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class dchar extends a {
    public static final String he = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/dchar;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/dchar;-><clinit>()V");
            safedk_dchar_clinit_4705572d3fb0eeebf99437f122018902();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/dchar;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dchar() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/dchar;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/dchar;-><init>()V");
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/dchar;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/dchar;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_dchar_onReceive_c9ae00b6091eced82eb0704f3cffa80e(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/dchar;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private dchar(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/dchar;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/dchar;-><init>()V")) {
        }
    }

    static void safedk_dchar_clinit_4705572d3fb0eeebf99437f122018902() {
        he = dchar.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (!hasPermission()) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.ACTION_POWER_CONNECTED");
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.ACTION_POWER_DISCONNECTED");
            return intentFilter;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    public void safedk_dchar_onReceive_c9ae00b6091eced82eb0704f3cffa80e(Context p0, Intent p1) {
        try {
            super.onReceive(p0, p1);
            l.k("Receiver", he);
            b(he, String.valueOf(Boolean.valueOf(f.k(p0.getApplicationContext()))), c.a.Boolean);
        } catch (Throwable th) {
            b.a(th);
        }
    }
}
