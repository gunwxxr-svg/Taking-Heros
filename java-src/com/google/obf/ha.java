package com.google.obf;

import android.content.Context;
import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ha extends WebView {
    public ha(final Context context, final hk hkVar, CompanionData companionData, final List<CompanionAdSlot.ClickListener> list) {
        super(context);
        getSettings().setSupportMultipleWindows(true);
        setWebChromeClient(new WebChromeClient(this) { // from class: com.google.obf.ha.1
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
                webViewTransport.setWebView(new WebView(context));
                webViewTransport.getWebView().setWebViewClient(new WebViewClient() { // from class: com.google.obf.ha.1.1
                    public static void safedk_CompanionAdSlot$ClickListener_onCompanionAdClick_8c545a9096b371bcd404458cb414906b(CompanionAdSlot.ClickListener p0) {
                        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot$ClickListener;->onCompanionAdClick()V");
                        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot$ClickListener;->onCompanionAdClick()V");
                            p0.onCompanionAdClick();
                            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot$ClickListener;->onCompanionAdClick()V");
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                        hkVar.d(str);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            safedk_CompanionAdSlot$ClickListener_onCompanionAdClick_8c545a9096b371bcd404458cb414906b((CompanionAdSlot.ClickListener) it.next());
                        }
                        return true;
                    }
                });
                message.sendToTarget();
                return true;
            }
        });
        if (safedk_CompanionData_type_64830f5de06dc64895d717bae49d6d1e(companionData) == safedk_getSField_CompanionData$a_Html_06fd1c3e5696d8b7acab784a1a7ce57b()) {
            loadData(safedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b(companionData), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
        } else if (safedk_CompanionData_type_64830f5de06dc64895d717bae49d6d1e(companionData) == safedk_getSField_CompanionData$a_IFrame_cbb76b190d09f545c3335fd0c79555db()) {
            loadUrl(safedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b(companionData));
        } else {
            String strValueOf = String.valueOf(safedk_CompanionData_type_64830f5de06dc64895d717bae49d6d1e(companionData));
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 51).append("Companion type ").append(strValueOf).append(" is not valid for a CompanionWebView").toString());
        }
    }

    public static String safedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b(CompanionData p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->src()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->src()Ljava/lang/String;");
        String strSrc = p0.src();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->src()Ljava/lang/String;");
        return strSrc;
    }

    public static CompanionData.a safedk_CompanionData_type_64830f5de06dc64895d717bae49d6d1e(CompanionData p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->type()Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->type()Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        CompanionData.a aVarType = p0.type();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->type()Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        return aVarType;
    }

    public static CompanionData.a safedk_getSField_CompanionData$a_Html_06fd1c3e5696d8b7acab784a1a7ce57b() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Html:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Html:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        CompanionData.a aVar = CompanionData.a.Html;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Html:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        return aVar;
    }

    public static CompanionData.a safedk_getSField_CompanionData$a_IFrame_cbb76b190d09f545c3335fd0c79555db() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->IFrame:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->IFrame:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        CompanionData.a aVar = CompanionData.a.IFrame;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->IFrame:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        return aVar;
    }
}
