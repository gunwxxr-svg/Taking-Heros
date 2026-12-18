package com.adcolony.sdk;

import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.util.Log;
import com.tapjoy.TapjoyConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdColonyAppOptions {
    public static final String ADMARVEL = "AdMarvel";
    public static final String ADMOB = "AdMob";
    public static final String ADOBEAIR = "Adobe AIR";
    public static final String AERSERVE = "AerServe";
    public static final int ALL = 2;
    public static final String APPODEAL = "Appodeal";
    public static final String COCOS2DX = "Cocos2d-x";
    public static final String CORONA = "Corona";
    public static final String FUSEPOWERED = "Fuse Powered";
    public static final String FYBER = "Fyber";
    public static final String IRONSOURCE = "ironSource";
    public static final int LANDSCAPE = 1;
    public static final String MOPUB = "MoPub";
    public static final int PORTRAIT = 0;

    @Deprecated
    public static final int SENSOR = 2;
    public static final String UNITY = "Unity";
    String[] b;
    AdColonyUserMetadata e;
    String a = "";
    JSONArray c = y.b();
    JSONObject d = y.a();

    public AdColonyAppOptions() {
        setOriginStore("google");
        if (a.b()) {
            l lVarA = a.a();
            if (lVarA.e()) {
                a(lVarA.d().a);
                a(lVarA.d().b);
            }
        }
    }

    public AdColonyAppOptions setGDPRRequired(boolean required) {
        setOption("gdpr_required", required);
        return this;
    }

    public boolean getGDPRRequired() {
        return y.d(this.d, "gdpr_required");
    }

    public AdColonyAppOptions setGDPRConsentString(@NonNull String consentString) {
        y.a(this.d, "consent_string", consentString);
        return this;
    }

    public String getGDPRConsentString() {
        return y.b(this.d, "consent_string");
    }

    public AdColonyAppOptions setAppVersion(@NonNull String app_version) {
        if (aw.d(app_version)) {
            setOption(TapjoyConstants.TJC_APP_VERSION_NAME, app_version);
        }
        return this;
    }

    public String getAppVersion() {
        return y.b(this.d, TapjoyConstants.TJC_APP_VERSION_NAME);
    }

    public AdColonyAppOptions setUserID(@NonNull String user_id) {
        if (aw.d(user_id)) {
            setOption("user_id", user_id);
        }
        return this;
    }

    public String getUserID() {
        return y.b(this.d, "user_id");
    }

    public AdColonyAppOptions setOption(@NonNull String key, boolean value) {
        if (aw.d(key)) {
            y.a(this.d, key, value);
        }
        return this;
    }

    public Object getOption(@NonNull String key) {
        return y.a(this.d, key);
    }

    public AdColonyAppOptions setOption(@NonNull String key, double value) {
        if (aw.d(key)) {
            y.a(this.d, key, value);
        }
        return this;
    }

    public AdColonyAppOptions setOption(@NonNull String key, @NonNull String value) {
        if (key != null && aw.d(key) && aw.d(value)) {
            y.a(this.d, key, value);
        }
        return this;
    }

    public AdColonyAppOptions setOriginStore(@NonNull String origin_store) {
        if (aw.d(origin_store)) {
            setOption("origin_store", origin_store);
        }
        return this;
    }

    public String getOriginStore() {
        return y.b(this.d, "origin_store");
    }

    public AdColonyAppOptions setRequestedAdOrientation(@IntRange(from = 0, to = 2) int orientation) {
        setOption("orientation", orientation);
        return this;
    }

    public int getRequestedAdOrientation() {
        return y.a(this.d, "orientation", -1);
    }

    public AdColonyAppOptions setAppOrientation(@IntRange(from = 0, to = 2) int orientation) {
        setOption("app_orientation", orientation);
        return this;
    }

    public int getAppOrientation() {
        return y.a(this.d, "app_orientation", -1);
    }

    public AdColonyAppOptions setUserMetadata(@NonNull AdColonyUserMetadata metadata) {
        this.e = metadata;
        y.a(this.d, "user_metadata", metadata.c);
        return this;
    }

    public AdColonyAppOptions setTestModeEnabled(boolean enabled) {
        y.a(this.d, "test_mode", enabled);
        return this;
    }

    public boolean getTestModeEnabled() {
        return y.d(this.d, "test_mode");
    }

    public AdColonyAppOptions setMultiWindowEnabled(boolean enabled) {
        y.a(this.d, "multi_window_enabled", enabled);
        return this;
    }

    public boolean getMultiWindowEnabled() {
        return y.d(this.d, "multi_window_enabled");
    }

    public AdColonyUserMetadata getUserMetadata() {
        return this.e;
    }

    public AdColonyAppOptions setMediationNetwork(@NonNull String name, @NonNull String version) {
        if (aw.d(name) && aw.d(version)) {
            y.a(this.d, "mediation_network", name);
            y.a(this.d, "mediation_network_version", version);
        }
        return this;
    }

    public JSONObject getMediationInfo() {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "name", y.b(this.d, "mediation_network"));
        y.a(jSONObjectA, "version", y.b(this.d, "mediation_network_version"));
        return jSONObjectA;
    }

    public AdColonyAppOptions setPlugin(@NonNull String name, @NonNull String version) {
        if (aw.d(name) && aw.d(version)) {
            y.a(this.d, TapjoyConstants.TJC_PLUGIN, name);
            y.a(this.d, "plugin_version", version);
        }
        return this;
    }

    public JSONObject getPluginInfo() {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "name", y.b(this.d, TapjoyConstants.TJC_PLUGIN));
        y.a(jSONObjectA, "version", y.b(this.d, "plugin_version"));
        return jSONObjectA;
    }

    public AdColonyAppOptions setKeepScreenOn(boolean keepScreenOn) {
        y.a(this.d, "keep_screen_on", keepScreenOn);
        return this;
    }

    public boolean getKeepScreenOn() {
        return y.d(this.d, "keep_screen_on");
    }

    public static AdColonyAppOptions getMoPubAppOptions(@NonNull String clientOptions) {
        AdColonyAppOptions mediationNetwork = new AdColonyAppOptions().setMediationNetwork(MOPUB, "1.0");
        if (clientOptions != null && !clientOptions.isEmpty()) {
            for (String str : clientOptions.split(",")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 2) {
                    Log.e("AdColonyMoPub", "AdColony client options not recognized - please check your MoPub dashboard");
                    return null;
                }
                switch (strArrSplit[0]) {
                    case "store":
                        mediationNetwork.setOriginStore(strArrSplit[1]);
                        break;
                    case "version":
                        mediationNetwork.setAppVersion(strArrSplit[1]);
                        break;
                    default:
                        Log.e("AdColonyMoPub", "AdColony client options in wrong format - please check your MoPub dashboard");
                        return mediationNetwork;
                }
            }
            return mediationNetwork;
        }
        return mediationNetwork;
    }

    AdColonyAppOptions a(String str) {
        if (str != null) {
            this.a = str;
            y.a(this.d, "app_id", str);
        }
        return this;
    }

    AdColonyAppOptions a(String... strArr) {
        if (strArr != null) {
            this.b = strArr;
            this.c = y.b();
            for (String str : strArr) {
                y.a(this.c, str);
            }
        }
        return this;
    }

    String a() {
        return this.a;
    }

    String[] b() {
        return this.b;
    }

    JSONArray c() {
        return this.c;
    }

    JSONObject d() {
        return this.d;
    }

    void e() {
        if (y.i(this.d, "use_forced_controller")) {
            ADCVMModule.a = y.d(this.d, "use_forced_controller");
        }
        if (y.i(this.d, "use_staging_launch_server")) {
            l.e = y.d(this.d, "use_staging_launch_server") ? "https://adc3-launch-server-staging.herokuapp.com/v4/launch" : "https://adc3-launch.adcolony.com/v4/launch";
        }
    }
}
