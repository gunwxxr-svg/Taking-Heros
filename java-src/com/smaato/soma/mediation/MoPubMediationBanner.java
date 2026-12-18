package com.smaato.soma.mediation;

import android.content.Context;
import com.mopub.common.logging.MoPubLog;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public class MoPubMediationBanner extends MediationEventBanner {
    private static final String TAG = "MoPubMediationBanner";
    private MediationEventBanner.MediationEventBannerListener mBannerListener;
    private MoPubView mMoPubView;

    public static void safedk_MoPubLog_setSdkHandlerLevel_9dd60bcb5e6710d53b0c880928b6ccf4(Level p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/logging/MoPubLog;->setSdkHandlerLevel(Ljava/util/logging/Level;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/logging/MoPubLog;->setSdkHandlerLevel(Ljava/util/logging/Level;)V");
            MoPubLog.setSdkHandlerLevel(p0);
            startTimeStats.stopMeasure("Lcom/mopub/common/logging/MoPubLog;->setSdkHandlerLevel(Ljava/util/logging/Level;)V");
        }
    }

    public static void safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f(MoPubView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->destroy()V");
        }
    }

    public static void safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(MoPubView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadAd()V");
            p0.loadAd();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        }
    }

    public static void safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(MoPubView p0, String p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
            p0.setAdUnitId(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(MoPubView p0, boolean p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
            p0.setAutorefreshEnabled(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
        }
    }

    public static void safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(MoPubView p0, MoPubView.BannerAdListener p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
            p0.setBannerAdListener(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
        }
    }

    public static void safedk_MoPubView_setTimeout_1ec21144e3edf2b8b8adc182dc5fc086(MoPubView p0, int p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setTimeout(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setTimeout(I)V");
            p0.setTimeout(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setTimeout(I)V");
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner
    public void loadMediationBanner(Context context, MediationEventBanner.MediationEventBannerListener mediationEventBannerListener, Map<String, String> serverBundle, MediationNetworkInfo mediationNetworkInfo) {
        this.mBannerListener = mediationEventBannerListener;
        if (!mediationInputsAreValid(mediationNetworkInfo)) {
            this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
            return;
        }
        try {
            if (this.mMoPubView == null) {
                this.mMoPubView = MediationFactory.getInstance().createMoPubBanner(context);
            }
            if (Debugger.DEBUG_LEVEL > 1) {
                safedk_MoPubLog_setSdkHandlerLevel_9dd60bcb5e6710d53b0c880928b6ccf4(Level.ALL);
            } else {
                safedk_MoPubLog_setSdkHandlerLevel_9dd60bcb5e6710d53b0c880928b6ccf4(Level.OFF);
            }
            safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(this.mMoPubView, new AdViewListener());
            safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(this.mMoPubView, mediationNetworkInfo.getAdunitid());
            safedk_MoPubView_setTimeout_1ec21144e3edf2b8b8adc182dc5fc086(this.mMoPubView, Values.BANNER_TIMEOUT_DELAY);
            safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(this.mMoPubView, false);
            safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(this.mMoPubView);
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner
    public void onInvalidate() {
        try {
            Views.removeFromParent(this.mMoPubView);
        } catch (Exception e) {
        } catch (NoClassDefFoundError e2) {
        } finally {
            destroy();
        }
    }

    public void destroy() {
        try {
            if (this.mMoPubView != null) {
                safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f(this.mMoPubView);
                this.mMoPubView = null;
            }
        } catch (Exception e) {
        } catch (NoClassDefFoundError e2) {
        }
    }

    private boolean mediationInputsAreValid(MediationNetworkInfo mediationNetworkInfo) {
        if (mediationNetworkInfo == null) {
            return false;
        }
        try {
            return (mediationNetworkInfo.getAdunitid() == null || mediationNetworkInfo.getAdunitid().isEmpty()) ? false : true;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationConfigIssues() {
        Debugger.showLog(new LogMessage(TAG, "Dependencies missing. Check configurations of MoPubMediationBanner", 1, DebugCategory.ERROR));
        this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        onInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationException() {
        Debugger.showLog(new LogMessage(TAG, "Exception happened with Mediation inputs. Check in MoPubMediationBanner", 1, DebugCategory.ERROR));
        this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        onInvalidate();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public class AdViewListener implements MoPubView.BannerAdListener {
        public AdViewListener() {
        }

        @Override // com.mopub.mobileads.MoPubView.BannerAdListener
        public void onBannerLoaded(MoPubView moPubView) {
            Debugger.showLog(new LogMessage(MoPubMediationBanner.TAG, "MoPub banner ad loaded successfully. Showing ad...", 1, DebugCategory.DEBUG));
            if (MoPubMediationBanner.this.mBannerListener != null) {
                MoPubMediationBanner.this.mBannerListener.onReceiveAd(MoPubMediationBanner.this.mMoPubView);
            }
        }

        @Override // com.mopub.mobileads.MoPubView.BannerAdListener
        public void onBannerFailed(MoPubView moPubView, MoPubErrorCode moPubErrorCode) {
            try {
                Debugger.showLog(new LogMessage(MoPubMediationBanner.TAG, "MoPub banner ad failed to load. moPubErrorCode:" + moPubErrorCode, 1, DebugCategory.DEBUG));
                if (MoPubMediationBanner.this.mBannerListener != null) {
                    MoPubMediationBanner.this.mBannerListener.onBannerFailed(ErrorCode.NETWORK_NO_FILL);
                }
                MoPubMediationBanner.this.onInvalidate();
            } catch (Exception e) {
                MoPubMediationBanner.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                MoPubMediationBanner.this.notifyMediationConfigIssues();
            } finally {
                MoPubMediationBanner.this.onInvalidate();
            }
        }

        @Override // com.mopub.mobileads.MoPubView.BannerAdListener
        public void onBannerClicked(MoPubView moPubView) {
            try {
                Debugger.showLog(new LogMessage(MoPubMediationBanner.TAG, "MoPub banner ad clicked.", 1, DebugCategory.DEBUG));
                if (MoPubMediationBanner.this.mBannerListener != null) {
                    MoPubMediationBanner.this.mBannerListener.onBannerClicked();
                }
            } catch (Exception e) {
                MoPubMediationBanner.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                MoPubMediationBanner.this.notifyMediationConfigIssues();
            }
        }

        @Override // com.mopub.mobileads.MoPubView.BannerAdListener
        public void onBannerExpanded(MoPubView moPubView) {
        }

        @Override // com.mopub.mobileads.MoPubView.BannerAdListener
        public void onBannerCollapsed(MoPubView moPubView) {
            MoPubMediationBanner.this.onInvalidate();
        }
    }
}
