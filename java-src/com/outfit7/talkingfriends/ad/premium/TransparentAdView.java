package com.outfit7.talkingfriends.ad.premium;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mopub.mobileads.MoPubView;
import com.mopub.mraid.MraidBridge;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class TransparentAdView extends MoPubView {
    private int attached;
    private long bitmapLastCreated;
    private Canvas c;
    private PremiumDialog dlg;
    private Bitmap image;
    private boolean is13Plus;
    protected boolean isTransparent;
    protected String position;
    private int positionInWaterfall;
    private int theme;

    /* JADX WARN: Illegal instructions before constructor call */
    public TransparentAdView(Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ void access$001(TransparentAdView x0, View x1, ViewGroup.LayoutParams x2) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$001(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$001(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
            safedk_TransparentAdView_access$001_7bb47e3be7e040eb5070a0c2b284f35b(x0, x1, x2);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$001(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        }
    }

    static /* synthetic */ PremiumDialog access$102(TransparentAdView x0, PremiumDialog x1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$102(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;)Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (PremiumDialog) DexBridge.generateEmptyObject("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$102(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;)Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
        PremiumDialog premiumDialog = x0.dlg = x1;
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$102(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;)Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
        return premiumDialog;
    }

    static /* synthetic */ int access$200(TransparentAdView x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$200(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;)I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$200(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;)I");
        int i = x0.theme;
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$200(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;)I");
        return i;
    }

    private synchronized void createViewBitmap() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->createViewBitmap()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->createViewBitmap()V");
            safedk_TransparentAdView_createViewBitmap_40d4805eb70b75a7017069c0f649c29a();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->createViewBitmap()V");
        }
    }

    private static MraidBridge.MraidWebView findWebView(View v) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->findWebView(Landroid/view/View;)Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (MraidBridge.MraidWebView) DexBridge.generateEmptyObject("Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->findWebView(Landroid/view/View;)Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        MraidBridge.MraidWebView mraidWebViewSafedk_TransparentAdView_findWebView_710fe387ff8a4f4427a769217ce11358 = safedk_TransparentAdView_findWebView_710fe387ff8a4f4427a769217ce11358(v);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->findWebView(Landroid/view/View;)Lcom/mopub/mraid/MraidBridge$MraidWebView;");
        return mraidWebViewSafedk_TransparentAdView_findWebView_710fe387ff8a4f4427a769217ce11358;
    }

    private synchronized boolean isEventTargetTransparent(MotionEvent ev) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isEventTargetTransparent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isEventTargetTransparent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_TransparentAdView_isEventTargetTransparent_81a80810bd455086ca3f3e41831dc2f6 = safedk_TransparentAdView_isEventTargetTransparent_81a80810bd455086ca3f3e41831dc2f6(ev);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isEventTargetTransparent(Landroid/view/MotionEvent;)Z");
        return zSafedk_TransparentAdView_isEventTargetTransparent_81a80810bd455086ca3f3e41831dc2f6;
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

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View v, ViewGroup.LayoutParams lp) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.addView(v, lp);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_TransparentAdView_addView_e795e1389355bd0e6a46390b2e86ef04(v, lp);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
    }

    synchronized void cleanUp() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->cleanUp()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->cleanUp()V");
            safedk_TransparentAdView_cleanUp_da76149882c13d7530b3989dcaa19a79();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->cleanUp()V");
        }
    }

    void clicked() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->clicked()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->clicked()V");
            safedk_TransparentAdView_clicked_8cb899f9cf6f8d4908adccdb71880b5b();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->clicked()V");
        }
    }

    void close() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close()V");
            safedk_TransparentAdView_close_f9745a44d5fa17d2bdfec72c7e58cf8d();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close()V");
        }
    }

    void close(View v) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close(Landroid/view/View;)V");
            safedk_TransparentAdView_close_a7be033fc4d7c270c98fa8abd968a528(v);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close(Landroid/view/View;)V");
        }
    }

    String getName() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
        String strSafedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e = safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
        return strSafedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e;
    }

    void hideAd() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->hideAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->hideAd()V");
            safedk_TransparentAdView_hideAd_7d7d90db16accff7d3c52e7197eaf172();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->hideAd()V");
        }
    }

    boolean is13Plus() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->is13Plus()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->is13Plus()Z");
        boolean zSafedk_TransparentAdView_is13Plus_2f066d7b72b5b6d7a7d80059c58f376e = safedk_TransparentAdView_is13Plus_2f066d7b72b5b6d7a7d80059c58f376e();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->is13Plus()Z");
        return zSafedk_TransparentAdView_is13Plus_2f066d7b72b5b6d7a7d80059c58f376e;
    }

    boolean isActive() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
        boolean zSafedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd = safedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
        return zSafedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd;
    }

    boolean isTransparent() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isTransparent()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isTransparent()Z");
        boolean zSafedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0 = safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isTransparent()Z");
        return zSafedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0;
    }

    void mark13Plus(boolean is13Plus) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->mark13Plus(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->mark13Plus(Z)V");
            safedk_TransparentAdView_mark13Plus_db554d894c3e09619ab8702be0903736(is13Plus);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->mark13Plus(Z)V");
        }
    }

    void markPositionInWaterfall(int positionInWaterfall) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->markPositionInWaterfall(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->markPositionInWaterfall(I)V");
            safedk_TransparentAdView_markPositionInWaterfall_50856f6feaf45c9c103c0d63304d4213(positionInWaterfall);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->markPositionInWaterfall(I)V");
        }
    }

    void moveToDlg(ViewGroup vg, View v) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
            safedk_TransparentAdView_moveToDlg_53a26da2b23fd69206275d7993e77533(vg, v);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onAttachedToWindow()V");
        safedk_TransparentAdView_onAttachedToWindow_1357b69e9f1cafc7013406c75317345d();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onDetachedFromWindow()V");
        safedk_TransparentAdView_onDetachedFromWindow_47446b18df4944385fdb866681fe5133();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onDetachedFromWindow()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onInterceptTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_TransparentAdView_onInterceptTouchEvent_b9a75619aabfc83ddf3f16c3b852ee9b = safedk_TransparentAdView_onInterceptTouchEvent_b9a75619aabfc83ddf3f16c3b852ee9b(ev);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_TransparentAdView_onInterceptTouchEvent_b9a75619aabfc83ddf3f16c3b852ee9b;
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
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onWindowFocusChanged(hasFocus);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onWindowFocusChanged(Z)V");
        safedk_TransparentAdView_onWindowFocusChanged_9c161c0809d713f39f071c2252ab13e7(hasFocus);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onWindowFocusChanged(Z)V");
    }

    int positionInWaterfall() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
        int iSafedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07 = safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
        return iSafedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07;
    }

    void removeAd() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->removeAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->removeAd()V");
            safedk_TransparentAdView_removeAd_9ae151c3243e86ed214296e030ac3a91();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->removeAd()V");
        }
    }

    void setTheme(int theme) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setTheme(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setTheme(I)V");
            safedk_TransparentAdView_setTheme_958ea68af4ae57613552ccb50f1241ef(theme);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setTheme(I)V");
        }
    }

    void showAd(String position) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->showAd(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->showAd(Ljava/lang/String;)V");
            safedk_TransparentAdView_showAd_2fef2cf498affb3dfe0e08bd00cbfab9(position);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->showAd(Ljava/lang/String;)V");
        }
    }

    static void safedk_TransparentAdView_access$001_7bb47e3be7e040eb5070a0c2b284f35b(TransparentAdView p0, View p1, ViewGroup.LayoutParams p2) {
        if (p1 != null) {
            super.addView(p1, p2);
        }
    }

    boolean safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0() {
        return this.isTransparent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TransparentAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.bitmapLastCreated = 0L;
        }
    }

    public boolean safedk_TransparentAdView_onInterceptTouchEvent_b9a75619aabfc83ddf3f16c3b852ee9b(MotionEvent p0) {
        return !this.isTransparent ? safedk_MoPubView_onInterceptTouchEvent_999a25575234dc6b191d2d015cc9b7fa(this, p0) : isEventTargetTransparent(p0);
    }

    private boolean safedk_TransparentAdView_isEventTargetTransparent_81a80810bd455086ca3f3e41831dc2f6(MotionEvent p0) {
        boolean z = false;
        synchronized (this) {
            try {
                createViewBitmap();
                if (this.image != null && p0 != null && p0.getX() >= 0.0f && p0.getX() < this.image.getWidth() && p0.getY() >= 0.0f && p0.getY() < this.image.getHeight()) {
                    int color = this.image.getPixel((int) p0.getX(), (int) p0.getY());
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

    private void safedk_TransparentAdView_createViewBitmap_40d4805eb70b75a7017069c0f649c29a() {
        synchronized (this) {
            long currTimestamp = new Date().getTime();
            if (currTimestamp - this.bitmapLastCreated > 500 && getWidth() > 0 && getHeight() > 0) {
                if (this.image == null || this.image.getWidth() != getWidth() || this.image.getHeight() != getHeight()) {
                    if (this.image != null) {
                        this.image.recycle();
                    }
                    try {
                        this.image = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                        this.c = new Canvas(this.image);
                    } catch (OutOfMemoryError e) {
                        this.image = null;
                    }
                }
                if (this.image != null) {
                    draw(this.c);
                    this.bitmapLastCreated = currTimestamp;
                }
            }
        }
    }

    void safedk_TransparentAdView_cleanUp_da76149882c13d7530b3989dcaa19a79() {
        synchronized (this) {
            if (this.image != null) {
                this.image.recycle();
                this.image = null;
                this.c = null;
            }
        }
    }

    public void safedk_TransparentAdView_addView_e795e1389355bd0e6a46390b2e86ef04(final View p0, ViewGroup.LayoutParams p1) {
        MraidBridge.MraidWebView wv = findWebView(p0);
        if (wv != null) {
            safedk_MraidBridge$MraidWebView_setBackgroundColor_5292b8b7b3d9b40aee7af16325cdc518(wv, 0);
            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Making wv transparent");
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.TransparentAdView.1
            public static void safedk_TransparentAdView_access$001_7bb47e3be7e040eb5070a0c2b284f35b(TransparentAdView p2, View p3, ViewGroup.LayoutParams p4) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$001(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$001(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
                    TransparentAdView.access$001(p2, p3, p4);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$001(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                safedk_TransparentAdView_access$001_7bb47e3be7e040eb5070a0c2b284f35b(TransparentAdView.this, p0, new FrameLayout.LayoutParams(-1, -1));
            }
        });
    }

    protected void safedk_TransparentAdView_onAttachedToWindow_1357b69e9f1cafc7013406c75317345d() {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "onAttachedToWindow");
        safedk_MoPubView_onAttachedToWindow_d8a0b8be799c2a456362818f4d039bae(this);
        synchronized (this) {
            this.attached++;
        }
    }

    protected void safedk_TransparentAdView_onDetachedFromWindow_47446b18df4944385fdb866681fe5133() {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "onDetachedFromWindow");
        safedk_MoPubView_onDetachedFromWindow_c8fa91956961abec1d74b2297aa2e391(this);
        synchronized (this) {
            this.attached--;
        }
    }

    public void safedk_TransparentAdView_onWindowFocusChanged_9c161c0809d713f39f071c2252ab13e7(boolean p0) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "onWindowFocusChanged = %s", (Object) Boolean.valueOf(p0));
        safedk_MoPubView_onWindowFocusChanged_91f6dbec58467c52c18a22ff91fbb94e(this, p0);
    }

    boolean safedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd() {
        boolean z;
        synchronized (this) {
            z = this.attached == 1;
        }
        return z;
    }

    void safedk_TransparentAdView_close_f9745a44d5fa17d2bdfec72c7e58cf8d() {
        close(((Activity) getContext()).findViewById(R.id.content));
    }

    void safedk_TransparentAdView_close_a7be033fc4d7c270c98fa8abd968a528(View p0) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "close, v  = %s", (Object) p0);
        MraidBridge.MraidWebView wv = findWebView(p0);
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "close, wv = %s", (Object) wv);
        if (wv != null) {
            safedk_MraidBridge$MraidWebView_loadUrl_6c24b88d583a2562fb3b6cabb0b82d58(wv, "javascript:mraid.close()");
        }
    }

    private static MraidBridge.MraidWebView safedk_TransparentAdView_findWebView_710fe387ff8a4f4427a769217ce11358(View p0) {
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

    /* JADX INFO: loaded from: classes3.dex */
    private class PremiumDialog extends Dialog {
        private PremiumFrameLayout fl;
        private Activity main;

        public static int safedk_TransparentAdView_access$200_26a3b3ff51e8a8077149a8d1616ff401(TransparentAdView p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$200(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;)I");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$200(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;)I");
            int iAccess$200 = TransparentAdView.access$200(p0);
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$200(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;)I");
            return iAccess$200;
        }

        public static void safedk_TransparentAdView_close_a7be033fc4d7c270c98fa8abd968a528(TransparentAdView p0, View p1) {
            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close(Landroid/view/View;)V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close(Landroid/view/View;)V");
                p0.close(p1);
                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close(Landroid/view/View;)V");
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        private class PremiumFrameLayout extends FrameLayout {
            public static PremiumDialog safedk_TransparentAdView_access$102_2d2715da13c6e8da763fa760eace210c(TransparentAdView p0, PremiumDialog p1) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$102(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;)Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return (PremiumDialog) DexBridge.generateEmptyObject("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$102(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;)Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
                PremiumDialog premiumDialogAccess$102 = TransparentAdView.access$102(p0, p1);
                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->access$102(Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;)Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView$PremiumDialog;");
                return premiumDialogAccess$102;
            }

            PremiumFrameLayout(Context ctx) {
                super(ctx);
            }

            @Override // android.view.ViewGroup
            public void addView(View v) {
                if (v != null) {
                    super.addView(v);
                }
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "addView = %s", (Object) v);
            }

            @Override // android.view.ViewGroup, android.view.ViewManager
            public void removeView(View v) {
                super.removeView(v);
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "removeView = %s", (Object) v);
                PremiumDialog.this.dismiss();
                safedk_TransparentAdView_access$102_2d2715da13c6e8da763fa760eace210c(TransparentAdView.this, null);
            }
        }

        PremiumDialog(Context ctx) {
            super(ctx, safedk_TransparentAdView_access$200_26a3b3ff51e8a8077149a8d1616ff401(TransparentAdView.this) == 0 ? R.style.Theme.Translucent.NoTitleBar.Fullscreen : safedk_TransparentAdView_access$200_26a3b3ff51e8a8077149a8d1616ff401(TransparentAdView.this));
            this.main = (Activity) ctx;
            this.fl = new PremiumFrameLayout(getContext());
            setContentView(this.fl, new ViewGroup.LayoutParams(-1, -1));
            setCancelable(false);
            setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.talkingfriends.ad.premium.TransparentAdView.PremiumDialog.1
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                    return keyCode == 84 && event.getRepeatCount() == 0;
                }
            });
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            getWindow().setFlags(16777216, 16777216);
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        void addView(View v) {
            PremiumFrameLayout premiumFrameLayout = this.fl;
            if (v != null) {
                premiumFrameLayout.addView(v);
            }
        }

        void removeView(View v) {
            this.fl.removeView(v);
        }

        @Override // android.app.Dialog
        public void show() {
            getWindow().setFlags(8, 8);
            getWindow().getDecorView().setSystemUiVisibility(this.main.getWindow().getDecorView().getSystemUiVisibility());
            super.show();
            getWindow().clearFlags(8);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            close();
        }

        void close() {
            safedk_TransparentAdView_close_a7be033fc4d7c270c98fa8abd968a528(TransparentAdView.this, this.fl);
        }
    }

    void safedk_TransparentAdView_moveToDlg_53a26da2b23fd69206275d7993e77533(ViewGroup p0, View p1) {
        p0.removeView(p1);
        if (this.isTransparent) {
            this.dlg = new PremiumDialog(getContext());
        }
        this.dlg.addView(p1);
        if (this.isTransparent) {
            this.dlg.show();
        }
    }

    void safedk_TransparentAdView_showAd_2fef2cf498affb3dfe0e08bd00cbfab9(String p0) {
        this.position = p0;
        if (this.isTransparent) {
            ViewGroup root = (ViewGroup) ((Activity) getContext()).findViewById(R.id.content);
            if (this != null) {
                root.addView(this);
                return;
            }
            return;
        }
        this.dlg = new PremiumDialog(getContext());
        this.dlg.addView(this);
        this.dlg.show();
    }

    void safedk_TransparentAdView_hideAd_7d7d90db16accff7d3c52e7197eaf172() {
        if (this.dlg == null) {
            close();
        } else {
            this.dlg.close();
        }
    }

    void safedk_TransparentAdView_removeAd_9ae151c3243e86ed214296e030ac3a91() {
        ViewParent v = getParent();
        if (v != null) {
            ((ViewGroup) v).removeView(this);
        }
        cleanUp();
    }

    void safedk_TransparentAdView_setTheme_958ea68af4ae57613552ccb50f1241ef(int p0) {
        this.theme = p0;
    }

    void safedk_TransparentAdView_markPositionInWaterfall_50856f6feaf45c9c103c0d63304d4213(int p0) {
        this.positionInWaterfall = p0;
    }

    int safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07() {
        return this.positionInWaterfall;
    }

    void safedk_TransparentAdView_mark13Plus_db554d894c3e09619ab8702be0903736(boolean p0) {
        this.is13Plus = p0;
    }

    boolean safedk_TransparentAdView_is13Plus_2f066d7b72b5b6d7a7d80059c58f376e() {
        return this.is13Plus;
    }

    String safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e() {
        return "mopub" + (this.is13Plus ? "-13plus" : "");
    }

    void safedk_TransparentAdView_clicked_8cb899f9cf6f8d4908adccdb71880b5b() {
    }
}
