package com.outfit7.ads.s2s.javascript;

import android.content.Context;
import android.os.Handler;
import android.webkit.JavascriptInterface;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.s2s.S2SAdapterEventCallback;
import com.outfit7.ads.s2s.javascript.interfaces.S2SBannerJSBridge;
import com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes.dex */
public class S2SBannerJSBridgeImpl extends S2SBaseJSBridgeImpl implements S2SBannerJSBridge {
    public S2SBannerJSBridgeImpl(S2SBaseAdapterJSInfoProvider adapterInfoProvider, S2SAdapterEventCallback adapterEventCallback, Handler uiHandler, BaseConfig config, Context context, DeviceSizeProvider deviceSizeProvider) {
        super(adapterInfoProvider, adapterEventCallback, uiHandler, config, context, deviceSizeProvider);
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl, com.outfit7.ads.s2s.javascript.interfaces.S2SBannerJSBridge
    @JavascriptInterface
    public int adWidth() {
        int width = getWidth();
        return width > 0 ? width : FetchService.ACTION_LOGGING;
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl, com.outfit7.ads.s2s.javascript.interfaces.S2SBannerJSBridge
    @JavascriptInterface
    public int adHeight() {
        int height = getHeight();
        if (height > 0) {
            return height;
        }
        return 50;
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public int screenWidth() {
        return this.deviceSizeProvider.getScreenWidth();
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public int screenHeight() {
        return this.deviceSizeProvider.getScreenHeight();
    }

    @Override // com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl
    @JavascriptInterface
    public void fail() {
        this.adapterEventCallback.adLoadFailed("Ad failed.", O7LoadStatus.OTHER);
    }
}
