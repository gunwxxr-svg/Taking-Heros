package com.safedk.android.utils;

import com.adcolony.sdk.AdColonyAppOptions;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.tonyodev.fetch.BuildConfig;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class SdksMapping {
    private static TreeMap<String, String> sdkPackageToName = new TreeMap<>(Collections.reverseOrder());
    private static TreeMap<String, String> sdkPackageToUUID = new TreeMap<>(Collections.reverseOrder());
    private static TreeMap<String, String> sdkPackages = new TreeMap<>(Collections.reverseOrder());
    private static TreeMap<String, String> sdkPackageToVersion = new TreeMap<>(Collections.reverseOrder());
    private static TreeMap<String, HashSet<String>> dependentPackages = new TreeMap<>(Collections.reverseOrder());

    static {
        sdkPackageToName.put("tv.superawesome", "SuperAwesome");
        sdkPackageToUUID.put("tv.superawesome", "5a00b9383c4078d1c140b539682fd45e");
        sdkPackages.put("tv.superawesome", "tv.superawesome");
        sdkPackageToVersion.put("tv.superawesome", "7.0.3");
        sdkPackageToName.put("retrofit2", "Retrofit");
        sdkPackageToUUID.put("retrofit2", "a787e8e868e0962815f613634aaa7623");
        sdkPackages.put("retrofit2", "retrofit2");
        sdkPackageToVersion.put("retrofit2", "2.2.0");
        sdkPackageToName.put("org.springframework", "SpringFramework");
        sdkPackageToUUID.put("org.springframework", "f8ba68c6afdcfbc4149cefe07371260c");
        sdkPackages.put("org.springframework", "org.springframework");
        sdkPackageToVersion.put("org.springframework", "1.0.1.");
        sdkPackageToName.put("okio", "Okio");
        sdkPackageToUUID.put("okio", "106f9be0e66f52f36eaaaff4dd231971");
        sdkPackages.put("okio", "okio");
        sdkPackageToVersion.put("okio", "1.12.0");
        sdkPackageToName.put("okhttp3", "OkHttp");
        sdkPackageToUUID.put("okhttp3", "75939c4ce23c53ad9534d43be176b3e9");
        sdkPackages.put("okhttp3", "okhttp3");
        sdkPackageToVersion.put("okhttp3", "3.7.0");
        sdkPackageToName.put(b.b, "Vungle");
        sdkPackageToUUID.put(b.b, "217e8f437c9fc4244d6e74653ac8a8c7");
        sdkPackages.put(b.b, b.b);
        sdkPackageToName.put("com.unity3d.ads", "UnityAds");
        sdkPackageToUUID.put("com.unity3d.ads", "daaea35726ab7cd457ab61d4538fb822");
        sdkPackages.put("com.unity3d.ads", "com.unity3d.ads");
        sdkPackageToName.put(BuildConfig.APPLICATION_ID, "Fetch");
        sdkPackageToUUID.put(BuildConfig.APPLICATION_ID, "6366bcc2c31de5fe285cf40bf3341cea");
        sdkPackages.put(BuildConfig.APPLICATION_ID, BuildConfig.APPLICATION_ID);
        sdkPackageToVersion.put(BuildConfig.APPLICATION_ID, BuildConfig.VERSION_NAME);
        sdkPackageToName.put(b.m, "TapJoy");
        sdkPackageToUUID.put(b.m, "940b83f1ad78b0b116e4c90e5a0e474c");
        sdkPackages.put(b.m, b.m);
        sdkPackageToName.put(b.e, AdColonyAppOptions.IRONSOURCE);
        sdkPackageToUUID.put(b.e, "b9b88d70c3d018bfbda46cd93ba3ddca");
        sdkPackages.put(b.e, b.e);
        sdkPackages.put("com.ironsource", b.e);
        sdkPackageToName.put("com.squareup.picasso", "Picasso");
        sdkPackageToUUID.put("com.squareup.picasso", "946dbe0d5ed7fee91c8ece64d035e70b");
        sdkPackages.put("com.squareup.picasso", "com.squareup.picasso");
        sdkPackageToVersion.put("com.squareup.picasso", "2.5.2");
        sdkPackageToName.put("com.soomla", "Soomla");
        sdkPackageToUUID.put("com.soomla", "be4b67565e57f8e99fcaaea96b801ee9");
        sdkPackages.put("com.soomla", "com.soomla");
        sdkPackageToName.put("com.smaato", "SmaatoSOMASDK");
        sdkPackageToUUID.put("com.smaato", "05d97eb6bebee2dc1cf8f4db8d56c22c");
        sdkPackages.put("com.smaato", "com.smaato");
        sdkPackageToName.put("com.my.target", "myTarget");
        sdkPackageToUUID.put("com.my.target", "b2688becbf1baad81672acd391de484c");
        sdkPackages.put("com.my.target", "com.my.target");
        sdkPackageToVersion.put("com.my.target", "5.1.0");
        sdkPackageToName.put("com.mopub", AdColonyAppOptions.MOPUB);
        sdkPackageToUUID.put("com.mopub", "2e83eed680c0f6a6f5aab3af919c3736");
        sdkPackages.put("com.mopub", "com.mopub");
        sdkPackageToVersion.put("com.mopub", "4.15.0");
        sdkPackageToName.put("com.moat.analytics", "MoatAnalytics");
        sdkPackageToUUID.put("com.moat.analytics", "b5f7b1f0ac76ae83d413ecfa17d5b37d");
        sdkPackages.put("com.moat.analytics", "com.moat.analytics");
        sdkPackageToName.put("com.mintegral.msdk", "Mintegral");
        sdkPackageToUUID.put("com.mintegral.msdk", "1be9e72506f3307ce6a9e78d26d65bd0");
        sdkPackages.put("com.mintegral.msdk", "com.mintegral.msdk");
        sdkPackageToName.put(b.f, "AdColony");
        sdkPackageToUUID.put(b.f, "54551cf1122b1b38927009d5151f1fea");
        sdkPackages.put(b.f, b.f);
        sdkPackages.put("com.adcolony", b.f);
        sdkPackageToName.put("com.integralads", "IntegralAdScience");
        sdkPackageToUUID.put("com.integralads", "c5c122f29ce62278ab4db2c1384981c6");
        sdkPackages.put("com.integralads", "com.integralads");
        sdkPackageToName.put(b.l, "inMobi");
        sdkPackageToUUID.put(b.l, "7eac188d3286b05ccbba774f63a2c049");
        sdkPackages.put(b.l, b.l);
        sdkPackageToName.put("com.hyprmx", "HyprMX");
        sdkPackageToUUID.put("com.hyprmx", "b40e6dd7eabc08c71907c16b8cb3dec4");
        sdkPackages.put("com.hyprmx", "com.hyprmx");
        sdkPackages.put("okio.hyprmx", "com.hyprmx");
        sdkPackageToName.put("com.google.firebase.messaging", "FirebaseCloudMessaging");
        sdkPackageToUUID.put("com.google.firebase.messaging", "c6d9bef7a806da63cdd9df7ec9e862d7");
        sdkPackages.put("com.google.firebase.messaging", "com.google.firebase.messaging");
        sdkPackageToName.put("com.google.android.gms.plus", "GooglePlus");
        sdkPackageToUUID.put("com.google.android.gms.plus", "d3f951e0608df9033cda995377fcf342");
        sdkPackages.put("com.google.android.gms.plus", "com.google.android.gms.plus");
        sdkPackageToName.put("com.google.android.gms.maps", "GooglePlayMaps");
        sdkPackageToUUID.put("com.google.android.gms.maps", "07bd8bdb99df5be8fb7d7c803ab0407f");
        sdkPackages.put("com.google.android.gms.maps", "com.google.android.gms.maps");
        sdkPackageToName.put("com.google.android.gms.games", "PlayGamesServices");
        sdkPackageToUUID.put("com.google.android.gms.games", "89a3da814a3e164a693f8c5794202715");
        sdkPackages.put("com.google.android.gms.games", "com.google.android.gms.games");
        sdkPackageToName.put("com.google.android.gms.auth", "GoogleAccountLogin");
        sdkPackageToUUID.put("com.google.android.gms.auth", "95ff573e4cdf46a05f6c5ac703940db3");
        sdkPackages.put("com.google.android.gms.auth", "com.google.android.gms.auth");
        sdkPackageToName.put("com.google.android.gms.analytics", "GooglePlayAnalytics");
        sdkPackageToUUID.put("com.google.android.gms.analytics", "d898644c55810f1f4ffbb7930bfc8994");
        sdkPackages.put("com.google.android.gms.analytics", "com.google.android.gms.analytics");
        sdkPackageToName.put("com.google.android.exoplayer", ExoPlayerLibraryInfo.TAG);
        sdkPackageToUUID.put("com.google.android.exoplayer", "f281c2ca1b0ba69b5805badd314ef646");
        sdkPackages.put("com.google.android.exoplayer", "com.google.android.exoplayer");
        sdkPackageToVersion.put("com.google.android.exoplayer", ExoPlayerLibraryInfo.VERSION);
        sdkPackageToName.put("com.google.ads.interactivemedia.v3", "InteractiveMediaAds");
        sdkPackageToUUID.put("com.google.ads.interactivemedia.v3", "44229e583f16b62d7385239030559d66");
        sdkPackages.put("com.google.ads.interactivemedia.v3", "com.google.ads.interactivemedia.v3");
        sdkPackageToVersion.put("com.google.ads.interactivemedia.v3", "3.8.2");
        sdkPackageToName.put(b.j, "GoogleMobileAdsAdMob");
        sdkPackageToUUID.put(b.j, "29015bbfcc182d80e7f75bd2c38e4521");
        sdkPackages.put(b.j, b.j);
        sdkPackageToVersion.put(b.j, "3.8.2");
        sdkPackages.put("com.google.android.gms.ads", b.j);
        sdkPackageToName.put("com.fasterxml.jackson", "FasterXMLJackson");
        sdkPackageToUUID.put("com.fasterxml.jackson", "6d1aed4e73ff93db74ae455f830d99af");
        sdkPackages.put("com.fasterxml.jackson", "com.fasterxml.jackson");
        sdkPackageToVersion.put("com.fasterxml.jackson", "1.9.7");
        sdkPackages.put("org.codehaus.jackson", "com.fasterxml.jackson");
        sdkPackageToName.put("com.facebook.ads", "FacebookAudienceNetwork");
        sdkPackageToUUID.put("com.facebook.ads", "ff22dbf67af979b8b3169a242d10f166");
        sdkPackages.put("com.facebook.ads", "com.facebook.ads");
        sdkPackageToName.put(b.a, "Chartboost");
        sdkPackageToUUID.put(b.a, "c4d1f1775f251f03dce94fdf267a7b89");
        sdkPackages.put(b.a, b.a);
        sdkPackageToName.put("com.bee7", "Bee7");
        sdkPackageToUUID.put("com.bee7", "0491801f898a866e0ac06eec1a775208");
        sdkPackages.put("com.bee7", "com.bee7");
        sdkPackageToName.put("com.avocarrot", "Avocarrot");
        sdkPackageToUUID.put("com.avocarrot", "2ed891f8cd9f8837abee36f6737e72a0");
        sdkPackages.put("com.avocarrot", "com.avocarrot");
        sdkPackageToVersion.put("com.avocarrot", "4.8.1");
        sdkPackageToName.put("com.appnext", "AppNext");
        sdkPackageToUUID.put("com.appnext", "1c9c15bd271eaface0032afa5eb70ce8");
        sdkPackages.put("com.appnext", "com.appnext");
        sdkPackageToVersion.put("com.appnext", "2.3.0.469");
        sdkPackageToName.put(b.g, "AppLovin");
        sdkPackageToUUID.put(b.g, "74616804a7dc29147dfb0afe122a9fd2");
        sdkPackages.put(b.g, b.g);
        sdkPackageToName.put("com.android.vending.billing", "GoogleInAppBilling");
        sdkPackageToUUID.put("com.android.vending.billing", "b4956255aec65f80a0bf56a0d7d420b6");
        sdkPackages.put("com.android.vending.billing", "com.android.vending.billing");
        sdkPackageToName.put("com.IQzone", "IQzone");
        sdkPackageToUUID.put("com.IQzone", "e8cf781097b8f15c2bdc190f31bedffc");
        sdkPackages.put("com.IQzone", "com.IQzone");
        sdkPackages.put(BaseAdManager.AD_PROVIDER_IQZONE, "com.IQzone");
        sdkPackages.put("com.iqzone", "com.IQzone");
    }

    public static String getSdkPackageByClass(String className) {
        for (String str : sdkPackages.keySet()) {
            if (className.startsWith(str)) {
                return sdkPackages.get(str);
            }
        }
        return null;
    }

    public static String getSdkNameByPackage(String packageName) {
        return sdkPackageToName.get(packageName);
    }

    public static String getSdkUUIDByPackage(String packageName) {
        return sdkPackageToUUID.get(packageName);
    }

    public static HashSet<String> getSdkDependentPackages(String packageName) {
        return dependentPackages.get(packageName);
    }

    public static boolean hasDependentPackages(String causeSdk) {
        return dependentPackages.containsKey(causeSdk);
    }

    public static Set<String> getAllSdkNames() {
        return new HashSet(sdkPackageToName.values());
    }

    public static Map<String, String> getAllSdkVersionsMap() {
        return sdkPackageToVersion;
    }

    public static void printAllSdkVersions() {
        Iterator<Map.Entry<String, String>> it = sdkPackageToName.entrySet().iterator();
        Logger.d("SdksMapping", "sdks detected: " + sdkPackageToName.entrySet().size() + " sdks with versions: " + sdkPackageToVersion.entrySet().size());
        int i = 0;
        while (it.hasNext()) {
            String key = it.next().getKey();
            Logger.d("SdksMapping", String.format("sdkPackage: %s, version: %s", key, sdkPackageToVersion.get(key)));
            i = key != null ? i + 1 : i;
        }
    }

    public static Set<String> getAllSdkPackages() {
        return sdkPackageToName.keySet();
    }
}
