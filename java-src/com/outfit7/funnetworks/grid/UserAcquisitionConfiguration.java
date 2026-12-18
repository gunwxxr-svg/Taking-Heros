package com.outfit7.funnetworks.grid;

import android.content.Context;
import android.support.annotation.NonNull;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import org.codehaus.jackson.annotate.JsonProperty;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UserAcquisitionConfiguration {
    static final String MAIN_GRID_TAG = "uAC";
    private static final String SHARED_PREF_USER_ACQUISITION = "userAcquisitionConf";
    private static final String TAG = UserAcquisitionConfiguration.class.getSimpleName();
    private static volatile UserAcquisitionConfiguration singleton;

    @JsonProperty("aANs")
    private String[] appsFlyerConsents = null;

    public static UserAcquisitionConfiguration getInstance(@NonNull Context context) {
        if (singleton == null) {
            synchronized (UserAcquisitionConfiguration.class) {
                if (singleton == null) {
                    String data = context.getSharedPreferences("prefs", 0).getString(SHARED_PREF_USER_ACQUISITION, null);
                    UserAcquisitionConfiguration configuration = null;
                    if (data != null) {
                        try {
                            configuration = (UserAcquisitionConfiguration) Util.JSONStringToObj(data, UserAcquisitionConfiguration.class);
                        } catch (IOException e) {
                            Logger.warning(TAG, "Unable to parse stored configuration: \"%s\"", data, e);
                        }
                    }
                    if (configuration != null) {
                        singleton = configuration;
                    } else {
                        singleton = new UserAcquisitionConfiguration();
                    }
                }
            }
        }
        return singleton;
    }

    static void onReceiveNewGrid(@NonNull JSONObject json, @NonNull Context context) {
        Logger.verbose(TAG, "Received new grid data: \"%s\"", (Object) json);
        try {
            UserAcquisitionConfiguration configuration = (UserAcquisitionConfiguration) Util.JSONStringToObj(json.toString(), UserAcquisitionConfiguration.class);
            if (configuration == null) {
                Logger.warning(TAG, "Received null config, skipping");
                return;
            }
            synchronized (UserAcquisitionConfiguration.class) {
                singleton = configuration;
            }
            context.getSharedPreferences("prefs", 0).edit().putString(SHARED_PREF_USER_ACQUISITION, json.toString()).apply();
        } catch (IOException e) {
            Logger.warning(TAG, "Unable to update UserAcquisitionConfiguration from Grid: \"%s\"", json, e);
        }
    }

    public String[] getAppsFlyerConsents() {
        return this.appsFlyerConsents;
    }
}
