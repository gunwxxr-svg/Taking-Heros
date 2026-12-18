package com.smaato.soma.mediation;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.smaato.soma.BaseView;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MediationEventBannerAdapter implements MediationEventBanner.MediationEventBannerListener {
    private static final String TAG = "MediationEventBannerAdapter";
    private BaseView baseView;
    private MediationEventBanner.MediationEventBannerListener mAdDownloaderBannerListener;
    private String mClassName;
    private Context mContext;
    private boolean mInvalidated;
    private MediationEventBanner mMediationEventBanner;
    private MediationNetworkInfo mMediationNetworkInfo;
    private final Handler mHandler = new Handler();
    private final Runnable mTimeout = new Runnable() { // from class: com.smaato.soma.mediation.MediationEventBannerAdapter.1
        @Override // java.lang.Runnable
        public void run() {
            Debugger.showLog(new LogMessage(MediationEventBannerAdapter.TAG, "Third-party network timed out to fill Ad.", 1, DebugCategory.DEBUG));
            MediationEventBannerAdapter.this.onBannerFailed(ErrorCode.NETWORK_TIMEOUT);
            MediationEventBannerAdapter.this.invalidate();
        }
    };

    public MediationEventBanner getMediationEventBanner() {
        return this.mMediationEventBanner;
    }

    public MediationEventBannerAdapter(BaseView mBannerView, String className, MediationNetworkInfo mediationNetworkInfo, MediationEventBanner.MediationEventBannerListener mediationEventBannerListener) {
        this.mAdDownloaderBannerListener = mediationEventBannerListener;
        this.baseView = mBannerView;
        this.mContext = mBannerView.getContext();
        this.mMediationNetworkInfo = mediationNetworkInfo;
        try {
            if (!mediationInputsAreValid(mediationNetworkInfo) || className == null || className.isEmpty()) {
                onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
            } else {
                this.mClassName = className;
                Debugger.showLog(new LogMessage(TAG, "Attempting to invoke custom event: " + className, 1, DebugCategory.DEBUG));
                this.mMediationEventBanner = MediationEventBannerFactory.create(className);
            }
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    public void loadMediationAd() {
        if (isInvalidated() || this.mMediationEventBanner == null || this.mClassName == null || this.mMediationNetworkInfo.getMethodName() == null || this.mMediationNetworkInfo.getMethodName().isEmpty()) {
            onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
            invalidate();
            return;
        }
        if (getTimeoutDelayMilliseconds() > 0) {
            this.mHandler.postDelayed(this.mTimeout, getTimeoutDelayMilliseconds());
        }
        try {
            Map<String, String> localBundle = this.mMediationNetworkInfo.getServerBundle();
            if (localBundle == null) {
                localBundle = new HashMap<>();
            }
            localBundle.put(Values.MEDIATION_WIDTH, String.valueOf(this.mMediationNetworkInfo.getWidth()));
            localBundle.put(Values.MEDIATION_HEIGHT, String.valueOf(this.mMediationNetworkInfo.getHeight()));
            Class<?>[] paramTypes = {Context.class, MediationEventBanner.MediationEventBannerListener.class, Map.class};
            Method setNameMethod = this.mMediationEventBanner.getClass().getMethod(this.mMediationNetworkInfo.getMethodName(), paramTypes);
            setNameMethod.invoke(this.mMediationEventBanner, this.mContext, this, localBundle);
        } catch (RuntimeException e) {
            Debugger.showLog(new LogMessage(TAG, "Loading a custom event banner configuration exception.", 1, DebugCategory.DEBUG));
            onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
            invalidate();
        } catch (Exception e2) {
            Debugger.showLog(new LogMessage(TAG, "Loading a custom event banner threw an exception.", 1, DebugCategory.DEBUG));
            onBannerFailed(ErrorCode.GENERAL_ERROR);
            invalidate();
        }
    }

    void invalidate() {
        try {
            try {
                if (this.mMediationEventBanner != null) {
                    try {
                        this.mMediationEventBanner.onInvalidate();
                    } catch (Exception e) {
                        Debugger.showLog(new LogMessage(TAG, "Invalidating a custom event banner threw an exception", 1, DebugCategory.DEBUG));
                    }
                }
                this.mContext = null;
                this.mMediationEventBanner = null;
                this.mInvalidated = true;
            } catch (RuntimeException e2) {
            }
        } catch (Exception e3) {
        }
    }

    private boolean mediationInputsAreValid(MediationNetworkInfo mediationNetworkInfo) {
        if (mediationNetworkInfo == null || mediationNetworkInfo == null) {
            return false;
        }
        try {
            return mediationNetworkInfo.getServerBundle() != null;
        } catch (Exception e) {
            return false;
        }
    }

    boolean isInvalidated() {
        return this.mInvalidated;
    }

    private void cancelTimeout() {
        this.mHandler.removeCallbacks(this.mTimeout);
    }

    private int getTimeoutDelayMilliseconds() {
        return Values.BANNER_TIMEOUT_DELAY;
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner.MediationEventBannerListener
    public void onReceiveAd(View receivedView) {
        try {
            if (!isInvalidated()) {
                cancelTimeout();
                if (this.baseView != null) {
                    this.mAdDownloaderBannerListener.onReceiveAd(receivedView);
                    Debugger.showLog(new LogMessage(TAG, "onReceiveAd successfully", 1, DebugCategory.DEBUG));
                } else {
                    this.mAdDownloaderBannerListener.onBannerFailed(ErrorCode.NETWORK_NO_FILL);
                }
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "Exception with View parent detachment", 1, DebugCategory.DEBUG));
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner.MediationEventBannerListener
    public void onBannerFailed(ErrorCode errorCode) {
        if (!isInvalidated() && this.baseView != null) {
            if (errorCode == null) {
                errorCode = ErrorCode.NETWORK_NO_FILL;
            }
            cancelTimeout();
            this.mAdDownloaderBannerListener.onBannerFailed(errorCode);
            invalidate();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner.MediationEventBannerListener
    public void onBannerExpanded() {
        if (!isInvalidated() && this.baseView != null && this.mAdDownloaderBannerListener != null) {
            this.mAdDownloaderBannerListener.onBannerCollapsed();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner.MediationEventBannerListener
    public void onBannerCollapsed() {
        if (!isInvalidated()) {
            if (this.baseView != null && this.mAdDownloaderBannerListener != null) {
                this.mAdDownloaderBannerListener.onBannerCollapsed();
            }
            invalidate();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner.MediationEventBannerListener
    public void onBannerClicked() {
        if (!isInvalidated() && this.baseView != null && this.mAdDownloaderBannerListener != null) {
            this.mAdDownloaderBannerListener.onBannerClicked();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner.MediationEventBannerListener
    public void onLeaveApplication() {
        this.mAdDownloaderBannerListener.onLeaveApplication();
        invalidate();
    }

    private void notifyMediationConfigIssues() {
        Debugger.showLog(new LogMessage(TAG, "Dependencies missing. Check configurations of you Custom Adapter Config.", 1, DebugCategory.ERROR));
        this.mAdDownloaderBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        invalidate();
    }

    private void notifyMediationException() {
        Debugger.showLog(new LogMessage(TAG, "Exception happened with Mediation inputs. Check you Custom Adapter Config.", 1, DebugCategory.ERROR));
        this.mAdDownloaderBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        invalidate();
    }
}
