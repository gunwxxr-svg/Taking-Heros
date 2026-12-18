package com.outfit7.ads.s2s.javascript;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.s2s.S2SAdapterEventCallback;
import com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageAdapterJSInfoProvider;
import com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge;
import com.outfit7.ads.s2s.presenters.interfaces.VASTPresenter;
import com.outfit7.ads.s2s.presenters.vast.Communication;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class S2SFullpageJSBridgeImpl extends S2SBaseJSBridgeImpl implements S2SFullpageJSBridge {
    private static final String TAG = Logger.createTag(S2SFullpageJSBridgeImpl.class);
    private S2SFullpageAdapterJSInfoProvider adapterJSInfoProvider;
    private VASTPresenter currentVASTPresenter;
    private String[] endCardClickTrackers;
    private String[] endCardImpressionTrackers;
    private boolean failed;
    private boolean isRewarded;
    private boolean isVast;

    public S2SFullpageJSBridgeImpl(S2SFullpageAdapterJSInfoProvider adapterJSInfoProvider, S2SAdapterEventCallback adapterEventCallback, Handler uiHandler, BaseConfig config, Context context, DeviceSizeProvider deviceSizeProvider, boolean isRewarded) {
        super(adapterJSInfoProvider, adapterEventCallback, uiHandler, config, context, deviceSizeProvider);
        this.adapterJSInfoProvider = adapterJSInfoProvider;
        this.isRewarded = isRewarded;
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public void fail() {
        this.failed = true;
        this.adapterEventCallback.adLoadFailed("String JS fail", O7LoadStatus.OTHER);
    }

    private void cleanUp() {
        if (this.currentVASTPresenter != null) {
            Communication.removeInstanceMapping("" + this.currentVASTPresenter.hashCode());
        }
        unpinJSInterface(this);
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    protected void destroy() {
        cleanUp();
    }

    @JavascriptInterface
    public String loadFromResource(String id, String packageName) {
        return getResourceAsString(this.context.getResources().getIdentifier(id, null, packageName));
    }

    private String getResourceAsString(int resource) {
        StringBuilder sb = new StringBuilder();
        BufferedReader br = new BufferedReader(new InputStreamReader(this.context.getResources().openRawResource(resource)));
        while (true) {
            try {
                try {
                    String line = br.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        try {
                            break;
                        } catch (IOException e) {
                            Logger.debug(TAG, "", (Throwable) e);
                        }
                    }
                } catch (IOException e2) {
                    Logger.debug(TAG, "", (Throwable) e2);
                    try {
                        br.close();
                    } catch (IOException e3) {
                        Logger.debug(TAG, "", (Throwable) e3);
                    }
                }
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (IOException e4) {
                    Logger.debug(TAG, "", (Throwable) e4);
                }
                throw th;
            }
        }
        br.close();
        return sb.toString();
    }

    @JavascriptInterface
    public String decodeBase64(String encoded) throws UnsupportedEncodingException {
        return new String(Base64.decode(encoded, 0), "UTF-8");
    }

    @JavascriptInterface
    public void issueReward() {
    }

    @JavascriptInterface
    public void enableCloseButton() {
        this.currentVASTPresenter.getVASTCommunicationInterface().enableCloseButton();
    }

    @JavascriptInterface
    public void enableReplayButton() {
        this.currentVASTPresenter.getVASTCommunicationInterface().enableReplayButton();
    }

    @JavascriptInterface
    public void disableReplayButton() {
        this.currentVASTPresenter.getVASTCommunicationInterface().disableReplayButton();
    }

    @JavascriptInterface
    public void enableClick() {
        this.currentVASTPresenter.getVASTCommunicationInterface().enableClick();
    }

    @JavascriptInterface
    public String getO7Url() {
        Activity activity = this.adapterJSInfoProvider.getWeakReferenceActivity();
        if (activity == null) {
            return null;
        }
        String url = FunNetworks.getGridUrl(0L, 0L, FunNetworks.getBaseUrl(this.context), activity, false, false, null);
        Logger.debug(TAG, "getO7Url: %s", (Object) url);
        return url;
    }

    @JavascriptInterface
    public void enableMuteButton() {
        this.currentVASTPresenter.getVASTCommunicationInterface().enableMuteButton();
    }

    @JavascriptInterface
    public void disableMuteButton() {
        this.currentVASTPresenter.getVASTCommunicationInterface().disableMuteButton();
    }

    @JavascriptInterface
    public void showCloseButtonDelayedSeconds(int secondDelay) {
        this.adapterJSInfoProvider.setCloseButtonDelayedSeconds(secondDelay);
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge
    public void isVast(boolean isVast) {
        this.isVast = isVast;
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public void finish() {
        super.finish();
        if (!this.failed && this.isVast) {
            this.adapterEventCallback.adClosed(this.failed);
        }
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl, com.outfit7.ads.s2s.javascript.interfaces.S2SBannerJSBridge
    @JavascriptInterface
    public int adWidth() {
        throw new RuntimeException("adWidth() not supported on clips and interstitials.");
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl, com.outfit7.ads.s2s.javascript.interfaces.S2SBannerJSBridge
    @JavascriptInterface
    public int adHeight() {
        throw new RuntimeException("adHeight() not supported on clips and interstitials.");
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public int screenWidth() {
        return this.deviceSizeProvider.getScreenWidthLP();
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public int screenHeight() {
        return this.deviceSizeProvider.getScreenHeightLP();
    }

    @JavascriptInterface
    public void setCloseUponCompletion(boolean close) {
        this.adapterJSInfoProvider.setCloseUponCompletion(close);
    }

    @JavascriptInterface
    public void close() {
        this.currentVASTPresenter.getVASTCommunicationInterface().close();
    }

    @JavascriptInterface
    public boolean isRewarded() {
        return this.isRewarded;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge
    public String[] getEndcardClickTrackers() {
        return this.endCardClickTrackers;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge
    public String[] getEndcardImpressionTrackers() {
        return this.endCardImpressionTrackers;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge
    public void exec(final String javascript) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SFullpageJSBridgeImpl.1
            @Override // java.lang.Runnable
            public void run() {
                S2SFullpageJSBridgeImpl.this.webView.loadUrl("javascript:" + javascript);
            }
        });
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge
    public void setCurrentVASTPresenter(VASTPresenter currentVASTPresenter) {
        this.currentVASTPresenter = currentVASTPresenter;
    }

    @JavascriptInterface
    public void setVideoType(int type) {
    }

    @JavascriptInterface
    public void showEndCard(String endCard, String endCardWidth, String endCardHeight) {
        Logger.debug(TAG, "showEndCard");
        setWidth(Integer.parseInt(endCardWidth));
        setHeight(Integer.parseInt(endCardHeight));
        this.adapterJSInfoProvider.showEndCard(endCard);
    }

    @JavascriptInterface
    public void setEndCardClickTrackers(String[] trackers) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "setEndCardClickTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
        }
        this.endCardClickTrackers = trackers;
    }

    @JavascriptInterface
    public void setEndCardImpressionTrackers(String[] trackers) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "setEndCardImpressionTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
        }
        this.endCardImpressionTrackers = trackers;
    }
}
