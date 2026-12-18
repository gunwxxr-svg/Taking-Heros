package com.hyprmx.android.sdk.activity;

import android.content.Context;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.CacheManager;
import com.hyprmx.android.sdk.HyprMXOfferHolder;
import com.hyprmx.android.sdk.MraidPreloadManager;
import com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar;
import com.hyprmx.android.sdk.utility.MraidJSInterface;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DependencyHolder {
    private static DependencyHolder d;
    ApiHelper a;
    CacheManager b;
    HyprMXWebViewWithClosableNavBar c;
    private HyprMXOfferHolder e;
    private OfferViewerHandler f;
    private HyprMXWebView g;
    private OfferJSInterface h;
    private MraidJSInterface i;
    private MraidPreloadManager j;
    private HyprMXWebViewClient k;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/DependencyHolder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/DependencyHolder;-><clinit>()V");
            safedk_DependencyHolder_clinit_a699610ea1590db85589cf3bb8ce1029();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/DependencyHolder;-><clinit>()V");
        }
    }

    static void safedk_DependencyHolder_clinit_a699610ea1590db85589cf3bb8ce1029() {
        d = new DependencyHolder();
    }

    public static DependencyHolder getInstance() {
        return d;
    }

    public HyprMXOfferHolder getHyprMXOfferHolder() {
        return this.e;
    }

    public void setHyprMXOfferHolder(HyprMXOfferHolder hyprMXOfferHolder) {
        this.e = hyprMXOfferHolder;
    }

    public void setWebViewClient(HyprMXWebViewClient webViewClient) {
        this.k = webViewClient;
    }

    public void setMraidPreloadManager(MraidPreloadManager mraidPreloadManager) {
        this.j = mraidPreloadManager;
    }

    public void setApiHelper(ApiHelper apiHelper) {
        this.a = apiHelper;
    }

    public void setCacheManager(CacheManager cacheManager) {
        this.b = cacheManager;
    }

    public void setOfferJSInterface(OfferJSInterface offerJSInterface) {
        this.h = offerJSInterface;
    }

    public OfferJSInterface getOfferJSInterface() {
        if (this.h == null) {
            this.h = new OfferJSInterface();
        }
        return this.h;
    }

    public MraidJSInterface getMraidJSInterface() {
        if (this.i == null) {
            this.i = new MraidJSInterface();
        }
        return this.i;
    }

    public HyprMXWebView getWebView(Context context) {
        if (this.g == null) {
            this.g = new HyprMXWebView(context);
        }
        return this.g;
    }

    public MraidPreloadManager getMraidPreloadManager() {
        return this.j;
    }

    public OfferViewerHandler getHandler() {
        if (this.f == null) {
            this.f = new OfferViewerHandler();
        }
        return this.f;
    }

    final HyprMXWebViewClient a() {
        if (this.k == null) {
            this.k = new HyprMXWebViewClient();
        }
        return this.k;
    }

    public void setHandler(OfferViewerHandler handler) {
        this.f = handler;
    }

    public void resetInstanceFields() {
        this.g = null;
        this.h = null;
        if (this.i != null) {
            this.i.setOnMraidEventListener(null);
        }
        this.k = null;
        this.c = null;
    }
}
