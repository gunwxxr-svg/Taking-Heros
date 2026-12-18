package com.mopub.mobileads;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebViewDatabase;
import android.widget.FrameLayout;
import com.mopub.common.AdFormat;
import com.mopub.common.AdReport;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.ManifestUtils;
import com.mopub.common.util.Reflection;
import com.mopub.common.util.Visibility;
import com.mopub.mobileads.factories.AdViewControllerFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class MoPubView extends FrameLayout {
    private static final String CUSTOM_EVENT_BANNER_ADAPTER_FACTORY = "com.mopub.mobileads.factories.CustomEventBannerAdapterFactory";

    @Nullable
    protected AdViewController mAdViewController;
    private BannerAdListener mBannerAdListener;
    private Context mContext;
    protected Object mCustomEventBannerAdapter;
    private BroadcastReceiver mScreenStateReceiver;
    private int mScreenVisibility;

    /* JADX INFO: loaded from: classes3.dex */
    public interface BannerAdListener {
        void onBannerClicked(MoPubView moPubView);

        void onBannerCollapsed(MoPubView moPubView);

        void onBannerExpanded(MoPubView moPubView);

        void onBannerFailed(MoPubView moPubView, MoPubErrorCode moPubErrorCode);

        void onBannerLoaded(MoPubView moPubView);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubView(Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MoPubView(Context context, AttributeSet attrs) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ int access$000(MoPubView x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->access$000(Lcom/mopub/mobileads/MoPubView;)I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->access$000(Lcom/mopub/mobileads/MoPubView;)I");
        int i = x0.mScreenVisibility;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->access$000(Lcom/mopub/mobileads/MoPubView;)I");
        return i;
    }

    static /* synthetic */ void access$100(MoPubView x0, int x1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->access$100(Lcom/mopub/mobileads/MoPubView;I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->access$100(Lcom/mopub/mobileads/MoPubView;I)V");
            x0.setAdVisibility(x1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->access$100(Lcom/mopub/mobileads/MoPubView;I)V");
        }
    }

    private void invalidateAdapter() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->invalidateAdapter()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->invalidateAdapter()V");
            safedk_MoPubView_invalidateAdapter_5468ef60e09035c8cb11b6f320521c39();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->invalidateAdapter()V");
        }
    }

    private void registerScreenStateBroadcastReceiver() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->registerScreenStateBroadcastReceiver()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->registerScreenStateBroadcastReceiver()V");
            safedk_MoPubView_registerScreenStateBroadcastReceiver_0ad08825b27e061fbb0e3fad4a61d51e();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->registerScreenStateBroadcastReceiver()V");
        }
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAdVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setAdVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdVisibility(I)V");
            safedk_MoPubView_setAdVisibility_d4b2dc2bbaa42bdc3280cf581ec82b5c(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdVisibility(I)V");
        }
    }

    private void unregisterScreenStateBroadcastReceiver() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->unregisterScreenStateBroadcastReceiver()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->unregisterScreenStateBroadcastReceiver()V");
            safedk_MoPubView_unregisterScreenStateBroadcastReceiver_a745a7093eb9d9554f4ffdd6962d64fa();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->unregisterScreenStateBroadcastReceiver()V");
        }
    }

    protected void adClicked() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->adClicked()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->adClicked()V");
            safedk_MoPubView_adClicked_f54674a32bbb5ed50756764e3854c84a();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->adClicked()V");
        }
    }

    protected void adClosed() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->adClosed()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->adClosed()V");
            safedk_MoPubView_adClosed_dec6462ffa177575e521d6930886415d();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->adClosed()V");
        }
    }

    protected void adFailed(MoPubErrorCode errorCode) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->adFailed(Lcom/mopub/mobileads/MoPubErrorCode;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->adFailed(Lcom/mopub/mobileads/MoPubErrorCode;)V");
            safedk_MoPubView_adFailed_044baaf2a42f4835eb12676ddd277b50(errorCode);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->adFailed(Lcom/mopub/mobileads/MoPubErrorCode;)V");
        }
    }

    protected void adLoaded() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->adLoaded()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->adLoaded()V");
            safedk_MoPubView_adLoaded_3876788da4f88a1082afcb95c963dd4e();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->adLoaded()V");
        }
    }

    protected void adPresentedOverlay() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->adPresentedOverlay()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->adPresentedOverlay()V");
            safedk_MoPubView_adPresentedOverlay_3d4fdb0db7c2be1c42501592c26976bc();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->adPresentedOverlay()V");
        }
    }

    public void destroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->destroy()V");
            safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->destroy()V");
        }
    }

    public void forceRefresh() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->forceRefresh()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->forceRefresh()V");
            safedk_MoPubView_forceRefresh_c361986ee91e2b468c506057efbeac99();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->forceRefresh()V");
        }
    }

    public Activity getActivity() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getActivity()Landroid/app/Activity;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Activity) DexBridge.generateEmptyObject("Landroid/app/Activity;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getActivity()Landroid/app/Activity;");
        Activity activitySafedk_MoPubView_getActivity_22bdd43998c465222baeaeaf4aa5a586 = safedk_MoPubView_getActivity_22bdd43998c465222baeaeaf4aa5a586();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getActivity()Landroid/app/Activity;");
        return activitySafedk_MoPubView_getActivity_22bdd43998c465222baeaeaf4aa5a586;
    }

    public AdFormat getAdFormat() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAdFormat()Lcom/mopub/common/AdFormat;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (AdFormat) DexBridge.generateEmptyObject("Lcom/mopub/common/AdFormat;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdFormat()Lcom/mopub/common/AdFormat;");
        AdFormat adFormatSafedk_MoPubView_getAdFormat_f71fffd0ce674851968de152aa7db5ff = safedk_MoPubView_getAdFormat_f71fffd0ce674851968de152aa7db5ff();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdFormat()Lcom/mopub/common/AdFormat;");
        return adFormatSafedk_MoPubView_getAdFormat_f71fffd0ce674851968de152aa7db5ff;
    }

    public int getAdHeight() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAdHeight()I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdHeight()I");
        int iSafedk_MoPubView_getAdHeight_d678188f6e52cd9978f2ada37233dedd = safedk_MoPubView_getAdHeight_d678188f6e52cd9978f2ada37233dedd();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdHeight()I");
        return iSafedk_MoPubView_getAdHeight_d678188f6e52cd9978f2ada37233dedd;
    }

    Integer getAdTimeoutDelay() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAdTimeoutDelay()Ljava/lang/Integer;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Integer) DexBridge.generateEmptyObject("Ljava/lang/Integer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdTimeoutDelay()Ljava/lang/Integer;");
        Integer numSafedk_MoPubView_getAdTimeoutDelay_8e23e41b8a71433dd4c6d8c4e96e59ec = safedk_MoPubView_getAdTimeoutDelay_8e23e41b8a71433dd4c6d8c4e96e59ec();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdTimeoutDelay()Ljava/lang/Integer;");
        return numSafedk_MoPubView_getAdTimeoutDelay_8e23e41b8a71433dd4c6d8c4e96e59ec;
    }

    public String getAdUnitId() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdUnitId()Ljava/lang/String;");
        String strSafedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a = safedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdUnitId()Ljava/lang/String;");
        return strSafedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a;
    }

    AdViewController getAdViewController() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAdViewController()Lcom/mopub/mobileads/AdViewController;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdViewController()Lcom/mopub/mobileads/AdViewController;");
        AdViewController adViewControllerSafedk_MoPubView_getAdViewController_aad320b17f8e392b552195ae8e4ffe36 = safedk_MoPubView_getAdViewController_aad320b17f8e392b552195ae8e4ffe36();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdViewController()Lcom/mopub/mobileads/AdViewController;");
        return adViewControllerSafedk_MoPubView_getAdViewController_aad320b17f8e392b552195ae8e4ffe36;
    }

    public int getAdWidth() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAdWidth()I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdWidth()I");
        int iSafedk_MoPubView_getAdWidth_5f0390d9e6bf2cf7207b22e2a7ec7823 = safedk_MoPubView_getAdWidth_5f0390d9e6bf2cf7207b22e2a7ec7823();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdWidth()I");
        return iSafedk_MoPubView_getAdWidth_5f0390d9e6bf2cf7207b22e2a7ec7823;
    }

    public boolean getAutorefreshEnabled() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getAutorefreshEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAutorefreshEnabled()Z");
        boolean zSafedk_MoPubView_getAutorefreshEnabled_5e8f9140734c842c371bf5d1dc830f2a = safedk_MoPubView_getAutorefreshEnabled_5e8f9140734c842c371bf5d1dc830f2a();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAutorefreshEnabled()Z");
        return zSafedk_MoPubView_getAutorefreshEnabled_5e8f9140734c842c371bf5d1dc830f2a;
    }

    public BannerAdListener getBannerAdListener() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getBannerAdListener()Lcom/mopub/mobileads/MoPubView$BannerAdListener;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getBannerAdListener()Lcom/mopub/mobileads/MoPubView$BannerAdListener;");
        BannerAdListener bannerAdListenerSafedk_MoPubView_getBannerAdListener_14c0e9cd4c70e8d1a40a2154395794db = safedk_MoPubView_getBannerAdListener_14c0e9cd4c70e8d1a40a2154395794db();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getBannerAdListener()Lcom/mopub/mobileads/MoPubView$BannerAdListener;");
        return bannerAdListenerSafedk_MoPubView_getBannerAdListener_14c0e9cd4c70e8d1a40a2154395794db;
    }

    @Deprecated
    public String getClickTrackingUrl() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getClickTrackingUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getClickTrackingUrl()Ljava/lang/String;");
        String strSafedk_MoPubView_getClickTrackingUrl_611a27637512441efc41ff68a85858a6 = safedk_MoPubView_getClickTrackingUrl_611a27637512441efc41ff68a85858a6();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getClickTrackingUrl()Ljava/lang/String;");
        return strSafedk_MoPubView_getClickTrackingUrl_611a27637512441efc41ff68a85858a6;
    }

    public String getKeywords() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getKeywords()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getKeywords()Ljava/lang/String;");
        String strSafedk_MoPubView_getKeywords_f4205021346b0d9df3b04beb3b096aef = safedk_MoPubView_getKeywords_f4205021346b0d9df3b04beb3b096aef();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getKeywords()Ljava/lang/String;");
        return strSafedk_MoPubView_getKeywords_f4205021346b0d9df3b04beb3b096aef;
    }

    public Map<String, Object> getLocalExtras() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getLocalExtras()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getLocalExtras()Ljava/util/Map;");
        Map<String, Object> mapSafedk_MoPubView_getLocalExtras_4bc893bf16957a2531dacf04b79930e1 = safedk_MoPubView_getLocalExtras_4bc893bf16957a2531dacf04b79930e1();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getLocalExtras()Ljava/util/Map;");
        return mapSafedk_MoPubView_getLocalExtras_4bc893bf16957a2531dacf04b79930e1;
    }

    public Location getLocation() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getLocation()Landroid/location/Location;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Location) DexBridge.generateEmptyObject("Landroid/location/Location;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getLocation()Landroid/location/Location;");
        Location locationSafedk_MoPubView_getLocation_f4298729066f7230ee10ae0aeed7729a = safedk_MoPubView_getLocation_f4298729066f7230ee10ae0aeed7729a();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getLocation()Landroid/location/Location;");
        return locationSafedk_MoPubView_getLocation_f4298729066f7230ee10ae0aeed7729a;
    }

    @Deprecated
    public String getResponseString() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getResponseString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getResponseString()Ljava/lang/String;");
        String strSafedk_MoPubView_getResponseString_8216b0d7ee3b8d79f1b7d5f8068b44cd = safedk_MoPubView_getResponseString_8216b0d7ee3b8d79f1b7d5f8068b44cd();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getResponseString()Ljava/lang/String;");
        return strSafedk_MoPubView_getResponseString_8216b0d7ee3b8d79f1b7d5f8068b44cd;
    }

    public boolean getTesting() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->getTesting()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getTesting()Z");
        boolean zSafedk_MoPubView_getTesting_2ead36ae28b2572d86965949a4133ea1 = safedk_MoPubView_getTesting_2ead36ae28b2572d86965949a4133ea1();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getTesting()Z");
        return zSafedk_MoPubView_getTesting_2ead36ae28b2572d86965949a4133ea1;
    }

    public void loadAd() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadAd()V");
            safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        }
    }

    protected void loadCustomEvent(String customEventClassName, Map<String, String> map) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
            safedk_MoPubView_loadCustomEvent_f242516a7348f1bccd880ec7c21408d1(customEventClassName, map);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadCustomEvent(Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    protected boolean loadFailUrl(@NonNull MoPubErrorCode errorCode) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->loadFailUrl(Lcom/mopub/mobileads/MoPubErrorCode;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadFailUrl(Lcom/mopub/mobileads/MoPubErrorCode;)Z");
        boolean zSafedk_MoPubView_loadFailUrl_da941ed75b3d6d11a6be0785ba4b3074 = safedk_MoPubView_loadFailUrl_da941ed75b3d6d11a6be0785ba4b3074(errorCode);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadFailUrl(Lcom/mopub/mobileads/MoPubErrorCode;)Z");
        return zSafedk_MoPubView_loadFailUrl_da941ed75b3d6d11a6be0785ba4b3074;
    }

    protected void nativeAdLoaded() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->nativeAdLoaded()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->nativeAdLoaded()V");
            safedk_MoPubView_nativeAdLoaded_aa8e4f109aaa62cbcfb211b1f65a0426();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->nativeAdLoaded()V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onWindowVisibilityChanged(visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->onWindowVisibilityChanged(I)V");
        safedk_MoPubView_onWindowVisibilityChanged_244032e5b348644d72f32be0744a4d5d(visibility);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->onWindowVisibilityChanged(I)V");
    }

    protected void registerClick() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->registerClick()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->registerClick()V");
            safedk_MoPubView_registerClick_553d005acf0c1634c1823f288cac41a1();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->registerClick()V");
        }
    }

    public void setAdContentView(View view) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setAdContentView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdContentView(Landroid/view/View;)V");
            safedk_MoPubView_setAdContentView_972fbe082c44dc7cefaf531e94ab256b(view);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdContentView(Landroid/view/View;)V");
        }
    }

    public void setAdUnitId(String adUnitId) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
            safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(adUnitId);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public void setAutorefreshEnabled(boolean enabled) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
            safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(enabled);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
        }
    }

    public void setBannerAdListener(BannerAdListener listener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
            safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(listener);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
        }
    }

    public void setKeywords(String keywords) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
            safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(keywords);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        }
    }

    public void setLocalExtras(Map<String, Object> map) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setLocalExtras(Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setLocalExtras(Ljava/util/Map;)V");
            safedk_MoPubView_setLocalExtras_f7305c6e3fcf529c61e6f3dfe5fc6fed(map);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setLocalExtras(Ljava/util/Map;)V");
        }
    }

    public void setLocation(Location location) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setLocation(Landroid/location/Location;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setLocation(Landroid/location/Location;)V");
            safedk_MoPubView_setLocation_485d5c1011f5c7c2a8c307ac45db34ba(location);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setLocation(Landroid/location/Location;)V");
        }
    }

    public void setTesting(boolean testing) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
            safedk_MoPubView_setTesting_3a495aafd9077e3897d3250f47a35b17(testing);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
        }
    }

    @Deprecated
    public void setTimeout(int milliseconds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->setTimeout(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setTimeout(I)V");
            safedk_MoPubView_setTimeout_1ec21144e3edf2b8b8adc182dc5fc086(milliseconds);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setTimeout(I)V");
        }
    }

    protected void trackNativeImpression() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;->trackNativeImpression()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->trackNativeImpression()V");
            safedk_MoPubView_trackNativeImpression_a79620f3897903078da173c3b532c32a();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->trackNativeImpression()V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MoPubView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MoPubView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/MoPubView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        ManifestUtils.checkWebViewActivitiesDeclared(p1);
        this.mContext = p1;
        this.mScreenVisibility = getVisibility();
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        try {
            if (WebViewDatabase.getInstance(p1) == null) {
                MoPubLog.e("Disabling MoPub. Local cache file is inaccessible so MoPub will fail if we try to create a WebView. Details of this Android bug found at:https://code.google.com/p/android/issues/detail?id=10789");
            } else {
                this.mAdViewController = AdViewControllerFactory.create(p1, this);
                registerScreenStateBroadcastReceiver();
            }
        } catch (Exception e) {
            MoPubLog.e("Disabling MoPub due to no WebView, or it's being updated", e);
        }
    }

    /* JADX INFO: renamed from: com.mopub.mobileads.MoPubView$1, reason: invalid class name */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ MoPubView this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(MoPubView this$0) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView$1;-><init>(Lcom/mopub/mobileads/MoPubView;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView$1;-><init>(Lcom/mopub/mobileads/MoPubView;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_MoPubView$1_onReceive_b1257b613ba990fde811293775261c5b(context, intent);
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(MoPubView p1, StartTimeStats p2) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubView$1;-><init>(Lcom/mopub/mobileads/MoPubView;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/MoPubView$1;-><init>(Lcom/mopub/mobileads/MoPubView;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_MoPubView$1_onReceive_b1257b613ba990fde811293775261c5b(Context p0, Intent p1) {
            if (Visibility.isScreenVisible(MoPubView.access$000(this.this$0)) && p1 != null) {
                String action = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    MoPubView.access$100(this.this$0, 0);
                } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    MoPubView.access$100(this.this$0, 8);
                }
            }
        }
    }

    private void safedk_MoPubView_registerScreenStateBroadcastReceiver_0ad08825b27e061fbb0e3fad4a61d51e() {
        this.mScreenStateReceiver = new AnonymousClass1(this);
        IntentFilter filter = new IntentFilter("android.intent.action.SCREEN_OFF");
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.intent.action.USER_PRESENT");
        this.mContext.registerReceiver(this.mScreenStateReceiver, filter);
    }

    private void safedk_MoPubView_unregisterScreenStateBroadcastReceiver_a745a7093eb9d9554f4ffdd6962d64fa() {
        try {
            this.mContext.unregisterReceiver(this.mScreenStateReceiver);
        } catch (Exception e) {
            MoPubLog.d("Failed to unregister screen state broadcast receiver (never registered).");
        }
    }

    public void safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72() {
        if (this.mAdViewController != null) {
            this.mAdViewController.loadAd();
        }
    }

    public void safedk_MoPubView_destroy_2a5dab8cd0982c4f2ebf918b0ef5847f() {
        unregisterScreenStateBroadcastReceiver();
        removeAllViews();
        if (this.mAdViewController != null) {
            this.mAdViewController.cleanup();
            this.mAdViewController = null;
        }
        if (this.mCustomEventBannerAdapter != null) {
            invalidateAdapter();
            this.mCustomEventBannerAdapter = null;
        }
    }

    private void safedk_MoPubView_invalidateAdapter_5468ef60e09035c8cb11b6f320521c39() {
        if (this.mCustomEventBannerAdapter != null) {
            try {
                new Reflection.MethodBuilder(this.mCustomEventBannerAdapter, "invalidate").setAccessible().execute();
            } catch (Exception e) {
                MoPubLog.e("Error invalidating adapter", e);
            }
        }
    }

    Integer safedk_MoPubView_getAdTimeoutDelay_8e23e41b8a71433dd4c6d8c4e96e59ec() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getAdTimeoutDelay();
        }
        return null;
    }

    protected boolean safedk_MoPubView_loadFailUrl_da941ed75b3d6d11a6be0785ba4b3074(MoPubErrorCode p0) {
        if (this.mAdViewController == null) {
            return false;
        }
        return this.mAdViewController.loadFailUrl(p0);
    }

    protected void safedk_MoPubView_loadCustomEvent_f242516a7348f1bccd880ec7c21408d1(String p0, Map<String, String> serverExtras) {
        if (this.mAdViewController != null) {
            if (TextUtils.isEmpty(p0)) {
                MoPubLog.d("Couldn't invoke custom event because the server did not specify one.");
                loadFailUrl(MoPubErrorCode.ADAPTER_NOT_FOUND);
                return;
            }
            if (this.mCustomEventBannerAdapter != null) {
                invalidateAdapter();
            }
            MoPubLog.d("Loading custom event adapter.");
            if (Reflection.classFound(CUSTOM_EVENT_BANNER_ADAPTER_FACTORY)) {
                try {
                    Class<?> adapterFactoryClass = Class.forName(CUSTOM_EVENT_BANNER_ADAPTER_FACTORY);
                    this.mCustomEventBannerAdapter = new Reflection.MethodBuilder(null, "create").setStatic(adapterFactoryClass).addParam(MoPubView.class, this).addParam(String.class, p0).addParam(Map.class, serverExtras).addParam(Long.TYPE, Long.valueOf(this.mAdViewController.getBroadcastIdentifier())).addParam(AdReport.class, this.mAdViewController.getAdReport()).execute();
                    new Reflection.MethodBuilder(this.mCustomEventBannerAdapter, "loadAd").setAccessible().execute();
                    return;
                } catch (Exception e) {
                    MoPubLog.e("Error loading custom event", e);
                    return;
                }
            }
            MoPubLog.e("Could not load custom event -- missing banner module");
        }
    }

    protected void safedk_MoPubView_registerClick_553d005acf0c1634c1823f288cac41a1() {
        if (this.mAdViewController != null) {
            this.mAdViewController.registerClick();
            adClicked();
        }
    }

    protected void safedk_MoPubView_trackNativeImpression_a79620f3897903078da173c3b532c32a() {
        MoPubLog.d("Tracking impression for native adapter.");
        if (this.mAdViewController != null) {
            this.mAdViewController.trackImpression();
        }
    }

    protected void safedk_MoPubView_onWindowVisibilityChanged_244032e5b348644d72f32be0744a4d5d(int p0) {
        if (Visibility.hasScreenVisibilityChanged(this.mScreenVisibility, p0)) {
            this.mScreenVisibility = p0;
            setAdVisibility(this.mScreenVisibility);
        }
    }

    private void safedk_MoPubView_setAdVisibility_d4b2dc2bbaa42bdc3280cf581ec82b5c(int p0) {
        if (this.mAdViewController != null) {
            if (Visibility.isScreenVisible(p0)) {
                this.mAdViewController.resumeRefresh();
            } else {
                this.mAdViewController.pauseRefresh();
            }
        }
    }

    protected void safedk_MoPubView_adLoaded_3876788da4f88a1082afcb95c963dd4e() {
        MoPubLog.d("adLoaded");
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener.onBannerLoaded(this);
        }
    }

    protected void safedk_MoPubView_adFailed_044baaf2a42f4835eb12676ddd277b50(MoPubErrorCode p0) {
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener.onBannerFailed(this, p0);
        }
    }

    protected void safedk_MoPubView_adPresentedOverlay_3d4fdb0db7c2be1c42501592c26976bc() {
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener.onBannerExpanded(this);
        }
    }

    protected void safedk_MoPubView_adClosed_dec6462ffa177575e521d6930886415d() {
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener.onBannerCollapsed(this);
        }
    }

    protected void safedk_MoPubView_adClicked_f54674a32bbb5ed50756764e3854c84a() {
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener.onBannerClicked(this);
        }
    }

    protected void safedk_MoPubView_nativeAdLoaded_aa8e4f109aaa62cbcfb211b1f65a0426() {
        if (this.mAdViewController != null) {
            this.mAdViewController.scheduleRefreshTimerIfEnabled();
        }
        adLoaded();
    }

    public void safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(String p0) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setAdUnitId(p0);
        }
    }

    public String safedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getAdUnitId();
        }
        return null;
    }

    public void safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(String p0) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setKeywords(p0);
        }
    }

    public String safedk_MoPubView_getKeywords_f4205021346b0d9df3b04beb3b096aef() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getKeywords();
        }
        return null;
    }

    public void safedk_MoPubView_setLocation_485d5c1011f5c7c2a8c307ac45db34ba(Location p0) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setLocation(p0);
        }
    }

    public Location safedk_MoPubView_getLocation_f4298729066f7230ee10ae0aeed7729a() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getLocation();
        }
        return null;
    }

    public int safedk_MoPubView_getAdWidth_5f0390d9e6bf2cf7207b22e2a7ec7823() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getAdWidth();
        }
        return 0;
    }

    public int safedk_MoPubView_getAdHeight_d678188f6e52cd9978f2ada37233dedd() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getAdHeight();
        }
        return 0;
    }

    public Activity safedk_MoPubView_getActivity_22bdd43998c465222baeaeaf4aa5a586() {
        return (Activity) this.mContext;
    }

    public void safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(BannerAdListener p0) {
        this.mBannerAdListener = p0;
    }

    public BannerAdListener safedk_MoPubView_getBannerAdListener_14c0e9cd4c70e8d1a40a2154395794db() {
        return this.mBannerAdListener;
    }

    public void safedk_MoPubView_setLocalExtras_f7305c6e3fcf529c61e6f3dfe5fc6fed(Map<String, Object> localExtras) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setLocalExtras(localExtras);
        }
    }

    public Map<String, Object> safedk_MoPubView_getLocalExtras_4bc893bf16957a2531dacf04b79930e1() {
        return this.mAdViewController != null ? this.mAdViewController.getLocalExtras() : new TreeMap();
    }

    public void safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(boolean p0) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setShouldAllowAutoRefresh(p0);
        }
    }

    public boolean safedk_MoPubView_getAutorefreshEnabled_5e8f9140734c842c371bf5d1dc830f2a() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getCurrentAutoRefreshStatus();
        }
        MoPubLog.d("Can't get autorefresh status for destroyed MoPubView. Returning false.");
        return false;
    }

    public void safedk_MoPubView_setAdContentView_972fbe082c44dc7cefaf531e94ab256b(View p0) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setAdContentView(p0);
        }
    }

    public void safedk_MoPubView_setTesting_3a495aafd9077e3897d3250f47a35b17(boolean p0) {
        if (this.mAdViewController != null) {
            this.mAdViewController.setTesting(p0);
        }
    }

    public boolean safedk_MoPubView_getTesting_2ead36ae28b2572d86965949a4133ea1() {
        if (this.mAdViewController != null) {
            return this.mAdViewController.getTesting();
        }
        MoPubLog.d("Can't get testing status for destroyed MoPubView. Returning false.");
        return false;
    }

    public void safedk_MoPubView_forceRefresh_c361986ee91e2b468c506057efbeac99() {
        if (this.mCustomEventBannerAdapter != null) {
            invalidateAdapter();
            this.mCustomEventBannerAdapter = null;
        }
        if (this.mAdViewController != null) {
            this.mAdViewController.forceRefresh();
        }
    }

    AdViewController safedk_MoPubView_getAdViewController_aad320b17f8e392b552195ae8e4ffe36() {
        return this.mAdViewController;
    }

    public AdFormat safedk_MoPubView_getAdFormat_f71fffd0ce674851968de152aa7db5ff() {
        return AdFormat.BANNER;
    }

    @Deprecated
    public void safedk_MoPubView_setTimeout_1ec21144e3edf2b8b8adc182dc5fc086(int p0) {
    }

    @Deprecated
    public String safedk_MoPubView_getResponseString_8216b0d7ee3b8d79f1b7d5f8068b44cd() {
        return null;
    }

    @Deprecated
    public String safedk_MoPubView_getClickTrackingUrl_611a27637512441efc41ff68a85858a6() {
        return null;
    }
}
