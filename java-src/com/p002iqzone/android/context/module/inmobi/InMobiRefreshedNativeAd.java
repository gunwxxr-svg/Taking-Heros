package com.p002iqzone.android.context.module.inmobi;

import com.inmobi.ads.InMobiNative;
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

/* JADX INFO: loaded from: classes4.dex */
public class InMobiRefreshedNativeAd implements ab {
    private static final Logger logger = null;
    private final fo createdView;
    private final InMobiNative inMobiNative;
    private final go listener;
    private final long loadedTime;
    private final kw<Void, fi> onStart;
    private final Map<String, String> properties;
    private final y propertiesStates;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/context/module/inmobi/InMobiRefreshedNativeAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/context/module/inmobi/InMobiRefreshedNativeAd;-><clinit>()V");
            safedk_InMobiRefreshedNativeAd_clinit_b8f16bb5bc8805374405be4fbff3ae3f();
            startTimeStats.stopMeasure("Lcom/iqzone/android/context/module/inmobi/InMobiRefreshedNativeAd;-><clinit>()V");
        }
    }

    static void safedk_InMobiRefreshedNativeAd_clinit_b8f16bb5bc8805374405be4fbff3ae3f() {
        logger = LoggerFactory.getLogger(InMobiRefreshedNativeAd.class);
    }

    public InMobiRefreshedNativeAd(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, InMobiNative inMobiNative) {
        this.inMobiNative = inMobiNative;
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
        return new w(this.loadedTime, new t() { // from class: com.iqzone.android.context.module.inmobi.InMobiRefreshedNativeAd.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                InMobiRefreshedNativeAd.logger.debug("post impresssion");
                InMobiRefreshedNativeAd.this.onStart.a(launchType);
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

    public InMobiNative getInMobiNative() {
        return this.inMobiNative;
    }
}
