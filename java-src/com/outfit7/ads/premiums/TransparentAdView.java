package com.outfit7.ads.premiums;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mopub.common.CloseableLayout;
import com.mopub.common.DataKeys;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubView;
import com.mopub.mraid.MraidBridge;
import com.outfit7.ads.O7Ads;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.premiums.listeners.DialogCallback;
import com.outfit7.ads.premiums.listeners.TransparentAdViewListener;
import com.outfit7.talkingfriends.ad.MoPubAdProvider;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class TransparentAdView extends MoPubView implements DialogCallback, MoPubView.BannerAdListener {
    private static final Pattern POSITION_PATTERN = null;
    private static final String TAG = null;
    private boolean is13Plus;
    private int mAttached;
    private long mBitmapLastCreated;
    private Canvas mCanvas;
    private FloaterDialog mFloaterDialog;
    private Bitmap mImage;
    private boolean mIsTransparent;
    private Set<String> mPositions;
    private TransparentAdViewListener mTransparentAdViewListener;
    private String position;
    private int theme;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;-><clinit>()V");
            safedk_TransparentAdView_clinit_18f52475ac03d3601119bb20e8e5f9ef();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TransparentAdView(Context context, TransparentAdViewListener transparentAdViewListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;-><init>(Landroid/content/Context;Lcom/outfit7/ads/premiums/listeners/TransparentAdViewListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, transparentAdViewListener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;-><init>(Landroid/content/Context;Lcom/outfit7/ads/premiums/listeners/TransparentAdViewListener;)V");
    }

    static /* synthetic */ void access$001(TransparentAdView x0, View x1, ViewGroup.LayoutParams x2) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->access$001(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->access$001(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
            safedk_TransparentAdView_access$001_cdf3e9f7928fb6b48b11bd7240b3c5b7(x0, x1, x2);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->access$001(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        }
    }

    static /* synthetic */ String access$100() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->access$100()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->access$100()Ljava/lang/String;");
        String str = TAG;
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->access$100()Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ void access$200(TransparentAdView x0, ViewGroup x1, View x2) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->access$200(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/ViewGroup;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->access$200(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/ViewGroup;Landroid/view/View;)V");
            x0.moveToDlg(x1, x2);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->access$200(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/ViewGroup;Landroid/view/View;)V");
        }
    }

    private synchronized void createViewBitmap() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->createViewBitmap()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->createViewBitmap()V");
            safedk_TransparentAdView_createViewBitmap_47ace5b2a9cd16eb70cd02441f46dd84();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->createViewBitmap()V");
        }
    }

    private static MraidBridge.MraidWebView findWebView(View v) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->findWebView(Landroid/view/View;)Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (MraidBridge.MraidWebView) DexBridge.generateEmptyObject("Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->findWebView(Landroid/view/View;)Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        MraidBridge.MraidWebView mraidWebViewSafedk_TransparentAdView_findWebView_2e5602f03f968b38d4b3be876618aa5e = safedk_TransparentAdView_findWebView_2e5602f03f968b38d4b3be876618aa5e(v);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->findWebView(Landroid/view/View;)Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        return mraidWebViewSafedk_TransparentAdView_findWebView_2e5602f03f968b38d4b3be876618aa5e;
    }

    private synchronized boolean isEventTargetTransparent(MotionEvent ev) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->isEventTargetTransparent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isEventTargetTransparent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_TransparentAdView_isEventTargetTransparent_3423e79d00dbc83620011e3b4aa60051 = safedk_TransparentAdView_isEventTargetTransparent_3423e79d00dbc83620011e3b4aa60051(ev);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isEventTargetTransparent(Landroid/view/MotionEvent;)Z");
        return zSafedk_TransparentAdView_isEventTargetTransparent_3423e79d00dbc83620011e3b4aa60051;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToDlg(ViewGroup vg, View v) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
            safedk_TransparentAdView_moveToDlg_1969b448b0d4ed295d4fe73b5cb52a97(vg, v);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
        }
    }

    public static Activity safedk_MoPubView_getActivity_22bdd43998c465222baeaeaf4aa5a586(MoPubView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->getActivity()Landroid/app/Activity;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Activity) DexBridge.generateEmptyObject("Landroid/app/Activity;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getActivity()Landroid/app/Activity;");
        Activity activity = p0.getActivity();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getActivity()Landroid/app/Activity;");
        return activity;
    }

    public static void safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(MoPubView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadAd()V");
            super.loadAd();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        }
    }

    public static void safedk_MoPubView_loadCustomEvent_f242516a7348f1bccd880ec7c21408d1(MoPubView p0, String p1, Map p2) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
            super.loadCustomEvent(p1, p2);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    public static void safedk_MoPubView_onAttachedToWindow_d8a0b8be799c2a456362818f4d039bae(MoPubView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->onAttachedToWindow()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->onAttachedToWindow()V");
            super.onAttachedToWindow();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->onAttachedToWindow()V");
        }
    }

    public static void safedk_MoPubView_onDetachedFromWindow_c8fa91956961abec1d74b2297aa2e391(MoPubView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->onDetachedFromWindow()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->onDetachedFromWindow()V");
            super.onDetachedFromWindow();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->onDetachedFromWindow()V");
        }
    }

    public static boolean safedk_MoPubView_onInterceptTouchEvent_999a25575234dc6b191d2d015cc9b7fa(MoPubView p0, MotionEvent p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(p1);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zOnInterceptTouchEvent;
    }

    public static void safedk_MoPubView_onWindowFocusChanged_91f6dbec58467c52c18a22ff91fbb94e(MoPubView p0, boolean p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->onWindowFocusChanged(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->onWindowFocusChanged(Z)V");
            super.onWindowFocusChanged(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->onWindowFocusChanged(Z)V");
        }
    }

    public static void safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(MoPubView p0, String p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
            super.setAdUnitId(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(MoPubView p0, String p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
            super.setKeywords(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MraidBridge$MraidWebView_loadUrl_6c24b88d583a2562fb3b6cabb0b82d58(WebView p0, String p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mraid/MraidBridge$MraidWebView;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$MraidWebView;->loadUrl(Ljava/lang/String;)V");
            MoPubNetworkBridge.webviewLoadUrl(p0, p1);
            startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$MraidWebView;->loadUrl(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MraidBridge$MraidWebView_setBackgroundColor_5292b8b7b3d9b40aee7af16325cdc518(MraidBridge.MraidWebView p0, int p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mraid/MraidBridge$MraidWebView;->setBackgroundColor(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$MraidWebView;->setBackgroundColor(I)V");
            p0.setBackgroundColor(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$MraidWebView;->setBackgroundColor(I)V");
        }
    }

    public static MoPubErrorCode safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() {
        Logger.d("MoPub|SafeDK: SField> Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (MoPubErrorCode) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/MoPubErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        MoPubErrorCode moPubErrorCode = MoPubErrorCode.NO_FILL;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        return moPubErrorCode;
    }

    private synchronized void setPositions(String s) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->setPositions(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setPositions(Ljava/lang/String;)V");
            safedk_TransparentAdView_setPositions_e004948ba63673cb81b5f592ded76a25(s);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setPositions(Ljava/lang/String;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View v, ViewGroup.LayoutParams lp) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.addView(v, lp);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_TransparentAdView_addView_239a8173bd46c239a9e8b1dd62a33880(v, lp);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
    }

    synchronized void cleanUp() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->cleanUp()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->cleanUp()V");
            safedk_TransparentAdView_cleanUp_542c338de52d3cc813274c3bd1bf2084();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->cleanUp()V");
        }
    }

    public void clearRootListener(Activity activity) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->clearRootListener(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->clearRootListener(Landroid/app/Activity;)V");
            safedk_TransparentAdView_clearRootListener_9af75d336eccacaaef2b6d6d4e89fc73(activity);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->clearRootListener(Landroid/app/Activity;)V");
        }
    }

    public void close() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->close()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->close()V");
            safedk_TransparentAdView_close_20849d862f79de91267c4588cf41a17e();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->close()V");
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.DialogCallback
    public void close(View v) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->close(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->close(Landroid/view/View;)V");
            safedk_TransparentAdView_close_a5f8fbf2d2875b0ac099508cbef415bb(v);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->close(Landroid/view/View;)V");
        }
    }

    String getName() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->getName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getName()Ljava/lang/String;");
        String strSafedk_TransparentAdView_getName_0d9c0d9d86f4331fab2ee556ab55ce3c = safedk_TransparentAdView_getName_0d9c0d9d86f4331fab2ee556ab55ce3c();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getName()Ljava/lang/String;");
        return strSafedk_TransparentAdView_getName_0d9c0d9d86f4331fab2ee556ab55ce3c;
    }

    public Set<String> getPositions() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->getPositions()Ljava/util/Set;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Set) DexBridge.generateEmptyObject("Ljava/util/Set;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getPositions()Ljava/util/Set;");
        Set<String> setSafedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6 = safedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getPositions()Ljava/util/Set;");
        return setSafedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6;
    }

    public String getProviderKeywords(boolean use13plus) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderKeywords(Z)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderKeywords(Z)Ljava/lang/String;");
        String strSafedk_TransparentAdView_getProviderKeywords_f4188f8857c52dca645eeb59982f9e61 = safedk_TransparentAdView_getProviderKeywords_f4188f8857c52dca645eeb59982f9e61(use13plus);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderKeywords(Z)Ljava/lang/String;");
        return strSafedk_TransparentAdView_getProviderKeywords_f4188f8857c52dca645eeb59982f9e61;
    }

    public String getProviderUnitID(boolean use13plus) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderUnitID(Z)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderUnitID(Z)Ljava/lang/String;");
        String strSafedk_TransparentAdView_getProviderUnitID_a159d8d2a3e74df1c405511013703a51 = safedk_TransparentAdView_getProviderUnitID_a159d8d2a3e74df1c405511013703a51(use13plus);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderUnitID(Z)Ljava/lang/String;");
        return strSafedk_TransparentAdView_getProviderUnitID_a159d8d2a3e74df1c405511013703a51;
    }

    public void hideAd() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->hideAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->hideAd()V");
            safedk_TransparentAdView_hideAd_fb871ac9437054590f388fc571f69e31();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->hideAd()V");
        }
    }

    public boolean is13Plus() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->is13Plus()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->is13Plus()Z");
        boolean zSafedk_TransparentAdView_is13Plus_6d41fbaab51eefa378d701440ca4a0d8 = safedk_TransparentAdView_is13Plus_6d41fbaab51eefa378d701440ca4a0d8();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->is13Plus()Z");
        return zSafedk_TransparentAdView_is13Plus_6d41fbaab51eefa378d701440ca4a0d8;
    }

    public boolean isActive() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
        boolean zSafedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180 = safedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
        return zSafedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180;
    }

    public boolean isPositionInKeywords(String position) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->isPositionInKeywords(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isPositionInKeywords(Ljava/lang/String;)Z");
        boolean zSafedk_TransparentAdView_isPositionInKeywords_992c78b5deef33aaeed3c1a32100076b = safedk_TransparentAdView_isPositionInKeywords_992c78b5deef33aaeed3c1a32100076b(position);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isPositionInKeywords(Ljava/lang/String;)Z");
        return zSafedk_TransparentAdView_isPositionInKeywords_992c78b5deef33aaeed3c1a32100076b;
    }

    public boolean isTransparent() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->isTransparent()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isTransparent()Z");
        boolean zSafedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f = safedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isTransparent()Z");
        return zSafedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f;
    }

    @Override // com.mopub.mobileads.MoPubView
    public void loadAd() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->loadAd()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.loadAd();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->loadAd()V");
        safedk_TransparentAdView_loadAd_2bfd75d4625776d2c89c5c512c00a08b();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->loadAd()V");
    }

    @Override // com.mopub.mobileads.MoPubView
    protected void loadCustomEvent(String customEventClassName, Map<String, String> map) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.loadCustomEvent(customEventClassName, map);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        safedk_TransparentAdView_loadCustomEvent_43b84d637bb844826b89b6d2493837d5(customEventClassName, map);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
    }

    public void mark13Plus(boolean is13Plus) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->mark13Plus(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->mark13Plus(Z)V");
            safedk_TransparentAdView_mark13Plus_2d8c5e8850b7ba23d14547b480ab9e5b(is13Plus);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->mark13Plus(Z)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onAttachedToWindow()V");
        safedk_TransparentAdView_onAttachedToWindow_36920518fba1957b0c6317df2f1afda6();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onAttachedToWindow()V");
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerClicked(MoPubView banner) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerClicked(Lcom/mopub/mobileads/MoPubView;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerClicked(Lcom/mopub/mobileads/MoPubView;)V");
            safedk_TransparentAdView_onBannerClicked_95def713bd363594755667371eae5df9(banner);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerClicked(Lcom/mopub/mobileads/MoPubView;)V");
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerCollapsed(MoPubView banner) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerCollapsed(Lcom/mopub/mobileads/MoPubView;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerCollapsed(Lcom/mopub/mobileads/MoPubView;)V");
            safedk_TransparentAdView_onBannerCollapsed_6e5a1c627ea6418de861672b6773fbe4(banner);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerCollapsed(Lcom/mopub/mobileads/MoPubView;)V");
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerExpanded(MoPubView banner) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerExpanded(Lcom/mopub/mobileads/MoPubView;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerExpanded(Lcom/mopub/mobileads/MoPubView;)V");
            safedk_TransparentAdView_onBannerExpanded_8ba2d096e4f6443816dc169dc3635173(banner);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerExpanded(Lcom/mopub/mobileads/MoPubView;)V");
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerFailed(MoPubView banner, MoPubErrorCode errorCode) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerFailed(Lcom/mopub/mobileads/MoPubView;Lcom/mopub/mobileads/MoPubErrorCode;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerFailed(Lcom/mopub/mobileads/MoPubView;Lcom/mopub/mobileads/MoPubErrorCode;)V");
            safedk_TransparentAdView_onBannerFailed_ae825b92e347fc09085d652015407e9d(banner, errorCode);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerFailed(Lcom/mopub/mobileads/MoPubView;Lcom/mopub/mobileads/MoPubErrorCode;)V");
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerLoaded(MoPubView banner) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerLoaded(Lcom/mopub/mobileads/MoPubView;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerLoaded(Lcom/mopub/mobileads/MoPubView;)V");
            safedk_TransparentAdView_onBannerLoaded_036e0f485c0c4d2a6c6fd4bc254dc30d(banner);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onBannerLoaded(Lcom/mopub/mobileads/MoPubView;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onDetachedFromWindow()V");
        safedk_TransparentAdView_onDetachedFromWindow_3857b5b6de4b2b7e0cdeb9905cec9193();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onDetachedFromWindow()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onInterceptTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_TransparentAdView_onInterceptTouchEvent_8d684a6171c254eceab842dac7628373 = safedk_TransparentAdView_onInterceptTouchEvent_8d684a6171c254eceab842dac7628373(ev);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_TransparentAdView_onInterceptTouchEvent_8d684a6171c254eceab842dac7628373;
    }

    @Override // com.mopub.mobileads.MoPubView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasFocus) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onWindowFocusChanged(hasFocus);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->onWindowFocusChanged(Z)V");
        safedk_TransparentAdView_onWindowFocusChanged_56c9a0f21aa2b677fd1949dd461410c8(hasFocus);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->onWindowFocusChanged(Z)V");
    }

    public void removeAd() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->removeAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->removeAd()V");
            safedk_TransparentAdView_removeAd_00e9636327fe86eb9ef74494a674014b();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->removeAd()V");
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.DialogCallback
    public void removeDialogReference() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->removeDialogReference()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->removeDialogReference()V");
            safedk_TransparentAdView_removeDialogReference_6e725371dffebc5262194f904ffb5aa6();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->removeDialogReference()V");
        }
    }

    @Override // com.mopub.mobileads.MoPubView
    public void setAdUnitId(String id) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.setAdUnitId(id);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
        safedk_TransparentAdView_setAdUnitId_d6a53913b3db05bdb587c28e621352fe(id);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
    }

    @Override // com.mopub.mobileads.MoPubView
    public void setKeywords(String keywords) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.setKeywords(keywords);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
        safedk_TransparentAdView_setKeywords_8bd5d6f031fa49f64474b26677d2acba(keywords);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
    }

    public void setRootListener(Activity activity) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->setRootListener(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setRootListener(Landroid/app/Activity;)V");
            safedk_TransparentAdView_setRootListener_e88e6a8edcb34909d83110432a279348(activity);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setRootListener(Landroid/app/Activity;)V");
        }
    }

    public void setTheme(int theme) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->setTheme(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setTheme(I)V");
            safedk_TransparentAdView_setTheme_58fa11621e6494a58abf91baa61e53fe(theme);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setTheme(I)V");
        }
    }

    public void showAd(String position) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;->showAd(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->showAd(Ljava/lang/String;)V");
            safedk_TransparentAdView_showAd_475c08ba7e618adcaf665082028ce96f(position);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->showAd(Ljava/lang/String;)V");
        }
    }

    static void safedk_TransparentAdView_access$001_cdf3e9f7928fb6b48b11bd7240b3c5b7(TransparentAdView p0, View p1, ViewGroup.LayoutParams p2) {
        if (p1 != null) {
            super.addView(p1, p2);
        }
    }

    static void safedk_TransparentAdView_clinit_18f52475ac03d3601119bb20e8e5f9ef() {
        TAG = com.outfit7.funnetworks.util.Logger.createTag(TransparentAdView.class);
        POSITION_PATTERN = Pattern.compile("(o7_ad_pos[a-zA-Z0-9_]+)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TransparentAdView(Context p1, TransparentAdViewListener p2, StartTimeStats p3) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/ads/premiums/TransparentAdView;-><init>(Landroid/content/Context;Lcom/outfit7/ads/premiums/listeners/TransparentAdViewListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/outfit7/ads/premiums/TransparentAdView;-><init>(Landroid/content/Context;Lcom/outfit7/ads/premiums/listeners/TransparentAdViewListener;)V")) {
            return;
        }
        super(p1);
        this.mBitmapLastCreated = 0L;
        this.mPositions = new HashSet();
        this.mTransparentAdViewListener = p2;
        setAutorefreshEnabled(false);
        setBannerAdListener(this);
    }

    public boolean safedk_TransparentAdView_onInterceptTouchEvent_8d684a6171c254eceab842dac7628373(MotionEvent p0) {
        return !this.mIsTransparent ? safedk_MoPubView_onInterceptTouchEvent_999a25575234dc6b191d2d015cc9b7fa(this, p0) : isEventTargetTransparent(p0);
    }

    private boolean safedk_TransparentAdView_isEventTargetTransparent_3423e79d00dbc83620011e3b4aa60051(MotionEvent p0) {
        boolean z = false;
        synchronized (this) {
            try {
                createViewBitmap();
                if (this.mImage != null && p0 != null && p0.getX() >= 0.0f && p0.getX() < this.mImage.getWidth() && p0.getY() >= 0.0f && p0.getY() < this.mImage.getHeight()) {
                    int color = this.mImage.getPixel((int) p0.getX(), (int) p0.getY());
                    if (Color.alpha(color) <= 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error("MoPubTransparentViewExtension", "Error while checking event target transparency ", (Throwable) e);
            }
        }
        return z;
    }

    private void safedk_TransparentAdView_createViewBitmap_47ace5b2a9cd16eb70cd02441f46dd84() {
        synchronized (this) {
            long currTimestamp = new Date().getTime();
            if (currTimestamp - this.mBitmapLastCreated > 500 && getWidth() > 0 && getHeight() > 0) {
                if (this.mImage == null || this.mImage.getWidth() != getWidth() || this.mImage.getHeight() != getHeight()) {
                    if (this.mImage != null) {
                        this.mImage.recycle();
                    }
                    try {
                        this.mImage = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                        this.mCanvas = new Canvas(this.mImage);
                    } catch (OutOfMemoryError e) {
                        this.mImage = null;
                    }
                }
                if (this.mImage != null) {
                    draw(this.mCanvas);
                    this.mBitmapLastCreated = currTimestamp;
                }
            }
        }
    }

    void safedk_TransparentAdView_cleanUp_542c338de52d3cc813274c3bd1bf2084() {
        synchronized (this) {
            if (this.mImage != null) {
                this.mImage.recycle();
                this.mImage = null;
                this.mCanvas = null;
            }
        }
    }

    public void safedk_TransparentAdView_addView_239a8173bd46c239a9e8b1dd62a33880(final View p0, ViewGroup.LayoutParams p1) {
        MraidBridge.MraidWebView wv = findWebView(p0);
        if (wv != null) {
            safedk_MraidBridge$MraidWebView_setBackgroundColor_5292b8b7b3d9b40aee7af16325cdc518(wv, 0);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Making wv transparent");
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.outfit7.ads.premiums.TransparentAdView.1
            public static void safedk_TransparentAdView_access$001_cdf3e9f7928fb6b48b11bd7240b3c5b7(TransparentAdView p2, View p3, ViewGroup.LayoutParams p4) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->access$001(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->access$001(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
                    TransparentAdView.access$001(p2, p3, p4);
                    startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->access$001(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                safedk_TransparentAdView_access$001_cdf3e9f7928fb6b48b11bd7240b3c5b7(TransparentAdView.this, p0, new FrameLayout.LayoutParams(-1, -1));
            }
        });
    }

    protected void safedk_TransparentAdView_onAttachedToWindow_36920518fba1957b0c6317df2f1afda6() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onAttachedToWindow");
        safedk_MoPubView_onAttachedToWindow_d8a0b8be799c2a456362818f4d039bae(this);
        synchronized (this) {
            this.mAttached++;
        }
        if (!this.mIsTransparent) {
            this.mTransparentAdViewListener.softPause();
        }
        this.mTransparentAdViewListener.floaterAdShown(this.position, this.mIsTransparent);
    }

    protected void safedk_TransparentAdView_onDetachedFromWindow_3857b5b6de4b2b7e0cdeb9905cec9193() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onDetachedFromWindow");
        safedk_MoPubView_onDetachedFromWindow_c8fa91956961abec1d74b2297aa2e391(this);
        synchronized (this) {
            this.mAttached--;
        }
        this.mTransparentAdViewListener.softResume();
        this.mTransparentAdViewListener.floaterAdHidden(this.mIsTransparent);
    }

    public void safedk_TransparentAdView_onWindowFocusChanged_56c9a0f21aa2b677fd1949dd461410c8(boolean p0) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onWindowFocusChanged = %s", (Object) Boolean.valueOf(p0));
        safedk_MoPubView_onWindowFocusChanged_91f6dbec58467c52c18a22ff91fbb94e(this, p0);
    }

    public boolean safedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180() {
        boolean z;
        synchronized (this) {
            z = this.mAttached == 1;
        }
        return z;
    }

    protected void safedk_TransparentAdView_loadCustomEvent_43b84d637bb844826b89b6d2493837d5(String p0, Map<String, String> serverExtras) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "loadCustomEvent");
        com.outfit7.funnetworks.util.Logger.debug(TAG, "customEventClassName = %s", (Object) p0);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "serverExtras = %s", (Object) serverExtras);
        this.mTransparentAdViewListener.resetBannerLoadCheck();
        String html = serverExtras.get(DataKeys.HTML_RESPONSE_BODY_KEY);
        if (html != null) {
            setPositions(html);
            this.mIsTransparent = this.mTransparentAdViewListener.isFloater(this.mPositions);
        }
        safedk_MoPubView_loadCustomEvent_f242516a7348f1bccd880ec7c21408d1(this, p0, serverExtras);
    }

    public void safedk_TransparentAdView_close_20849d862f79de91267c4588cf41a17e() {
        close(((Activity) getContext()).findViewById(R.id.content));
    }

    public void safedk_TransparentAdView_close_a5f8fbf2d2875b0ac099508cbef415bb(View p0) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "close, v  = %s", (Object) p0);
        MraidBridge.MraidWebView wv = findWebView(p0);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "close, wv = %s", (Object) wv);
        if (wv != null) {
            safedk_MraidBridge$MraidWebView_loadUrl_6c24b88d583a2562fb3b6cabb0b82d58(wv, "javascript:mraid.close()");
        }
    }

    private static MraidBridge.MraidWebView safedk_TransparentAdView_findWebView_2e5602f03f968b38d4b3be876618aa5e(View p0) {
        if (p0 instanceof MraidBridge.MraidWebView) {
            return (MraidBridge.MraidWebView) p0;
        }
        if (!(p0 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup vg = (ViewGroup) p0;
        for (int i = vg.getChildCount() - 1; i >= 0; i--) {
            MraidBridge.MraidWebView vv = findWebView(vg.getChildAt(i));
            if (vv != null) {
                return vv;
            }
        }
        return null;
    }

    private void safedk_TransparentAdView_moveToDlg_1969b448b0d4ed295d4fe73b5cb52a97(ViewGroup p0, View p1) {
        p0.removeView(p1);
        if (this.mIsTransparent) {
            this.mFloaterDialog = new FloaterDialog(getContext(), this.theme, this);
        }
        this.mFloaterDialog.addView(p1);
        if (this.mIsTransparent) {
            this.mFloaterDialog.show();
        }
    }

    public void safedk_TransparentAdView_removeDialogReference_6e725371dffebc5262194f904ffb5aa6() {
        this.mFloaterDialog = null;
    }

    public void safedk_TransparentAdView_showAd_475c08ba7e618adcaf665082028ce96f(String p0) {
        this.position = p0;
        if (this.mIsTransparent) {
            ViewGroup root = (ViewGroup) ((Activity) getContext()).findViewById(R.id.content);
            if (this != null) {
                root.addView(this);
                return;
            }
            return;
        }
        this.mFloaterDialog = new FloaterDialog(getContext(), this.theme, this);
        this.mFloaterDialog.addView(this);
        this.mFloaterDialog.show();
    }

    public void safedk_TransparentAdView_hideAd_fb871ac9437054590f388fc571f69e31() {
        if (this.mFloaterDialog == null) {
            close();
        } else {
            this.mFloaterDialog.close();
        }
    }

    public void safedk_TransparentAdView_removeAd_00e9636327fe86eb9ef74494a674014b() {
        ViewParent v = getParent();
        if (v != null) {
            ((ViewGroup) v).removeView(this);
        }
        cleanUp();
    }

    public void safedk_TransparentAdView_mark13Plus_2d8c5e8850b7ba23d14547b480ab9e5b(boolean p0) {
        this.is13Plus = p0;
    }

    public boolean safedk_TransparentAdView_is13Plus_6d41fbaab51eefa378d701440ca4a0d8() {
        return this.is13Plus;
    }

    String safedk_TransparentAdView_getName_0d9c0d9d86f4331fab2ee556ab55ce3c() {
        return "mopub" + (this.is13Plus ? "-13plus" : "");
    }

    private void safedk_TransparentAdView_setPositions_e004948ba63673cb81b5f592ded76a25(String p0) {
        synchronized (this) {
            Matcher m = POSITION_PATTERN.matcher(p0);
            this.mPositions.clear();
            while (m.find()) {
                this.mPositions.add(m.group(1));
            }
            int floater = 0;
            int nonFloater = 0;
            for (String pos : this.mPositions) {
                Set<String> spos = new HashSet<>();
                spos.add(pos);
                if (this.mTransparentAdViewListener.isFloater(spos)) {
                    floater++;
                } else {
                    nonFloater++;
                }
            }
            if (floater > 0 && nonFloater > 0) {
                this.mPositions.clear();
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "mPositions = %s", (Object) this.mPositions);
        }
    }

    public boolean safedk_TransparentAdView_isPositionInKeywords_992c78b5deef33aaeed3c1a32100076b(String p0) {
        if (!this.mTransparentAdViewListener.positionInKeywords(p0, this.mPositions)) {
            return false;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Won't show, requested position: %s, available mPositions: %s", p0, this.mPositions);
        return true;
    }

    public void safedk_TransparentAdView_setKeywords_8bd5d6f031fa49f64474b26677d2acba(String p0) {
        safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(this, p0);
    }

    public void safedk_TransparentAdView_loadAd_2bfd75d4625776d2c89c5c512c00a08b() {
        safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(this);
    }

    public void safedk_TransparentAdView_setAdUnitId_d6a53913b3db05bdb587c28e621352fe(String p0) {
        safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(this, p0);
    }

    public void safedk_TransparentAdView_setTheme_58fa11621e6494a58abf91baa61e53fe(int p0) {
        this.theme = p0;
    }

    public boolean safedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f() {
        return this.mIsTransparent;
    }

    public Set<String> safedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6() {
        return this.mPositions;
    }

    public void safedk_TransparentAdView_onBannerLoaded_036e0f485c0c4d2a6c6fd4bc254dc30d(MoPubView p0) {
        this.mTransparentAdViewListener.onBannerLoaded();
    }

    public void safedk_TransparentAdView_onBannerFailed_ae825b92e347fc09085d652015407e9d(MoPubView p0, MoPubErrorCode p1) {
        this.mTransparentAdViewListener.onBannerFailed(p1 == safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() ? O7LoadStatus.NO_FILL : O7LoadStatus.OTHER);
    }

    public void safedk_TransparentAdView_onBannerClicked_95def713bd363594755667371eae5df9(MoPubView p0) {
        this.mTransparentAdViewListener.onBannerClicked();
    }

    public void safedk_TransparentAdView_onBannerExpanded_8ba2d096e4f6443816dc169dc3635173(MoPubView p0) {
        this.mTransparentAdViewListener.onBannerExpanded();
    }

    public void safedk_TransparentAdView_onBannerCollapsed_6e5a1c627ea6418de861672b6773fbe4(MoPubView p0) {
        this.mTransparentAdViewListener.onBannerCollapsed(safedk_MoPubView_getActivity_22bdd43998c465222baeaeaf4aa5a586(p0));
    }

    public void safedk_TransparentAdView_setRootListener_e88e6a8edcb34909d83110432a279348(Activity p0) {
        ViewGroup root = (ViewGroup) p0.findViewById(R.id.content);
        root.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.outfit7.ads.premiums.TransparentAdView.2
            public static String safedk_TransparentAdView_access$100_46e5287a82d65da5cff91108c8cd7e96() {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->access$100()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->access$100()Ljava/lang/String;");
                String strAccess$100 = TransparentAdView.access$100();
                startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->access$100()Ljava/lang/String;");
                return strAccess$100;
            }

            public static void safedk_TransparentAdView_access$200_6ba36da541b7b050d27d0327432fce45(TransparentAdView p1, ViewGroup p2, View p3) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->access$200(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/ViewGroup;Landroid/view/View;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->access$200(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/ViewGroup;Landroid/view/View;)V");
                    TransparentAdView.access$200(p1, p2, p3);
                    startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->access$200(Lcom/outfit7/ads/premiums/TransparentAdView;Landroid/view/ViewGroup;Landroid/view/View;)V");
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View parent, View child) {
                com.outfit7.funnetworks.util.Logger.debug(safedk_TransparentAdView_access$100_46e5287a82d65da5cff91108c8cd7e96(), "+ %s > %s", parent, child);
                if (child instanceof CloseableLayout) {
                    safedk_TransparentAdView_access$200_6ba36da541b7b050d27d0327432fce45(TransparentAdView.this, (ViewGroup) parent, child);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View parent, View child) {
                com.outfit7.funnetworks.util.Logger.debug(safedk_TransparentAdView_access$100_46e5287a82d65da5cff91108c8cd7e96(), "- %s > %s", parent, child);
            }
        });
    }

    public void safedk_TransparentAdView_clearRootListener_9af75d336eccacaaef2b6d6d4e89fc73(Activity p0) {
        ViewGroup root = (ViewGroup) p0.findViewById(R.id.content);
        root.setOnHierarchyChangeListener(null);
    }

    public String safedk_TransparentAdView_getProviderKeywords_f4188f8857c52dca645eeb59982f9e61(boolean p0) {
        return MoPubAdProvider.stringifyKeywordParams(MoPubAdProvider.getKeywordParams(p0));
    }

    public String safedk_TransparentAdView_getProviderUnitID_a159d8d2a3e74df1c405511013703a51(boolean p0) {
        if (O7Ads.isTestMode()) {
            return FloaterPlacements.testPremInterstitialUnitID;
        }
        return p0 ? FloaterPlacements.premInterstitialUnitID13Plus : FloaterPlacements.premInterstitialUnitID;
    }
}
