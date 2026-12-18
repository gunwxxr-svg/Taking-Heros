package com.mintegral.msdk.videocommon.e;

import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardSettingManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static a a;
    private static Map<String, c> b;
    private static b c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/e/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/e/b;-><clinit>()V");
            safedk_b_clinit_cecad2ed92f0f66d39f8e592f4f58ef4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/e/b;-><clinit>()V");
        }
    }

    private b() {
    }

    static void safedk_b_clinit_cecad2ed92f0f66d39f8e592f4f58ef4() {
        b = new HashMap();
        a = null;
    }

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069  */
    public static a b() {
        boolean z;
        if (a == null) {
            String strA = com.mintegral.msdk.base.a.a.a.a().a("reward_" + com.mintegral.msdk.base.controller.a.d().k());
            if (!TextUtils.isEmpty(strA)) {
                a aVarA = a.a(strA);
                if (aVarA != null) {
                    long jA = aVarA.a();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jK = jA + aVarA.k();
                    if (jK > jCurrentTimeMillis) {
                        h.b("RewardSettingManager", "app setting nexttime is not ready  [settingNextRequestTime= " + jK + " currentTime = " + jCurrentTimeMillis + Constants.RequestParameters.RIGHT_BRACKETS);
                        z = false;
                    } else {
                        h.b("RewardSettingManager", "app setting timeout or not exists");
                        z = true;
                    }
                } else {
                    h.b("RewardSettingManager", "app setting timeout or not exists");
                    z = true;
                }
                if (z) {
                    c(com.mintegral.msdk.base.controller.a.d().k(), com.mintegral.msdk.base.controller.a.d().l());
                    return c();
                }
                return aVarA;
            }
            c(com.mintegral.msdk.base.controller.a.d().k(), com.mintegral.msdk.base.controller.a.d().l());
            return c();
        }
        return a;
    }

    private static void c(String str, String str2) {
        new com.mintegral.msdk.videocommon.c.a().a(com.mintegral.msdk.base.controller.a.d().i(), str, str2);
    }

    public static void a(String str, String str2, String str3, com.mintegral.msdk.videocommon.c.c cVar) {
        new com.mintegral.msdk.videocommon.c.a().a(com.mintegral.msdk.base.controller.a.d().i(), str, str2, str3, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007a  */
    public static c a(String str, String str2) {
        boolean z;
        String str3 = "reward_" + str + "_" + str2;
        if (b.containsKey(str3)) {
            return b.get(str3);
        }
        c cVarA = c.a(com.mintegral.msdk.base.a.a.a.a().a(str3));
        a aVarB = b();
        if (aVarB != null && cVarA != null) {
            long jC = aVarB.c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jG = jC + cVarA.G();
            if (jG > jCurrentTimeMillis) {
                h.b("RewardSettingManager", "unit setting  nexttime is not ready  [settingNextRequestTime= " + jG + " currentTime = " + jCurrentTimeMillis + Constants.RequestParameters.RIGHT_BRACKETS);
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        b.put(str3, cVarA);
        return cVarA;
    }

    public static a c() {
        a aVar = new a();
        HashMap map = new HashMap();
        map.put("1", 1000);
        map.put("9", 1000);
        map.put("8", 1000);
        HashMap map2 = new HashMap();
        map2.put("1", new com.mintegral.msdk.videocommon.b.c("Virtual Item", 1));
        aVar.a(map);
        aVar.b(map2);
        aVar.b();
        aVar.d();
        aVar.f();
        aVar.h();
        aVar.j();
        return aVar;
    }

    public static void a(String str, String str2, String str3) {
        String str4 = "reward_" + str + "_" + str2;
        com.mintegral.msdk.base.a.a.a.a().a(str4, str3);
        b.put(str4, c.a(str3));
    }

    public static void b(String str, String str2) {
        com.mintegral.msdk.base.a.a.a.a().a("reward_" + str, str2);
        a = a.a(str2);
    }

    public static boolean a(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (TextUtils.isEmpty(str) || (jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("unitSetting")) == null) {
                return false;
            }
            return (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || TextUtils.isEmpty(jSONArrayOptJSONArray.optJSONObject(0).optString("unitId"))) ? false : true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static c d() {
        c cVar = new c();
        try {
            cVar.v();
            cVar.t();
            cVar.x();
            cVar.F();
            cVar.y();
            cVar.A();
            cVar.C();
            cVar.E();
            cVar.o();
            cVar.p();
            cVar.r();
            cVar.n();
            cVar.j();
            cVar.h();
            cVar.f();
            cVar.d();
            cVar.b();
            cVar.l();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cVar;
    }
}
