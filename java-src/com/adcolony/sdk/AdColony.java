package com.adcolony.sdk;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.support.annotation.FloatRange;
import android.support.annotation.NonNull;
import com.applovin.sdk.AppLovinEventParameters;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import com.safedk.android.internal.partials.AdColonyThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AdColony {
    static ExecutorService a;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColony;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;-><clinit>()V");
            safedk_AdColony_clinit_11553b749a1f302a784731cab5fa22f4();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;-><clinit>()V");
        }
    }

    static void safedk_AdColony_clinit_11553b749a1f302a784731cab5fa22f4() {
        a = Executors.newSingleThreadExecutor();
    }

    public static boolean disable() {
        if (!a.e()) {
            return false;
        }
        Activity activityC = a.c();
        if (activityC != null && (activityC instanceof b)) {
            activityC.finish();
        }
        final l lVarA = a.a();
        for (final AdColonyInterstitial adColonyInterstitial : lVarA.m().c().values()) {
            aw.a(new Runnable() { // from class: com.adcolony.sdk.AdColony.1
                @Override // java.lang.Runnable
                public void run() {
                    AdColonyInterstitialListener listener = adColonyInterstitial.getListener();
                    adColonyInterstitial.a(true);
                    if (listener != null) {
                        listener.onExpiring(adColonyInterstitial);
                    }
                }
            });
        }
        aw.a(new Runnable() { // from class: com.adcolony.sdk.AdColony.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<ai> arrayList = new ArrayList();
                Iterator<ai> it = lVarA.q().c().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                for (ai aiVar : arrayList) {
                    lVarA.a(aiVar.a());
                    if (aiVar instanceof ay) {
                        ay ayVar = (ay) aiVar;
                        if (!ayVar.g()) {
                            AdColonyNetworkBridge.webviewLoadUrl(ayVar, "about:blank");
                            ayVar.clearCache(true);
                            ayVar.removeAllViews();
                            ayVar.a(true);
                        }
                    }
                }
            }
        });
        a.a().a(true);
        return true;
    }

    public static boolean configure(Activity activity, @NonNull String appId, @NonNull String... zoneIds) {
        return configure(activity, null, appId, zoneIds);
    }

    public static boolean configure(Activity activity, AdColonyAppOptions options, @NonNull String appId, @NonNull String... zoneIds) {
        Activity activity2;
        if (ak.a(0, null)) {
            new aa.a().a("Cannot configure AdColony; configuration mechanism requires 5 ").a("seconds between attempts.").a(aa.e);
            return false;
        }
        if (activity == null && (activity2 = a.c()) != null) {
            activity = activity2;
        }
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        if (options == null) {
            options = new AdColonyAppOptions();
        }
        if (a.b() && !y.d(a.a().d().d(), "reconfigurable")) {
            l lVarA = a.a();
            if (!lVarA.d().a().equals(appId)) {
                new aa.a().a("Ignoring call to AdColony.configure, as the app id does not ").a("match what was used during the initial configuration.").a(aa.e);
                return false;
            }
            if (aw.a(zoneIds, lVarA.d().b())) {
                new aa.a().a("Ignoring call to AdColony.configure, as the same zone ids ").a("were used during the previous configuration.").a(aa.e);
                return false;
            }
        }
        options.a(appId);
        options.a(zoneIds);
        options.e();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = simpleDateFormat.format(new Date(jCurrentTimeMillis));
        boolean z = true;
        for (int i = 0; i < zoneIds.length; i++) {
            if (zoneIds[i] != null && !zoneIds[i].equals("")) {
                z = false;
            }
        }
        if (appId.equals("") || z) {
            new aa.a().a("AdColony.configure() called with an empty app or zone id String.").a(aa.g);
            return false;
        }
        a.a = true;
        if (Build.VERSION.SDK_INT < 14) {
            new aa.a().a("The minimum API level for the AdColony SDK is 14.").a(aa.e);
            a.a(activity, options, true);
        } else {
            a.a(activity, options, false);
        }
        String str2 = a.a().o().c() + "/adc3/AppInfo";
        JSONObject jSONObjectA = y.a();
        if (AdColonyFilesBridge.fileExists(new File(str2))) {
            jSONObjectA = y.c(str2);
        }
        JSONObject jSONObjectA2 = y.a();
        if (y.b(jSONObjectA, "appId").equals(appId)) {
            y.a(jSONObjectA2, "zoneIds", y.a(y.g(jSONObjectA, "zoneIds"), zoneIds, true));
            y.a(jSONObjectA2, "appId", appId);
        } else {
            y.a(jSONObjectA2, "zoneIds", y.a(zoneIds));
            y.a(jSONObjectA2, "appId", appId);
        }
        y.h(jSONObjectA2, str2);
        new aa.a().a("Configure: Total Time (ms): ").a("" + (System.currentTimeMillis() - jCurrentTimeMillis)).a(" and started at " + str).a(aa.f);
        return true;
    }

    public static AdColonyZone getZone(@NonNull String zoneId) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.getZone() as AdColony has not yet been ").a("configured.").a(aa.e);
            return null;
        }
        HashMap<String, AdColonyZone> mapF = a.a().f();
        if (mapF.containsKey(zoneId)) {
            return mapF.get(zoneId);
        }
        AdColonyZone adColonyZone = new AdColonyZone(zoneId);
        a.a().f().put(zoneId, adColonyZone);
        return adColonyZone;
    }

    public static boolean notifyIAPComplete(@NonNull String productId, @NonNull String transId) {
        return notifyIAPComplete(productId, transId, null, -1.0d);
    }

    public static boolean notifyIAPComplete(@NonNull final String productId, @NonNull final String transId, final String currencyCode, @FloatRange(from = 0.0d) final double price) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to notifyIAPComplete as AdColony has not yet been ").a("configured.").a(aa.e);
            return false;
        }
        if (!aw.d(productId) || !aw.d(transId)) {
            new aa.a().a("Ignoring call to notifyIAPComplete as one of the passed Strings ").a("is greater than ").a(128).a(" characters.").a(aa.e);
            return false;
        }
        if (currencyCode != null && currencyCode.length() > 3) {
            new aa.a().a("You are trying to report an IAP event with a currency String ").a("containing more than 3 characters.").a(aa.e);
        }
        AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.5
            @Override // java.lang.Runnable
            public void run() {
                AdColony.a();
                JSONObject jSONObjectA = y.a();
                if (price >= 0.0d) {
                    y.a(jSONObjectA, "price", price);
                }
                if (currencyCode != null && currencyCode.length() <= 3) {
                    y.a(jSONObjectA, "currency_code", currencyCode);
                }
                y.a(jSONObjectA, "product_id", productId);
                y.a(jSONObjectA, AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, transId);
                new af("AdColony.on_iap_report", 1, jSONObjectA).b();
            }
        });
        return true;
    }

    static boolean a(String str, ba baVar, int i, int i2) {
        return true;
    }

    public static boolean requestNativeAdView(@NonNull String zoneId, @NonNull AdColonyNativeAdViewListener listener, @NonNull AdColonyAdSize size) {
        return requestNativeAdView(zoneId, listener, size, null);
    }

    public static boolean requestNativeAdView(@NonNull final String zoneId, @NonNull final AdColonyNativeAdViewListener listener, @NonNull final AdColonyAdSize size, final AdColonyAdOptions options) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to requestNativeAdView as AdColony has not yet been").a(" configured.").a(aa.e);
            a(listener, zoneId);
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("zone_id", zoneId);
        if (ak.a(1, bundle)) {
            a(listener, zoneId);
            return false;
        }
        try {
            AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.6
                @Override // java.lang.Runnable
                public void run() {
                    l lVarA = a.a();
                    if (lVarA.g() || lVarA.h()) {
                        AdColony.b();
                        AdColony.a(listener, zoneId);
                    }
                    if (!AdColony.a() && a.d()) {
                        AdColony.a(listener, zoneId);
                    }
                    if (lVarA.f().get(zoneId) == null) {
                        new AdColonyZone(zoneId);
                        new aa.a().a("Zone info for ").a(zoneId).a(" doesn't exist in hashmap").a(aa.b);
                    }
                    lVarA.m().a(zoneId, listener, size, options);
                }
            });
            return true;
        } catch (RejectedExecutionException e) {
            a(listener, zoneId);
            return false;
        }
    }

    public static boolean setAppOptions(@NonNull final AdColonyAppOptions options) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.setAppOptions() as AdColony has not yet").a(" been configured.").a(aa.e);
            return false;
        }
        a.a().b(options);
        options.e();
        try {
            AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.7
                @Override // java.lang.Runnable
                public void run() {
                    AdColony.a();
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "options", options.d());
                    new af("Options.set_options", 1, jSONObjectA).b();
                }
            });
            return true;
        } catch (RejectedExecutionException e) {
            return false;
        }
    }

    public static AdColonyAppOptions getAppOptions() {
        if (a.e()) {
            return a.a().d();
        }
        return null;
    }

    public static boolean setRewardListener(@NonNull AdColonyRewardListener listener) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.setRewardListener() as AdColony has not").a(" yet been configured.").a(aa.e);
            return false;
        }
        a.a().a(listener);
        return true;
    }

    public static boolean removeRewardListener() {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.removeRewardListener() as AdColony has ").a("not yet been configured.").a(aa.e);
            return false;
        }
        a.a().a((AdColonyRewardListener) null);
        return true;
    }

    public static String getSDKVersion() {
        return !a.e() ? "" : a.a().n().D();
    }

    public static AdColonyRewardListener getRewardListener() {
        if (a.e()) {
            return a.a().i();
        }
        return null;
    }

    public static boolean addCustomMessageListener(@NonNull AdColonyCustomMessageListener listener, final String type) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.addCustomMessageListener as AdColony ").a("has not yet been configured.").a(aa.e);
            return false;
        }
        if (!aw.d(type)) {
            new aa.a().a("Ignoring call to AdColony.addCustomMessageListener.").a(aa.e);
            return false;
        }
        try {
            a.a().z().put(type, listener);
            AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.8
                @Override // java.lang.Runnable
                public void run() {
                    AdColony.a();
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "type", type);
                    new af("CustomMessage.register", 1, jSONObjectA).b();
                }
            });
            return true;
        } catch (RejectedExecutionException e) {
            return false;
        }
    }

    public static AdColonyCustomMessageListener getCustomMessageListener(@NonNull String type) {
        if (a.e()) {
            return a.a().z().get(type);
        }
        return null;
    }

    public static boolean removeCustomMessageListener(@NonNull final String type) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.removeCustomMessageListener as AdColony").a(" has not yet been configured.").a(aa.e);
            return false;
        }
        a.a().z().remove(type);
        AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.9
            @Override // java.lang.Runnable
            public void run() {
                AdColony.a();
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "type", type);
                new af("CustomMessage.unregister", 1, jSONObjectA).b();
            }
        });
        return true;
    }

    public static boolean clearCustomMessageListeners() {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.clearCustomMessageListeners as AdColony").a(" has not yet been configured.").a(aa.e);
            return false;
        }
        a.a().z().clear();
        AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.10
            @Override // java.lang.Runnable
            public void run() {
                AdColony.a();
                for (String str : a.a().z().keySet()) {
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "type", str);
                    new af("CustomMessage.unregister", 1, jSONObjectA).b();
                }
            }
        });
        return true;
    }

    public static boolean requestInterstitial(@NonNull String zoneId, @NonNull AdColonyInterstitialListener listener) {
        return requestInterstitial(zoneId, listener, null);
    }

    public static boolean requestInterstitial(@NonNull final String zoneId, @NonNull final AdColonyInterstitialListener listener, final AdColonyAdOptions options) {
        if (!a.e()) {
            new aa.a().a("Ignoring call to AdColony.requestInterstitial as AdColony has not").a(" yet been configured.").a(aa.e);
            listener.onRequestNotFilled(new AdColonyZone(zoneId));
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("zone_id", zoneId);
        if (ak.a(1, bundle)) {
            AdColonyZone adColonyZone = a.a().f().get(zoneId);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(zoneId);
                new aa.a().a("Zone info for ").a(zoneId + " doesn't exist in hashmap").a(aa.b);
            }
            listener.onRequestNotFilled(adColonyZone);
            return false;
        }
        try {
            AdColonyThreadBridge.executorExecute(a, new Runnable() { // from class: com.adcolony.sdk.AdColony.11
                @Override // java.lang.Runnable
                public void run() {
                    l lVarA = a.a();
                    if (lVarA.g() || lVarA.h()) {
                        AdColony.b();
                        AdColony.a(listener, zoneId);
                        return;
                    }
                    if (!AdColony.a() && a.d()) {
                        AdColony.a(listener, zoneId);
                        return;
                    }
                    final AdColonyZone adColonyZone2 = lVarA.f().get(zoneId);
                    if (adColonyZone2 == null) {
                        adColonyZone2 = new AdColonyZone(zoneId);
                        new aa.a().a("Zone info for ").a(zoneId + " doesn't exist in hashmap").a(aa.b);
                    }
                    if (adColonyZone2.getZoneType() != 2) {
                        lVarA.m().a(zoneId, listener, options);
                        return;
                    }
                    Activity activityC = a.c();
                    if (activityC != null) {
                        activityC.runOnUiThread(new Runnable() { // from class: com.adcolony.sdk.AdColony.11.1
                            @Override // java.lang.Runnable
                            public void run() {
                                listener.onRequestNotFilled(adColonyZone2);
                            }
                        });
                    }
                }
            });
            return true;
        } catch (RejectedExecutionException e) {
            a(listener, zoneId);
            return false;
        }
    }

    static boolean a() {
        aw.a aVar = new aw.a(15.0d);
        l lVarA = a.a();
        while (!lVarA.A() && !aVar.b()) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
            }
        }
        return lVarA.A();
    }

    static boolean a(final AdColonyInterstitialListener adColonyInterstitialListener, final String str) {
        if (adColonyInterstitialListener != null && a.d()) {
            aw.a(new Runnable() { // from class: com.adcolony.sdk.AdColony.2
                @Override // java.lang.Runnable
                public void run() {
                    AdColonyZone adColonyZone = a.a().f().get(str);
                    if (adColonyZone == null) {
                        adColonyZone = new AdColonyZone(str);
                    }
                    adColonyInterstitialListener.onRequestNotFilled(adColonyZone);
                }
            });
            return false;
        }
        return false;
    }

    static boolean a(final AdColonyNativeAdViewListener adColonyNativeAdViewListener, final String str) {
        if (adColonyNativeAdViewListener != null && a.d()) {
            aw.a(new Runnable() { // from class: com.adcolony.sdk.AdColony.3
                @Override // java.lang.Runnable
                public void run() {
                    AdColonyZone adColonyZone = !a.b() ? null : a.a().f().get(str);
                    if (adColonyZone == null) {
                        adColonyZone = new AdColonyZone(str);
                    }
                    adColonyNativeAdViewListener.onRequestNotFilled(adColonyZone);
                }
            });
            return false;
        }
        return false;
    }

    static void a(Activity activity, AdColonyAppOptions adColonyAppOptions) {
        if (adColonyAppOptions != null && activity != null) {
            String strA = aw.a(activity);
            String strB = aw.b();
            int iC = aw.c();
            String strH = a.a().c.h();
            String str = "none";
            if (a.a().p().a()) {
                str = "wifi";
            } else if (a.a().p().b()) {
                str = TapjoyConstants.TJC_CONNECTION_TYPE_MOBILE;
            }
            HashMap map = new HashMap();
            map.put("sessionId", "unknown");
            map.put("advertiserId", "unknown");
            map.put("countryLocale", Locale.getDefault().getDisplayLanguage() + " (" + Locale.getDefault().getDisplayCountry() + ")");
            map.put("countryLocalShort", a.a().c.v());
            map.put("manufacturer", a.a().c.x());
            map.put("model", a.a().c.y());
            map.put("osVersion", a.a().c.z());
            map.put("carrierName", strH);
            map.put("networkType", str);
            map.put("platform", "android");
            map.put("appName", strA);
            map.put("appVersion", strB);
            map.put("appBuildNumber", Integer.valueOf(iC));
            map.put("appId", "" + adColonyAppOptions.a());
            map.put("apiLevel", Integer.valueOf(a.a().c.s()));
            map.put(GeneralPropertiesWorker.SDK_VERSION, a.a().c.D());
            map.put("controllerVersion", "unknown");
            map.put("zoneIds", adColonyAppOptions.c());
            JSONObject mediationInfo = adColonyAppOptions.getMediationInfo();
            JSONObject pluginInfo = adColonyAppOptions.getPluginInfo();
            if (!y.b(mediationInfo, "mediation_network").equals("")) {
                map.put("mediationNetwork", y.b(mediationInfo, "mediation_network"));
                map.put("mediationNetworkVersion", y.b(mediationInfo, "mediation_network_version"));
            }
            if (!y.b(pluginInfo, TapjoyConstants.TJC_PLUGIN).equals("")) {
                map.put(TapjoyConstants.TJC_PLUGIN, y.b(pluginInfo, TapjoyConstants.TJC_PLUGIN));
                map.put("pluginVersion", y.b(pluginInfo, "plugin_version"));
            }
            ac.a((HashMap<String, Object>) map);
        }
    }

    static void b() {
        new aa.a().a("The AdColony API is not available while AdColony is disabled.").a(aa.g);
    }

    static String c() {
        return a.a().n().c();
    }

    static String d() {
        return a.a().n().b();
    }
}
