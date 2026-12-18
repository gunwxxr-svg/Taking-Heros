package com.mintegral.msdk.b;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingRequestController.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/b/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/c;-><clinit>()V");
            safedk_c_clinit_1cbdf14d75fcabb92fefee3987f67254();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_1cbdf14d75fcabb92fefee3987f67254() {
        a = c.class.getSimpleName();
    }

    public final void a(final Context context, final String str, String str2) {
        if (context != null) {
            com.mintegral.msdk.b.a.b bVar = new com.mintegral.msdk.b.a.b(context);
            l lVar = new l();
            lVar.a("app_id", str);
            lVar.a("sign", CommonMD5.getMD5(str + str2));
            lVar.a("jm_a", com.mintegral.msdk.c.b.a(context).c());
            lVar.a("jm_n", new StringBuilder().append(com.mintegral.msdk.c.b.a(context).a()).toString());
            lVar.a("launcher", com.mintegral.msdk.c.b.a(context).b());
            bVar.a(com.mintegral.msdk.base.common.a.k, lVar, new com.mintegral.msdk.b.a.c() { // from class: com.mintegral.msdk.b.c.1
                @Override // com.mintegral.msdk.base.common.net.a.c
                public final void a(JSONObject jSONObject) {
                    try {
                        if (jSONObject == null) {
                            h.d(c.a, "app setting is null");
                        } else {
                            MIntegralConstans.ALLOW_APK_DOWNLOAD = jSONObject.optBoolean("aa");
                            jSONObject.put("current_time", System.currentTimeMillis());
                            b.a();
                            b.b(str, jSONObject.toString());
                            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.b.c.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.mintegral.msdk.base.controller.a.e();
                                }
                            }));
                        }
                        new com.mintegral.msdk.base.common.d.a(context).a();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.mintegral.msdk.base.common.net.a.c
                public final void a(String str3) {
                    new com.mintegral.msdk.base.common.d.a(context).a();
                    h.d(c.a, "get app setting error" + str3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00e6  */
    public final void a(Context context, final String str, String str2, final String str3) {
        boolean z = true;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = com.mintegral.msdk.base.controller.a.d().k();
            str2 = com.mintegral.msdk.base.controller.a.d().l();
        }
        b.a();
        a aVarB = b.b(str);
        if (b.a(str) && b.a(str, 1, str3)) {
            new c().a(com.mintegral.msdk.base.controller.a.d().i(), str, com.mintegral.msdk.base.controller.a.d().l());
        }
        d dVarC = b.c(str, str3);
        if (aVarB != null && dVarC != null) {
            long jAw = aVarB.aw() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jT = dVarC.t() + jAw;
            if (jT > jCurrentTimeMillis) {
                h.b(b.a, "unit setting  nexttime is not ready  [settingNextRequestTime= " + jT + " currentTime = " + jCurrentTimeMillis + Constants.RequestParameters.RIGHT_BRACKETS);
                z = false;
            } else {
                h.b(b.a, "unit setting timeout or not exists");
            }
        } else {
            h.b(b.a, "unit setting timeout or not exists");
        }
        if (z) {
            b.a();
            if (b.a(str, 2, str3)) {
                com.mintegral.msdk.b.a.b bVar = new com.mintegral.msdk.b.a.b(context);
                l lVar = new l();
                lVar.a("unit_ids", Constants.RequestParameters.LEFT_BRACKETS + str3 + Constants.RequestParameters.RIGHT_BRACKETS);
                lVar.a("app_id", str);
                lVar.a("sign", CommonMD5.getMD5(str + str2));
                bVar.a(com.mintegral.msdk.base.common.a.k, lVar, new com.mintegral.msdk.b.a.c() { // from class: com.mintegral.msdk.b.c.2
                    @Override // com.mintegral.msdk.base.common.net.a.c
                    public final void a(JSONObject jSONObject) {
                        try {
                            if (jSONObject == null) {
                                h.d(c.a, "UNIT SETTING IS NULL");
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                                    jSONObjectOptJSONObject.put("current_time", System.currentTimeMillis());
                                    b.a();
                                    b.a(str, str3, jSONObjectOptJSONObject.toString());
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.mintegral.msdk.base.common.net.a.c
                    public final void a(String str4) {
                        h.d(c.a, "GET UNITID SETTING ERROR" + str4);
                    }
                });
            }
        }
    }
}
