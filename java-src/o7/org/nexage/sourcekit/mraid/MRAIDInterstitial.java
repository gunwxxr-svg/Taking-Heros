package o7.org.nexage.sourcekit.mraid;

import android.content.Context;
import android.widget.LinearLayout;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDLog;

/* JADX INFO: loaded from: classes3.dex */
public class MRAIDInterstitial implements MRAIDViewListener {
    private static final String TAG = Logger.createTag(MRAIDInterstitial.class);
    private static final String TAG_LISTENER = "MRAIDInterstitial-MRAIDViewListener";
    private boolean isReady;
    private MRAIDInterstitialListener listener;
    private MRAIDView mraidView;

    public MRAIDInterstitial(Context context, String baseUrl, String data, String[] supportedNativeFeatures, MRAIDInterstitialListener listener, MRAIDNativeFeatureListener nativeFeatureListener, Object jsInterface, boolean isInDebugMode) {
        this(context, baseUrl, data, supportedNativeFeatures, listener, nativeFeatureListener, jsInterface, 0, false, isInDebugMode);
    }

    public MRAIDInterstitial(Context context, String baseUrl, String data, String[] supportedNativeFeatures, MRAIDInterstitialListener listener, MRAIDNativeFeatureListener nativeFeatureListener, Object jsInterface, int showInterstitialCloseDelayed, boolean isRewardedInterstitial, boolean isInDebugMode) {
        this.listener = listener;
        this.mraidView = new MRAIDView(context, baseUrl, data, supportedNativeFeatures, this, nativeFeatureListener, true, jsInterface, showInterstitialCloseDelayed, isRewardedInterstitial, isInDebugMode);
    }

    public void show() {
        if (!this.isReady) {
            MRAIDLog.w(TAG, "interstitial is not ready to show");
        } else {
            this.mraidView.showAsInterstitial();
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewLoaded(MRAIDView mraidView, String url) {
        Logger.debug(TAG_LISTENER, "mraidViewLoaded");
        this.isReady = true;
        if (this.listener != null) {
            this.listener.mraidInterstitialLoaded(this, url);
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewExpand(MRAIDView mraidView) {
        Logger.debug(TAG_LISTENER, "mraidViewExpand");
        if (this.listener != null) {
            this.listener.mraidInterstitialShow(this);
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewClose(MRAIDView mraidView) {
        Logger.debug(TAG_LISTENER, "mraidViewClose");
        this.isReady = false;
        if (!mraidView.delayedClosingEnabled()) {
            mraidView.destroy();
        }
        if (this.listener != null) {
            this.listener.mraidInterstitialHide(this);
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public boolean mraidViewResize(MRAIDView mraidView, int width, int height, int offsetX, int offsetY) {
        return false;
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void loadCancelled() {
        if (this.listener != null) {
            this.listener.loadCancelled();
        }
    }

    public void hide() {
        if (!this.isReady) {
            MRAIDLog.w(TAG, "interstitial is not ready to show");
        } else if (this.mraidView != null) {
            this.mraidView.close();
        }
    }

    public void setWidth(int w) {
        this.mraidView.setWidth(w);
    }

    public void setHeight(int h) {
        this.mraidView.setHeight(h);
    }

    public void setupDlg() {
        this.mraidView.setupDlg();
    }

    public void cancelLoad() {
        if (this.mraidView != null) {
            this.mraidView.cancelLoad();
        }
    }

    public boolean canShow() {
        return this.mraidView.canShow();
    }

    public void setBarCodeLayout(LinearLayout barCodeLayout) {
        this.mraidView.setBarCodeLayout(barCodeLayout);
    }

    public void execJS(String js) {
        this.mraidView.injectJavaScript(js);
    }

    public void expire() {
        if (this.mraidView != null) {
            this.mraidView.destroy();
        }
    }

    public void setRootColour(int rootColour) {
        this.mraidView.setRootColour(rootColour);
    }

    public String getUserAgent() {
        return this.mraidView.getUserAgent();
    }

    public void enableDelayedClosing() {
        if (this.mraidView != null) {
            this.mraidView.enableDelayedClosing();
        }
    }

    public void runDelayedClosingRoutine() {
        if (this.mraidView != null) {
            this.mraidView.runDelayedClosingRoutine();
            Util.postOnMainThread(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDInterstitial.1
                @Override // java.lang.Runnable
                public void run() {
                    MRAIDInterstitial.this.mraidView.destroy();
                    MRAIDInterstitial.this.mraidView = null;
                }
            });
        }
    }
}
