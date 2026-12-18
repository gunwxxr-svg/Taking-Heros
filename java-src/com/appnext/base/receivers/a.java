package com.appnext.base.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.appnext.base.b.d;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends BroadcastReceiver implements c {
    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/a;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/a;-><init>()V");
    }

    public abstract IntentFilter getBRFilter();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_a_onReceive_2ef657f3540816fd617cb972d591061f(context, intent);
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private a(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/a;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/a;-><init>()V")) {
        }
    }

    public void safedk_a_onReceive_2ef657f3540816fd617cb972d591061f(Context p0, Intent p1) {
        if (p0 != null) {
            try {
                d.init(p0);
                i.cE().init(d.getContext());
            } catch (Throwable th) {
                com.appnext.base.b.a(th);
            }
        }
    }

    protected void a(String str, String str2, com.appnext.base.b.c.a aVar) {
        k.d(str, str2, aVar);
    }

    protected void a(String str, List<com.appnext.base.a.b.b> list) {
        k.b(str, list);
    }

    protected void b(String str, String str2, com.appnext.base.b.c.a aVar) {
        String strAG = k.aG(str);
        if (TextUtils.isEmpty(strAG) || !strAG.equalsIgnoreCase(str2)) {
            a(str, str2, aVar);
            k.j(str, str2);
        }
    }

    @Override // com.appnext.base.receivers.c
    public boolean hasPermission() {
        return false;
    }

    @Override // com.appnext.base.receivers.c
    public boolean register() {
        IntentFilter bRFilter = getBRFilter();
        if (bRFilter == null) {
            return false;
        }
        d.getContext().registerReceiver(this, bRFilter);
        return true;
    }

    @Override // com.appnext.base.receivers.c
    public void unregister() {
        d.getContext().unregisterReceiver(this);
    }
}
