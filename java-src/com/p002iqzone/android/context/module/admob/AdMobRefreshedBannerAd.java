package com.p002iqzone.android.context.module.admob;

import com.google.android.gms.ads.formats.NativeAd;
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
public class AdMobRefreshedBannerAd implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;
    private final NativeAd h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/context/module/admob/AdMobRefreshedBannerAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/context/module/admob/AdMobRefreshedBannerAd;-><clinit>()V");
            safedk_AdMobRefreshedBannerAd_clinit_a89640a688e51a46eca24c42544b64ae();
            startTimeStats.stopMeasure("Lcom/iqzone/android/context/module/admob/AdMobRefreshedBannerAd;-><clinit>()V");
        }
    }

    static void safedk_AdMobRefreshedBannerAd_clinit_a89640a688e51a46eca24c42544b64ae() {
        a = LoggerFactory.getLogger(AdMobRefreshedBannerAd.class);
    }

    public AdMobRefreshedBannerAd(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, NativeAd ad) {
        this.h = ad;
        this.g = listener;
        this.e = new y(new HashMap(properties));
        this.d = createdView;
        this.b = loadedTime;
        this.c = onStart;
        this.f = new HashMap(properties);
    }

    public NativeAd getAd() {
        return this.h;
    }

    @Override // iqzone.ab
    public go getListener() {
        return this.g;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.b, new t() { // from class: com.iqzone.android.context.module.admob.AdMobRefreshedBannerAd.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                AdMobRefreshedBannerAd.a.debug("post impresssion");
                AdMobRefreshedBannerAd.this.c.a(launchType);
            }

            @Override // iqzone.t
            public void c(fi launchType) {
            }
        });
    }

    @Override // iqzone.ab
    public boolean expires() {
        return !this.f.containsKey("NOT_EXPIRING_AD");
    }

    @Override // iqzone.ab
    public fo adView() {
        return this.d;
    }

    @Override // iqzone.ab
    public y getPropertyStates() {
        return this.e;
    }
}
