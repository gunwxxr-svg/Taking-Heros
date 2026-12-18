package com.outfit7.talkingtom.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import android.view.MenuItem;
import android.widget.Toast;
import com.appnext.base.b.c;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.consent.ConsentFromSceneType;
import com.outfit7.funnetworks.consent.ConsentTool;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.push.PushHandler;
import com.outfit7.funnetworks.util.CountryManager;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.O7AdsManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.TimePreference;
import com.outfit7.talkingfriends.gui.AdsDebugUiUtils;
import com.outfit7.talkingfriends.gui.view.consent.ConsentDialog;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.R;
import com.outfit7.talkingtom.TalkingTomApplication;
import com.outfit7.talkingtom.food.FoodPack;
import com.outfit7.video.RenRenLogin;
import com.outfit7.video.VideoUploadedToYt;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Preferences extends PreferenceActivity implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static final String DEV_BACKEND = "devBackend";
    private static final String TAG = Preferences.class.getName();
    private boolean refreshOffers = false;

    public static GoogleAnalytics safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(Context p0) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return (GoogleAnalytics) DexBridge.generateEmptyObject("Lcom/google/android/gms/analytics/GoogleAnalytics;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        return googleAnalytics;
    }

    public static void safedk_GoogleAnalytics_setAppOptOut_9b2828f8cd3f26ec9ddbc6935d74cec4(GoogleAnalytics p0, boolean p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->setAppOptOut(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->setAppOptOut(Z)V");
            p0.setAppOptOut(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->setAppOptOut(Z)V");
        }
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getActionBar().setDisplayHomeAsUpEnabled(true);
        addPreferencesFromResource(R.xml.preferences);
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventScreenSettingsEnter, new String[0]);
        PreferenceCategory debugCategory = (PreferenceCategory) findPreference("debugCategory");
        if (debugCategory != null) {
            getPreferenceScreen().removePreference(debugCategory);
        }
        if (!TalkingFriendsApplication.getSettings().allowPush() || Build.VERSION.SDK_INT < 8 || !getSharedPreferences("prefs", 0).contains("pnp")) {
            CheckBoxPreference mCheckBoxPref = (CheckBoxPreference) findPreference("notifications");
            PreferenceCategory mCategory = (PreferenceCategory) findPreference("notifications_category");
            mCategory.removePreference(mCheckBoxPref);
            getPreferenceScreen().removePreference(mCategory);
        }
        CheckBoxPreference devBackend = (CheckBoxPreference) findPreference("devBackend");
        if (devBackend != null) {
            devBackend.setChecked(FunNetworks.useDevelServer());
        }
        if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()) != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()).getBoolean("openTimePicker", false)) {
            final CheckBoxPreference dailyReminder = (CheckBoxPreference) findPreference("dailyReminder");
            if (!dailyReminder.isChecked()) {
                getPreferenceScreen().onItemClick(null, null, findOrder("dailyReminder"), 0L);
            }
            ((TimePreference) findPreference("dailyReminderTime")).setOnDialogClosed(new TimePreference.OnDialogClosedInterface() { // from class: com.outfit7.talkingtom.activity.Preferences.1
                @Override // com.outfit7.talkingfriends.TimePreference.OnDialogClosedInterface
                public void onDialogClosed(boolean positiveResult) {
                    if (!positiveResult && dailyReminder.isChecked()) {
                        Preferences.this.getPreferenceScreen().onItemClick(null, null, Preferences.this.findOrder("dailyReminder"), 0L);
                    }
                    Preferences.this.finish();
                }
            });
            getPreferenceScreen().onItemClick(null, null, findOrder("dailyReminderTime"), 0L);
        }
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            AdsPreferenceUtil.setupProviderPreferenceList(this, "debugCategory", AdsPreferenceUtil.ProvidersList.BANNERS, AdsPreferenceUtil.ProvidersList.INTERSTITIALS, AdsPreferenceUtil.ProvidersList.REWARDED_INTERSTITIALS);
            AdsPreferenceUtil.addPreferenceEntry(this, "settings_category", AdsPreferenceUtil.PreferenceEntry.AD_TRACKING);
        } else {
            AdsDebugUiUtils.setupProviderPreferenceList(this, "debugCategory", AdsDebugUiUtils.ProvidersList.BANNERS, AdsDebugUiUtils.ProvidersList.INTERSTITIALS, AdsDebugUiUtils.ProvidersList.REWARDED_INTERSTITIALS, AdsDebugUiUtils.ProvidersList.VAST);
            AdsDebugUiUtils.addPreferenceEntry(this, "settings_category", AdsDebugUiUtils.PreferenceEntry.AD_TRACKING);
        }
        Preference debugPreference = findPreference("debugInfo");
        if (debugPreference != null) {
            debugPreference.setSummary("Version type: FREE\nIs AdManager being used: true\n" + FunNetworks.getContainerDebugInfo(this) + "\n" + ((Object) debugPreference.getSummary()));
        }
        ListPreference listPreferenceCountry = (ListPreference) getPreferenceManager().findPreference("country");
        PreferenceCategory settingsPreference = (PreferenceCategory) findPreference("settings_category");
        CountryManager.countryChangeListener(listPreferenceCountry, getApplicationContext(), settingsPreference, TalkingFriendsApplication.getMainActivity().getGridManager());
        PreferenceScreen listPreferenceConsent = (PreferenceScreen) getPreferenceManager().findPreference("consent");
        if (!ConsentTool.getInstance(getApplicationContext()).isGdprCountry() || AgeGateInfo.getAgeGateState(getApplicationContext()) != AgeGateState.AGE_GATE_PASSED) {
            settingsPreference.removePreference(listPreferenceConsent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findOrder(String key) {
        int counter = 0;
        PreferenceScreen screen = getPreferenceScreen();
        for (int i = 0; i < screen.getPreferenceCount(); i++) {
            PreferenceCategory cat = (PreferenceCategory) screen.getPreference(i);
            counter++;
            for (int j = 0; j < cat.getPreferenceCount(); j++) {
                if (cat.getPreference(j).getKey().contentEquals(key)) {
                    return counter;
                }
                counter++;
            }
        }
        return 0;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        getPreferenceScreen().getSharedPreferences().registerOnSharedPreferenceChangeListener(this);
        TalkingFriendsApplication.startUsageTimer();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        getPreferenceScreen().getSharedPreferences().unregisterOnSharedPreferenceChangeListener(this);
        TalkingFriendsApplication.stopUsageTimer();
        if (this.refreshOffers) {
            this.refreshOffers = false;
            Offers.init(getApplicationContext());
        }
        TalkingFriendsApplication.getMainActivity().setupClips();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventScreenSettingsExit, new String[0]);
    }

    /* JADX WARN: Type inference failed for: r5v115, types: [com.outfit7.talkingtom.activity.Preferences$2] */
    @Override // android.preference.PreferenceActivity
    public boolean onPreferenceTreeClick(PreferenceScreen preferenceScreen, Preference preference) {
        String key = preference.getKey();
        if (key.equals("clearData")) {
            new Thread() { // from class: com.outfit7.talkingtom.activity.Preferences.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        TalkingFriendsApplication.getFacebook().logout(Preferences.this);
                    } catch (Exception e) {
                        com.outfit7.funnetworks.util.Logger.warning(Preferences.TAG, e.getMessage(), (Throwable) e);
                    }
                }
            }.start();
            SharedPreferences settings = getSharedPreferences("prefs", 0);
            settings.edit().remove(VideoUploadedToYt.PARAM_NAME_YOUTUBE_USERNAME).remove(VideoUploadedToYt.PARAM_NAME_YOUTUBE_PASSWORD).remove(RenRenLogin.PARAM_NAME_RENREN_USERNAME).remove(RenRenLogin.PARAM_NAME_RENREN_PASSWORD).apply();
            Toast.makeText(this, getResources().getString(R.string.clear_toast), 0).show();
            return true;
        }
        if (key.equals("notifications")) {
            if (((CheckBoxPreference) preference).isChecked()) {
                PushHandler.register(this);
                Analytics.logEvent("PushNotifications", "subscribed", "yes");
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "notifications", "p2", c.jx);
                return true;
            }
            PushHandler.unregister(this);
            Analytics.logEvent("PushNotifications", "subscribed", "no");
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "notifications", "p2", c.jy);
            return true;
        }
        if (key.equals(TalkingFriendsApplication.PREF_VIOLENCE)) {
            if (((CheckBoxPreference) preference).isChecked()) {
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", TalkingFriendsApplication.PREF_VIOLENCE, "p2", c.jx);
                return true;
            }
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", TalkingFriendsApplication.PREF_VIOLENCE, "p2", c.jy);
            return true;
        }
        if (key.equals(TalkingFriendsApplication.PREF_LISTEN_LONG)) {
            if (((CheckBoxPreference) preference).isChecked()) {
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "long-listen", "p2", c.jx);
                return true;
            }
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "long-listen", "p2", c.jy);
            return true;
        }
        if (key.equals(AdsPreferenceUtil.KEY_AD_TRACKING_DISABLED)) {
            if (((CheckBoxPreference) preference).isChecked()) {
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "disable-interest-ads", "p2", c.jx);
                return true;
            }
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "disable-interest-ads", "p2", c.jy);
            return true;
        }
        if (key.equals("opt_out_analytics")) {
            if (((CheckBoxPreference) preference).isChecked()) {
                SharedPreferences settings2 = getSharedPreferences(getPackageName() + "_preferences", 0);
                settings2.edit().putBoolean("opt_out_analytics", false).apply();
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", true, "p1", "tracking", "p2", c.jy);
                TalkingFriendsApplication.getMainActivity().getEventTracker().getBQTracker().sendEventsToBackend(true);
                settings2.edit().putBoolean("opt_out_analytics", true).apply();
                FunNetworks.flurryEnabled(false);
                safedk_GoogleAnalytics_setAppOptOut_9b2828f8cd3f26ec9ddbc6935d74cec4(safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(this), true);
                return true;
            }
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("change", "settings", "p1", "tracking", "p2", c.jx);
            FunNetworks.flurryEnabled(true);
            safedk_GoogleAnalytics_setAppOptOut_9b2828f8cd3f26ec9ddbc6935d74cec4(safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(this), false);
            return true;
        }
        if (key.equals("devBackend")) {
            boolean checked = ((CheckBoxPreference) preference).isChecked();
            File devBackendMarker = FunNetworks.getDevBackendMarker();
            if (!checked && devBackendMarker.exists()) {
                ((CheckBoxPreference) findPreference("devBackend")).setChecked(true);
                com.outfit7.funnetworks.util.Logger.warning(TAG, "Development server file marker '%s' exists -> overring settings", (Object) devBackendMarker.getPath());
                Util.postOnMainThread(new Runnable() { // from class: com.outfit7.talkingtom.activity.Preferences.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(Preferences.this.getApplicationContext(), "Devel BE file exist -> overriding - using devel BE", 1).show();
                    }
                });
            }
            FunNetworks.setDevelServerEnabled(this, checked);
            return true;
        }
        if (key.equals("localizationTesting")) {
            if (((CheckBoxPreference) preference).isChecked()) {
                SharedPreferences settings3 = TalkingFriendsApplication.getMainActivity().getSharedPreferences(TalkingFriendsApplication.getMainActivity().getPreferencesName(), 0);
                settings3.edit().putBoolean("localizationTesting", true).apply();
                return true;
            }
            SharedPreferences settings4 = TalkingFriendsApplication.getMainActivity().getSharedPreferences(TalkingFriendsApplication.getMainActivity().getPreferencesName(), 0);
            settings4.edit().putBoolean("localizationTesting", false).apply();
            return true;
        }
        if (key.equals("consent")) {
            ConsentDialog dlg = new ConsentDialog(TalkingFriendsApplication.getMainActivity());
            dlg.setMode(ConsentFromSceneType.SETTINGS);
            dlg.enableCloseButton();
            TalkingFriendsApplication.getMainActivity().hideAdsNextResume();
            finish();
            dlg.show();
            return true;
        }
        if (key.equals("consume")) {
            com.outfit7.funnetworks.util.Logger.debug("preferences", "Consume the non-consumable!");
            TalkingFriendsApplication.getMainActivity().getPurchaseManager().consumeDebug();
            return true;
        }
        if (key.equals("addFoodPack")) {
            com.outfit7.funnetworks.util.Logger.debug("preferences", "Give free food");
            ((Main) TalkingTomApplication.getMainActivity()).getFoodPurchaseHelper().rewardFoodPack(FoodPack.DAILY_REWARD);
            return true;
        }
        if (key.equals("takeAllFood")) {
            com.outfit7.funnetworks.util.Logger.debug("preferences", "Take All Food");
            while (((Main) TalkingTomApplication.getMainActivity()).getFoodManager().getNumber() > 0) {
                ((Main) TalkingTomApplication.getMainActivity()).getFoodManager().consumedFood(-1, true);
            }
            return true;
        }
        return true;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        Preference pref = findPreference(key);
        if (pref instanceof ListPreference) {
            ListPreference listPref = (ListPreference) pref;
            pref.setSummary(listPref.getEntry());
        }
    }

    public static long getInterval(Context c) {
        SharedPreferences settings = c.getSharedPreferences(c.getPackageName() + "_preferences", 0);
        if (settings.getBoolean("debugMode", false)) {
            return 60000L;
        }
        return GridManager.GRID_CHECK_INTERVAL_MILLIS;
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
