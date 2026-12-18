package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import com.appnext.base.a.b.c;
import com.appnext.base.b;
import com.appnext.base.b.d;
import com.appnext.base.b.e;
import com.appnext.base.b.f;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.appnext.base.receivers.a;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ctype extends a {
    private static final String KEY = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/ctype;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/ctype;-><clinit>()V");
            safedk_ctype_clinit_a7693c8a92c6e0e749e4fc866a891a0b();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/ctype;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ctype() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/ctype;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/ctype;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/ctype;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/ctype;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_ctype_onReceive_074955b1e89b8f2c47583ec81eb7fd4b(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/ctype;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private ctype(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/ctype;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/ctype;-><init>()V")) {
        }
    }

    static void safedk_ctype_clinit_a7693c8a92c6e0e749e4fc866a891a0b() {
        KEY = ctype.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (hasPermission()) {
                return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            }
            return null;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return f.g(d.getContext().getApplicationContext(), "android.permission.ACCESS_NETWORK_STATE");
    }

    public void safedk_ctype_onReceive_074955b1e89b8f2c47583ec81eb7fd4b(Context p0, Intent p1) {
        try {
            super.onReceive(p0, p1);
            l.k("Receiver", KEY);
            if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1)) && hasPermission()) {
                c cVarAv = e.cy().av(KEY);
                if (cVarAv != null && !com.appnext.base.b.c.jy.equalsIgnoreCase(cVarAv.ba())) {
                    NetworkInfo networkInfoJ = f.j(d.getContext());
                    if (networkInfoJ != null && AppNextNetworkBridge.networkInfoIsConnected(networkInfoJ)) {
                        ArrayList arrayList = new ArrayList();
                        String str = "";
                        String typeName = networkInfoJ.getTypeName();
                        if (!typeName.isEmpty()) {
                            arrayList.add(new com.appnext.base.a.b.b(KEY, CampaignEx.JSON_KEY_BTY, typeName, com.appnext.base.b.c.a.String.getType()));
                            str = "" + typeName;
                        }
                        String subtypeName = networkInfoJ.getSubtypeName();
                        if (!subtypeName.isEmpty()) {
                            arrayList.add(new com.appnext.base.a.b.b(KEY, "mctype", subtypeName, com.appnext.base.b.c.a.String.getType()));
                            str = str + subtypeName;
                        }
                        String strAG = k.aG(KEY);
                        k.j(KEY, str);
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        if ((strAG != null && !str.equals(strAG)) || strAG == null) {
                            a(KEY, arrayList);
                            return;
                        }
                        return;
                    }
                    return;
                }
                k.j(KEY, "");
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }

    protected String a(NetworkInfo networkInfo) {
        return networkInfo.getTypeName();
    }
}
