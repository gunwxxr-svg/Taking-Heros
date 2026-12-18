package com.outfit7.ads.adapters;

import android.app.Activity;
import android.text.TextUtils;
import com.outfit7.ads.configuration.BannerConfig;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.soomla.traceback.AdListener;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.SoomlaTraceback;

/* JADX INFO: loaded from: classes4.dex */
public class SoomlaManager {
    private static final String TAG = Logger.createTag(SoomlaManager.class);
    private static boolean isEnabled = false;

    public static void initSoomlaIfSetInGrid(final Activity activity, final BannerConfig bannerConfig) {
        final boolean isTestAndDebugMode = AdsPreferenceUtil.isAdsPreferenceChecked(activity, AdsPreferenceUtil.KEY_TEST_PREFERENCES) && AdsPreferenceUtil.isAdsPreferenceChecked(activity, "debugMode");
        new Thread(new Runnable() { // from class: com.outfit7.ads.adapters.SoomlaManager.1
            public static SoomlaTraceback safedk_SoomlaTraceback_getInstance_9941e8f3414d301a52c8279fe2593d1e() {
                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/SoomlaTraceback;->getInstance()Lcom/soomla/traceback/SoomlaTraceback;");
                if (!DexBridge.isSDKEnabled("com.soomla")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/SoomlaTraceback;->getInstance()Lcom/soomla/traceback/SoomlaTraceback;");
                SoomlaTraceback soomlaTraceback = SoomlaTraceback.getInstance();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/SoomlaTraceback;->getInstance()Lcom/soomla/traceback/SoomlaTraceback;");
                return soomlaTraceback;
            }

            public static void safedk_SoomlaTraceback_initializeWithoutGAIDCollection_73a5161ebe262aae1b15faf216c83730(SoomlaTraceback p0, Activity p1, String p2, String p3, boolean p4) {
                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/SoomlaTraceback;->initializeWithoutGAIDCollection(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Z)V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/SoomlaTraceback;->initializeWithoutGAIDCollection(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Z)V");
                    p0.initializeWithoutGAIDCollection(p1, p2, p3, p4);
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/SoomlaTraceback;->initializeWithoutGAIDCollection(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Z)V");
                }
            }

            public static void safedk_SoomlaTraceback_setAdListener_66d257e9861487217aee37be0917fdb3(SoomlaTraceback p0, AdListener p1) {
                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/SoomlaTraceback;->setAdListener(Lcom/soomla/traceback/AdListener;)V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/SoomlaTraceback;->setAdListener(Lcom/soomla/traceback/AdListener;)V");
                    p0.setAdListener(p1);
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/SoomlaTraceback;->setAdListener(Lcom/soomla/traceback/AdListener;)V");
                }
            }

            public static void safedk_SoomlaTraceback_setUserConsent_83f46ff255895a84b8de5232b781ed9d(SoomlaTraceback p0, boolean p1) {
                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/SoomlaTraceback;->setUserConsent(Z)V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/SoomlaTraceback;->setUserConsent(Z)V");
                    p0.setUserConsent(p1);
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/SoomlaTraceback;->setUserConsent(Z)V");
                }
            }

            public static void safedk_SoomlaTraceback_shutdown_528c260de29452e94ddb64a4e3f91e60(SoomlaTraceback p0) {
                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/SoomlaTraceback;->shutdown()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/SoomlaTraceback;->shutdown()V");
                    p0.shutdown();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/SoomlaTraceback;->shutdown()V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                String soomlaAppIdentifier = bannerConfig.ad.soomlaTrackingAppId;
                Logger.debug(SoomlaManager.TAG, "Soomla tracking value = %s, testMode = %s", soomlaAppIdentifier, Boolean.valueOf(isTestAndDebugMode));
                boolean isSoomlaAppIdEmpty = TextUtils.isEmpty(soomlaAppIdentifier);
                if (!isSoomlaAppIdEmpty) {
                    if (!SoomlaManager.isEnabled) {
                        Logger.debug(SoomlaManager.TAG, "Soomla tracking enabled");
                        boolean unused = SoomlaManager.isEnabled = true;
                        String udid = Util.getUDID(activity.getApplicationContext());
                        safedk_SoomlaTraceback_setUserConsent_83f46ff255895a84b8de5232b781ed9d(safedk_SoomlaTraceback_getInstance_9941e8f3414d301a52c8279fe2593d1e(), false);
                        safedk_SoomlaTraceback_initializeWithoutGAIDCollection_73a5161ebe262aae1b15faf216c83730(safedk_SoomlaTraceback_getInstance_9941e8f3414d301a52c8279fe2593d1e(), activity, soomlaAppIdentifier, udid, isTestAndDebugMode);
                        safedk_SoomlaTraceback_setAdListener_66d257e9861487217aee37be0917fdb3(safedk_SoomlaTraceback_getInstance_9941e8f3414d301a52c8279fe2593d1e(), new AdListener() { // from class: com.outfit7.ads.adapters.SoomlaManager.1.1
                            public static int safedk_Advertising$AdType_getValue_f52fdbae2ef56b5418f5f83411b3ede9(Advertising.AdType p0) {
                                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/Advertising$AdType;->getValue()I");
                                if (!DexBridge.isSDKEnabled("com.soomla")) {
                                    return 0;
                                }
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/Advertising$AdType;->getValue()I");
                                int value = p0.getValue();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/Advertising$AdType;->getValue()I");
                                return value;
                            }

                            public static String safedk_Advertising$AdType_name_a767b5d5d80a3bf2d79dc3d7bddceae5(Advertising.AdType p0) {
                                com.safedk.android.utils.Logger.d("Soomla|SafeDK: Call> Lcom/soomla/traceback/Advertising$AdType;->name()Ljava/lang/String;");
                                if (!DexBridge.isSDKEnabled("com.soomla")) {
                                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                }
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/Advertising$AdType;->name()Ljava/lang/String;");
                                String strName = p0.name();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/Advertising$AdType;->name()Ljava/lang/String;");
                                return strName;
                            }

                            @Override // com.soomla.traceback.AdListener
                            public void adDisplayed(String adNetwork, Advertising.AdType adType) {
                                Logger.debug(SoomlaManager.TAG, "adDisplayed adNetwork = %s [type = %s, name = %s]", adNetwork, Integer.valueOf(safedk_Advertising$AdType_getValue_f52fdbae2ef56b5418f5f83411b3ede9(adType)), safedk_Advertising$AdType_name_a767b5d5d80a3bf2d79dc3d7bddceae5(adType));
                            }

                            @Override // com.soomla.traceback.AdListener
                            public void adClosed(String adNetwork, Advertising.AdType adType) {
                                Logger.debug(SoomlaManager.TAG, "adClosed adNetwork = %s [type = %s, name = %s]", adNetwork, Integer.valueOf(safedk_Advertising$AdType_getValue_f52fdbae2ef56b5418f5f83411b3ede9(adType)), safedk_Advertising$AdType_name_a767b5d5d80a3bf2d79dc3d7bddceae5(adType));
                            }
                        });
                        return;
                    }
                    return;
                }
                if (SoomlaManager.isEnabled) {
                    Logger.debug(SoomlaManager.TAG, "Soomla tracking disabled");
                    safedk_SoomlaTraceback_shutdown_528c260de29452e94ddb64a4e3f91e60(safedk_SoomlaTraceback_getInstance_9941e8f3414d301a52c8279fe2593d1e());
                    boolean unused2 = SoomlaManager.isEnabled = false;
                }
            }
        }).run();
    }
}
