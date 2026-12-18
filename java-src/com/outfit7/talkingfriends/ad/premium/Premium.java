package com.outfit7.talkingfriends.ad.premium;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mopub.common.CloseableLayout;
import com.mopub.common.DataKeys;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubView;
import com.my.target.be;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdInterfaces;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.AdProviderBase;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.MoPubAdProvider;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class Premium implements MoPubView.BannerAdListener, BaseAdManager.OnBackPressedListener {
    private static final Pattern POSITION_PATTERN = Pattern.compile("(o7_ad_pos[a-zA-Z0-9_]+)");
    private static ScheduledExecutorService pool = Executors.newSingleThreadScheduledExecutor();
    private PremiumHiddenCallback adHiddenCallback;
    private PremiumLoadFailedCallback adLoadFailedCallback;
    private PremiumShownCallback adShownCallback;
    private TransparentAdView adView;
    private int bannerLoaded;
    private AdInterfaces.FloaterListener floaterListener;
    private String installedApps;
    private JSONResponse jsonResponse;
    private long lastAdDelivered;
    private long lastAdReceived;
    private Listener listener;
    private int paused;
    private long tmLoadStarted;
    private Toast toast;
    private long firstRunTime = System.currentTimeMillis();
    private Set<String> positions = new HashSet();
    private Lock adReceivedLock = new ReentrantLock();
    private Condition adReceivedCond = this.adReceivedLock.newCondition();
    private ThreadLocal<Boolean> isSoftPausing = new ThreadLocal<Boolean>() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.3
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Boolean initialValue() {
            return false;
        }
    };
    private BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();

    /* JADX INFO: loaded from: classes4.dex */
    public interface AdLoadedListener {
        void adLoaded();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface Listener {
        void adContracted();

        void adExpanded();
    }

    public static void safedk_TransparentAdView_clicked_8cb899f9cf6f8d4908adccdb71880b5b(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->clicked()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->clicked()V");
            p0.clicked();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->clicked()V");
        }
    }

    public static void safedk_TransparentAdView_close_f9745a44d5fa17d2bdfec72c7e58cf8d(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->close()V");
        }
    }

    public static String safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
        String name = p0.getName();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
        return name;
    }

    public static boolean safedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
        boolean zIsActive = p0.isActive();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
        return zIsActive;
    }

    public static boolean safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isTransparent()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isTransparent()Z");
        boolean zIsTransparent = p0.isTransparent();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isTransparent()Z");
        return zIsTransparent;
    }

    public static int safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
        int iPositionInWaterfall = p0.positionInWaterfall();
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
        return iPositionInWaterfall;
    }

    public static void safedk_TransparentAdView_removeAd_9ae151c3243e86ed214296e030ac3a91(TransparentAdView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->removeAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->removeAd()V");
            p0.removeAd();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->removeAd()V");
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

    public Premium() {
        init();
        setup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setPositions(String s) {
        Matcher m = POSITION_PATTERN.matcher(s);
        this.positions.clear();
        while (m.find()) {
            this.positions.add(m.group(1));
        }
        int floater = 0;
        int nonFloater = 0;
        for (String pos : this.positions) {
            Set<String> spos = new HashSet<>();
            spos.add(pos);
            if (this.adManagerCallback.isFloater(spos)) {
                floater++;
            } else {
                nonFloater++;
            }
        }
        if (floater > 0 && nonFloater > 0) {
            this.positions.clear();
        }
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "positions = %s", (Object) this.positions);
    }

    public synchronized void setup() {
        Activity main = this.adManagerCallback.getActivity();
        try {
            this.jsonResponse = (JSONResponse) Util.JSONToObj(main, GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
        } catch (IOException e) {
        }
        if (this.jsonResponse == null) {
            this.jsonResponse = new JSONResponse();
        }
    }

    private void init() {
        final Activity main = this.adManagerCallback.getActivity();
        main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.1
            public static void safedk_TransparentAdView_setAutorefreshEnabled_153c036a7e9659c443b8eb5b09e0d092(TransparentAdView p0, boolean p1) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setAutorefreshEnabled(Z)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setAutorefreshEnabled(Z)V");
                    p0.setAutorefreshEnabled(p1);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setAutorefreshEnabled(Z)V");
                }
            }

            public static void safedk_TransparentAdView_setBannerAdListener_416b5e8b07a6aeef94a403b2f4101075(TransparentAdView p0, MoPubView.BannerAdListener p1) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                    p0.setBannerAdListener(p1);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                }
            }

            /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.premium.Premium$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes2.dex */
            class C01801 extends TransparentAdView {
                final /* synthetic */ AnonymousClass1 this$1;
                private long tmShown;

                /* JADX WARN: Illegal instructions before constructor call */
                C01801(AnonymousClass1 this$1, Context context) {
                    Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/premium/Premium$1;Landroid/content/Context;)V");
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    this(this$1, context, startTimeStats);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/premium/Premium$1;Landroid/content/Context;)V");
                }

                public static String safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(TransparentAdView p0) {
                    Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
                    String name = p0.getName();
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
                    return name;
                }

                public static void safedk_TransparentAdView_loadCustomEvent_e0cb44da203cb841f05703d970386e77(TransparentAdView p0, String p1, Map p2) {
                    Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
                        super.loadCustomEvent(p1, p2);
                        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
                    }
                }

                public static void safedk_TransparentAdView_onAttachedToWindow_1357b69e9f1cafc7013406c75317345d(TransparentAdView p0) {
                    Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onAttachedToWindow()V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onAttachedToWindow()V");
                        super.onAttachedToWindow();
                        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onAttachedToWindow()V");
                    }
                }

                public static void safedk_TransparentAdView_onDetachedFromWindow_47446b18df4944385fdb866681fe5133(TransparentAdView p0) {
                    Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onDetachedFromWindow()V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onDetachedFromWindow()V");
                        super.onDetachedFromWindow();
                        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->onDetachedFromWindow()V");
                    }
                }

                public static int safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(TransparentAdView p0) {
                    Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        return 0;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
                    int iPositionInWaterfall = p0.positionInWaterfall();
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
                    return iPositionInWaterfall;
                }

                @Override // com.outfit7.talkingfriends.ad.premium.TransparentAdView
                void clicked() {
                    Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->clicked()V");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        super.clicked();
                        return;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->clicked()V");
                    safedk_Premium$1$1_clicked_6e312ee8185fe273df1d75ffd59c432b();
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->clicked()V");
                }

                @Override // com.mopub.mobileads.MoPubView
                protected void loadCustomEvent(String customEventClassName, Map<String, String> map) {
                    Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        super.loadCustomEvent(customEventClassName, map);
                        return;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
                    safedk_Premium$1$1_loadCustomEvent_348aaa33e161abdfbcd05a13a0440a44(customEventClassName, map);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
                }

                @Override // com.outfit7.talkingfriends.ad.premium.TransparentAdView, android.view.ViewGroup, android.view.View
                protected void onAttachedToWindow() {
                    Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->onAttachedToWindow()V");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        super.onAttachedToWindow();
                        return;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->onAttachedToWindow()V");
                    safedk_Premium$1$1_onAttachedToWindow_4135ae4077003cf6db44358e20a1d539();
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->onAttachedToWindow()V");
                }

                @Override // com.outfit7.talkingfriends.ad.premium.TransparentAdView, android.view.ViewGroup, android.view.View
                protected void onDetachedFromWindow() {
                    Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->onDetachedFromWindow()V");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        super.onDetachedFromWindow();
                        return;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->onDetachedFromWindow()V");
                    safedk_Premium$1$1_onDetachedFromWindow_35d61ea2e525abb4c8d037e31e60392a();
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;->onDetachedFromWindow()V");
                }

                @Override // com.outfit7.talkingfriends.ad.premium.TransparentAdView, com.mopub.mobileads.MoPubView, android.widget.FrameLayout, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                    } else {
                        setMeasuredDimension(0, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                private C01801(AnonymousClass1 p1, Context p2, StartTimeStats p3) {
                    super(p2);
                    Logger.d("MoPub|SafeDK: Execution> Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/premium/Premium$1;Landroid/content/Context;)V");
                    if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/outfit7/talkingfriends/ad/premium/Premium$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/premium/Premium$1;Landroid/content/Context;)V")) {
                        this.this$1 = p1;
                        super(p2);
                    } else {
                        this.this$1 = p1;
                    }
                }

                protected void safedk_Premium$1$1_loadCustomEvent_348aaa33e161abdfbcd05a13a0440a44(String p0, Map<String, String> serverExtras) {
                    com.outfit7.funnetworks.util.Logger.debug("==1190==", "loadCustomEvent");
                    com.outfit7.funnetworks.util.Logger.debug("==1190==", "customEventClassName = %s", (Object) p0);
                    com.outfit7.funnetworks.util.Logger.debug("==1190==", "serverExtras = %s", (Object) serverExtras);
                    Premium.this.bannerLoaded = 0;
                    String html = serverExtras.get(DataKeys.HTML_RESPONSE_BODY_KEY);
                    if (html != null) {
                        Premium.this.setPositions(html);
                        this.isTransparent = Premium.this.adManagerCallback.isFloater(Premium.this.positions);
                    }
                    safedk_TransparentAdView_loadCustomEvent_e0cb44da203cb841f05703d970386e77(this, p0, serverExtras);
                }

                protected void safedk_Premium$1$1_onAttachedToWindow_4135ae4077003cf6db44358e20a1d539() {
                    com.outfit7.funnetworks.util.Logger.debug("==1190==", "onAttachedToWindow");
                    safedk_TransparentAdView_onAttachedToWindow_1357b69e9f1cafc7013406c75317345d(this);
                    if (this.isTransparent && Premium.this.floaterListener != null) {
                        Premium.this.floaterListener.floaterShown();
                    }
                    if (!this.isTransparent) {
                        Premium.this.pauseApp();
                    }
                    Premium.this.notifyAdShown(this.position);
                    Premium.this.log("shown", safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(Premium.this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(Premium.this.adView), -1L, 0);
                    this.tmShown = System.currentTimeMillis();
                }

                protected void safedk_Premium$1$1_onDetachedFromWindow_35d61ea2e525abb4c8d037e31e60392a() {
                    com.outfit7.funnetworks.util.Logger.debug("==1190==", "onDetachedFromWindow");
                    safedk_TransparentAdView_onDetachedFromWindow_47446b18df4944385fdb866681fe5133(this);
                    Premium.this.resumeApp();
                    if (this.isTransparent && Premium.this.floaterListener != null) {
                        Premium.this.floaterListener.floaterHidden();
                    }
                    Premium.this.notifyAdHidden();
                    Premium.this.log("closed", safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(Premium.this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(Premium.this.adView), System.currentTimeMillis() - this.tmShown, 0);
                }

                void safedk_Premium$1$1_clicked_6e312ee8185fe273df1d75ffd59c432b() {
                    Premium.this.log("clicked", safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(Premium.this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(Premium.this.adView), System.currentTimeMillis() - this.tmShown, 0);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                Premium.this.adView = new C01801(this, main);
                safedk_TransparentAdView_setBannerAdListener_416b5e8b07a6aeef94a403b2f4101075(Premium.this.adView, Premium.this);
                safedk_TransparentAdView_setAutorefreshEnabled_153c036a7e9659c443b8eb5b09e0d092(Premium.this.adView, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getKeywords(boolean use13plus) {
        return MoPubAdProvider.stringifyKeywordParams(MoPubAdProvider.getKeywordParams(use13plus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMsg(final String msg) {
        if (this.adManagerCallback.isInDebugMode()) {
            String str = "Premium: " + msg;
            this.adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.2
                @Override // java.lang.Runnable
                public void run() {
                    if (Premium.this.toast == null) {
                        Premium.this.toast = Toast.makeText(Premium.this.adManagerCallback.getActivity().getApplicationContext(), "", 0);
                        Premium.this.toast.setGravity(17, 0, 0);
                    }
                    Premium.this.toast.setText(msg);
                    Premium.this.toast.show();
                }
            });
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
    public boolean onBackPressed() {
        safedk_TransparentAdView_close_f9745a44d5fa17d2bdfec72c7e58cf8d(this.adView);
        return true;
    }

    private class AdFetcher implements Runnable {
        AdLoadedListener listener;
        private int nRuns;

        public static String safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(TransparentAdView p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
            String name = p0.getName();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
            return name;
        }

        public static int safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(TransparentAdView p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
            int iPositionInWaterfall = p0.positionInWaterfall();
            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
            return iPositionInWaterfall;
        }

        public static void safedk_TransparentAdView_setAdUnitId_7db12c75475cf9bef1dc0275385efd76(TransparentAdView p0, String p1) {
            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
                p0.setAdUnitId(p1);
                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
            }
        }

        public static void safedk_TransparentAdView_setKeywords_a4b08cc55c70cd8fc5c2f28670cd133b(TransparentAdView p0, String p1) {
            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
                p0.setKeywords(p1);
                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
            }
        }

        AdFetcher(AdLoadedListener listener) {
            this.listener = listener;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
        @Override // java.lang.Runnable
        public void run() {
            boolean use13plus;
            String unitId;
            this.nRuns++;
            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Fetching, nRuns = %s", (Object) Integer.valueOf(this.nRuns));
            if (Premium.this.adView != null && Premium.this.arePremiumsEnabled()) {
                if (this.nRuns == 1) {
                    Premium.this.adManagerCallback.getAdManager();
                    if (AdManager.canUseOver13AdPositions()) {
                        use13plus = true;
                    } else {
                        use13plus = false;
                    }
                } else {
                    use13plus = false;
                }
                if (Premium.this.adManagerCallback.getAdManager().runAdsInTestMode()) {
                    unitId = AdParams.MoPub.testPremInterstitialUnitID;
                } else {
                    unitId = use13plus ? AdParams.MoPub.premInterstitialUnitID13Plus : AdParams.MoPub.premInterstitialUnitID;
                }
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "use13plus = %s", (Object) Boolean.valueOf(use13plus));
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "ad unit id = %s", (Object) unitId);
                safedk_TransparentAdView_setAdUnitId_7db12c75475cf9bef1dc0275385efd76(Premium.this.adView, unitId);
                Premium.this.adReceivedLock.lock();
                try {
                    if (Premium.this.lastAdReceived > Premium.this.lastAdDelivered) {
                        com.outfit7.funnetworks.util.Logger.debug("==1190==", "We have a cached premium ad. Not loading a new one");
                        if (this.listener != null) {
                            this.listener.adLoaded();
                        }
                        return;
                    }
                    if (!Premium.this.adManagerCallback.isInDebugMode()) {
                        if (!Premium.this.adManagerCallback.getAdManager().canShowFullPageAd()) {
                            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Not loading an ad, canShowFullPageAd() == false");
                            return;
                        }
                        if (!Premium.this.adManagerCallback.canShowPremium()) {
                            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Not loading an ad, canShowPremium() == false");
                            return;
                        }
                        if (!Premium.this.adManagerCallback.ignoreInterstitialLoadInterval() && Premium.this.jsonResponse.adRichMediaTimespan < 0) {
                            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Not loading an ad, adRichMediaTimespan < 0");
                            return;
                        }
                        long last = Premium.getLastAdShown(Premium.this.adManagerCallback.getActivity());
                        long now = System.currentTimeMillis();
                        if (!Premium.this.adManagerCallback.ignoreInterstitialLoadInterval() && now - last < Premium.this.jsonResponse.adRichMediaTimespan * 1000) {
                            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Not loading an ad, now - last < adRichMediaTimespan");
                            return;
                        }
                        if (GridManager.isDownloading()) {
                            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Downloading grid, will reschedule");
                            Premium.this.firstRunTime = now;
                        }
                        if (now - Premium.this.firstRunTime < 30000) {
                            long delay = (30000 - (now - Premium.this.firstRunTime)) + 1000;
                            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Rescheduling by %s millis", (Object) Long.valueOf(delay));
                            this.nRuns--;
                            Premium.pool.schedule(this, delay, TimeUnit.MILLISECONDS);
                            return;
                        }
                    }
                    safedk_TransparentAdView_setKeywords_a4b08cc55c70cd8fc5c2f28670cd133b(Premium.this.adView, Premium.this.getKeywords(use13plus));
                    Premium.this.showMsg("Load premium started.");
                    Activity activity = Premium.this.adManagerCallback.getActivity();
                    final boolean z = use13plus;
                    activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.AdFetcher.1
                        public static String safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(TransparentAdView p0) {
                            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
                            if (!DexBridge.isSDKEnabled("com.mopub")) {
                                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
                            String name = p0.getName();
                            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->getName()Ljava/lang/String;");
                            return name;
                        }

                        public static boolean safedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd(TransparentAdView p0) {
                            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
                            if (!DexBridge.isSDKEnabled("com.mopub")) {
                                return false;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
                            boolean zIsActive = p0.isActive();
                            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->isActive()Z");
                            return zIsActive;
                        }

                        public static void safedk_TransparentAdView_loadAd_d59e85564b0fbd955f660d1590e29e11(TransparentAdView p0) {
                            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->loadAd()V");
                            if (DexBridge.isSDKEnabled("com.mopub")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->loadAd()V");
                                p0.loadAd();
                                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->loadAd()V");
                            }
                        }

                        public static void safedk_TransparentAdView_mark13Plus_db554d894c3e09619ab8702be0903736(TransparentAdView p0, boolean p1) {
                            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->mark13Plus(Z)V");
                            if (DexBridge.isSDKEnabled("com.mopub")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->mark13Plus(Z)V");
                                p0.mark13Plus(p1);
                                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->mark13Plus(Z)V");
                            }
                        }

                        public static void safedk_TransparentAdView_markPositionInWaterfall_50856f6feaf45c9c103c0d63304d4213(TransparentAdView p0, int p1) {
                            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->markPositionInWaterfall(I)V");
                            if (DexBridge.isSDKEnabled("com.mopub")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->markPositionInWaterfall(I)V");
                                p0.markPositionInWaterfall(p1);
                                startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->markPositionInWaterfall(I)V");
                            }
                        }

                        public static int safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(TransparentAdView p0) {
                            Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
                            if (!DexBridge.isSDKEnabled("com.mopub")) {
                                return 0;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
                            int iPositionInWaterfall = p0.positionInWaterfall();
                            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->positionInWaterfall()I");
                            return iPositionInWaterfall;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Premium.this.adReceivedLock.lock();
                            try {
                                if (!safedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd(Premium.this.adView)) {
                                    if (AdFetcher.this.nRuns == 1) {
                                        Premium.this.log("waterfall-started", null, -1, -1L, 0);
                                    }
                                    safedk_TransparentAdView_loadAd_d59e85564b0fbd955f660d1590e29e11(Premium.this.adView);
                                    safedk_TransparentAdView_markPositionInWaterfall_50856f6feaf45c9c103c0d63304d4213(Premium.this.adView, AdFetcher.this.nRuns - 1);
                                    safedk_TransparentAdView_mark13Plus_db554d894c3e09619ab8702be0903736(Premium.this.adView, z);
                                    Premium.this.log("requested", safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(Premium.this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(Premium.this.adView), -1L, 0);
                                    Premium.this.adReceivedLock.unlock();
                                    return;
                                }
                                com.outfit7.funnetworks.util.Logger.debug("==1190==", "Showing an ad, won't load a new one");
                                Premium.this.adReceivedLock.lock();
                                try {
                                    Premium.this.adReceivedCond.signal();
                                    Premium.this.adReceivedLock.unlock();
                                } finally {
                                    Premium.this.adReceivedLock.unlock();
                                }
                            } catch (Throwable th) {
                                Premium.this.adReceivedLock.unlock();
                                throw th;
                            }
                        }
                    });
                    if (!Premium.this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                        Premium.this.log("load-failed", safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(Premium.this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(Premium.this.adView), System.currentTimeMillis() - Premium.this.tmLoadStarted, 2);
                    }
                    if (Premium.this.lastAdReceived > Premium.this.lastAdDelivered) {
                        if (this.listener != null) {
                            this.listener.adLoaded();
                        }
                    } else if (use13plus) {
                        com.outfit7.funnetworks.util.Logger.debug("==1190==", "No 13+ ad, resubmitting");
                        Premium.pool.submit(this);
                    } else {
                        Premium.this.notifyLoadFailed();
                    }
                } catch (InterruptedException e) {
                } finally {
                    Premium.this.adReceivedLock.unlock();
                }
            }
        }
    }

    public void loadAd() {
        loadAd(null);
    }

    public void setFloaterListener(AdInterfaces.FloaterListener floaterListener) {
        this.floaterListener = floaterListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean arePremiumsEnabled() {
        return !this.adManagerCallback.getPreferences().getBoolean("disablePremium", false);
    }

    public void loadAd(AdLoadedListener listener) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "loadAd 010");
        this.tmLoadStarted = System.currentTimeMillis();
        this.adReceivedLock.lock();
        try {
            pool.submit(new AdFetcher(listener));
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerLoaded(MoPubView banner) {
        int i = this.bannerLoaded + 1;
        this.bannerLoaded = i;
        if (i <= 1) {
            log(Constants.ParametersKeys.LOADED, safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(this.adView), System.currentTimeMillis() - this.tmLoadStarted, 0);
            com.outfit7.funnetworks.util.Logger.debug("==1190==", "Premium onBannerLoaded");
            showMsg("Load succeeded, positions = " + this.positions);
            this.adReceivedLock.lock();
            try {
                this.lastAdReceived = System.currentTimeMillis();
                this.adReceivedCond.signal();
            } finally {
                this.adReceivedLock.unlock();
            }
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerFailed(MoPubView banner, MoPubErrorCode errorCode) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "Premium onBannerFailed = %s", (Object) errorCode);
        log("load-failed", safedk_TransparentAdView_getName_0e1819bc114c8dcbbaff26f61c2acc5e(this.adView), safedk_TransparentAdView_positionInWaterfall_565a63c5af4923053136e1126bbe4e07(this.adView), System.currentTimeMillis() - this.tmLoadStarted, errorCode == safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() ? 1 : 3);
        showMsg("Load failed.");
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerClicked(MoPubView banner) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "Premium onBannerClicked");
        safedk_TransparentAdView_clicked_8cb899f9cf6f8d4908adccdb71880b5b(this.adView);
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerExpanded(MoPubView banner) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "Premium onBannerExpanded");
        if (safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0(this.adView)) {
            pauseApp();
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerCollapsed(MoPubView banner) {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "Premium onBannerCollapsed");
        safedk_TransparentAdView_removeAd_9ae151c3243e86ed214296e030ac3a91(this.adView);
        clearRootListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseApp() {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "pauseApp, paused = %s", (Object) Integer.valueOf(this.paused));
        int i = this.paused + 1;
        this.paused = i;
        if (i <= 1) {
            this.adManagerCallback.incMenuDisabled();
            this.adManagerCallback.stopDrawing();
            this.adManagerCallback.setupBackground(false);
            if (safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0(this.adView) || this.listener == null) {
                this.isSoftPausing.set(true);
                this.adManagerCallback.softPause();
                this.isSoftPausing.set(false);
            } else {
                this.listener.adExpanded();
            }
            this.adManagerCallback.setOnBackPressedListener(this);
            this.adManagerCallback.addOnBackPressedListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeApp() {
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "resumeApp, paused = %s", (Object) Integer.valueOf(this.paused));
        if (this.paused != 0) {
            int i = this.paused - 1;
            this.paused = i;
            if (i <= 0) {
                this.adManagerCallback.setOnBackPressedListener(new BaseAdManager.OnBackPressedListener() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.4
                    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
                    public boolean onBackPressed() {
                        return false;
                    }
                });
                this.adManagerCallback.removeOnBackPressedListener(this);
                this.adManagerCallback.decMenuDisabled();
                this.adManagerCallback.startDrawing();
                if (safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0(this.adView) || this.listener == null) {
                    this.adManagerCallback.softResume();
                } else {
                    this.listener.adContracted();
                }
            }
        }
    }

    private void logPotentialImpression(String position) {
        if (!"o7_ad_pos_idle_anims".equals(position)) {
            this.adManagerCallback.logEvent("InContextAdRequest", this.jsonResponse.clientCountryCode, position);
        }
    }

    public synchronized boolean showAd(String position) {
        return showAd(position, null);
    }

    public synchronized boolean showAd(final String position, Listener listener) {
        boolean z = false;
        synchronized (this) {
            com.outfit7.funnetworks.util.Logger.debug("==1190==", "showAd");
            if (this.lastAdReceived <= this.lastAdDelivered) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "No ad available");
            } else if (safedk_TransparentAdView_isActive_371f96887a7bed2195181a4c5cfaafcd(this.adView)) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "Already showing an ad");
            } else if (!this.adManagerCallback.canShowPremium() && !this.adManagerCallback.isInDebugMode()) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "Won't show, blocked by app premium ad policy");
            } else if (!this.adManagerCallback.getAdManager().canShowFullPageAd() && !this.adManagerCallback.isInDebugMode()) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "Won't show, blocked by app full page ad policy");
            } else if (!this.adManagerCallback.positionInKeywords(position, this.positions)) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "Won't show, requested position: %s, available positions: %s", position, this.positions);
            } else {
                setListener(listener);
                setLastAdShown();
                setRootListener();
                Activity main = this.adManagerCallback.getActivity();
                main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.5
                    public static void safedk_TransparentAdView_showAd_2fef2cf498affb3dfe0e08bd00cbfab9(TransparentAdView p0, String p1) {
                        Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->showAd(Ljava/lang/String;)V");
                        if (DexBridge.isSDKEnabled("com.mopub")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->showAd(Ljava/lang/String;)V");
                            p0.showAd(p1);
                            startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->showAd(Ljava/lang/String;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (Premium.this.adView != null) {
                            safedk_TransparentAdView_showAd_2fef2cf498affb3dfe0e08bd00cbfab9(Premium.this.adView, position);
                        }
                    }
                });
                z = true;
            }
        }
        return z;
    }

    public synchronized void hideFloater() {
        if (this.adView != null && safedk_TransparentAdView_isTransparent_5127cccc850f7bc8f593cfd292cf35a0(this.adView) && !this.isSoftPausing.get().booleanValue()) {
            hideAd();
        }
    }

    public synchronized void hideAd() {
        hideAd(true);
    }

    public synchronized void hideAd(boolean force) {
        Activity main = this.adManagerCallback.getActivity();
        main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.6
            public static void safedk_TransparentAdView_hideAd_7d7d90db16accff7d3c52e7197eaf172(TransparentAdView p0) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->hideAd()V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->hideAd()V");
                    p0.hideAd();
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->hideAd()V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Premium.this.adView != null) {
                    safedk_TransparentAdView_hideAd_7d7d90db16accff7d3c52e7197eaf172(Premium.this.adView);
                }
            }
        });
    }

    private static class JSONResponse implements NonObfuscatable {
        public long adRichMediaTimespan;
        public String clientCountryCode;

        private JSONResponse() {
            this.adRichMediaTimespan = -1L;
            this.clientCountryCode = "";
        }
    }

    private void setLastAdShown() {
        Activity main = this.adManagerCallback.getActivity();
        SharedPreferences settings = main.getSharedPreferences("prefs", 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putLong("Premium.lastAdShown", System.currentTimeMillis());
        editor.apply();
        this.adManagerCallback.premiumShown();
        this.lastAdDelivered = this.lastAdReceived;
    }

    public static long getLastAdShown(Context context) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        return settings.getLong("Premium.lastAdShown", 0L);
    }

    public synchronized boolean hasAd(String position) {
        boolean z = false;
        synchronized (this) {
            if ((this.adManagerCallback.canShowPremium() || this.adManagerCallback.isInDebugMode()) && this.adManagerCallback.positionInKeywords(position, this.positions) && this.lastAdReceived > this.lastAdDelivered) {
                z = true;
            }
        }
        return z;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    private void setRootListener() {
        ViewGroup root = (ViewGroup) this.adManagerCallback.getActivity().findViewById(R.id.content);
        root.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.7
            public static void safedk_TransparentAdView_moveToDlg_53a26da2b23fd69206275d7993e77533(TransparentAdView p0, ViewGroup p1, View p2) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
                    p0.moveToDlg(p1, p2);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->moveToDlg(Landroid/view/ViewGroup;Landroid/view/View;)V");
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View parent, View child) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "+ %s > %s", parent, child);
                if (child instanceof CloseableLayout) {
                    safedk_TransparentAdView_moveToDlg_53a26da2b23fd69206275d7993e77533(Premium.this.adView, (ViewGroup) parent, child);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View parent, View child) {
                com.outfit7.funnetworks.util.Logger.debug("==1190==", "- %s > %s", parent, child);
            }
        });
    }

    private void clearRootListener() {
        ViewGroup root = (ViewGroup) this.adManagerCallback.getActivity().findViewById(R.id.content);
        root.setOnHierarchyChangeListener(null);
    }

    public void setDialogTheme(final int theme) {
        Activity main = this.adManagerCallback.getActivity();
        main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.premium.Premium.8
            public static void safedk_TransparentAdView_setTheme_958ea68af4ae57613552ccb50f1241ef(TransparentAdView p0, int p1) {
                Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setTheme(I)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setTheme(I)V");
                    p0.setTheme(p1);
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/premium/TransparentAdView;->setTheme(I)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Premium.this.adView != null) {
                    safedk_TransparentAdView_setTheme_958ea68af4ae57613552ccb50f1241ef(Premium.this.adView, theme);
                }
            }
        });
    }

    public void setAdShownCallback(PremiumShownCallback adShownCallback) {
        this.adShownCallback = adShownCallback;
    }

    public void setAdHiddenCallback(PremiumHiddenCallback adHiddenCallback) {
        this.adHiddenCallback = adHiddenCallback;
    }

    public void setLoadFailedCallback(PremiumLoadFailedCallback adLoadFailedCallback) {
        this.adLoadFailedCallback = adLoadFailedCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdShown(String position) {
        if (this.adShownCallback != null) {
            this.adShownCallback.premiumAdShown(position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdHidden() {
        if (this.adHiddenCallback != null) {
            this.adHiddenCallback.premiumAdHidden();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyLoadFailed() {
        if (this.adLoadFailedCallback != null) {
            this.adLoadFailedCallback.premiumLoadFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String event, String provider, int index, long duration, int failedType) {
        String event2 = "floater-" + event;
        List<String> events = new ArrayList<>();
        if (provider != null) {
            String carrier = AdProviderBase.getCarrier();
            if (carrier.length() > 0) {
                events.add("p1");
                events.add(carrier);
            }
            events.add("p2");
            events.add(provider);
        }
        if (duration != -1) {
            events.add("p3");
            events.add("" + duration);
        }
        if (index != -1) {
            events.add("p4");
            events.add("" + index);
        }
        if ("floater-load-failed".equals(event2)) {
            events.add("p5");
            switch (failedType) {
                case 1:
                    events.add("no-fill");
                    break;
                case 2:
                    events.add(be.a.eD);
                    break;
                case 3:
                    events.add("error");
                    break;
                default:
                    events.add("error");
                    break;
            }
        }
        this.adManagerCallback.getAdManager().logEvent(event2, CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
        if ("floater-shown".equals(event2)) {
            this.adManagerCallback.getAdManager().logEvent(event2, "ads-show", true, (String[]) events.toArray(new String[0]));
        }
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "event = %s", (Object) event2);
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "provider = %s", (Object) provider);
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "index = %s", (Object) Integer.valueOf(index));
        com.outfit7.funnetworks.util.Logger.debug("==1190==", "duration = %s", (Object) Long.valueOf(duration));
    }
}
