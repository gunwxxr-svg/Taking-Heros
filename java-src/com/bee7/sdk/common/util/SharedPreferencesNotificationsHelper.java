package com.bee7.sdk.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SharedPreferencesNotificationsHelper implements NonObfuscatable {
    private static final String NOTIFICATION_LOW_VC_KEY = "LOW_CURRENCY";
    private static final String NOTIFICATION_REMINDER_KEY = "REMINDER";
    private static final String PREF_APP_SESSION_COUNT_FIRST_SHOW_CONF_KEY = "app_session_count_first_conf";
    private static final String PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY = "app_session_count";
    private static final String PREF_END_GW_SESSION_CONF_KEY = "end_gw_session";
    private static final String PREF_END_SESSION_CONF_KEY = "end_session";
    private static final String PREF_LAYOUT_INDEX_CONF_KEY = "layout_index";
    private static final String PREF_LOW_CURRENCY_CONF_KEY = "app_low_currency_conf";
    private static final String PREF_NOTIF_CONF = "pref_notif_conf";
    private static final String PREF_REWARD_LAYOUT_INDEX_CONF_KEY = "reward_layout_index";
    private static final String PREF_SESSION_NOTIFICATION_COUNT_CONF_KEY = "session_notification_count";
    private static final String PREF_START_GW_SESSION_CONF_KEY = "start_gw_session";
    private static final String PREF_START_SESSION_CONF_KEY = "start_session";
    private static final String PREF_USED_OFFERS_CONF_KEY = "used_offers";
    private static final String TAG = null;
    private PublisherConfiguration.BannerNotificationConfig bannerNotification;
    private DefaultPublisher publisher;
    private SharedPreferences sharedPreferences;

    static {
        com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/SharedPreferencesNotificationsHelper;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/SharedPreferencesNotificationsHelper;-><clinit>()V");
            safedk_SharedPreferencesNotificationsHelper_clinit_949e3c85d8e0f137935068c892ef9e76();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/SharedPreferencesNotificationsHelper;-><clinit>()V");
        }
    }

    static void safedk_SharedPreferencesNotificationsHelper_clinit_949e3c85d8e0f137935068c892ef9e76() {
        TAG = SharedPreferencesNotificationsHelper.class.getSimpleName();
    }

    public SharedPreferencesNotificationsHelper(Context context, DefaultPublisher publisher) {
        this.sharedPreferences = context.getSharedPreferences(PREF_NOTIF_CONF, 0);
        this.publisher = publisher;
        this.bannerNotification = publisher.getBannerNotificationConfig();
    }

    public void saveGameWallCloseTimestamp() {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putLong(PREF_END_GW_SESSION_CONF_KEY, System.currentTimeMillis());
        editor.apply();
    }

    public void saveGameWallOpenTimestamp() {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putLong(PREF_START_GW_SESSION_CONF_KEY, System.currentTimeMillis());
        editor.putInt(PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY, 0);
        editor.apply();
    }

    public boolean shouldRemindPlayer(int numberOfItemsInGwUnitListHolder, boolean isPortrate) {
        if (!isBannerNotificationAllowedToShow(NOTIFICATION_REMINDER_KEY.toLowerCase(), numberOfItemsInGwUnitListHolder, isPortrate)) {
            return false;
        }
        boolean enoughGWSessionTime = false;
        long oldGWSessionEndMillis = this.sharedPreferences.getLong(PREF_END_GW_SESSION_CONF_KEY, 0L);
        long gwSessionDifference = System.currentTimeMillis() - oldGWSessionEndMillis;
        if (gwSessionDifference > this.bannerNotification.getGwSessionTimeout()) {
            enoughGWSessionTime = true;
        }
        if (enoughGWSessionTime) {
            long oldSessionEndMillis = this.sharedPreferences.getLong(NOTIFICATION_REMINDER_KEY.toLowerCase(), 0L);
            long difference = System.currentTimeMillis() - oldSessionEndMillis;
            if (difference > this.bannerNotification.getGwSessionTimeout()) {
                return true;
            }
        }
        int appSesionCount = this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY, 0);
        if (appSesionCount >= this.bannerNotification.getGwSessionReminderCount()) {
            return true;
        }
        return false;
    }

    public boolean shouldShowLowCurrencyBanner(int numberOfItemsInGwUnitListHolder, boolean isPortrate) {
        if (!isBannerNotificationAllowedToShow(NOTIFICATION_LOW_VC_KEY, numberOfItemsInGwUnitListHolder, isPortrate)) {
            return false;
        }
        long oldSessionEndMillis = this.sharedPreferences.getLong(PREF_END_GW_SESSION_CONF_KEY, 0L);
        long difference = System.currentTimeMillis() - oldSessionEndMillis;
        return difference >= this.bannerNotification.getNotificationRepeatInterval() && getVirtualCurrencyState();
    }

    public void saveUsedMessageConfig(String configKey) {
        if (configKey.toLowerCase().equals(NOTIFICATION_REMINDER_KEY.toLowerCase())) {
            this.sharedPreferences.edit().putInt(PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY, 0).apply();
        }
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putLong(configKey.toLowerCase(), System.currentTimeMillis());
        editor.apply();
    }

    private boolean canMessageConfigBeUsed(String configKey) {
        long dateLastUsed = this.sharedPreferences.getLong(configKey.toLowerCase(), 0L);
        long difference = System.currentTimeMillis() - dateLastUsed;
        return difference > this.bannerNotification.getNotificationRepeatInterval();
    }

    public void addToSessionBannerNotificationCount() {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putInt(PREF_SESSION_NOTIFICATION_COUNT_CONF_KEY, this.sharedPreferences.getInt(PREF_SESSION_NOTIFICATION_COUNT_CONF_KEY, 0) + 1);
        editor.apply();
    }

    public void saveAppCLoseTimestamp() {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putLong(PREF_END_SESSION_CONF_KEY, System.currentTimeMillis());
        editor.apply();
    }

    public long getAppCLoseTimestamp() {
        return this.sharedPreferences.getLong(PREF_END_SESSION_CONF_KEY, 0L);
    }

    public boolean saveAppStartTimestamp() {
        long oldSessionEnd = this.sharedPreferences.getLong(PREF_END_SESSION_CONF_KEY, 0L);
        long difference = System.currentTimeMillis() - oldSessionEnd;
        if (this.bannerNotification == null || difference <= this.bannerNotification.getSessionTimeout()) {
            return false;
        }
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putLong(PREF_START_SESSION_CONF_KEY, System.currentTimeMillis());
        editor.putInt(PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY, this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY, 0) + 1);
        if (this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_FIRST_SHOW_CONF_KEY, 0) < this.bannerNotification.getGwSessionReminderCountFirst()) {
            editor.putInt(PREF_APP_SESSION_COUNT_FIRST_SHOW_CONF_KEY, this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_FIRST_SHOW_CONF_KEY, 0) + 1);
        }
        editor.commit();
        return true;
    }

    public boolean isBannerNotificationAllowedToShow(String bannerNotificationType, int numberOfItemsInGwUnitListHolder, boolean isPortrate) {
        List<AppOffer> offers = this.publisher.getNextOffersForBannerNotification(1, false, numberOfItemsInGwUnitListHolder, isPortrate);
        if (offers.isEmpty()) {
            return false;
        }
        return isBannerNotificationAllowedToShow(bannerNotificationType);
    }

    public boolean isBannerNotificationAllowedToShow(String bannerNotificationType) {
        return this.bannerNotification.isEnabled() && this.sharedPreferences.getInt(PREF_SESSION_NOTIFICATION_COUNT_CONF_KEY, 0) < this.bannerNotification.getBannersPerSession() && canMessageConfigBeUsed(bannerNotificationType) && ((long) this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_FIRST_SHOW_CONF_KEY, 0)) > this.bannerNotification.getGwSessionReminderCountFirst() - 1;
    }

    public void clearBannerNotificationCount() {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putInt(PREF_SESSION_NOTIFICATION_COUNT_CONF_KEY, 0);
        editor.apply();
    }

    public int getNextRewardNotificationLayout(int totalNumberOfLayouts) {
        int index;
        int index2 = this.sharedPreferences.getInt(PREF_REWARD_LAYOUT_INDEX_CONF_KEY, -1);
        if (index2 < totalNumberOfLayouts - 1) {
            index = index2 + 1;
        } else {
            index = 0;
        }
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putInt(PREF_REWARD_LAYOUT_INDEX_CONF_KEY, index);
        editor.apply();
        return index;
    }

    public int getNextNotificationLayout(int totalNumberOfLayouts) {
        int index;
        int index2 = this.sharedPreferences.getInt(PREF_LAYOUT_INDEX_CONF_KEY, -1);
        if (index2 < totalNumberOfLayouts - 1) {
            index = index2 + 1;
        } else {
            index = 0;
        }
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putInt(PREF_LAYOUT_INDEX_CONF_KEY, index);
        editor.apply();
        return index;
    }

    public void saveUsedOffers(List<AppOffer> nextOffers) {
        List<ValuePair> used = getList(PREF_USED_OFFERS_CONF_KEY, new ArrayList());
        for (AppOffer appOffer : nextOffers) {
            for (ValuePair valuePair : used) {
                if (appOffer.getCampaignId() == valuePair.id) {
                    used.remove(used.indexOf(valuePair));
                    break;
                }
            }
            used.add(new ValuePair(appOffer.getCampaignId(), System.currentTimeMillis()));
        }
        putList(PREF_USED_OFFERS_CONF_KEY, used);
    }

    public List<AppOffer> getOrderedOffers(List<AppOffer> offers) {
        List<ValuePair> used = getList(PREF_USED_OFFERS_CONF_KEY, new ArrayList());
        List<AppOffer> newOrder = new ArrayList<>(offers);
        List<ValuePair> newUsed = new ArrayList<>(used);
        Collections.sort(used, new Comparator<ValuePair>() { // from class: com.bee7.sdk.common.util.SharedPreferencesNotificationsHelper.1
            @Override // java.util.Comparator
            public int compare(ValuePair rhs, ValuePair lhs) {
                return Long.valueOf(rhs.timestamp).compareTo(Long.valueOf(lhs.timestamp));
            }
        });
        for (ValuePair valuePair : used) {
            boolean found = false;
            for (int i = 0; i < offers.size(); i++) {
                AppOffer appOffer = offers.get(i);
                if (valuePair.id == appOffer.getCampaignId()) {
                    newOrder.remove(appOffer);
                    newOrder.add(appOffer);
                    found = true;
                }
            }
            if (!found) {
                int index = newUsed.indexOf(valuePair);
                newUsed.remove(index);
            }
        }
        putList(PREF_USED_OFFERS_CONF_KEY, newUsed);
        return newOrder;
    }

    public void setVirtualCurrencyState(boolean virtualCurrencyState) {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.putBoolean(PREF_LOW_CURRENCY_CONF_KEY, virtualCurrencyState);
        editor.apply();
    }

    public boolean getVirtualCurrencyState() {
        return this.sharedPreferences.getBoolean(PREF_LOW_CURRENCY_CONF_KEY, false);
    }

    public void clearPreferences() {
        this.sharedPreferences.edit().clear().apply();
    }

    public int getAppSessionsCount() {
        return this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_REMINDER_CONF_KEY, 0);
    }

    public int getBannersSessionsCount() {
        return this.sharedPreferences.getInt(PREF_SESSION_NOTIFICATION_COUNT_CONF_KEY, 0);
    }

    public int getAppSessionsCountBeforeFirstNotificationShow() {
        return this.sharedPreferences.getInt(PREF_APP_SESSION_COUNT_FIRST_SHOW_CONF_KEY, 0);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class ValuePair {
        private String NAME_ID = "id";
        private String NAME_TIMESTAMP = "timestamp";
        public long id;
        public long timestamp;

        public ValuePair(long id, long timestamp) {
            this.timestamp = 0L;
            this.id = id;
            this.timestamp = timestamp;
        }

        public ValuePair(JSONObject jsonObject) throws JSONException {
            this.timestamp = 0L;
            this.id = jsonObject.getLong(this.NAME_ID);
            this.timestamp = jsonObject.getLong(this.NAME_TIMESTAMP);
        }

        public JSONObject getJSONObject() {
            JSONObject jsonObject = new JSONObject();
            try {
                jsonObject.put(this.NAME_ID, this.id);
                jsonObject.put(this.NAME_TIMESTAMP, this.timestamp);
                return jsonObject;
            } catch (JSONException e) {
                Logger.debug(SharedPreferencesNotificationsHelper.TAG, e, "JSONException putting values: {0}", e.getMessage());
                return null;
            }
        }
    }

    private void putList(String key, List<ValuePair> value) {
        if (value == null) {
            this.sharedPreferences.edit().remove(key).apply();
            return;
        }
        JSONArray array = new JSONArray();
        for (ValuePair valuePair : value) {
            array.put(valuePair.getJSONObject());
        }
        this.sharedPreferences.edit().putString(key, array.toString()).apply();
    }

    private List<ValuePair> getList(String key, List<ValuePair> defValue) {
        String jsonString = this.sharedPreferences.getString(key, null);
        if (TextUtils.isEmpty(jsonString)) {
            Logger.debug(TAG, "Key not found: " + key, new Object[0]);
            return defValue;
        }
        try {
            List<ValuePair> list = new ArrayList<>();
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                list.add(new ValuePair(jsonArray.getJSONObject(i)));
            }
            return list;
        } catch (Exception e) {
            Logger.debug(TAG, e, "Get list exception: {0}", e.getMessage());
            this.sharedPreferences.edit().remove(key).apply();
            return defValue;
        }
    }
}
