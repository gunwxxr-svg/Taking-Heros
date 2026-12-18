package com.applovin.impl.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.ironsource.environment.ConnectivityService;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class aj {
    private static final int[] a = null;
    private static final int[] b = null;
    private static final int[] c = null;
    private static final String d = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/aj;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/aj;-><clinit>()V");
            safedk_aj_clinit_f950cd36213841521c856f02dbe9cd20();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/aj;-><clinit>()V");
        }
    }

    private static NetworkInfo a(Context context) {
        ConnectivityManager connectivityManager;
        if (!ak.a("android.permission.ACCESS_NETWORK_STATE", context) || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        return AppLovinNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
    }

    static String a(AppLovinSdkImpl appLovinSdkImpl) {
        String str;
        NetworkInfo networkInfoA = a(appLovinSdkImpl.getApplicationContext());
        if (networkInfoA == null) {
            return "unknown";
        }
        int type = networkInfoA.getType();
        int subtype = networkInfoA.getSubtype();
        if (type == 1) {
            str = "wifi";
        } else if (type != 0) {
            str = "unknown";
        } else if (a(subtype, a)) {
            str = "2g";
        } else if (a(subtype, b)) {
            str = ConnectivityService.NETWORK_TYPE_3G;
        } else {
            str = a(subtype, c) ? "4g" : TapjoyConstants.TJC_CONNECTION_TYPE_MOBILE;
        }
        appLovinSdkImpl.getLogger().d(d, "Network " + type + "/" + subtype + " resolved to " + str);
        return str;
    }

    static String a(InputStream inputStream, AppLovinSdkImpl appLovinSdkImpl) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[((Integer) appLovinSdkImpl.get(ee.df)).intValue()];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            appLovinSdkImpl.getLogger().e(d, "Encountered error while reading stream", th);
            return null;
        }
    }

    static String a(String str, String str2, Map<String, String> map, AppLovinSdkImpl appLovinSdkImpl) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        StringBuilder sb = new StringBuilder(str + str2);
        if (map != null && map.size() > 0) {
            sb.append("?" + gh.a(map));
        }
        return sb.toString();
    }

    static String a(String str, Map<String, String> map, AppLovinSdkImpl appLovinSdkImpl) {
        String str2 = (String) appLovinSdkImpl.get(ee.m);
        if (map == null) {
            map = b(appLovinSdkImpl);
        } else {
            map.putAll(b(appLovinSdkImpl));
        }
        return a(str2, str, map, appLovinSdkImpl);
    }

    static JSONObject a(JSONObject jSONObject) throws JSONException {
        return (JSONObject) jSONObject.getJSONArray("results").get(0);
    }

    static void a(int i, AppLovinSdkImpl appLovinSdkImpl) {
        eh settingsManager = appLovinSdkImpl.getSettingsManager();
        if (i == 401) {
            settingsManager.a(ee.f, "");
            settingsManager.a(ee.h, "");
            settingsManager.a();
        } else if (i == 418) {
            settingsManager.a((eg<?>) ee.a, (Object) true);
            settingsManager.a();
        } else if (i >= 400 && i < 500) {
            appLovinSdkImpl.h();
        } else if (i == -1) {
            appLovinSdkImpl.h();
        }
    }

    static void a(JSONObject jSONObject, AppLovinSdkImpl appLovinSdkImpl) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        try {
            if (jSONObject.has("settings")) {
                eh settingsManager = appLovinSdkImpl.getSettingsManager();
                if (jSONObject.isNull("settings")) {
                    return;
                }
                settingsManager.a(jSONObject.getJSONObject("settings"));
                settingsManager.a();
                appLovinSdkImpl.getLogger().d(d, "New settings processed");
            }
        } catch (JSONException e) {
            appLovinSdkImpl.getLogger().e(d, "Unable to parse settings out of API response", e);
        }
    }

    private static boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(Context context, AppLovinSdkImpl appLovinSdkImpl) {
        if (!(ak.a("android.permission.ACCESS_NETWORK_STATE", context) && context.getSystemService("connectivity") != null)) {
            return true;
        }
        NetworkInfo networkInfoA = a(context);
        return networkInfoA != null ? AppLovinNetworkBridge.networkInfoIsConnected(networkInfoA) : ((Boolean) appLovinSdkImpl.get(ee.cH)).booleanValue();
    }

    static String b(String str, Map<String, String> map, AppLovinSdkImpl appLovinSdkImpl) {
        return a((String) appLovinSdkImpl.get(ee.n), str, map, appLovinSdkImpl);
    }

    private static Map<String, String> b(AppLovinSdkImpl appLovinSdkImpl) {
        HashMap map = new HashMap();
        String str = (String) appLovinSdkImpl.get(ee.h);
        if (gh.isValidString(str)) {
            map.put("device_token", str);
        } else {
            map.put(TapjoyConstants.TJC_API_KEY, appLovinSdkImpl.getSdkKey());
        }
        return map;
    }

    static void b(int i, AppLovinSdkImpl appLovinSdkImpl) {
        if (i == 418) {
            eh settingsManager = appLovinSdkImpl.getSettingsManager();
            settingsManager.a((eg<?>) ee.a, (Object) true);
            settingsManager.a();
        }
    }

    static void b(JSONObject jSONObject, AppLovinSdkImpl appLovinSdkImpl) {
        JSONArray jSONArrayA = by.a(jSONObject, "zones", (JSONArray) null, appLovinSdkImpl);
        if (jSONArrayA != null) {
            for (p pVar : appLovinSdkImpl.getZoneManager().a(jSONArrayA)) {
                if (pVar.e()) {
                    appLovinSdkImpl.getNativeAdService().a(pVar);
                } else {
                    appLovinSdkImpl.getAdService().preloadAds(pVar);
                }
            }
            appLovinSdkImpl.c().a(appLovinSdkImpl.getZoneManager().b());
            appLovinSdkImpl.d().a(appLovinSdkImpl.getZoneManager().b());
        }
    }

    static String c(String str, Map<String, String> map, AppLovinSdkImpl appLovinSdkImpl) {
        String str2 = (String) appLovinSdkImpl.get(ee.q);
        if (map == null) {
            map = b(appLovinSdkImpl);
        } else {
            map.putAll(b(appLovinSdkImpl));
        }
        return a(str2, str, map, appLovinSdkImpl);
    }

    static String d(String str, Map<String, String> map, AppLovinSdkImpl appLovinSdkImpl) {
        return a((String) appLovinSdkImpl.get(ee.r), str, map, appLovinSdkImpl);
    }

    static void safedk_aj_clinit_f950cd36213841521c856f02dbe9cd20() {
        a = new int[]{7, 4, 2, 1, 11};
        b = new int[]{5, 6, 10, 3, 9, 8, 14};
        c = new int[]{15, 12, 13};
        d = aj.class.getSimpleName();
    }
}
