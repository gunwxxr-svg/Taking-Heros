package com.outfit7.talkingfriends;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.EditTextPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import android.widget.Toast;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.push.PushHandler;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.gui.AdsDebugUiUtils;
import com.outfit7.talkingfriends.gui.AdsUiUtils;
import com.outfit7.talkingfriends.gui.O7RelativeLayout;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.util.LocalizationDebugView;
import com.outfit7.video.VideoUploadedToYt;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.File;
import java.util.Locale;
import java.util.prefs.Preferences;

/* JADX INFO: loaded from: classes4.dex */
public class CommonPreferences extends PreferenceActivity implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static final String DEV_BACKEND = "devBackend";
    public static final String PREF_KEY_GRID_CHECK_INTERVAL_MILLIS_DEBUG = "gridCheckIntervalMillisDebug";
    private static final String TAG = Preferences.class.getName();
    private boolean refreshOffers = false;

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addPreferencesCommon();
        addPreferencesDebug();
        initPreferencesCommon();
        initPreferencesDebug();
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

    /* JADX WARN: Type inference failed for: r7v34, types: [com.outfit7.talkingfriends.CommonPreferences$1] */
    @Override // android.preference.PreferenceActivity
    public boolean onPreferenceTreeClick(PreferenceScreen preferenceScreen, Preference preference) {
        String key = preference.getKey();
        if (key != null) {
            SharedPreferences appPreferences = Util.getAppSharedPreferences(this);
            SharedPreferences.Editor appPreferencesEditor = appPreferences.edit();
            SharedPreferences sharedPreferences = Util.getGridSharedPreferences(this);
            SharedPreferences.Editor sharedPreferencesEditor = sharedPreferences.edit();
            if (key.equals("clearData")) {
                new Thread() { // from class: com.outfit7.talkingfriends.CommonPreferences.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            TalkingFriendsApplication.getFacebook().logout(CommonPreferences.this);
                        } catch (Exception e) {
                            com.outfit7.funnetworks.util.Logger.warning(CommonPreferences.TAG, e.getMessage(), (Throwable) e);
                        }
                    }
                }.start();
                sharedPreferencesEditor.remove(VideoUploadedToYt.PARAM_NAME_YOUTUBE_USERNAME);
                sharedPreferencesEditor.remove(VideoUploadedToYt.PARAM_NAME_YOUTUBE_PASSWORD);
                Toast.makeText(this, getResources().getString(R.string.clear_toast), 0).show();
            } else if (key.equals("notifications")) {
                if (((CheckBoxPreference) preference).isChecked()) {
                    PushHandler.register(this);
                    Analytics.logEvent("PushNotifications", "subscribed", "yes");
                } else {
                    PushHandler.unregister(this);
                    Analytics.logEvent("PushNotifications", "subscribed", "no");
                }
            } else if (key.equals("devBackend")) {
                boolean checked = ((CheckBoxPreference) preference).isChecked();
                File devBackendMarker = FunNetworks.getDevBackendMarker();
                if (!checked && devBackendMarker.exists()) {
                    ((CheckBoxPreference) findPreference("devBackend")).setChecked(true);
                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Development server file marker '%s' exists -> overring settings", (Object) devBackendMarker.getPath());
                    Util.postOnMainThread(new Runnable() { // from class: com.outfit7.talkingfriends.CommonPreferences.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(CommonPreferences.this.getApplicationContext(), "Devel BE file exist -> overriding - using devel BE", 1).show();
                        }
                    });
                }
                FunNetworks.setDevelServerEnabled(this, checked);
            } else if (key.equals("localizationTesting")) {
                if (((CheckBoxPreference) preference).isChecked()) {
                    sharedPreferencesEditor.putBoolean("localizationTesting", true);
                } else {
                    sharedPreferencesEditor.putBoolean("localizationTesting", false);
                }
            } else if (key.equals(TalkingFriendsApplication.PREF_SUPERSTAR_MODE)) {
                TalkingFriendsApplication.setSuperStarMode(((CheckBoxPreference) preference).isChecked());
            } else if (key.equals("consume")) {
                com.outfit7.funnetworks.util.Logger.debug("preferences", "Consume the non-consumable!");
                TalkingFriendsApplication.getMainActivity().getPurchaseManager().consumeDebug();
            } else if (key.equals(PREF_KEY_GRID_CHECK_INTERVAL_MILLIS_DEBUG)) {
                ((EditTextPreference) preference).setText((GridManager.gridCheckIntervalMillisDebug / 1000) + "");
            }
            appPreferencesEditor.apply();
            sharedPreferencesEditor.apply();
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
        updateOtherSettings(getApplicationContext());
    }

    public static void updateOtherSettings(Context context) {
        SharedPreferences appPreferences = Util.getAppSharedPreferences(context);
        try {
            GridManager.gridCheckIntervalMillisDebug = Long.parseLong(appPreferences.getString(PREF_KEY_GRID_CHECK_INTERVAL_MILLIS_DEBUG, (GridManager.gridCheckIntervalMillisDebug / 1000) + "")) * 1000;
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.warning(e.getMessage());
            e.printStackTrace();
        }
    }

    public void addPreferencesCommon() {
        addPreferencesFromResource(R.xml.preferences_common);
    }

    public void addPreferencesDebug() {
        addPreferencesFromResource(R.xml.preferences_debug);
    }

    public void initPreferencesCommon() {
        if (!TalkingFriendsApplication.getSettings().allowPush() || Build.VERSION.SDK_INT < 8 || !getSharedPreferences("prefs", 0).contains("pnp")) {
            CheckBoxPreference mCheckBoxPref = (CheckBoxPreference) findPreference("notifications");
            PreferenceCategory mCategory = (PreferenceCategory) findPreference("notifications_category");
            mCategory.removePreference(mCheckBoxPref);
            getPreferenceScreen().removePreference(mCategory);
        }
        if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()) != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()).getBoolean("openTimePicker", false)) {
            final CheckBoxPreference dailyReminder = (CheckBoxPreference) findPreference("dailyReminder");
            if (!dailyReminder.isChecked()) {
                getPreferenceScreen().onItemClick(null, null, findOrder("dailyReminder"), 0L);
            }
            ((TimePreference) findPreference("dailyReminderTime")).setOnDialogClosed(new TimePreference.OnDialogClosedInterface() { // from class: com.outfit7.talkingfriends.CommonPreferences.3
                @Override // com.outfit7.talkingfriends.TimePreference.OnDialogClosedInterface
                public void onDialogClosed(boolean positiveResult) {
                    if (!positiveResult && dailyReminder.isChecked()) {
                        CommonPreferences.this.getPreferenceScreen().onItemClick(null, null, CommonPreferences.this.findOrder("dailyReminder"), 0L);
                    }
                    CommonPreferences.this.finish();
                }
            });
            getPreferenceScreen().onItemClick(null, null, findOrder("dailyReminderTime"), 0L);
        }
        AdsUiUtils.addProductionPreferences(this, "settings_category");
    }

    public void initPreferencesDebug() {
        CheckBoxPreference devBackend = (CheckBoxPreference) findPreference("devBackend");
        if (devBackend != null) {
            devBackend.setChecked(FunNetworks.useDevelServer());
        }
        Preference debugPreference = findPreference("debugInfo");
        if (debugPreference != null) {
            debugPreference.setSummary("Is AdManager being used: true\n" + FunNetworks.getContainerDebugInfo(this) + "\n" + ((Object) debugPreference.getSummary()));
        }
        AdsDebugUiUtils.setupProviderPreferenceList(this, "debugCategory", AdsDebugUiUtils.ProvidersList.BANNERS, AdsDebugUiUtils.ProvidersList.INTERSTITIALS, AdsDebugUiUtils.ProvidersList.REWARDED_INTERSTITIALS, AdsDebugUiUtils.ProvidersList.VAST, AdsDebugUiUtils.ProvidersList.OFFERS);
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

    public static long getInterval(Context c) {
        SharedPreferences settings = c.getSharedPreferences(c.getPackageName() + "_preferences", 0);
        if (settings.getBoolean("debugMode", false)) {
            return 60000L;
        }
        return GridManager.GRID_CHECK_INTERVAL_MILLIS;
    }

    private void setTestLanguage(MainProxy mainProxy, O7RelativeLayout topLevel) {
        SharedPreferences settings = getPreferences(0);
        if (settings.getBoolean("localizationTesting", false)) {
            LocalizationDebugView.showMultiLineDebugText(mainProxy, topLevel, mainProxy.getIntent());
            String languageToLoad = settings.getString(LocalizationDebugView.LOCALIZATION_KEY, Values.LANGUAGE);
            Locale locale = new Locale(languageToLoad);
            Locale.setDefault(locale);
            Configuration config = new Configuration();
            config.locale = locale;
            getBaseContext().getResources().updateConfiguration(config, getBaseContext().getResources().getDisplayMetrics());
        }
    }
}
