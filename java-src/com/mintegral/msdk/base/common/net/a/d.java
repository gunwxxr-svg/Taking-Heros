package com.mintegral.msdk.base.common.net.a;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.appnext.base.b.i;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.utils.j;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonRequestParamsForAdd.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private static String a;
    private static String b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/a/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/a/d;-><clinit>()V");
            safedk_d_clinit_54cd5898e2c04d7613317be41b09c6f4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/a/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_54cd5898e2c04d7613317be41b09c6f4() {
        a = "";
        b = "";
    }

    public static void a(l lVar, Context context) {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            lVar.a("cache1", new StringBuilder().append(j.c()).toString());
            lVar.a("cache2", new StringBuilder().append(j.a()).toString());
            lVar.a("power_rate", new StringBuilder().append(com.mintegral.msdk.base.utils.b.a()).toString());
            lVar.a("charging", new StringBuilder().append(com.mintegral.msdk.base.utils.b.b()).toString());
        }
        lVar.a("pkg_source", com.mintegral.msdk.base.utils.c.a(com.mintegral.msdk.base.utils.c.l(context), context));
        b(lVar);
    }

    public static void a(l lVar) {
        lVar.a("api_version", "1.4");
    }

    public static void c(l lVar) {
        if (lVar != null) {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                lVar.a("model");
                lVar.a("brand");
                lVar.a("screen_size");
                lVar.a("cache1");
                lVar.a("cache2");
                lVar.a("power_rate");
                lVar.a("charging");
                lVar.a("sub_ip");
                lVar.a("network_type");
                lVar.a("useragent");
                lVar.a("ua");
                lVar.a(SchemaSymbols.ATTVAL_LANGUAGE);
                lVar.a("timezone");
                lVar.a("network_str");
                lVar.a(Constants.RequestParameters.NETWORK_MNC);
                lVar.a(Constants.RequestParameters.NETWORK_MCC);
                lVar.a(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME);
                lVar.a("gp_version");
            }
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_DEVICE_ID)) {
                lVar.a(ApiHelperImpl.PARAM_GAID);
            }
        }
    }

    public static void b(l lVar) {
        Location locationH;
        Context contextI = com.mintegral.msdk.base.controller.a.d().i();
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (aVarB.am() == 1) {
                    if (com.mintegral.msdk.base.utils.c.b(contextI) != null) {
                        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                        if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITYIMEIMAC)) {
                            jSONObject.put("imei", com.mintegral.msdk.base.utils.c.b(contextI));
                        }
                    }
                    if (com.mintegral.msdk.base.utils.c.g(contextI) != null) {
                        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                        if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITYIMEIMAC)) {
                            jSONObject.put("mac", com.mintegral.msdk.base.utils.c.g(contextI));
                        }
                    }
                }
                if (aVarB.ao() == 1 && com.mintegral.msdk.base.utils.c.c(contextI) != null) {
                    com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                    if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_ANDROID_ID)) {
                        jSONObject.put("android_id", com.mintegral.msdk.base.utils.c.c(contextI));
                    }
                }
                if (aVarB.aH() == 1) {
                    com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                    if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GPS) && (locationH = com.mintegral.msdk.base.controller.a.d().h()) != null) {
                        String string = new StringBuilder().append(locationH.getLatitude()).toString();
                        String string2 = new StringBuilder().append(locationH.getLongitude()).toString();
                        String string3 = new StringBuilder().append(locationH.getTime()).toString();
                        String string4 = new StringBuilder().append(locationH.getAccuracy()).toString();
                        String provider = locationH.getProvider();
                        jSONObject.put(i.ki, string);
                        jSONObject.put("lng", string2);
                        jSONObject.put("gpst", string3);
                        jSONObject.put("gps_accuracy", string4);
                        jSONObject.put("gps_type", provider);
                    }
                }
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("cid", new StringBuilder().append(com.mintegral.msdk.base.utils.c.m()).toString());
                }
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    if (!jSONObject.equals(a)) {
                        b = com.mintegral.msdk.base.utils.a.b(jSONObject.toString());
                    }
                    if (!TextUtils.isEmpty(b)) {
                        lVar.a("dvi", b);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        int iG = com.mintegral.msdk.base.utils.c.g();
        if (iG == -1) {
            return;
        }
        lVar.a("unknown_source", String.valueOf(iG));
    }
}
