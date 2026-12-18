package com.mintegral.msdk.base.common.net.a;

import android.support.v4.app.NotificationCompat;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonMTGJSONObjectResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends b {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/a/c;-><clinit>()V");
            safedk_c_clinit_96b79ebf94f5ed224db4290e2dd7643c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/a/c;-><clinit>()V");
        }
    }

    public abstract void a(String str);

    /* JADX WARN: Can't rename method to resolve collision */
    public abstract void a(JSONObject jSONObject);

    @Override // com.mintegral.msdk.base.common.net.d
    public final /* synthetic */ void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        h.b(a, "content = " + jSONObject2);
        int iOptInt = jSONObject2.optInt("status");
        if (iOptInt == 1 || iOptInt == 200) {
            a(jSONObject2.optJSONObject("data"));
        } else {
            a(jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
        }
    }

    static void safedk_c_clinit_96b79ebf94f5ed224db4290e2dd7643c() {
        a = c.class.getSimpleName();
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
        h.d(a, "errorCode = " + i);
        a(c(i));
    }
}
