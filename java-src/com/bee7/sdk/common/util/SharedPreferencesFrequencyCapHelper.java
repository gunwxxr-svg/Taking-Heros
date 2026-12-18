package com.bee7.sdk.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SharedPreferencesFrequencyCapHelper {
    private static final String PREF_FREQ_CAP_CONF = "pref_freq_cap_conf";
    private static final String PREF_OFFERS_IMPRESSIONS_CONF_KEY = "offers_impressions";
    private static final String TAG = null;
    private SharedPreferences sharedPreferences;

    static {
        com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/SharedPreferencesFrequencyCapHelper;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/SharedPreferencesFrequencyCapHelper;-><clinit>()V");
            safedk_SharedPreferencesFrequencyCapHelper_clinit_8509806ed5716b614220cb20816ce581();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/SharedPreferencesFrequencyCapHelper;-><clinit>()V");
        }
    }

    static void safedk_SharedPreferencesFrequencyCapHelper_clinit_8509806ed5716b614220cb20816ce581() {
        TAG = SharedPreferencesFrequencyCapHelper.class.getSimpleName();
    }

    public SharedPreferencesFrequencyCapHelper(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREF_FREQ_CAP_CONF, 0);
    }

    public boolean saveAppOffersImpressions(List<AppOfferWithResult> offers) {
        if (offers == null || offers.isEmpty()) {
            return false;
        }
        Map<String, Integer> impressions = getAppOffersImpressions();
        for (AppOfferWithResult offerWithResult : offers) {
            if (offerWithResult != null && offerWithResult.getAppOffer() != null && offerWithResult.getAppOffer().getId() != null) {
                String appId = offerWithResult.getAppOffer().getId();
                if (impressions.containsKey(appId)) {
                    impressions.put(appId, Integer.valueOf(impressions.get(appId).intValue() + 1));
                } else {
                    impressions.put(appId, 1);
                }
            }
        }
        return saveMap(PREF_OFFERS_IMPRESSIONS_CONF_KEY, impressions);
    }

    public boolean saveAppOfferImpression(AppOfferWithResult offer) {
        if (offer != null) {
            Map<String, Integer> impressions = getAppOffersImpressions();
            String appId = offer.getAppOffer().getId();
            if (impressions.containsKey(appId)) {
                impressions.put(appId, Integer.valueOf(impressions.get(appId).intValue() + 1));
            } else {
                impressions.put(appId, 1);
            }
            return saveMap(PREF_OFFERS_IMPRESSIONS_CONF_KEY, impressions);
        }
        return false;
    }

    public Map<String, Integer> getAppOffersImpressions() {
        return getMap(PREF_OFFERS_IMPRESSIONS_CONF_KEY);
    }

    public void reset() {
        this.sharedPreferences.edit().clear().commit();
    }

    private boolean saveMap(String preferencesKey, Map<String, Integer> map) {
        JSONObject jsonObject = new JSONObject(map);
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putString(preferencesKey, jsonObject.toString());
        return editor.commit();
    }

    private Map<String, Integer> getMap(String preferencesKey) {
        Map<String, Integer> impressionsMap = new HashMap<>();
        String data = this.sharedPreferences.getString(preferencesKey, null);
        if (data != null) {
            try {
                JSONObject jsonObject = new JSONObject(data);
                Iterator<?> keyset = jsonObject.keys();
                while (keyset.hasNext()) {
                    String key = keyset.next();
                    Integer value = Integer.valueOf(jsonObject.getInt(key));
                    impressionsMap.put(key, value);
                }
            } catch (JSONException e) {
                Logger.debug(TAG, e, "Exception retrieving json string {0} from preferences: {1}", preferencesKey, e.getMessage());
            }
        }
        return impressionsMap;
    }
}
