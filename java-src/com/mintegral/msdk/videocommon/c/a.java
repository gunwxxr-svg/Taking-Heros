package com.mintegral.msdk.videocommon.c;

import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardSettingController.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/c/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/c/a;-><clinit>()V");
            safedk_a_clinit_c72416fdfe80088cae391c7d4fc5c1ea();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/c/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_c72416fdfe80088cae391c7d4fc5c1ea() {
        a = a.class.getName();
    }

    public final void a(Context context, final String str, String str2) {
        b bVar = new b(context);
        l lVar = new l();
        lVar.a("app_id", str);
        lVar.a("sign", CommonMD5.getMD5(str + str2));
        bVar.a(com.mintegral.msdk.base.common.a.l, lVar, new com.mintegral.msdk.base.common.net.a.c() { // from class: com.mintegral.msdk.videocommon.c.a.1
            @Override // com.mintegral.msdk.base.common.net.a.c
            public final void a(JSONObject jSONObject) {
                if (jSONObject != null) {
                    try {
                        jSONObject.put("current_time", System.currentTimeMillis());
                        com.mintegral.msdk.videocommon.e.b.a();
                        com.mintegral.msdk.videocommon.e.b.b(str, jSONObject.toString());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.mintegral.msdk.base.common.net.a.c
            public final void a(String str3) {
                h.d(a.a, str3);
            }
        });
    }

    public final void a(Context context, final String str, String str2, final String str3, final c cVar) {
        b bVar = new b(context);
        l lVar = new l();
        lVar.a("app_id", str);
        lVar.a("sign", CommonMD5.getMD5(str + str2));
        lVar.a("unit_ids", Constants.RequestParameters.LEFT_BRACKETS + str3 + Constants.RequestParameters.RIGHT_BRACKETS);
        bVar.a(com.mintegral.msdk.base.common.a.l, lVar, new com.mintegral.msdk.base.common.net.a.c() { // from class: com.mintegral.msdk.videocommon.c.a.2
            @Override // com.mintegral.msdk.base.common.net.a.c
            public final void a(JSONObject jSONObject) {
                if (jSONObject != null) {
                    try {
                        if (com.mintegral.msdk.videocommon.e.b.a(jSONObject.toString())) {
                            jSONObject.put("current_time", System.currentTimeMillis());
                            com.mintegral.msdk.videocommon.e.b.a();
                            com.mintegral.msdk.videocommon.e.b.a(str, str3, jSONObject.toString());
                            cVar.a();
                        } else {
                            cVar.a("data error");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.mintegral.msdk.base.common.net.a.c
            public final void a(String str4) {
                cVar.a("request error");
            }
        });
    }
}
