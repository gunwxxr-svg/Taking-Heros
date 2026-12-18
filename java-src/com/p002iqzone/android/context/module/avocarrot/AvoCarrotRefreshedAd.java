package com.p002iqzone.android.context.module.avocarrot;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import iqzone.ab;
import iqzone.fi;
import iqzone.fo;
import iqzone.go;
import iqzone.t;
import iqzone.w;
import iqzone.y;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes2.dex */
public class AvoCarrotRefreshedAd implements ab {
    private static final Logger logger = null;
    private final fo createdView;
    private final boolean isVideo;
    private final go listener;
    private final long loadedTime;
    private final Map<String, String> properties;
    private final y propertiesStates;
    private AvoCarrotSession session;
    private final boolean useWide;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/context/module/avocarrot/AvoCarrotRefreshedAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/context/module/avocarrot/AvoCarrotRefreshedAd;-><clinit>()V");
            safedk_AvoCarrotRefreshedAd_clinit_4863e487090224bc5541fa7f4e66b420();
            startTimeStats.stopMeasure("Lcom/iqzone/android/context/module/avocarrot/AvoCarrotRefreshedAd;-><clinit>()V");
        }
    }

    static void safedk_AvoCarrotRefreshedAd_clinit_4863e487090224bc5541fa7f4e66b420() {
        logger = LoggerFactory.getLogger(AvoCarrotRefreshedAd.class);
    }

    public AvoCarrotRefreshedAd(long loadedTime, fo createdView, Map<String, String> properties, go listener, AvoCarrotSession session, boolean isVideo, boolean useWide) {
        this.useWide = useWide;
        this.isVideo = isVideo;
        this.session = session;
        this.listener = listener;
        this.propertiesStates = new y(new HashMap(properties));
        this.createdView = createdView;
        this.loadedTime = loadedTime;
        this.properties = new HashMap(properties);
    }

    public boolean isVideo() {
        return this.isVideo;
    }

    @Override // iqzone.ab
    public go getListener() {
        return this.listener;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.loadedTime, new t() { // from class: com.iqzone.android.context.module.avocarrot.AvoCarrotRefreshedAd.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
            }

            @Override // iqzone.t
            public void c(fi launchType) {
                AvoCarrotRefreshedAd.this.session.setActivityContext(null);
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

    public AvoCarrotSession getSession() {
        return this.session;
    }

    public boolean useWide() {
        return this.useWide;
    }
}
