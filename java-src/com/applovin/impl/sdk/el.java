package com.applovin.impl.sdk;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.common.stats.LoggingConstants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import java.util.Locale;
import mf.org.apache.xerces.impl.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class el extends eb {
    el(AppLovinSdkImpl appLovinSdkImpl) {
        super("SubmitData", appLovinSdkImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectA = aj.a(jSONObject);
            eh settingsManager = this.d.getSettingsManager();
            settingsManager.a(ee.f, jSONObjectA.getString("device_id"));
            settingsManager.a(ee.h, jSONObjectA.getString("device_token"));
            settingsManager.a(ee.g, jSONObjectA.getString("publisher_id"));
            settingsManager.a();
            aj.a(jSONObjectA, this.d);
            this.d.i();
            aj.b(jSONObjectA, this.d);
            if (jSONObjectA.has("adserver_parameters")) {
                settingsManager.a(ee.B, jSONObjectA.getJSONObject("adserver_parameters").toString());
            }
            String strA = by.a(jSONObjectA, "latest_version", "", this.d);
            if (a(strA)) {
                this.d.getLogger().userError("ALSdk", "Please integrate the latest version of the AppLovin SDK (" + strA + "). Not doing so can negatively impact your eCPMs!");
            }
        } catch (Throwable th) {
            this.e.e(this.c, "Unable to parse API response", th);
        }
    }

    private boolean a(String str) {
        try {
            if (gh.isValidString(str) && !AppLovinSdk.VERSION.equals(str)) {
                List<String> listA = ad.a(str, "\\.");
                List<String> listA2 = ad.a(AppLovinSdk.VERSION, "\\.");
                if (listA.size() == 3 && listA2.size() == 3) {
                    for (int i = 0; i < 3; i++) {
                        int i2 = Integer.parseInt(listA2.get(i));
                        int i3 = Integer.parseInt(listA.get(i));
                        if (i2 < i3) {
                            return true;
                        }
                        if (i2 > i3) {
                            return false;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            this.d.getLogger().e(this.c, "Encountered exception while checking if current version is outdated", th);
        }
        return false;
    }

    private void b(JSONObject jSONObject) throws JSONException {
        ak dataCollector = this.d.getDataCollector();
        ao aoVarC = dataCollector.c();
        aq aqVarA = dataCollector.a();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("model", aqVarA.a);
        jSONObject2.put("os", aqVarA.b);
        jSONObject2.put("brand", aqVarA.d);
        jSONObject2.put("brand_name", aqVarA.e);
        jSONObject2.put("hardware", aqVarA.f);
        jSONObject2.put(com.safedk.android.utils.d.g, aqVarA.h);
        jSONObject2.put("revision", aqVarA.g);
        jSONObject2.put("adns", aqVarA.m);
        jSONObject2.put("adnsd", aqVarA.n);
        jSONObject2.put("gy", aqVarA.v);
        jSONObject2.put(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, aqVarA.i);
        jSONObject2.put("carrier", aqVarA.j);
        jSONObject2.put("orientation_lock", aqVarA.l);
        jSONObject2.put("tz_offset", aqVarA.o);
        jSONObject2.put("adr", aqVarA.q ? "1" : "0");
        jSONObject2.put("wvvc", aqVarA.p);
        jSONObject2.put("volume", aqVarA.s);
        jSONObject2.put("type", "android");
        jSONObject2.put("sim", aqVarA.u ? "1" : "0");
        e(jSONObject2);
        Boolean bool = aqVarA.w;
        if (bool != null) {
            jSONObject2.put("huc", bool.toString());
        }
        Boolean bool2 = aqVarA.x;
        if (bool2 != null) {
            jSONObject2.put("aru", bool2.toString());
        }
        ap apVar = aqVarA.r;
        if (apVar != null) {
            jSONObject2.put("act", apVar.a);
            jSONObject2.put("acm", apVar.b);
        }
        String str = aqVarA.t;
        if (AppLovinSdkUtils.isValidString(str)) {
            jSONObject2.put("ua", gh.c(str));
        }
        Locale locale = aqVarA.k;
        if (locale != null) {
            jSONObject2.put(Constants.LOCALE_PROPERTY, gh.c(locale.toString()));
        }
        jSONObject.put("device_info", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(CampaignEx.JSON_KEY_PACKAGE_NAME, aoVarC.c);
        jSONObject3.put("installer_name", aoVarC.d);
        jSONObject3.put("app_name", aoVarC.a);
        jSONObject3.put(TapjoyConstants.TJC_APP_VERSION_NAME, aoVarC.b);
        jSONObject3.put("installed_at", aoVarC.e);
        jSONObject3.put("applovin_sdk_version", AppLovinSdk.VERSION);
        jSONObject3.put("ic", this.d.isInitializedInMainActivity());
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f);
        String str2 = (String) this.d.get(ej.a, null, defaultSharedPreferences);
        if (AppLovinSdkUtils.isValidString(str2)) {
            jSONObject3.put("first_install", str2);
            if (str2.equalsIgnoreCase(Boolean.toString(true))) {
                this.d.put(ej.a, Boolean.toString(false), defaultSharedPreferences);
            }
        }
        String str3 = (String) this.d.get(ee.I);
        if (str3 != null && str3.length() > 0) {
            jSONObject3.put("plugin_version", str3);
        }
        jSONObject.put("app_info", jSONObject3);
    }

    private void c(JSONObject jSONObject) throws JSONException {
        if (((Boolean) this.d.get(ee.R)).booleanValue()) {
            jSONObject.put(LoggingConstants.LOG_FILE_PREFIX, this.d.a().b());
        }
    }

    private void d(JSONObject jSONObject) {
        em emVar = new em(this, Values.POST, new JSONObject(), "Repeat" + this.c, this.d);
        emVar.a(aj.a("device", null, this.d));
        emVar.b(aj.c("device", null, this.d));
        emVar.a(jSONObject);
        emVar.c(((Integer) this.d.get(ee.i)).intValue());
        emVar.a(ee.m);
        emVar.b(ee.q);
        emVar.run();
    }

    private void e(JSONObject jSONObject) {
        try {
            an anVarD = this.d.getDataCollector().d();
            String str = anVarD.b;
            if (gh.isValidString(str)) {
                jSONObject.put("idfa", str);
            }
            jSONObject.put("dnt", Boolean.toString(anVarD.a));
        } catch (Throwable th) {
            this.e.e(a(), "Failed to populate advertising info", th);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.e.i(this.c, "Submitting user data...");
            JSONObject jSONObject = new JSONObject();
            b(jSONObject);
            c(jSONObject);
            jSONObject.put("sc", this.d.get(ee.A));
            d(jSONObject);
        } catch (JSONException e) {
            this.e.e(this.c, "Unable to build JSON message with collected data", e);
        }
    }
}
