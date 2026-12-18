package com.outfit7.ads.utils.preferences;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.preference.CheckBoxPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceCategory;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.outfit7.ads.O7Ads;
import com.outfit7.ads.R;
import com.outfit7.ads.managers.CommonAdManager;
import com.outfit7.ads.models.AdProviderGridPayload;
import com.outfit7.funnetworks.consent.ConsentTool;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsHelper;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.S2STemplate;
import com.outfit7.talkingfriends.gui.LongTitleCheckBoxPreference;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AdsPreferenceUtil implements NonObfuscatable {
    public static final String GRID_ORDER = "Grid defined";
    public static final String KEY_AD_TRACKING_DISABLED = "adTrackingDisabled";
    public static final String KEY_BANNER_PREFERENCES = "bannerProvidersManualList";
    public static final String KEY_CDN_TEMPLATE_PREFERENCES = "useCDNS2STemplates";
    public static final String KEY_DEBUG_PREFERENCES = "debugMode";
    private static final String KEY_DISABLE_HARD_CODED_AD_IDS = "disableHardCodedAdIds";
    private static final String KEY_ENABLE_ADS_ID_CHECKING = "enableAdsIdChecking";
    public static final String KEY_HARDCODED_S2S_PROVIDERS = "useHardcodedS2SProviders";
    private static final String KEY_IGNORE_ADS_TIMEOUT = "ignoreAdsTimeouts";
    public static final String KEY_INTERSTITIAL_PREFERENCES = "interstitialProvidersManualList";
    public static final String KEY_NATIVE_ADS_PREFERENCES = "nativeProvidersManualList";
    public static final String KEY_REWARDED_PREFERENCES = "clipProvidersManualList";
    public static final String KEY_TEST_PREFERENCES = "adsInTestMode";
    private static final String TAG = Logger.createTag(AdsPreferenceUtil.class, "AdsDebugUiUtils");

    /* JADX INFO: loaded from: classes2.dex */
    public enum GameType {
        UNITY,
        NATIVE
    }

    /* JADX INFO: loaded from: classes2.dex */
    public enum PreferenceEntry {
        AD_TRACKING,
        REFRESH_GRID,
        REFRESH_PROVIDERS,
        DISABLE_PREMIUM,
        DELETE_S2S_TEMPLATE,
        ENABLE_CLIP_FALLBACK,
        GENERATE_THREAD_DUMP,
        ADS_ID_CHECK,
        IGNORE_ADS_TIMEOUT,
        DISABLE_HARD_CODED_AD_IDS
    }

    public static String readAdsWaterfallPreference(Context context, String preferenceKey) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        String providerName = preferences.getString(preferenceKey, "Grid defined");
        if (providerName.equalsIgnoreCase("Grid defined")) {
            return null;
        }
        return providerName;
    }

    public static boolean isAdsPreferenceChecked(Context context, String preferenceKey) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        boolean isChecked = preferences.getBoolean(preferenceKey, false);
        return isChecked;
    }

    public static void setupProviderPreferenceList(PreferenceActivity preferenceActivity, String category, ProvidersList... providers) {
        setupProviderPreferenceList(preferenceActivity, GameType.NATIVE, category, providers);
    }

    public static void setupProviderPreferenceList(PreferenceActivity preferenceActivity, GameType gameType, String category, ProvidersList... providers) {
        addPreferenceEntry(preferenceActivity, category, PreferenceEntry.REFRESH_PROVIDERS);
        addPreferenceEntry(preferenceActivity, category, PreferenceEntry.GENERATE_THREAD_DUMP);
        if (GameType.UNITY == gameType) {
            addPreferenceEntry(preferenceActivity, category, PreferenceEntry.IGNORE_ADS_TIMEOUT);
        }
        for (ProvidersList provider : providers) {
            provider.execute(preferenceActivity, category);
        }
    }

    public static void addPreferenceEntry(final PreferenceActivity preferenceActivity, String categoryKey, PreferenceEntry preferenceEntry) {
        if (TextUtils.isEmpty(categoryKey)) {
            categoryKey = "settings_category";
        }
        PreferenceCategory preferenceCategory = (PreferenceCategory) preferenceActivity.getPreferenceScreen().getPreferenceManager().findPreference(categoryKey);
        if (preferenceCategory == null) {
            Logger.warning(TAG, "Unable to find preference category %s", (Object) categoryKey);
            return;
        }
        Preference preference = null;
        switch (preferenceEntry) {
            case AD_TRACKING:
                if (O7Ads.isAgeGatePassed() && !ConsentTool.getInstance(preferenceActivity.getApplicationContext()).isGdprCountry()) {
                    preference = new LongTitleCheckBoxPreference(preferenceActivity);
                    preference.setTitle(R.string.ad_tracking_title);
                    preference.setKey(KEY_AD_TRACKING_DISABLED);
                }
                break;
            case REFRESH_GRID:
                preference = new Preference(preferenceActivity);
                preference.setTitle("Refresh GRID");
                preference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.1
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public boolean onPreferenceClick(Preference preference2) {
                        AdManager.getAdManagerCallback().forceGridCheck();
                        Toast.makeText(preferenceActivity, "Fetching new GRID", 0).show();
                        return true;
                    }
                });
                preferenceCategory.addPreference(preference);
                break;
            case REFRESH_PROVIDERS:
                preference = new Preference(preferenceActivity);
                preference.setTitle("Refresh Periodic Ad Providers");
                preference.setOnPreferenceClickListener(new AnonymousClass2(preferenceActivity));
                break;
            case DISABLE_PREMIUM:
                preference = new CheckBoxPreference(preferenceActivity);
                preference.setTitle("Disable premium");
                preference.setKey("disablePremium");
                break;
            case DELETE_S2S_TEMPLATE:
                preference = new Preference(preferenceActivity);
                preference.setTitle("Delete S2S templates");
                preference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.3
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public boolean onPreferenceClick(Preference preference2) {
                        List<String> deletedTemplates = new ArrayList<>();
                        File[] s2sTemplates = S2STemplate.getTemplatesDir().listFiles();
                        if (s2sTemplates != null) {
                            for (File file : s2sTemplates) {
                                if (file.delete()) {
                                    deletedTemplates.add(file.getName());
                                }
                            }
                        }
                        Toast.makeText(preferenceActivity, "Deleted: " + deletedTemplates, 1).show();
                        return true;
                    }
                });
                break;
            case ENABLE_CLIP_FALLBACK:
                preference = new CheckBoxPreference(preferenceActivity);
                preference.setTitle("Enable CLIP fallback");
                preference.setKey("useClipFallback");
                break;
            case GENERATE_THREAD_DUMP:
                preference = new Preference(preferenceActivity);
                preference.setTitle("Generate a thread dump");
                preference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.4
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public boolean onPreferenceClick(Preference preference2) {
                        Toast.makeText(preferenceActivity, "Generating a thread dump", 0).show();
                        Process.sendSignal(Process.myPid(), 3);
                        return true;
                    }
                });
                preferenceCategory.addPreference(preference);
                break;
            case ADS_ID_CHECK:
                preference = new CheckBoxPreference(preferenceActivity);
                preference.setTitle("Show errors if ADS ids are missing");
                preference.setSummary("This will disable banners!!!");
                preference.setKey(KEY_ENABLE_ADS_ID_CHECKING);
                break;
            case IGNORE_ADS_TIMEOUT:
                preference = new CheckBoxPreference(preferenceActivity);
                preference.setTitle("Ignore Unity ads timeouts");
                preference.setSummary("Combined with DEBUG mode, this will load ads regardless of the Unity's timeout settings");
                preference.setKey(KEY_IGNORE_ADS_TIMEOUT);
                break;
            case DISABLE_HARD_CODED_AD_IDS:
                preference = new CheckBoxPreference(preferenceActivity);
                preference.setTitle("Disable HardCoded AD ids.");
                preference.setSummary("For Dynamic placement testing. This will disable the HardCoded AD ids, so only the ones in GRID are used.");
                preference.setKey(KEY_DISABLE_HARD_CODED_AD_IDS);
                break;
        }
        if (preference != null) {
            preferenceCategory.addPreference(preference);
        }
    }

    /* JADX INFO: renamed from: com.outfit7.ads.utils.preferences.AdsPreferenceUtil$2, reason: invalid class name */
    static class AnonymousClass2 implements Preference.OnPreferenceClickListener {
        final /* synthetic */ PreferenceActivity val$preferenceActivity;

        AnonymousClass2(PreferenceActivity preferenceActivity) {
            this.val$preferenceActivity = preferenceActivity;
        }

        @Override // android.preference.Preference.OnPreferenceClickListener
        public boolean onPreferenceClick(Preference preference) throws Throwable {
            GridManager.periodicAdListDownloadMaybe(new Runnable() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.2.1
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass2.this.val$preferenceActivity.runOnUiThread(new Runnable() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.2.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(AnonymousClass2.this.val$preferenceActivity, "Ad providers are refreshed", 0).show();
                        }
                    });
                }
            }, this.val$preferenceActivity, true, null);
            return true;
        }
    }

    public static boolean isAdsIdCheckingEnabled(Context context) {
        SharedPreferences prefs = getPreferencesActivityStorage(context);
        boolean isAdsIdChecking = prefs.getBoolean(KEY_ENABLE_ADS_ID_CHECKING, false);
        if (isAdsIdChecking) {
            Logger.warning(TAG, "AdsIdChecking is enabled. This will disable banners");
        }
        return isAdsIdChecking;
    }

    private static SharedPreferences getPreferencesActivityStorage(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public static boolean isIgnoreAdsTimeoutsEnabled(Context context) {
        try {
            return getPreferencesActivityStorage(context).getBoolean(KEY_IGNORE_ADS_TIMEOUT, false);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isDisableHardCodedAdIdsEnabled(BaseAdManager.AdManagerCallback mAdManagerCallback) {
        try {
            boolean isDisableHardCodedAdIdsEnabled = mAdManagerCallback.getPreferences().getBoolean(KEY_DISABLE_HARD_CODED_AD_IDS, false);
            return isDisableHardCodedAdIdsEnabled;
        } catch (Exception e) {
            Logger.error(TAG, "", (Throwable) e);
            return false;
        }
    }

    public static void showDebugBtns(View.OnClickListener interstitialBtnListener, View.OnClickListener settingsBtnListener, View.OnClickListener videoBtnListener, BaseAdManager.AdManagerCallback adManagerCallback) {
        showDebugBtns(interstitialBtnListener, settingsBtnListener, videoBtnListener, adManagerCallback, false);
    }

    public static void showDebugBtns(final View.OnClickListener interstitialBtnListener, final View.OnClickListener settingsBtnListener, final View.OnClickListener videoBtnListener, BaseAdManager.AdManagerCallback adManagerCallback, boolean alwaysShow) {
        if (alwaysShow || adManagerCallback.isInDebugMode()) {
            final Activity activity = adManagerCallback.getActivity();
            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.5
                /* JADX WARN: Code duplicated, block: B:10:0x0071  */
                /* JADX WARN: Code duplicated, block: B:8:0x006a  */
                @Override // java.lang.Runnable
                public void run() {
                    FrameLayout frameLayout = (FrameLayout) activity.findViewById(android.R.id.content);
                    LinearLayout ll = (LinearLayout) frameLayout.findViewWithTag("debug_ads_btns_layout");
                    if (ll == null) {
                        Button adsBtn = new Button(activity);
                        adsBtn.setTag("debug_interstitial_btn");
                        adsBtn.setText(CampaignUnit.JSON_KEY_ADS);
                        adsBtn.setOnClickListener(interstitialBtnListener);
                        Button settingsBtn = new Button(activity);
                        settingsBtn.setText("...");
                        settingsBtn.setOnClickListener(settingsBtnListener);
                        Button videoBtn = new Button(activity);
                        videoBtn.setText("clip");
                        videoBtn.setOnClickListener(videoBtnListener);
                        LinearLayout ll2 = new LinearLayout(activity);
                        ll2.setTag("debug_ads_btns_layout");
                        if (adsBtn != null) {
                            ll2.addView(adsBtn);
                            if (settingsBtn != null) {
                                ll2.addView(settingsBtn);
                                if (videoBtn != null) {
                                    ll2.addView(videoBtn);
                                }
                            } else {
                                ll2.addView(videoBtn);
                            }
                        } else {
                            ll2.addView(settingsBtn);
                            if (videoBtn != null) {
                                ll2.addView(videoBtn);
                            }
                        }
                        FrameLayout.LayoutParams llParams = new FrameLayout.LayoutParams(-2, -2, 1);
                        int topOffset = DisplayObstructionsHelper.getSafeAreaTop();
                        if (topOffset > 0) {
                            llParams.setMargins(0, topOffset, 0, 0);
                        }
                        ll2.setLayoutParams(llParams);
                        if (ll2 != null) {
                            frameLayout.addView(ll2);
                            return;
                        }
                        return;
                    }
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum ProvidersList {
        BANNERS(AdsPreferenceUtil.KEY_BANNER_PREFERENCES, "Select the banner provider"),
        INTERSTITIALS(AdsPreferenceUtil.KEY_INTERSTITIAL_PREFERENCES, "Select the interstitial provider"),
        REWARDED_INTERSTITIALS(AdsPreferenceUtil.KEY_REWARDED_PREFERENCES, "Select the clip provider"),
        NATIVE_ADS(AdsPreferenceUtil.KEY_NATIVE_ADS_PREFERENCES, "Select the native provider");

        private final String mKey;
        private final String mTitle;

        ProvidersList(String key, String title) {
            this.mKey = key;
            this.mTitle = title;
        }

        private String[] getIntersectedGridAndRegisteredProviderNames() {
            List<String> gridAndRegisteredProviders = new ArrayList<>();
            CommonAdManager banners = (CommonAdManager) O7Ads.getBanners();
            CommonAdManager interstitials = (CommonAdManager) O7Ads.getInterstitials();
            CommonAdManager rewardedVideos = (CommonAdManager) O7Ads.getRewardedVideos();
            CommonAdManager nativeAds = (CommonAdManager) O7Ads.getNativeAds();
            switch (this) {
                case BANNERS:
                    gridAndRegisteredProviders = banners.getPreferencesProviders();
                    break;
                case INTERSTITIALS:
                    gridAndRegisteredProviders = interstitials.getPreferencesProviders();
                    break;
                case REWARDED_INTERSTITIALS:
                    gridAndRegisteredProviders = rewardedVideos.getPreferencesProviders();
                    break;
                case NATIVE_ADS:
                    gridAndRegisteredProviders = nativeAds.getPreferencesProviders();
                    break;
            }
            String[] adProviderNames = new String[gridAndRegisteredProviders.size() + 1];
            adProviderNames[0] = "Grid defined";
            for (int i = 0; i < gridAndRegisteredProviders.size(); i++) {
                adProviderNames[i + 1] = gridAndRegisteredProviders.get(i);
            }
            return adProviderNames;
        }

        public String getKey() {
            return this.mKey;
        }

        void execute(PreferenceActivity c, String category) {
            PreferenceCategory devCategory = (PreferenceCategory) c.getPreferenceScreen().getPreferenceManager().findPreference(category);
            if (devCategory == null) {
                Logger.warning(AdsPreferenceUtil.TAG, "Unable to find preference category %s", (Object) category);
                return;
            }
            Preference existingPreference = c.findPreference(this.mKey);
            if (existingPreference != null) {
                devCategory.removePreference(existingPreference);
            }
            AdsPreferenceProviderArray adsPreferenceProviderArray = new AdsPreferenceProviderArray();
            String[] entries = getIntersectedGridAndRegisteredProviderNames();
            for (String entry : entries) {
                adsPreferenceProviderArray.add(new AdsPreferenceProviderItem(entry));
            }
            adsPreferenceProviderArray.sort();
            ListPreference listPreference = new ListPreference(c);
            listPreference.setKey(this.mKey);
            listPreference.setTitle(this.mTitle);
            listPreference.setEntries(adsPreferenceProviderArray.getNames());
            listPreference.setEntryValues(adsPreferenceProviderArray.getPayloads());
            if (listPreference.getEntry() == null) {
                listPreference.setValueIndex(0);
            }
            String summary = c.getPreferenceManager().getSharedPreferences().getString(this.mKey, (String) listPreference.getEntry());
            AdsPreferenceProviderItem selectedItem = adsPreferenceProviderArray.getItemByName(AdProviderGridPayload.getBEIdentifierFromJson(summary));
            if (selectedItem != null) {
                listPreference.setSummary(selectedItem.getProviderName());
            }
            listPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceUtil.ProvidersList.1
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object newValue) {
                    String newString = (String) newValue;
                    preference.setSummary(newString.replace("%", "%%"));
                    return true;
                }
            });
            devCategory.addPreference(listPreference);
        }
    }
}
