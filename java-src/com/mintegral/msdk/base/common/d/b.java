package com.mintegral.msdk.base.common.d;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.appnext.base.b.i;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.plus.PlusShare;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.net.Aa;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.s;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.MTGConfiguration;
import com.mintegral.msdk.rover.e;
import com.my.target.be;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.d;
import com.tapjoy.TapjoyConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReportUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/d/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/b;-><clinit>()V");
            safedk_b_clinit_4a7b078a968a5d5af3a9899bd51d7d77();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_4a7b078a968a5d5af3a9899bd51d7d77() {
        a = b.class.getSimpleName();
    }

    private static String b(Context context, String str) {
        Location locationH;
        String string = "";
        if (context == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pf", "1");
            jSONObject.put("ov", c.i());
            jSONObject.put("pn", c.l(context));
            jSONObject.put("vn", c.i(context));
            jSONObject.put("vc", c.h(context));
            jSONObject.put("ot", c.f(context));
            jSONObject.put("dm", c.c());
            jSONObject.put("bd", c.e());
            jSONObject.put(ApiHelperImpl.PARAM_GAID, c.k());
            jSONObject.put(Constants.RequestParameters.NETWORK_MNC, c.b());
            jSONObject.put(Constants.RequestParameters.NETWORK_MCC, c.a());
            int iN = c.n(context);
            jSONObject.put("nt", iN);
            jSONObject.put("nts", c.a(context, iN));
            jSONObject.put("l", c.e(context));
            jSONObject.put("tz", c.h());
            jSONObject.put("ua", c.f());
            jSONObject.put("app_id", com.mintegral.msdk.base.controller.a.d().k());
            jSONObject.put(MIntegralConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("sv", MTGConfiguration.SDK_VERSION);
            jSONObject.put("gpv", c.o(context));
            jSONObject.put("ss", c.j(context) + "x" + c.k(context));
            com.mintegral.msdk.b.b.a();
            com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (aVarB != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (aVarB.am() == 1) {
                        if (c.b(context) != null) {
                            jSONObject2.put("imei", c.b(context));
                        }
                        if (c.g(context) != null) {
                            jSONObject2.put("mac", c.g(context));
                        }
                    }
                    if (aVarB.ao() == 1 && c.c(context) != null) {
                        jSONObject2.put("android_id", c.c(context));
                    }
                    if (aVarB.aH() == 1 && (locationH = com.mintegral.msdk.base.controller.a.d().h()) != null) {
                        String string2 = new StringBuilder().append(locationH.getLatitude()).toString();
                        String string3 = new StringBuilder().append(locationH.getLongitude()).toString();
                        String string4 = new StringBuilder().append(locationH.getTime()).toString();
                        String string5 = new StringBuilder().append(locationH.getAccuracy()).toString();
                        String provider = locationH.getProvider();
                        jSONObject2.put(i.ki, string2);
                        jSONObject2.put("lng", string3);
                        jSONObject2.put("gpst", string4);
                        jSONObject2.put("gps_accuracy", string5);
                        jSONObject2.put("gps_type", provider);
                    }
                    if (!TextUtils.isEmpty(jSONObject2.toString())) {
                        String strB = com.mintegral.msdk.base.utils.a.b(jSONObject2.toString());
                        if (!TextUtils.isEmpty(strB)) {
                            jSONObject.put("dvi", URLEncoder.encode(strB, AudienceNetworkActivity.WEBVIEW_ENCODING));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            string = jSONObject.toString();
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            return string;
        }
    }

    public static String a(Campaign campaign, int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(be.a.CATEGORY, "adtrack");
            jSONObject.put("action", str);
            jSONObject.put(PlusShare.KEY_CALL_TO_ACTION_LABEL, i);
            if (campaign != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", campaign.getId());
                jSONObject2.put("title", campaign.getAppName());
                jSONObject.put("value", jSONObject2);
            } else {
                jSONObject.put("value", "");
            }
        } catch (Exception e) {
            h.d(a, "ad track data failed !");
        }
        return jSONObject.toString();
    }

    public static l a(String str, String str2, Context context, String str3) {
        l lVar = new l();
        lVar.a("m_device_info", b(context, str3));
        lVar.a("m_action", str);
        try {
            if (!TextUtils.isEmpty(str2)) {
                h.a(a, "8.5.0 add channel ,before value : " + str2);
                String strA = Aa.a();
                if (strA == null) {
                    strA = "";
                }
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("channel", strA);
                str2 = jSONObject.toString();
                h.a(a, "8.5.0 add channel ,update value : " + str2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        lVar.a("m_data", str2);
        lVar.a("m_sdk", "msdk");
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0137 A[Catch: Exception -> 0x020e, TRY_LEAVE, TryCatch #0 {Exception -> 0x020e, blocks: (B:3:0x0006, B:5:0x0025, B:6:0x00ad, B:10:0x0100, B:12:0x0137, B:45:0x0218, B:38:0x0205, B:13:0x013c, B:15:0x0142, B:17:0x0148, B:18:0x0151, B:20:0x0157, B:21:0x0160, B:23:0x0166, B:25:0x016c, B:26:0x0175, B:28:0x017b, B:30:0x0185, B:31:0x01e6, B:33:0x01f0, B:35:0x01fe, B:7:0x00dc, B:9:0x00e7), top: B:47:0x0006, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0142 A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:13:0x013c, B:15:0x0142, B:17:0x0148, B:18:0x0151, B:20:0x0157, B:21:0x0160, B:23:0x0166, B:25:0x016c, B:26:0x0175, B:28:0x017b, B:30:0x0185, B:31:0x01e6, B:33:0x01f0, B:35:0x01fe), top: B:48:0x013c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0148 A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:13:0x013c, B:15:0x0142, B:17:0x0148, B:18:0x0151, B:20:0x0157, B:21:0x0160, B:23:0x0166, B:25:0x016c, B:26:0x0175, B:28:0x017b, B:30:0x0185, B:31:0x01e6, B:33:0x01f0, B:35:0x01fe), top: B:48:0x013c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0157 A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:13:0x013c, B:15:0x0142, B:17:0x0148, B:18:0x0151, B:20:0x0157, B:21:0x0160, B:23:0x0166, B:25:0x016c, B:26:0x0175, B:28:0x017b, B:30:0x0185, B:31:0x01e6, B:33:0x01f0, B:35:0x01fe), top: B:48:0x013c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x01f0 A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:13:0x013c, B:15:0x0142, B:17:0x0148, B:18:0x0151, B:20:0x0157, B:21:0x0160, B:23:0x0166, B:25:0x016c, B:26:0x0175, B:28:0x017b, B:30:0x0185, B:31:0x01e6, B:33:0x01f0, B:35:0x01fe), top: B:48:0x013c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x01fe A[Catch: Exception -> 0x0217, TRY_LEAVE, TryCatch #1 {Exception -> 0x0217, blocks: (B:13:0x013c, B:15:0x0142, B:17:0x0148, B:18:0x0151, B:20:0x0157, B:21:0x0160, B:23:0x0166, B:25:0x016c, B:26:0x0175, B:28:0x017b, B:30:0x0185, B:31:0x01e6, B:33:0x01f0, B:35:0x01fe), top: B:48:0x013c, outer: #0 }] */
    private static l a(Context context) {
        com.mintegral.msdk.b.a aVarB;
        JSONObject jSONObject;
        String strB;
        Location locationH;
        l lVar = new l();
        try {
            lVar.a("platform", "1");
            lVar.a(CampaignEx.JSON_KEY_PACKAGE_NAME, URLEncoder.encode(c.l(context)));
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                lVar.a(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
                lVar.a("brand", URLEncoder.encode(c.e()));
                lVar.a("model", URLEncoder.encode(c.c()));
                lVar.a(ApiHelperImpl.PARAM_GAID, c.k());
                lVar.a(Constants.RequestParameters.NETWORK_MNC, c.b());
                lVar.a(Constants.RequestParameters.NETWORK_MCC, c.a());
                int iN = c.n(context);
                lVar.a("network_type", String.valueOf(iN));
                lVar.a("network_str", c.a(context, iN));
                lVar.a(SchemaSymbols.ATTVAL_LANGUAGE, URLEncoder.encode(c.e(context)));
                lVar.a("timezone", URLEncoder.encode(c.h()));
                lVar.a("ua", URLEncoder.encode(c.f()));
                lVar.a("gp_version", URLEncoder.encode(c.o(context)));
            }
            lVar.a(d.g, MTGConfiguration.SDK_VERSION);
            lVar.a("app_version_name", URLEncoder.encode(c.i(context)));
            lVar.a("orientation", URLEncoder.encode(new StringBuilder().append(c.f(context)).toString()));
            try {
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                    Class.forName("com.google.android.gms.common.GooglePlayServicesUtil");
                    lVar.a("gpsv", new StringBuilder().append(GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE).toString());
                    lVar.a("screen_size", c.j(context) + "x" + c.k(context));
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB != null) {
                        jSONObject = new JSONObject();
                        try {
                            if (aVarB.am() == 1) {
                                if (c.b(context) != null) {
                                    jSONObject.put("imei", c.b(context));
                                }
                                if (c.g(context) != null) {
                                    jSONObject.put("mac", c.g(context));
                                }
                            }
                            if (aVarB.ao() == 1 && c.c(context) != null) {
                                jSONObject.put("android_id", c.c(context));
                            }
                            if (aVarB.aH() == 1 && (locationH = com.mintegral.msdk.base.controller.a.d().h()) != null) {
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
                            if (!TextUtils.isEmpty(jSONObject.toString())) {
                                strB = com.mintegral.msdk.base.utils.a.b(jSONObject.toString());
                                if (!TextUtils.isEmpty(strB)) {
                                    lVar.a("dvi", strB);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    lVar.a("screen_size", c.j(context) + "x" + c.k(context));
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB != null) {
                        jSONObject = new JSONObject();
                        if (aVarB.am() == 1) {
                            if (c.b(context) != null) {
                                jSONObject.put("imei", c.b(context));
                            }
                            if (c.g(context) != null) {
                                jSONObject.put("mac", c.g(context));
                            }
                        }
                        if (aVarB.ao() == 1) {
                            jSONObject.put("android_id", c.c(context));
                        }
                        if (aVarB.aH() == 1) {
                            String string5 = new StringBuilder().append(locationH.getLatitude()).toString();
                            String string6 = new StringBuilder().append(locationH.getLongitude()).toString();
                            String string7 = new StringBuilder().append(locationH.getTime()).toString();
                            String string8 = new StringBuilder().append(locationH.getAccuracy()).toString();
                            String provider2 = locationH.getProvider();
                            jSONObject.put(i.ki, string5);
                            jSONObject.put("lng", string6);
                            jSONObject.put("gpst", string7);
                            jSONObject.put("gps_accuracy", string8);
                            jSONObject.put("gps_type", provider2);
                        }
                        if (!TextUtils.isEmpty(jSONObject.toString())) {
                            strB = com.mintegral.msdk.base.utils.a.b(jSONObject.toString());
                            if (!TextUtils.isEmpty(strB)) {
                                lVar.a("dvi", strB);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                h.d(a, "can't find com.google.android.gms.common.GooglePlayServicesUtil class");
            }
        } catch (Exception e3) {
            if (MIntegralConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return lVar;
    }

    public static l a(Context context, com.mintegral.msdk.base.entity.l lVar) {
        l lVarA = null;
        try {
            lVarA = a(context);
            lVarA.a("app_id", com.mintegral.msdk.base.controller.a.d().k());
            lVarA.a("data", URLEncoder.encode(lVar.d()));
            return lVarA;
        } catch (Exception e) {
            return lVarA;
        }
    }

    public static l a(String str, Context context) {
        l lVarA = a(context);
        lVarA.a("app_id", com.mintegral.msdk.base.controller.a.d().k());
        if (!TextUtils.isEmpty(str)) {
            try {
                lVarA.a("data", URLEncoder.encode(str, AudienceNetworkActivity.WEBVIEW_ENCODING));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        lVarA.a("m_sdk", "msdk");
        return lVarA;
    }

    public static l a(Context context, String str) {
        l lVarA = a(context);
        lVarA.a("app_id", com.mintegral.msdk.base.controller.a.d().k());
        if (!TextUtils.isEmpty(str)) {
            try {
                lVarA.a("data", URLEncoder.encode(str, AudienceNetworkActivity.WEBVIEW_ENCODING));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return lVarA;
    }

    public static l a(String str, Context context, String str2) {
        l lVarA = a(context);
        lVarA.a("app_id", com.mintegral.msdk.base.controller.a.d().k());
        lVarA.a(MIntegralConstans.PROPERTIES_UNIT_ID, str2);
        if (!TextUtils.isEmpty(str)) {
            try {
                lVarA.a("data", URLEncoder.encode(str, AudienceNetworkActivity.WEBVIEW_ENCODING));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        lVarA.a("m_sdk", "msdk");
        return lVarA;
    }

    public static String a(String str, Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("key=" + str);
        if (!map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                sb.append(Constants.RequestParameters.AMPERSAND + entry.getKey() + Constants.RequestParameters.EQUAL + entry.getValue());
            }
        }
        sb.append("\n");
        return sb.toString();
    }

    public static l a(CampaignEx campaignEx, List<e> list) {
        l lVar = new l();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        if (campaignEx != null) {
            try {
                jSONObject.put("cid", campaignEx.getId());
                jSONObject.put(CampaignEx.ROVER_KEY_MARK, campaignEx.getRoverMark());
            } catch (Exception e) {
            }
        }
        if (list != null && list.size() >= 0) {
            JSONArray jSONArray2 = new JSONArray();
            for (e eVar : list) {
                if (eVar != null) {
                    jSONArray2.put(eVar.a());
                }
            }
            jSONObject.put(com.mopub.common.Constants.VIDEO_TRACKING_URLS_KEY, jSONArray2);
        }
        jSONArray.put(jSONObject);
        lVar.a("data", jSONArray.toString());
        return lVar;
    }

    public static boolean a() {
        try {
            if (System.currentTimeMillis() - GridManager.GRID_CHECK_INTERVAL_MILLIS > ((Long) s.b(com.mintegral.msdk.base.controller.a.d().i(), "privateAuthorityTimesTamp", 0L)).longValue()) {
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    public static void b() {
        try {
            s.a(com.mintegral.msdk.base.controller.a.d().i(), "privateAuthorityTimesTamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, int i, int i2) {
        try {
            StringBuffer stringBuffer = new StringBuffer("key=2000056&");
            StringBuffer stringBufferAppend = campaignEx != null ? stringBuffer.append("cid=" + campaignEx.getId() + Constants.RequestParameters.AMPERSAND) : stringBuffer;
            com.mintegral.msdk.b.b.a();
            com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (aVarB == null) {
                com.mintegral.msdk.b.b.a();
                aVarB = com.mintegral.msdk.b.b.b();
            }
            StringBuffer stringBufferAppend2 = stringBufferAppend.append("unit_id=" + aVarB.e() + Constants.RequestParameters.AMPERSAND);
            String strK = c.k();
            if (!TextUtils.isEmpty(strK)) {
                stringBufferAppend2 = stringBufferAppend2.append("gaid=" + strK + Constants.RequestParameters.AMPERSAND);
            }
            StringBuffer stringBufferAppend3 = stringBufferAppend2.append("action_type=" + i + Constants.RequestParameters.AMPERSAND).append("jm_a=" + com.mintegral.msdk.c.b.a(context).c() + Constants.RequestParameters.AMPERSAND).append("jm_n=" + com.mintegral.msdk.c.b.a(context).a() + Constants.RequestParameters.AMPERSAND);
            if (campaignEx != null) {
                stringBufferAppend3 = stringBufferAppend3.append("rid=" + campaignEx.getRequestIdNotice() + Constants.RequestParameters.AMPERSAND);
            }
            new a(context).b(stringBufferAppend3.append("result_type=" + i2).toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
