package com.inmobi.rendering;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.chartboost.sdk.CBLocation;
import com.google.android.gms.plus.PlusShare;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.ad;
import com.inmobi.ads.ag;
import com.inmobi.ads.bn;
import com.inmobi.ads.cache.AssetStore;
import com.inmobi.commons.core.configs.h;
import com.inmobi.commons.core.network.d;
import com.inmobi.commons.core.utilities.f;
import com.inmobi.rendering.mraid.MediaRenderView;
import com.inmobi.rendering.mraid.MraidMediaProcessor;
import com.inmobi.rendering.mraid.MraidMediaProcessor.a;
import com.inmobi.rendering.mraid.g;
import com.inmobi.rendering.mraid.i;
import com.inmobi.signals.o;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mopub.common.Constants;
import com.my.target.ab;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TJAdUnitConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeature;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JavaScriptBridge.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    static final String[] a = null;
    private static final String b = null;
    private RenderView c;
    private AdContainer.RenderingProperties d;
    private g e;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/c;-><clinit>()V");
            safedk_c_clinit_39cd07f2f9c2b312ead30577921751db();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/c;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public static Intent safedk_PlusShare$Builder_getIntent_f85591cf03372ebb4b15df47bb89a75b(PlusShare.Builder p0) {
        Logger.d("GooglePlus|SafeDK: Call> Lcom/google/android/gms/plus/PlusShare$Builder;->getIntent()Landroid/content/Intent;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusShare$Builder;->getIntent()Landroid/content/Intent;");
        Intent intent = p0.getIntent();
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusShare$Builder;->getIntent()Landroid/content/Intent;");
        return intent;
    }

    public static PlusShare.Builder safedk_PlusShare$Builder_init_f7243a7b27bfdd47081f669977da3c65(Context p0) {
        Logger.d("GooglePlus|SafeDK: Call> Lcom/google/android/gms/plus/PlusShare$Builder;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusShare$Builder;-><init>(Landroid/content/Context;)V");
        PlusShare.Builder builder = new PlusShare.Builder(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusShare$Builder;-><init>(Landroid/content/Context;)V");
        return builder;
    }

    public static PlusShare.Builder safedk_PlusShare$Builder_setContentUrl_d8b0bf071627c6fd19ae6d9f4538a5ba(PlusShare.Builder p0, Uri p1) {
        Logger.d("GooglePlus|SafeDK: Call> Lcom/google/android/gms/plus/PlusShare$Builder;->setContentUrl(Landroid/net/Uri;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusShare$Builder;->setContentUrl(Landroid/net/Uri;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        PlusShare.Builder contentUrl = p0.setContentUrl(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusShare$Builder;->setContentUrl(Landroid/net/Uri;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        return contentUrl;
    }

    public static PlusShare.Builder safedk_PlusShare$Builder_setText_74de762c8f813138b7e917b760ea9f09(PlusShare.Builder p0, CharSequence p1) {
        Logger.d("GooglePlus|SafeDK: Call> Lcom/google/android/gms/plus/PlusShare$Builder;->setText(Ljava/lang/CharSequence;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusShare$Builder;->setText(Ljava/lang/CharSequence;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        PlusShare.Builder text = p0.setText(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusShare$Builder;->setText(Ljava/lang/CharSequence;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        return text;
    }

    public static PlusShare.Builder safedk_PlusShare$Builder_setType_2c0b5c9d018a679593e41e7b60c87c5d(PlusShare.Builder p0, String p1) {
        Logger.d("GooglePlus|SafeDK: Call> Lcom/google/android/gms/plus/PlusShare$Builder;->setType(Ljava/lang/String;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusShare$Builder;->setType(Ljava/lang/String;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        PlusShare.Builder type = p0.setType(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusShare$Builder;->setType(Ljava/lang/String;)Lcom/google/android/gms/plus/PlusShare$Builder;");
        return type;
    }

    static void safedk_c_clinit_39cd07f2f9c2b312ead30577921751db() {
        b = c.class.getSimpleName();
        a = new String[]{MRAIDNativeFeature.TEL, MRAIDNativeFeature.SMS, MRAIDNativeFeature.CALENDAR, MRAIDNativeFeature.INLINE_VIDEO};
    }

    c(RenderView renderView, AdContainer.RenderingProperties renderingProperties) {
        this.c = renderView;
        this.d = renderingProperties;
    }

    @JavascriptInterface
    public void open(final String str, final String str2) {
        if (this.c != null) {
            new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c.this.c.c("open", str, str2);
                    } catch (Exception e) {
                        c.this.c.b(str, "Unexpected error", "open");
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to open URL; SDK encountered unexpected error");
                        String unused = c.b;
                        new StringBuilder("SDK encountered unexpected error in handling open() request from creative; ").append(e.getMessage());
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void openEmbedded(final String str, final String str2) {
        if (this.c != null) {
            new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c.this.c.c("openEmbedded", str, str2);
                    } catch (Exception e) {
                        c.this.c.b(str, "Unexpected error", "openEmbedded");
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to open URL; SDK encountered unexpected error");
                        String unused = c.b;
                        new StringBuilder("SDK encountered unexpected error in handling openEmbedded() request from creative; ").append(e.getMessage());
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void ping(String str, final String str2, final boolean z) {
        if (this.c != null) {
            if (str2 == null || str2.trim().length() == 0 || !URLUtil.isValidUrl(str2)) {
                this.c.b(str, "Invalid URL:" + str2, "ping");
                return;
            }
            new StringBuilder("JavaScript called ping() URL: >>> ").append(str2).append(" <<<");
            try {
                final com.inmobi.rendering.a.c cVarA = com.inmobi.rendering.a.c.a();
                inMobiThreadBridge.threadStart(new Thread() { // from class: com.inmobi.rendering.a.c.1
                    final /* synthetic */ String a;
                    final /* synthetic */ boolean b;

                    public AnonymousClass1() {
                        str = str2;
                        z = z;
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            h hVar = new h();
                            com.inmobi.commons.core.configs.b.a().a(hVar, (com.inmobi.commons.core.configs.b.c) null);
                            if (!hVar.g) {
                                com.inmobi.rendering.a.a aVar = new com.inmobi.rendering.a.a(str, z, false, c.j.a + 1);
                                String unused = c.a;
                                new StringBuilder("Received click (").append(aVar.b).append(") for pinging over HTTP");
                                c.a(c.this, aVar);
                            }
                        } catch (Exception e) {
                            String unused2 = c.a;
                            new StringBuilder("SDK encountered unexpected error in pinging click; ").append(e.getMessage());
                        }
                    }
                });
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "ping");
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to fire ping; SDK encountered unexpected error");
                new StringBuilder("SDK encountered unexpected error in handling ping() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void pingInWebView(String str, final String str2, final boolean z) {
        if (this.c != null) {
            if (str2 == null || str2.trim().length() == 0 || !URLUtil.isValidUrl(str2)) {
                this.c.b(str, "Invalid URL:" + str2, "pingInWebView");
                return;
            }
            new StringBuilder("JavaScript called pingInWebView() URL: >>> ").append(str2).append(" <<<");
            try {
                final com.inmobi.rendering.a.c cVarA = com.inmobi.rendering.a.c.a();
                inMobiThreadBridge.threadStart(new Thread() { // from class: com.inmobi.rendering.a.c.3
                    final /* synthetic */ String a;
                    final /* synthetic */ boolean b;

                    public AnonymousClass3() {
                        str = str2;
                        z = z;
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            h hVar = new h();
                            com.inmobi.commons.core.configs.b.a().a(hVar, (com.inmobi.commons.core.configs.b.c) null);
                            if (!hVar.g) {
                                com.inmobi.rendering.a.a aVar = new com.inmobi.rendering.a.a(str, z, true, c.j.a + 1);
                                String unused = c.a;
                                new StringBuilder("Received click (").append(aVar.b).append(") for pinging in WebView");
                                c.a(c.this, aVar);
                            }
                        } catch (Exception e) {
                            String unused2 = c.a;
                            new StringBuilder("SDK encountered unexpected error in pinging click over WebView; ").append(e.getMessage());
                        }
                    }
                });
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "pingInWebView");
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to fire ping; SDK encountered unexpected error");
                new StringBuilder("SDK encountered unexpected error in handling pingInWebView() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void log(String str, String str2) {
    }

    @JavascriptInterface
    public String getPlatformVersion(String str) {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    @JavascriptInterface
    public void fireAdReady(String str) {
        try {
            this.c.getListener().s();
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "fireAdReady");
            new StringBuilder("SDK encountered unexpected error in handling fireAdReady() signal from creative; ").append(e.getMessage());
        }
    }

    @JavascriptInterface
    public void fireAdFailed(String str) {
        try {
            this.c.getListener().u();
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "fireAdFailed");
            new StringBuilder("SDK encountered unexpected error in handling fireAdFailed() signal from creative; ").append(e.getMessage());
        }
    }

    @JavascriptInterface
    public String getDefaultPosition(String str) {
        if (this.c == null) {
            return new JSONObject().toString();
        }
        synchronized (this.c.getDefaultPositionMonitor()) {
            this.c.setDefaultPositionLock();
            new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.6
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c.this.c.setDefaultPosition();
                    } catch (Exception e) {
                        String unused = c.b;
                        new StringBuilder("SDK encountered unexpected error in getting/setting default position; ").append(e.getMessage());
                    }
                }
            });
            while (this.c.k) {
                try {
                    this.c.getDefaultPositionMonitor().wait();
                } catch (InterruptedException e) {
                }
            }
        }
        return this.c.getDefaultPosition();
    }

    @JavascriptInterface
    public String getCurrentPosition(String str) {
        if (this.c == null) {
            return "";
        }
        synchronized (this.c.getCurrentPositionMonitor()) {
            this.c.setCurrentPositionLock();
            new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.7
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c.this.c.setCurrentPosition();
                    } catch (Exception e) {
                        String unused = c.b;
                        new StringBuilder("SDK encountered unexpected error in getting/setting current position; ").append(e.getMessage());
                    }
                }
            });
            while (this.c.l) {
                try {
                    this.c.getCurrentPositionMonitor().wait();
                } catch (InterruptedException e) {
                }
            }
        }
        return this.c.getCurrentPosition();
    }

    @JavascriptInterface
    public void setExpandProperties(String str, String str2) {
        if (this.c != null && !"Expanded".equals(this.c.getState())) {
            try {
                this.c.setExpandProperties(com.inmobi.rendering.mraid.b.a(str2));
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", ab.bt);
                new StringBuilder("SDK encountered unexpected error in setExpandProperties(); ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public String getExpandProperties(String str) {
        if (this.c == null) {
            return "";
        }
        return this.c.getExpandProperties().c;
    }

    @JavascriptInterface
    public void expand(final String str, final String str2) {
        if (this.d.a != AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN && this.c != null) {
            if (this.c.o) {
                if (str2 != null && str2.length() != 0 && !str2.startsWith(Constants.HTTP)) {
                    this.c.b(str, "Invalid URL", "expand");
                    return;
                } else {
                    new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.8
                        public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iA;
                            try {
                                RenderView renderView = c.this.c;
                                String str3 = str;
                                String str4 = str2;
                                if (!CBLocation.LOCATION_DEFAULT.equals(renderView.d) && !"Resized".equals(renderView.d)) {
                                    new StringBuilder("Render view state must be either DEFAULT or RESIZED to admit the expand request. Current state:").append(renderView.d);
                                    return;
                                }
                                renderView.t = true;
                                com.inmobi.rendering.mraid.c cVar = renderView.f;
                                if (cVar.c == null) {
                                    cVar.c = (ViewGroup) cVar.a.getParent();
                                    cVar.d = cVar.c.indexOfChild(cVar.a);
                                }
                                if (cVar.a != null) {
                                    com.inmobi.rendering.mraid.b expandProperties = cVar.a.getExpandProperties();
                                    cVar.b = URLUtil.isValidUrl(str4);
                                    if (cVar.b) {
                                        RenderView renderView2 = new RenderView(cVar.a.getContainerContext(), new AdContainer.RenderingProperties(AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE), null, cVar.a.getImpressionId());
                                        renderView2.a(cVar.a.getListener(), cVar.a.getAdConfig());
                                        renderView2.setOriginalRenderView(cVar.a);
                                        inMobiNetworkBridge.webviewLoadUrl(renderView2, str4);
                                        iA = InMobiAdActivity.a((AdContainer) renderView2);
                                        if (expandProperties != null) {
                                            renderView2.setUseCustomClose(cVar.a.m);
                                        }
                                    } else {
                                        FrameLayout frameLayout = new FrameLayout(cVar.a.getContainerContext());
                                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(cVar.a.getWidth(), cVar.a.getHeight());
                                        frameLayout.setId(65535);
                                        ViewGroup viewGroup = cVar.c;
                                        int i = cVar.d;
                                        if (frameLayout != null) {
                                            viewGroup.addView(frameLayout, i, layoutParams);
                                        }
                                        cVar.c.removeView(cVar.a);
                                        iA = InMobiAdActivity.a((AdContainer) cVar.a);
                                    }
                                    Intent intent = new Intent(cVar.a.getContainerContext(), (Class<?>) InMobiAdActivity.class);
                                    safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
                                    safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iA);
                                    safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 200);
                                    com.inmobi.commons.a.a.a(cVar.a.getContainerContext(), intent);
                                }
                                renderView.requestLayout();
                                renderView.invalidate();
                                renderView.n = true;
                                renderView.setFocusable(true);
                                renderView.setFocusableInTouchMode(true);
                                renderView.requestFocus();
                                HashMap map = new HashMap();
                                map.put(TJAdUnitConstants.String.COMMAND, "expand");
                                map.put("scheme", bn.a(str3));
                                renderView.c.b(CampaignUnit.JSON_KEY_ADS, "CreativeInvokedAction", map);
                            } catch (Exception e) {
                                c.this.c.b(str, "Unexpected error", "expand");
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to expand ad; SDK encountered an unexpected error");
                                String unused = c.b;
                                new StringBuilder("SDK encountered unexpected error in handling expand() request; ").append(e.getMessage());
                            }
                        }
                    });
                    return;
                }
            }
            this.c.b(str, "Creative is not visible. Ignoring request.", "expand");
        }
    }

    @JavascriptInterface
    public void setResizeProperties(String str, String str2) {
        if (this.c != null) {
            com.inmobi.rendering.mraid.h hVarA = com.inmobi.rendering.mraid.h.a(str2, this.c.getResizeProperties());
            if (hVarA == null) {
                this.c.b(str, ab.bs, "All mandatory fields are not present");
            }
            this.c.setResizeProperties(hVarA);
        }
    }

    @JavascriptInterface
    public String getResizeProperties(String str) {
        com.inmobi.rendering.mraid.h resizeProperties;
        return (this.c == null || (resizeProperties = this.c.getResizeProperties()) == null) ? "" : resizeProperties.a();
    }

    @JavascriptInterface
    public void resize(final String str) {
        if (this.d.a != AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN && this.c != null) {
            if (this.c.o) {
                new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            RenderView renderView = c.this.c;
                            String str2 = str;
                            if ((!CBLocation.LOCATION_DEFAULT.equals(renderView.d) && !"Resized".equals(renderView.d)) || renderView.getResizeProperties() == null) {
                                return;
                            }
                            renderView.t = true;
                            renderView.g.a();
                            renderView.requestLayout();
                            renderView.invalidate();
                            renderView.n = true;
                            renderView.setFocusable(true);
                            renderView.setFocusableInTouchMode(true);
                            renderView.requestFocus();
                            renderView.setAndUpdateViewState("Resized");
                            renderView.c.c(renderView);
                            renderView.t = false;
                            HashMap map = new HashMap();
                            map.put(TJAdUnitConstants.String.COMMAND, ab.br);
                            map.put("scheme", bn.a(str2));
                            renderView.c.b(CampaignUnit.JSON_KEY_ADS, "CreativeInvokedAction", map);
                        } catch (Exception e) {
                            c.this.c.b(str, "Unexpected error", ab.br);
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, c.b, "Could not resize ad; SDK encountered an unexpected error");
                            String unused = c.b;
                            new StringBuilder("SDK encountered an unexpected error in handling resize() request; ").append(e.getMessage());
                        }
                    }
                });
            } else {
                this.c.b(str, "Creative is not visible. Ignoring request.", ab.br);
            }
        }
    }

    @JavascriptInterface
    public void setOrientationProperties(String str, String str2) {
        this.e = g.a(str2, this.c.getOrientationProperties());
        this.c.setOrientationProperties(this.e);
    }

    @JavascriptInterface
    public String getOrientationProperties(String str) {
        return this.e.d;
    }

    @JavascriptInterface
    public void onOrientationChange(String str) {
    }

    @JavascriptInterface
    public boolean isViewable(String str) {
        if (this.c == null) {
            return false;
        }
        return this.c.o;
    }

    @JavascriptInterface
    public void useCustomClose(final String str, final boolean z) {
        new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.10
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c.this.c.b(z);
                } catch (Exception e) {
                    c.this.c.b(str, "Unexpected error", ab.bp);
                    String unused = c.b;
                    new StringBuilder("SDK encountered internal error in handling useCustomClose() request from creative; ").append(e.getMessage());
                }
            }
        });
    }

    @JavascriptInterface
    public void playVideo(final String str, final String str2) {
        if (this.c != null) {
            if (str2 == null || str2.trim().length() == 0 || !str2.startsWith(Constants.HTTP) || (!str2.endsWith("mp4") && !str2.endsWith("avi") && !str2.endsWith("m4v"))) {
                this.c.b(str, "Null or empty or invalid media playback URL supplied", ab.bv);
            } else {
                new StringBuilder("JavaScript called: playVideo (").append(str2).append(")");
                new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.11
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            RenderView renderView = c.this.c;
                            String str3 = str;
                            String strTrim = str2.trim();
                            if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == renderView.e.a || "Expanded".equals(renderView.getViewState())) {
                                if (renderView.b == null || renderView.b.get() == null) {
                                    renderView.b(str3, "Media playback is  not allowed before it is visible! Ignoring request ...", ab.bv);
                                    return;
                                }
                                renderView.setAdActiveFlag(true);
                                final MraidMediaProcessor mraidMediaProcessor = renderView.h;
                                Activity activity = renderView.b.get();
                                mraidMediaProcessor.b = new MediaRenderView(activity);
                                MediaRenderView mediaRenderView = mraidMediaProcessor.b;
                                mediaRenderView.h = MediaRenderView.a(strTrim);
                                mediaRenderView.g = "anonymous";
                                if (mediaRenderView.b == null) {
                                    mediaRenderView.b = Bitmap.createBitmap(24, 24, Bitmap.Config.ARGB_8888);
                                    mediaRenderView.b = MediaRenderView.b(mediaRenderView.h);
                                }
                                ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                layoutParams.addRule(13);
                                mraidMediaProcessor.b.setLayoutParams(layoutParams);
                                RelativeLayout relativeLayout = new RelativeLayout(activity);
                                relativeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.rendering.mraid.MraidMediaProcessor.1
                                    public AnonymousClass1() {
                                    }

                                    @Override // android.view.View.OnTouchListener
                                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                                        return true;
                                    }
                                });
                                relativeLayout.setBackgroundColor(-16777216);
                                MediaRenderView mediaRenderView2 = mraidMediaProcessor.b;
                                if (mediaRenderView2 != null) {
                                    relativeLayout.addView(mediaRenderView2);
                                }
                                ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                                if (relativeLayout != null) {
                                    viewGroup.addView(relativeLayout, layoutParams2);
                                }
                                mraidMediaProcessor.b.c = relativeLayout;
                                mraidMediaProcessor.b.requestFocus();
                                mraidMediaProcessor.b.setOnKeyListener(new View.OnKeyListener() { // from class: com.inmobi.rendering.mraid.MraidMediaProcessor.2
                                    public AnonymousClass2() {
                                    }

                                    @Override // android.view.View.OnKeyListener
                                    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                                        if (4 != i || keyEvent.getAction() != 0) {
                                            return false;
                                        }
                                        MraidMediaProcessor.this.b.a();
                                        return true;
                                    }
                                });
                                mraidMediaProcessor.b.d = new MediaRenderView.a() { // from class: com.inmobi.rendering.mraid.MraidMediaProcessor.3
                                    public AnonymousClass3() {
                                    }

                                    @Override // com.inmobi.rendering.mraid.MediaRenderView.a
                                    public final void a(MediaRenderView mediaRenderView3) {
                                        String unused = MraidMediaProcessor.f;
                                        MraidMediaProcessor.this.a.setAdActiveFlag(false);
                                        ViewGroup viewGroup2 = mediaRenderView3.c;
                                        if (viewGroup2 != null) {
                                            ((ViewGroup) viewGroup2.getParent()).removeView(viewGroup2);
                                        }
                                        mediaRenderView3.c = null;
                                    }

                                    @Override // com.inmobi.rendering.mraid.MediaRenderView.a
                                    public final void a() {
                                        String unused = MraidMediaProcessor.f;
                                    }
                                };
                                MediaRenderView mediaRenderView3 = mraidMediaProcessor.b;
                                mediaRenderView3.setVideoPath(mediaRenderView3.h);
                                mediaRenderView3.setOnCompletionListener(mediaRenderView3);
                                mediaRenderView3.setOnPreparedListener(mediaRenderView3);
                                mediaRenderView3.setOnErrorListener(mediaRenderView3);
                                if (mediaRenderView3.a == null && Build.VERSION.SDK_INT >= 19) {
                                    mediaRenderView3.a = new MediaRenderView.CustomMediaController(mediaRenderView3.getContext());
                                    mediaRenderView3.a.setAnchorView(mediaRenderView3);
                                    mediaRenderView3.setMediaController(mediaRenderView3.a);
                                }
                                HashMap map = new HashMap();
                                map.put(TJAdUnitConstants.String.COMMAND, ab.bv);
                                map.put("scheme", bn.a(str3));
                                renderView.c.b(CampaignUnit.JSON_KEY_ADS, "CreativeInvokedAction", map);
                            }
                        } catch (Exception e) {
                            c.this.c.b(str, "Unexpected error", ab.bv);
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Error playing video; SDK encountered an unexpected error");
                            String unused = c.b;
                            new StringBuilder("SDK encountered unexpected error in handling playVideo() request from creative; ").append(e.getMessage());
                        }
                    }
                });
            }
        }
    }

    @JavascriptInterface
    public String getState(String str) {
        return this.c.getState().toLowerCase(Locale.ENGLISH);
    }

    @JavascriptInterface
    public String getScreenSize(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", com.inmobi.commons.core.utilities.b.c.a().a);
            jSONObject.put("height", com.inmobi.commons.core.utilities.b.c.a().b);
        } catch (JSONException e) {
        } catch (Exception e2) {
            this.c.b(str, "Unexpected error", "getScreenSize");
            new StringBuilder("SDK encountered unexpected error while getting screen dimensions; ").append(e2.getMessage());
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getMaxSize(String str) {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        try {
            Activity fullScreenActivity = this.c.getFullScreenActivity();
            if (fullScreenActivity == null) {
                if (!(this.c.getContainerContext() instanceof Activity)) {
                    return getScreenSize(str);
                }
                fullScreenActivity = (Activity) this.c.getContainerContext();
            }
            FrameLayout frameLayout = (FrameLayout) fullScreenActivity.findViewById(R.id.content);
            int iB = com.inmobi.commons.core.utilities.b.c.b(frameLayout.getWidth());
            int iB2 = com.inmobi.commons.core.utilities.b.c.b(frameLayout.getHeight());
            if (this.c.getFullScreenActivity() == null || !(iB == 0 || iB2 == 0)) {
                i = iB2;
            } else {
                a aVar = new a(frameLayout);
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
                synchronized (aVar.d) {
                    try {
                        aVar.d.wait();
                    } catch (InterruptedException e) {
                    }
                    i2 = aVar.a;
                    i = aVar.b;
                }
                iB = i2;
            }
            try {
                jSONObject.put("width", iB);
                jSONObject.put("height", i);
            } catch (JSONException e2) {
            }
            new StringBuilder("getMaxSize called:").append(jSONObject.toString());
        } catch (Exception e3) {
            this.c.b(str, "Unexpected error", "getMaxSize");
            new StringBuilder("SDK encountered unexpected error in handling getMaxSize() request from creative; ").append(e3.getMessage());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: compiled from: JavaScriptBridge.java */
    /* JADX INFO: loaded from: classes2.dex */
    @TargetApi(16)
    private static class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private int a;
        private int b;
        private View c;
        private final Boolean d = false;

        a(View view) {
            this.c = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            try {
                this.a = com.inmobi.commons.core.utilities.b.c.b(this.c.getWidth());
                this.b = com.inmobi.commons.core.utilities.b.c.b(this.c.getHeight());
                if (Build.VERSION.SDK_INT >= 16) {
                    this.c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    this.c.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
                synchronized (this.d) {
                    this.d.notify();
                }
            } catch (Exception e) {
                String unused = c.b;
                new StringBuilder("SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void close(final String str) {
        new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.12
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c.this.c.getReferenceContainer().b();
                } catch (Exception e) {
                    c.this.c.b(str, "Unexpected error", "close");
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to close ad; SDK encountered an unexpected error");
                    String unused = c.b;
                    new StringBuilder("SDK encountered an expected error in handling the close() request from creative; ").append(e.getMessage());
                }
            }
        });
    }

    @JavascriptInterface
    public String getPlacementType(String str) {
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == this.d.a ? "interstitial" : "inline";
    }

    @JavascriptInterface
    public void storePicture(String str, String str2) {
    }

    @JavascriptInterface
    @TargetApi(23)
    public void createCalendarEvent(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11) {
        if (this.c != null && this.c.d(MRAIDNativeFeature.CALENDAR)) {
            if (str3 == null || str3.trim().length() == 0 || str4 == null || str4.trim().length() == 0) {
                this.c.b(str, "Mandatory parameter(s) start and/or end date not supplied", ab.bx);
                return;
            }
            new StringBuilder("createCalendarEvent called with parameters: \nevent ID: ").append(str2).append("; startDate: ").append(str3).append("; endDate: ").append(str4).append("; location: ").append(str5).append("; description: ").append(str6).append("; summary: ").append(str7).append("; status: ").append(str8).append("; transparency: ").append(str9).append("; recurrence: ").append(str10).append("; reminder: ").append(str11);
            Context contextB = com.inmobi.commons.a.a.b();
            if (contextB != null) {
                if (Build.VERSION.SDK_INT >= 23 && (contextB.checkSelfPermission("android.permission.WRITE_CALENDAR") != 0 || contextB.checkSelfPermission("android.permission.READ_CALENDAR") != 0)) {
                    InMobiAdActivity.a(new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}, new InMobiAdActivity.b() { // from class: com.inmobi.rendering.c.2
                        @Override // com.inmobi.rendering.InMobiAdActivity.b
                        public final void a(int[] iArr) {
                            if (iArr.length != 2 || iArr[0] != 0 || iArr[1] != 0) {
                                c.this.c.b(str, "Permission denied by user.", ab.bx);
                                return;
                            }
                            try {
                                c.this.c.a(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
                            } catch (Exception e) {
                                c.this.c.b(str, "Unexpected error", ab.bx);
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not create calendar event; SDK encountered unexpected error");
                                String unused = c.b;
                                new StringBuilder("SDK encountered unexpected error in handling createCalendarEvent() request from creative; ").append(e.getMessage());
                            }
                        }
                    });
                    return;
                }
                try {
                    this.c.a(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
                } catch (Exception e) {
                    this.c.b(str, "Unexpected error", ab.bx);
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not create calendar event; SDK encountered unexpected error");
                    new StringBuilder("SDK encountered unexpected error in handling createCalendarEvent() request from creative; ").append(e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public void postToSocial(String str, int i, String str2, String str3, String str4) {
        if (this.c != null) {
            new StringBuilder("postToSocial called with parameters: socialType: ").append(i).append("; text: ").append(str2).append("; link: ").append(str3).append("; image URL: ").append(str4);
            try {
                RenderView renderView = this.c;
                if (renderView.d("postToSocial")) {
                    i iVar = renderView.i;
                    Context containerContext = renderView.getContainerContext();
                    if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0 || !str3.startsWith(Constants.HTTP) || str4 == null || str4.length() == 0 || !str4.startsWith(Constants.HTTP) || !str4.endsWith(DefaultSpeechAnimation.DOT_JPG)) {
                        iVar.a.b(str, "Attempting to share with null/empty/invalid parameters", "postToSocial");
                        return;
                    }
                    Intent intent = null;
                    switch (i) {
                        case 1:
                            break;
                        case 2:
                            if (f.a(CampaignUnit.JSON_KEY_ADS)) {
                                intent = safedk_PlusShare$Builder_getIntent_f85591cf03372ebb4b15df47bb89a75b(safedk_PlusShare$Builder_setContentUrl_d8b0bf071627c6fd19ae6d9f4538a5ba(safedk_PlusShare$Builder_setText_74de762c8f813138b7e917b760ea9f09(safedk_PlusShare$Builder_setType_2c0b5c9d018a679593e41e7b60c87c5d(safedk_PlusShare$Builder_init_f7243a7b27bfdd47081f669977da3c65(containerContext), "text/plain"), str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str4), Uri.parse(str4)));
                            }
                            break;
                        case 3:
                            String str5 = str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str4;
                            intent = new Intent();
                            safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent, "text/plain");
                            safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.twitter.android");
                            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "android.intent.extra.TEXT", str5);
                            break;
                        default:
                            iVar.a.b(str, "Unsupported type of social network", "postToSocial");
                            return;
                    }
                    if (intent != null) {
                        try {
                            com.inmobi.commons.a.a.a(containerContext, intent);
                            return;
                        } catch (ActivityNotFoundException e) {
                        }
                    }
                    i.a(containerContext, i, str2, str3, str4);
                }
            } catch (Exception e2) {
                this.c.b(str, "Unexpected error", "postToSocial");
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not post to social network; SDK encountered an unexpected error");
                new StringBuilder("SDK encountered an unexpected error in handling the postToSocial() request from creative; ").append(e2.getMessage());
            }
        }
    }

    @JavascriptInterface
    public String supports(String str, String str2) {
        return (Arrays.asList(a).contains(str2) || this.c.d(str2)) ? String.valueOf(this.c.d(str2)) : "false";
    }

    @JavascriptInterface
    public void openExternal(String str, String str2, @Nullable String str3) {
        if (this.c != null) {
            if ((str2 == null || !str2.startsWith(Constants.HTTP) || URLUtil.isValidUrl(str2)) ? false : true) {
                if (str3 != null && str3.startsWith(Constants.HTTP) && !URLUtil.isValidUrl(str3)) {
                    new StringBuilder("openExternal called with invalid url (").append(str2).append(")");
                    this.c.b(str, "Invalid URL", "openExternal");
                    return;
                }
                try {
                    this.c.a("openExternal", str, str3, null);
                    return;
                } catch (Exception e) {
                    this.c.b(str, "Unexpected error", "openExternal");
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not open URL; SDK encountered an unexpected error");
                    new StringBuilder("SDK encountered unexpected error in handling openExternal() request from creative; ").append(e.getMessage());
                    return;
                }
            }
            try {
                this.c.a("openExternal", str, str2, str3);
            } catch (Exception e2) {
                this.c.b(str, "Unexpected error", "openExternal");
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not open URL; SDK encountered an unexpected error");
                new StringBuilder("SDK encountered unexpected error in handling openExternal() request from creative; ").append(e2.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void asyncPing(String str, String str2) {
        if (!URLUtil.isValidUrl(str2)) {
            this.c.b(str, "Invalid url", "asyncPing");
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(TJAdUnitConstants.String.COMMAND, "ping");
            map.put("scheme", bn.a(str));
            this.c.c.b(CampaignUnit.JSON_KEY_ADS, "CreativeInvokedAction", map);
            final com.inmobi.commons.core.network.c cVar = new com.inmobi.commons.core.network.c(Values.GET, str2);
            cVar.t = false;
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            new com.inmobi.commons.core.network.a(cVar, new com.inmobi.commons.core.network.a.InterfaceC0097a() { // from class: com.inmobi.rendering.c.3
                @Override // com.inmobi.commons.core.network.a.InterfaceC0097a
                public final void a(d dVar) {
                    String unused = c.b;
                    try {
                        o.a().a(cVar.e());
                        o.a().b(dVar.c());
                        o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    } catch (Exception e) {
                        String unused2 = c.b;
                        new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
                    }
                }

                @Override // com.inmobi.commons.core.network.a.InterfaceC0097a
                public final void b(d dVar) {
                    String unused = c.b;
                }
            }).a();
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "asyncPing");
            new StringBuilder("SDK encountered internal error in handling asyncPing() request from creative; ").append(e.getMessage());
        }
    }

    @JavascriptInterface
    public void showAlert(String str, String str2) {
    }

    @JavascriptInterface
    public void disableCloseRegion(final String str, final boolean z) {
        if (this.c != null) {
            new Handler(this.c.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.c.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c.this.c.a(z);
                    } catch (Exception e) {
                        c.this.c.b(str, "Unexpected error", "disableCloseRegion");
                        String unused = c.b;
                        new StringBuilder("SDK encountered unexpected error in handling disableCloseRegion() request from creative; ").append(e.getMessage());
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void onUserInteraction(String str, String str2) {
        if (str2 == null) {
            try {
                this.c.getListener().b(new HashMap<>());
                return;
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "onUserInteraction");
                new StringBuilder("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ").append(e.getMessage());
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            HashMap<Object, Object> map = new HashMap<>();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
            try {
                this.c.getListener().b(map);
            } catch (Exception e2) {
                this.c.b(str, "Unexpected error", "onUserInteraction");
                new StringBuilder("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ").append(e2.getMessage());
            }
        } catch (JSONException e3) {
            try {
                this.c.getListener().b(new HashMap<>());
            } catch (Exception e4) {
                this.c.b(str, "Unexpected error", "onUserInteraction");
                new StringBuilder("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ").append(e4.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void incentCompleted(String str, String str2) {
        if (str2 == null) {
            try {
                this.c.getListener().a(new HashMap<>());
                return;
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "incentCompleted");
                new StringBuilder("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ").append(e.getMessage());
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            HashMap<Object, Object> map = new HashMap<>();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
            try {
                this.c.getListener().a(map);
            } catch (Exception e2) {
                this.c.b(str, "Unexpected error", "incentCompleted");
                new StringBuilder("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ").append(e2.getMessage());
            }
        } catch (JSONException e3) {
            try {
                this.c.getListener().a(new HashMap<>());
            } catch (Exception e4) {
                this.c.b(str, "Unexpected error", "incentCompleted");
                new StringBuilder("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ").append(e4.getMessage());
            }
        }
    }

    @JavascriptInterface
    public String getOrientation(String str) {
        int iB = com.inmobi.commons.core.utilities.b.c.b();
        if (iB == 1) {
            return "0";
        }
        if (iB == 3) {
            return "90";
        }
        if (iB == 2) {
            return "180";
        }
        if (iB == 4) {
            return "270";
        }
        return "-1";
    }

    @JavascriptInterface
    public void saveContent(String str, String str2, String str3) {
        if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
            JSONObject jSONObject = new JSONObject();
            if (str3 == null) {
                str3 = "";
            }
            try {
                jSONObject.put("url", str3);
                jSONObject.put("reason", 1);
            } catch (JSONException e) {
            }
            String strReplace = jSONObject.toString().replace("\"", "\\\"");
            StringBuilder sb = new StringBuilder("sendSaveContentResult(\"saveContent_");
            if (str2 == null) {
                str2 = "";
            }
            this.c.a(str, sb.append(str2).append("\", 'failed', \"").append(strReplace).append("\");").toString());
            return;
        }
        try {
            RenderView renderView = this.c;
            new StringBuilder("saveContent called: content ID: ").append(str2).append("; URL: ").append(str3);
            if (!renderView.d("saveContent")) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("url", str3);
                    jSONObject2.put("reason", 5);
                } catch (JSONException e2) {
                }
                renderView.a(str, "sendSaveContentResult(\"saveContent_" + str2 + "\", 'failed', \"" + jSONObject2.toString().replace("\"", "\\\"") + "\");");
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(str3);
            final com.inmobi.ads.cache.b bVar = new com.inmobi.ads.cache.b(UUID.randomUUID().toString(), hashSet, renderView.w, str2);
            bVar.g = str;
            final AssetStore assetStoreA = AssetStore.a();
            inMobiThreadBridge.executorExecute(assetStoreA.c, new Runnable() { // from class: com.inmobi.ads.cache.AssetStore.4
                final /* synthetic */ b a;

                public AnonymousClass4() {
                    bVar = bVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AssetStore.this.b(bVar);
                    String unused = AssetStore.f;
                    new StringBuilder("Attempting to cache ").append(bVar.b.size()).append("remote URLs ");
                    Iterator<String> it = bVar.b.iterator();
                    while (it.hasNext()) {
                        AssetStore.this.d(it.next());
                    }
                }
            });
        } catch (Exception e3) {
            this.c.b(str, "Unexpected error", "saveContent");
            new StringBuilder("SDK encountered unexpected error in handling saveContent() request from creative; ").append(e3.getMessage());
        }
    }

    @JavascriptInterface
    public void cancelSaveContent(String str, String str2) {
        try {
            RenderView.d();
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "cancelSaveContent");
            new StringBuilder("SDK encountered unexpected error in handling cancelSaveContent() request from creative; ").append(e.getMessage());
        }
    }

    @JavascriptInterface
    public String isDeviceMuted(String str) {
        if (this.c == null) {
            return "false";
        }
        boolean zA = false;
        try {
            this.c.getMediaProcessor();
            zA = MraidMediaProcessor.a();
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in checking if device is muted; ").append(e.getMessage());
        }
        return String.valueOf(zA);
    }

    @JavascriptInterface
    public String isHeadphonePlugged(String str) {
        if (this.c == null) {
            return "false";
        }
        boolean zD = false;
        try {
            this.c.getMediaProcessor();
            zD = MraidMediaProcessor.d();
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in checking if headphones are plugged-in; ").append(e.getMessage());
        }
        return String.valueOf(zD);
    }

    @JavascriptInterface
    public void registerDeviceMuteEventListener(String str) {
        if (this.c != null) {
            try {
                MraidMediaProcessor mediaProcessor = this.c.getMediaProcessor();
                Context contextB = com.inmobi.commons.a.a.b();
                if (contextB == null || mediaProcessor.c != null) {
                    return;
                }
                mediaProcessor.c = new MraidMediaProcessor.RingerModeChangeReceiver(mediaProcessor, str);
                contextB.registerReceiver(mediaProcessor.c, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "registerDeviceMuteEventListener");
                new StringBuilder("SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void unregisterDeviceMuteEventListener(String str) {
        if (this.c != null) {
            try {
                this.c.getMediaProcessor().b();
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "unRegisterDeviceMuteEventListener");
                new StringBuilder("SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void registerDeviceVolumeChangeEventListener(String str) {
        if (this.c != null) {
            try {
                MraidMediaProcessor mediaProcessor = this.c.getMediaProcessor();
                Context contextB = com.inmobi.commons.a.a.b();
                if (contextB == null || mediaProcessor.d != null) {
                    return;
                }
                mediaProcessor.d = mediaProcessor.new a(str, contextB, new Handler());
                contextB.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, mediaProcessor.d);
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "registerDeviceVolumeChangeEventListener");
                new StringBuilder("SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void unregisterDeviceVolumeChangeEventListener(String str) {
        if (this.c != null) {
            try {
                this.c.getMediaProcessor().c();
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
                new StringBuilder("SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public int getDeviceVolume(String str) {
        if (this.c == null) {
            return -1;
        }
        try {
            MraidMediaProcessor mediaProcessor = this.c.getMediaProcessor();
            Context contextB = com.inmobi.commons.a.a.b();
            if (contextB == null) {
                return -1;
            }
            if (mediaProcessor.a.getRenderingConfig().l && com.inmobi.commons.a.a.d()) {
                return 0;
            }
            return ((AudioManager) contextB.getSystemService("audio")).getStreamVolume(3);
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "getDeviceVolume");
            new StringBuilder("SDK encountered unexpected error in handling getDeviceVolume() request from creative; ").append(e.getMessage());
            return -1;
        }
    }

    @JavascriptInterface
    public void registerHeadphonePluggedEventListener(String str) {
        if (this.c != null) {
            try {
                MraidMediaProcessor mediaProcessor = this.c.getMediaProcessor();
                Context contextB = com.inmobi.commons.a.a.b();
                if (contextB == null || mediaProcessor.e != null) {
                    return;
                }
                mediaProcessor.e = new MraidMediaProcessor.HeadphonesPluggedChangeReceiver(mediaProcessor, str);
                contextB.registerReceiver(mediaProcessor.e, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "registerHeadphonePluggedEventListener");
                new StringBuilder("SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void unregisterHeadphonePluggedEventListener(String str) {
        if (this.c != null) {
            try {
                this.c.getMediaProcessor().e();
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "unregisterHeadphonePluggedEventListener");
                new StringBuilder("SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void disableBackButton(String str, boolean z) {
        if (this.c != null) {
            this.c.setDisableBackButton(z);
        }
    }

    @JavascriptInterface
    public boolean isBackButtonDisabled(String str) {
        if (this.c == null) {
            return false;
        }
        return this.c.q;
    }

    @JavascriptInterface
    public void registerBackButtonPressedEventListener(String str) {
        if (this.c == null) {
            return;
        }
        try {
            this.c.r = str;
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "registerBackButtonPressedEventListener");
            new StringBuilder("SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; ").append(e.getMessage());
        }
    }

    @JavascriptInterface
    public void unregisterBackButtonPressedEventListener(String str) {
        if (this.c == null) {
            return;
        }
        try {
            this.c.r = null;
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "unregisterBackButtonPressedEventListener");
            new StringBuilder("SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; ").append(e.getMessage());
        }
    }

    @JavascriptInterface
    public void startDownloader(String str, String str2, String str3, String str4) {
        if (this.c != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    this.c.b(str, "Invalid URL", "startDownloader");
                } else {
                    RenderView renderView = this.c;
                    AdContainer referenceContainer = renderView.getReferenceContainer();
                    if (!(referenceContainer instanceof ad)) {
                        if (referenceContainer instanceof RenderView) {
                            ag.a(str2, str3, str4);
                        }
                    } else {
                        ag.a(str2, str3, str4);
                        ((ad) referenceContainer).a(renderView);
                    }
                }
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "startDownloader");
                new StringBuilder("SDK encountered unexpected error in handling startDownloader() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void registerDownloaderCallbacks(String str) {
        if (this.c != null) {
            try {
                RenderView renderView = this.c;
                AdContainer referenceContainer = renderView.getReferenceContainer();
                if (!(referenceContainer instanceof ad)) {
                    return;
                }
                ((ad) referenceContainer).a(renderView);
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "registerDownloaderCallbacks");
                new StringBuilder("SDK encountered unexpected error in handling registerDownloaderCallbacks() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void unregisterDownloaderCallbacks(String str) {
        if (this.c != null) {
            try {
                RenderView renderView = this.c;
                AdContainer referenceContainer = renderView.getReferenceContainer();
                if (!(referenceContainer instanceof ad)) {
                    return;
                }
                ad adVar = (ad) referenceContainer;
                if (adVar.w == null) {
                    return;
                }
                adVar.w.remove(renderView);
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "unregisterDownloaderCallbacks");
                new StringBuilder("SDK encountered unexpected error in handling unregisterDownloaderCallbacks() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public int getDownloadProgress(String str) {
        if (this.c == null) {
            return -1;
        }
        try {
            return this.c.getDownloadProgress();
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "getDownloadProgress");
            new StringBuilder("SDK encountered unexpected error in handling getDownloadProgress() request from creative; ").append(e.getMessage());
            return -1;
        }
    }

    @JavascriptInterface
    public int getDownloadStatus(String str) {
        if (this.c == null) {
            return -1;
        }
        try {
            return this.c.getDownloadStatus();
        } catch (Exception e) {
            this.c.b(str, "Unexpected error", "getDownloadStatus");
            new StringBuilder("SDK encountered unexpected error in handling getDownloadStatus() request from creative; ").append(e.getMessage());
            return -1;
        }
    }

    @JavascriptInterface
    public void setCloseEndCardTracker(String str, String str2) {
        if (this.c != null) {
            try {
                this.c.setCloseEndCardTracker(str2);
            } catch (Exception e) {
                this.c.b(str, "Unexpected error", "getDownloadStatus");
                new StringBuilder("SDK encountered unexpected error in handling getDownloadStatus() request from creative; ").append(e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public void fireSkip(String str) {
        RenderView.e();
    }

    @JavascriptInterface
    public void fireComplete(String str) {
        if (this.c != null) {
            RenderView.f();
        }
    }

    @JavascriptInterface
    public void showEndCard(String str) {
        if (this.c == null) {
            return;
        }
        AdContainer referenceContainer = this.c.getReferenceContainer();
        if (!(referenceContainer instanceof ad)) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.ad.6
            public AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ad.this.o = true;
                ad.this.c((ag) null);
            }
        });
    }

    @JavascriptInterface
    public void saveBlob(String str, String str2) {
        if (this.c != null) {
            RenderView renderView = this.c;
            if (renderView.u == null) {
                return;
            }
            renderView.u.e(str2);
        }
    }

    @JavascriptInterface
    public void getBlob(String str, String str2) {
        if (this.c != null) {
            RenderView renderView = this.c;
            if (renderView.u == null) {
                return;
            }
            renderView.u.a(str, str2, renderView);
        }
    }

    @JavascriptInterface
    public String getPlatform(String str) {
        return "android";
    }

    @JavascriptInterface
    public String getVersion(String str) {
        return MIntegralConstans.NATIVE_VIDEO_VERSION;
    }

    @JavascriptInterface
    public String getSdkVersion(String str) {
        return "7.1.0";
    }
}
