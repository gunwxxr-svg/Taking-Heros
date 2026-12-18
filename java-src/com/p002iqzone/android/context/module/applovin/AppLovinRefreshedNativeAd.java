package com.p002iqzone.android.context.module.applovin;

import com.applovin.nativeAds.AppLovinNativeAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import iqzone.ab;
import iqzone.fi;
import iqzone.fo;
import iqzone.go;
import iqzone.kw;
import iqzone.t;
import iqzone.w;
import iqzone.y;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes2.dex */
public class AppLovinRefreshedNativeAd implements ab {
    private static final Logger logger = null;
    private final AppLovinNativeAd appLovinNativeAd;
    private final fo createdView;
    private final go listener;
    private final long loadedTime;
    private final kw<Void, fi> onStart;
    private final Map<String, String> properties;
    private final y propertiesStates;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/context/module/applovin/AppLovinRefreshedNativeAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/context/module/applovin/AppLovinRefreshedNativeAd;-><clinit>()V");
            safedk_AppLovinRefreshedNativeAd_clinit_fbd92d1fc3b9a55b769bebb68dc4b7dc();
            startTimeStats.stopMeasure("Lcom/iqzone/android/context/module/applovin/AppLovinRefreshedNativeAd;-><clinit>()V");
        }
    }

    static void safedk_AppLovinRefreshedNativeAd_clinit_fbd92d1fc3b9a55b769bebb68dc4b7dc() {
        logger = LoggerFactory.getLogger(AppLovinRefreshedNativeAd.class);
    }

    public AppLovinRefreshedNativeAd(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, AppLovinNativeAd appLovinNativeAd) {
        this.appLovinNativeAd = appLovinNativeAd;
        this.listener = listener;
        this.propertiesStates = new y(new HashMap(properties));
        this.createdView = createdView;
        this.loadedTime = loadedTime;
        this.onStart = onStart;
        this.properties = new HashMap(properties);
    }

    @Override // iqzone.ab
    public go getListener() {
        return this.listener;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.loadedTime, new t() { // from class: com.iqzone.android.context.module.applovin.AppLovinRefreshedNativeAd.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                AppLovinRefreshedNativeAd.logger.debug("post impresssion");
                AppLovinRefreshedNativeAd.this.onStart.a(launchType);
            }

            @Override // iqzone.t
            public void c(fi launchType) {
            }
        });
    }

    @Override // iqzone.ab
    public boolean expires() {
        return !this.properties.containsKey("NOT_EXPIRING_AD");
    }

    @Override // iqzone.ab
    public fo adView() {
        return this.createdView;
    }

    @Override // iqzone.ab
    public y getPropertyStates() {
        return this.propertiesStates;
    }

    public AppLovinNativeAd getAppLovinNative() {
        return this.appLovinNativeAd;
    }
}
