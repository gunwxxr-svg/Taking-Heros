package com.outfit7.funnetworks.grid;

import android.content.Context;
import android.support.annotation.NonNull;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.annotate.JsonProperty;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ConsentGrid {
    static final String MAIN_GRID_TAG = "iGC";
    private static final String SHARED_PREFERENCES_NAME = "consent_preferences";
    private static final String SHARED_PREF_GRID = "grid";
    private static final String TAG = ConsentGrid.class.getSimpleName();
    private static volatile ConsentGrid singleton;

    @JsonProperty(GridManager.ERROR_REPORT)
    private boolean consentRequired = false;

    @JsonProperty("cFANs")
    private List<GridConsentDto> gridConsents = new ArrayList();

    @JsonProperty("fCBD")
    private long consentBaseTime = -1;

    @JsonProperty("cVIDs")
    private long consentValidPeriodInDays = 364;

    public static ConsentGrid getInstance(@NonNull Context context) {
        if (singleton == null) {
            synchronized (ConsentGrid.class) {
                if (singleton == null) {
                    String data = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString("grid", null);
                    ConsentGrid configuration = null;
                    if (data != null) {
                        try {
                            configuration = (ConsentGrid) Util.JSONStringToObj(data, ConsentGrid.class);
                        } catch (IOException e) {
                            Logger.warning(TAG, "Unable to parse stored consent grid: %s", data, e);
                        }
                    }
                    if (configuration != null) {
                        singleton = configuration;
                    } else {
                        singleton = new ConsentGrid();
                    }
                }
            }
        }
        return singleton;
    }

    static void onReceiveNewGrid(@NonNull JSONObject json, @NonNull Context context) {
        Logger.verbose(TAG, "Received new grid data: \"%s\"", (Object) json);
        try {
            ConsentGrid configuration = (ConsentGrid) Util.JSONStringToObj(json.toString(), ConsentGrid.class);
            if (configuration == null) {
                Logger.warning(TAG, "Received null config, skipping");
                return;
            }
            synchronized (ConsentGrid.class) {
                singleton = configuration;
            }
            context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit().putString("grid", json.toString()).apply();
        } catch (IOException e) {
            Logger.warning(TAG, "Unable to update ConsentGrid from Grid: \"%s\"", json, e);
        }
    }

    public boolean isConsentRequired() {
        return this.consentRequired;
    }

    public List<GridConsentDto> getGridConsents() {
        return this.gridConsents;
    }

    public long getConsentValidPeriod() {
        return this.consentValidPeriodInDays * 24 * 3600 * 1000;
    }

    public long getConsentBaseTime() {
        return this.consentBaseTime;
    }
}
