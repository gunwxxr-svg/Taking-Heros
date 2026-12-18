package com.smaato.soma.mediation;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import com.millennialmedia.AppInfo;
import com.millennialmedia.InlineAd;
import com.millennialmedia.MMLog;
import com.millennialmedia.MMSDK;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.tonyodev.fetch.FetchService;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MillennialMediationBanner extends MediationEventBanner {
    private static final String TAG = "MMediaBanner";
    private LinearLayout linearLayout;
    private MediationEventBanner.MediationEventBannerListener mBannerListener;
    private Handler mHandler;
    private InlineAd mMillennialAdView;
    private Runnable mTimeout;

    @Override // com.smaato.soma.mediation.MediationEventBanner
    public void loadMediationBanner(Context context, MediationEventBanner.MediationEventBannerListener mediationEventBannerListener, Map<String, String> serverBundle, MediationNetworkInfo mediationNetworkInfo) {
        String adunitid;
        this.mBannerListener = mediationEventBannerListener;
        this.mMillennialAdView = null;
        String[] placementIDS = null;
        if (!mediationInputsAreValid(mediationNetworkInfo)) {
            this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
            return;
        }
        try {
            try {
                if (!MMSDK.isInitialized() && !MMSDK.isInitialized()) {
                    if (context instanceof Activity) {
                        try {
                            MMSDK.initialize((Activity) context);
                        } catch (Exception e) {
                        }
                    } else {
                        Debugger.showLog(new LogMessage(TAG, "\"MMSDK.initialize must be explicitly called with Activity.\" MMediaBanner", 1, DebugCategory.ERROR));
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
                this.linearLayout = new LinearLayout(context);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 1;
                if (placementIDS != null && placementIDS.length > 0 && placementIDS[0] != null) {
                    adunitid = placementIDS[0];
                } else {
                    adunitid = mediationNetworkInfo.getAdunitid();
                }
                this.mMillennialAdView = MediationFactory.getInstance().createMillennialBanner(adunitid, this.linearLayout);
                this.mMillennialAdView.setListener(new MillennialBannerRequestListener());
                int wt = FetchService.ACTION_LOGGING;
                int ht = 50;
                if (mediationNetworkInfo.getWidth() > 0 && mediationNetworkInfo.getHeight() > 0) {
                    wt = mediationNetworkInfo.getWidth();
                    ht = mediationNetworkInfo.getHeight();
                }
                InlineAd.InlineAdMetadata inlineAdMetadata = new InlineAd.InlineAdMetadata().setAdSize(new InlineAd.AdSize(wt, ht));
                this.mHandler = new Handler(Looper.getMainLooper());
                this.mTimeout = new Runnable() { // from class: com.smaato.soma.mediation.MillennialMediationBanner.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Debugger.showLog(new LogMessage(MillennialMediationBanner.TAG, "MMediaBannertimed out to fill Ad.", 1, DebugCategory.DEBUG));
                        if (MillennialMediationBanner.this.mBannerListener != null) {
                            MillennialMediationBanner.this.mBannerListener.onBannerFailed(ErrorCode.NETWORK_NO_FILL);
                        }
                        MillennialMediationBanner.this.onInvalidate();
                    }
                };
                this.mHandler.postDelayed(this.mTimeout, 7500L);
                this.mMillennialAdView.request(inlineAdMetadata);
            } catch (NoClassDefFoundError e2) {
                notifyMediationConfigIssues();
            }
        } catch (Exception e3) {
            notifyMediationException();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner
    public void onInvalidate() {
        try {
            this.mMillennialAdView = null;
            if (this.mHandler != null && this.mTimeout != null) {
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler = null;
                this.mTimeout = null;
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "Exception in invalidating MMSDKMMediaBanner", 1, DebugCategory.ERROR));
        } catch (NoClassDefFoundError e2) {
            Debugger.showLog(new LogMessage(TAG, "NoClassDefFoundError in invalidating MMSDKMMediaBanner", 1, DebugCategory.ERROR));
        }
    }

    public boolean mediationInputsAreValid(MediationNetworkInfo mediationNetworkInfo) {
        if (mediationNetworkInfo == null) {
            return false;
        }
        try {
            return (mediationNetworkInfo.getAdunitid() == null || mediationNetworkInfo.getAdunitid().isEmpty()) ? false : true;
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "Mediation inputs are invalidMMediaBanner", 1, DebugCategory.DEBUG));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimeout() {
        if (this.mHandler != null && this.mTimeout != null) {
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
            this.mTimeout = null;
        }
        Debugger.showLog(new LogMessage(TAG, " cancelTimeout called inMMediaBanner", 1, DebugCategory.DEBUG));
    }

    /* JADX INFO: loaded from: classes.dex */
    class MillennialBannerRequestListener implements InlineAd.InlineListener {
        MillennialBannerRequestListener() {
        }

        public void onRequestSucceeded(InlineAd inlineAd) {
            try {
                Debugger.showLog(new LogMessage(MillennialMediationBanner.TAG, "MM banner ad loaded successfully", 1, DebugCategory.DEBUG));
                MillennialMediationBanner.this.cancelTimeout();
                if (MillennialMediationBanner.this.linearLayout != null) {
                    MillennialMediationBanner.this.mBannerListener.onReceiveAd(MillennialMediationBanner.this.linearLayout);
                }
            } catch (Exception e) {
                MillennialMediationBanner.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                MillennialMediationBanner.this.notifyMediationConfigIssues();
            }
        }

        public void onRequestFailed(InlineAd inlineAd, InlineAd.InlineErrorStatus inlineErrorStatus) {
            Debugger.showLog(new LogMessage(MillennialMediationBanner.TAG, "MM banner ad failed to load", 1, DebugCategory.DEBUG));
            if (MillennialMediationBanner.this.mBannerListener != null) {
                MillennialMediationBanner.this.mBannerListener.onBannerFailed(ErrorCode.NETWORK_NO_FILL);
            }
            MillennialMediationBanner.this.onInvalidate();
        }

        public void onClicked(InlineAd inlineAd) {
            Debugger.showLog(new LogMessage(MillennialMediationBanner.TAG, "Millennial banner clicked.", 1, DebugCategory.DEBUG));
            if (MillennialMediationBanner.this.mBannerListener != null) {
                MillennialMediationBanner.this.mBannerListener.onBannerClicked();
            }
        }

        public void onResize(InlineAd inlineAd, int i, int i1) {
        }

        public void onResized(InlineAd inlineAd, int i, int i1, boolean b) {
        }

        public void onExpanded(InlineAd inlineAd) {
            if (MillennialMediationBanner.this.mBannerListener != null) {
                MillennialMediationBanner.this.mBannerListener.onBannerExpanded();
            }
        }

        public void onCollapsed(InlineAd inlineAd) {
            if (MillennialMediationBanner.this.mBannerListener != null) {
                MillennialMediationBanner.this.mBannerListener.onBannerCollapsed();
            }
        }

        public void onAdLeftApplication(InlineAd inlineAd) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationConfigIssues() {
        Debugger.showLog(new LogMessage(TAG, "MillennialMedia dependecies missing. Check configurations of MMediaBanner", 1, DebugCategory.ERROR));
        if (this.mBannerListener != null) {
            this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        }
        onInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationException() {
        Debugger.showLog(new LogMessage(TAG, "Exception happened with Mediation inputs. Check in MMediaBanner", 1, DebugCategory.ERROR));
        if (this.mBannerListener != null) {
            this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        }
        onInvalidate();
    }
}
