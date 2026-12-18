package com.smaato.soma.mediation;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.millennialmedia.AppInfo;
import com.millennialmedia.InterstitialAd;
import com.millennialmedia.MMLog;
import com.millennialmedia.MMSDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MillennialMediationInterstitial extends MediationEventInterstitial {
    private static String TAG;
    private Context mContext;
    private Handler mHandler;
    private MediationEventInterstitial.MediationEventInterstitialListener mInterstitialListener;
    private InterstitialAd mMillennialInterstitial;
    private Runnable mTimeout;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/MillennialMediationInterstitial;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/MillennialMediationInterstitial;-><clinit>()V");
            safedk_MillennialMediationInterstitial_clinit_ab218748f3d8f7a712bcf19715311926();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/MillennialMediationInterstitial;-><clinit>()V");
        }
    }

    static void safedk_MillennialMediationInterstitial_clinit_ab218748f3d8f7a712bcf19715311926() {
        TAG = "MillennialMediationInterstitial";
    }

    @Override // com.smaato.soma.mediation.MediationEventInterstitial
    public void loadMediationInterstitial(Context context, MediationEventInterstitial.MediationEventInterstitialListener mediationEventInterstitialListener, Map<String, String> localExtras, MediationNetworkInfo mediationNetworkInfo) {
        String adunitid;
        String[] placementIDS = null;
        try {
            this.mInterstitialListener = mediationEventInterstitialListener;
            this.mContext = context;
            if (!mediationInputsAreValid(mediationNetworkInfo)) {
                this.mInterstitialListener.onInterstitialFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
                return;
            }
            if (!MMSDK.isInitialized() && !MMSDK.isInitialized()) {
                if (context instanceof Activity) {
                    MMSDK.initialize((Activity) context);
                } else {
                    Debugger.showLog(new LogMessage(TAG, "\"MMSDK.initialize must be explicitly called when loading a banner without providing an Activity.\" " + TAG, 1, DebugCategory.ERROR));
                    notifyMediationConfigIssues();
                }
            }
            if (Debugger.DEBUG_LEVEL > 1) {
                MMLog.setLogLevel(1);
            } else {
                MMLog.setLogLevel(5);
            }
            AppInfo appInfo = new AppInfo().setMediator(Values.MEDIATION_AGENT);
            if (mediationNetworkInfo.getAdunitid() != null && (placementIDS = mediationNetworkInfo.getAdunitid().trim().split("\\s*;\\s*")) != null && placementIDS.length > 1) {
                appInfo.setSiteId(placementIDS[1]);
            }
            MMSDK.setAppInfo(appInfo);
            if (placementIDS != null && placementIDS.length > 0 && placementIDS[0] != null) {
                adunitid = placementIDS[0];
            } else {
                adunitid = mediationNetworkInfo.getAdunitid();
            }
            this.mMillennialInterstitial = MediationFactory.getInstance().createMillennialInterstitial(adunitid);
            this.mMillennialInterstitial.setListener(new MillennialInterstitialRequestListener());
            this.mHandler = new Handler(Looper.getMainLooper());
            this.mTimeout = new Runnable() { // from class: com.smaato.soma.mediation.MillennialMediationInterstitial.1
                @Override // java.lang.Runnable
                public void run() {
                    Debugger.showLog(new LogMessage(MillennialMediationInterstitial.TAG, MillennialMediationInterstitial.TAG + "timed out to fill Ad.", 1, DebugCategory.DEBUG));
                    MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialFailed(ErrorCode.NETWORK_NO_FILL);
                    MillennialMediationInterstitial.this.onInvalidate();
                }
            };
            this.mHandler.postDelayed(this.mTimeout, 9000L);
            this.mMillennialInterstitial.load(context, (InterstitialAd.InterstitialAdMetadata) null);
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimeout() {
        this.mHandler.removeCallbacksAndMessages(null);
        Debugger.showLog(new LogMessage(TAG, " cancel Timeout called in" + TAG, 1, DebugCategory.DEBUG));
    }

    @Override // com.smaato.soma.mediation.MediationEventInterstitial
    public void showInterstitial() {
        try {
            if (this.mMillennialInterstitial.isReady() && this.mContext != null) {
                this.mMillennialInterstitial.show(this.mContext);
            } else {
                Debugger.showLog(new LogMessage(TAG, "Tried to show a Millennial interstitial ad even before it finished loading.", 1, DebugCategory.DEBUG));
            }
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventInterstitial
    public void onInvalidate() {
        try {
            if (this.mMillennialInterstitial != null) {
                this.mMillennialInterstitial.setListener((InterstitialAd.InterstitialListener) null);
                this.mMillennialInterstitial = null;
            }
            if (this.mHandler != null && this.mTimeout != null) {
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler = null;
                this.mTimeout = null;
            }
        } catch (Exception e) {
        }
    }

    private boolean mediationInputsAreValid(MediationNetworkInfo mediationNetworkInfo) {
        if (mediationNetworkInfo == null) {
            return false;
        }
        try {
            return (mediationNetworkInfo.getAdunitid() == null || mediationNetworkInfo.getAdunitid().isEmpty()) ? false : true;
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "MMSDK inputs are inValid", 1, DebugCategory.DEBUG));
            return false;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class MillennialInterstitialRequestListener implements InterstitialAd.InterstitialListener {
        MillennialInterstitialRequestListener() {
        }

        public void onLoaded(InterstitialAd interstitialAd) {
            try {
                MillennialMediationInterstitial.this.cancelTimeout();
                if (MillennialMediationInterstitial.this.mInterstitialListener != null) {
                    MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialLoaded();
                }
                Debugger.showLog(new LogMessage(MillennialMediationInterstitial.TAG, "Millennial interstitial ad loaded successfully.", 1, DebugCategory.DEBUG));
            } catch (Exception e) {
                MillennialMediationInterstitial.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                MillennialMediationInterstitial.this.notifyMediationConfigIssues();
            }
        }

        public void onLoadFailed(InterstitialAd interstitialAd, InterstitialAd.InterstitialErrorStatus interstitialErrorStatus) {
            try {
                Debugger.showLog(new LogMessage(MillennialMediationInterstitial.TAG, "Millennial interstitial ad failed to load.", 1, DebugCategory.DEBUG));
                if (MillennialMediationInterstitial.this.mInterstitialListener != null) {
                    MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialFailed(ErrorCode.NETWORK_NO_FILL);
                }
                MillennialMediationInterstitial.this.onInvalidate();
            } catch (Exception e) {
                MillennialMediationInterstitial.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                MillennialMediationInterstitial.this.notifyMediationConfigIssues();
            }
        }

        public void onShown(InterstitialAd interstitialAd) {
            if (MillennialMediationInterstitial.this.mInterstitialListener != null) {
                MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialShown();
            }
        }

        public void onShowFailed(InterstitialAd interstitialAd, InterstitialAd.InterstitialErrorStatus interstitialErrorStatus) {
            Debugger.showLog(new LogMessage(MillennialMediationInterstitial.TAG, "Millennial interstitial request completed, but no ad was available.", 1, DebugCategory.DEBUG));
            if (MillennialMediationInterstitial.this.mInterstitialListener != null) {
                MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialFailed(ErrorCode.NETWORK_NO_FILL);
            }
            MillennialMediationInterstitial.this.onInvalidate();
        }

        public void onClosed(InterstitialAd interstitialAd) {
            MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialDismissed();
            MillennialMediationInterstitial.this.onInvalidate();
        }

        public void onClicked(InterstitialAd interstitialAd) {
            Debugger.showLog(new LogMessage(MillennialMediationInterstitial.TAG, "Millennial interstitial clicked.", 1, DebugCategory.DEBUG));
            if (MillennialMediationInterstitial.this.mInterstitialListener != null) {
                MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialClicked();
            }
        }

        public void onAdLeftApplication(InterstitialAd interstitialAd) {
        }

        public void onExpired(InterstitialAd interstitialAd) {
            Debugger.showLog(new LogMessage(MillennialMediationInterstitial.TAG, "Millennial interstitial ad expired.", 1, DebugCategory.DEBUG));
            if (MillennialMediationInterstitial.this.mInterstitialListener != null) {
                MillennialMediationInterstitial.this.mInterstitialListener.onInterstitialFailed(ErrorCode.NETWORK_NO_FILL);
            }
            MillennialMediationInterstitial.this.onInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationConfigIssues() {
        Debugger.showLog(new LogMessage(TAG, "NoClassDefFoundError happened with MMedia Mediation. Check configurations for " + TAG, 1, DebugCategory.ERROR));
        if (this.mInterstitialListener != null) {
            this.mInterstitialListener.onInterstitialFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        }
        onInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationException() {
        Debugger.showLog(new LogMessage(TAG, "Exception happened with Mediation inputs. Check in " + TAG, 1, DebugCategory.ERROR));
        if (this.mInterstitialListener != null) {
            this.mInterstitialListener.onInterstitialFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        }
        onInvalidate();
    }
}
