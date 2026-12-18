package com.appnext.base.receivers;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends a {
    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/b;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/b;-><init>()V");
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/b;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/b;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_b_onReceive_a67bc1fd3cd43048c08cb46aaa3dd718(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/b;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private b(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/b;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/b;-><init>()V")) {
        }
    }

    public void safedk_b_onReceive_a67bc1fd3cd43048c08cb46aaa3dd718(Context p0, Intent p1) {
        super.onReceive(p0, p1);
    }

    protected String a(Boolean bool, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("connected", bool);
            jSONObject.put("name", str);
            jSONArray.put(jSONObject);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
        return jSONArray.toString();
    }
}
