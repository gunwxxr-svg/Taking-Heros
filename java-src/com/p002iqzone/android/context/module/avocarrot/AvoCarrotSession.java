package com.p002iqzone.android.context.module.avocarrot;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.avocarrot.sdk.mediation.ResponseStatus;
import com.avocarrot.sdk.nativeassets.NativeAssetsAd;
import com.avocarrot.sdk.nativeassets.NativeAssetsAdPool;
import com.avocarrot.sdk.nativeassets.NativeAssetsConfig;
import com.avocarrot.sdk.nativeassets.listeners.NativeAssetsAdCallback;
import com.avocarrot.sdk.nativeassets.model.NativeAssets;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import iqzone.bn;
import iqzone.ku;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class AvoCarrotSession {
    private static final Logger logger = null;
    private boolean adFailed;
    private NativeLoadedAd adLoaded;
    private final String adType;
    private final String appID;
    private final Context context;
    private NativeAssetsAd nativeAssetsAd;
    private final Map<String, String> properties;
    private bn.a videoListener = new bn.a() { // from class: com.iqzone.android.context.module.avocarrot.AvoCarrotSession.1
    };

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/context/module/avocarrot/AvoCarrotSession;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/context/module/avocarrot/AvoCarrotSession;-><clinit>()V");
            safedk_AvoCarrotSession_clinit_bcdfbf0742278199b62ace0a9dfbc383();
            startTimeStats.stopMeasure("Lcom/iqzone/android/context/module/avocarrot/AvoCarrotSession;-><clinit>()V");
        }
    }

    static void safedk_AvoCarrotSession_clinit_bcdfbf0742278199b62ace0a9dfbc383() {
        logger = LoggerFactory.getLogger(AvoCarrotSession.class);
    }

    public AvoCarrotSession(Context context, String appID, String adType, Map<String, String> properties) {
        this.properties = properties;
        this.adType = adType;
        this.context = context;
        this.appID = appID;
    }

    public void setActivityContext(Activity activity) {
        Handler handler = new ku(Looper.getMainLooper());
        logger.debug("avo ad set activity " + activity);
        if (activity != null && this.appID != null && this.nativeAssetsAd == null) {
            logger.debug("avo ad load start");
            handler.post(new Runnable() { // from class: com.iqzone.android.context.module.avocarrot.AvoCarrotSession.2
                @Override // java.lang.Runnable
                public void run() {
                    NativeAssetsConfig.Builder config = new NativeAssetsConfig.Builder();
                    AvoCarrotSession.this.nativeAssetsAd = NativeAssetsAdPool.load(AvoCarrotSession.this.context, AvoCarrotSession.this.appID, config, new NativeAssetsAdCallback() { // from class: com.iqzone.android.context.module.avocarrot.AvoCarrotSession.2.1
                        public void onAdLoaded(@NonNull NativeAssetsAd nativeAssetsAd, @NonNull NativeAssets nativeAssets) {
                            AvoCarrotSession.logger.debug("appnext ad loaded ");
                            AvoCarrotSession.this.adLoaded = new NativeLoadedAd(nativeAssetsAd, nativeAssets);
                        }

                        public void onAdFailed(@NonNull NativeAssetsAd nativeAssetsAd, @NonNull ResponseStatus responseStatus) {
                            AvoCarrotSession.logger.debug("appnext ad failed " + responseStatus);
                            AvoCarrotSession.logger.debug("appnext ad toString " + responseStatus.toString());
                            AvoCarrotSession.logger.debug("appnext ad name " + responseStatus.name());
                            AvoCarrotSession.logger.debug("appnext ad ordinal " + responseStatus.ordinal());
                            AvoCarrotSession.this.adFailed = true;
                        }

                        public void onAdOpened(@NonNull NativeAssetsAd nativeAssetsAd) {
                        }

                        public void onAdClicked(@NonNull NativeAssetsAd nativeAssetsAd) {
                        }
                    });
                }
            });
        } else if (activity == null && this.nativeAssetsAd != null) {
            this.nativeAssetsAd.destroy();
        }
    }

    public void close() {
        stopAd();
    }

    private void stopAd() {
    }

    public boolean sdkIsAdAvailable() {
        return this.adLoaded != null;
    }

    public boolean adFailed() {
        return this.adFailed;
    }

    public void setVideoListener(bn.a videoListener) {
        this.videoListener = videoListener;
    }

    public void showAd(Activity activity) {
    }

    public NativeLoadedAd getLoadedAd() {
        return this.adLoaded;
    }
}
