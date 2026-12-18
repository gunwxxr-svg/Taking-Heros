package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.Ad;
import com.facebook.ads.AdChoicesView;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookNativeAdapter extends NativeAdapter<GridParams> implements NativeAdListener {
    private static final String DEVICE_ID_HASH_PREFS_KEY = "deviceIdHash";
    private static final String PREFS_NAME = "FBAdPrefs";
    private static final String TAG = Logger.createTag(FacebookNativeAdapter.class);
    private NativeAd nativeAd;

    public static String safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(AdError p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
        String errorMessage = p0.getErrorMessage();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
        return errorMessage;
    }

    public static void safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(String p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
            AdSettings.addTestDevice(p0);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
        }
    }

    public static String safedk_NativeAd_getAdBodyText_a0cdcc0314f36b0658a3db4932a875a0(NativeAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->getAdBodyText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->getAdBodyText()Ljava/lang/String;");
        String adBodyText = p0.getAdBodyText();
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->getAdBodyText()Ljava/lang/String;");
        return adBodyText;
    }

    public static String safedk_NativeAd_getAdCallToAction_31ca752a6053c59b2e06d68825612cc4(NativeAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->getAdCallToAction()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->getAdCallToAction()Ljava/lang/String;");
        String adCallToAction = p0.getAdCallToAction();
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->getAdCallToAction()Ljava/lang/String;");
        return adCallToAction;
    }

    public static String safedk_NativeAd_getAdvertiserName_178fa147631623ba6eba66241eb59bdd(NativeAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->getAdvertiserName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->getAdvertiserName()Ljava/lang/String;");
        String advertiserName = p0.getAdvertiserName();
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->getAdvertiserName()Ljava/lang/String;");
        return advertiserName;
    }

    public static NativeAd safedk_NativeAd_init_e7b165d7e6c1255ea0ec95d1c1cf5586(Context p0, String p1) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        NativeAd nativeAd = new NativeAd(p0, p1);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return nativeAd;
    }

    public static void safedk_NativeAd_loadAd_a06f1f48507adbe9f07dc1f38a94801f(NativeAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->loadAd()V");
            p0.loadAd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->loadAd()V");
        }
    }

    public static void safedk_NativeAd_registerViewForInteraction_1577d65edec54f26d40f428db96429ee(NativeAd p0, View p1, MediaView p2, ImageView p3, List p4) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;Lcom/facebook/ads/MediaView;Landroid/widget/ImageView;Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;Lcom/facebook/ads/MediaView;Landroid/widget/ImageView;Ljava/util/List;)V");
            p0.registerViewForInteraction(p1, p2, p3, (List<View>) p4);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;Lcom/facebook/ads/MediaView;Landroid/widget/ImageView;Ljava/util/List;)V");
        }
    }

    public static void safedk_NativeAd_setAdListener_ae60f5eed0946c10af275f0bd741a257(NativeAd p0, NativeAdListener p1) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->setAdListener(Lcom/facebook/ads/NativeAdListener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->setAdListener(Lcom/facebook/ads/NativeAdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->setAdListener(Lcom/facebook/ads/NativeAdListener;)V");
        }
    }

    public static void safedk_NativeAd_unregisterView_b96ac16887b4187843c0859fec8bb6f9(NativeAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->unregisterView()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->unregisterView()V");
            p0.unregisterView();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->unregisterView()V");
        }
    }

    public FacebookNativeAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    public static String getTestID(Context context) {
        SharedPreferences adPrefs = context.getSharedPreferences(PREFS_NAME, 0);
        return adPrefs.getString(DEVICE_ID_HASH_PREFS_KEY, null);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        if (getPlacementId() == null) {
            Logger.error(TAG, "Missing id for Bee7 Gamewall Facebook ads");
            super.onAdLoadFailed(O7LoadStatus.OTHER);
        } else {
            this.nativeAd = safedk_NativeAd_init_e7b165d7e6c1255ea0ec95d1c1cf5586(activity.getApplicationContext(), getPlacementId());
            safedk_NativeAd_setAdListener_ae60f5eed0946c10af275f0bd741a257(this.nativeAd, this);
            safedk_NativeAd_loadAd_a06f1f48507adbe9f07dc1f38a94801f(this.nativeAd);
        }
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
    }

    @Override // com.outfit7.ads.adapters.NativeAdapter
    public boolean showNativeAd(Activity activity, Map<String, View> adViews) {
        if (this.nativeAd == null) {
            onAdShowFail();
            return false;
        }
        List<View> clickableViews = new ArrayList<>();
        ImageView iconView = (ImageView) adViews.get("NativeAdsIconView");
        TextView titleView = (TextView) adViews.get("NativeAdsTitleLabel");
        TextView description = (TextView) adViews.get("NativeAdsDescriptionLabel");
        Button callToAction = (Button) adViews.get("NativeAdsCtaButton");
        LinearLayout mediaContainer = (LinearLayout) adViews.get("NativeAdsMediaView");
        LinearLayout choicesContainer = (LinearLayout) adViews.get("NativeAdsAdChoicesView");
        View nativeAdContainer = adViews.get("NativeAdsContainerView");
        if (iconView != null) {
            clickableViews.add(iconView);
        }
        AdChoicesView adChoicesView = new AdChoicesView((Context) activity, (NativeAdBase) this.nativeAd, true);
        if (adChoicesView != null) {
            choicesContainer.addView(adChoicesView);
        }
        if (!TextUtils.isEmpty(safedk_NativeAd_getAdvertiserName_178fa147631623ba6eba66241eb59bdd(this.nativeAd))) {
            titleView.setText(safedk_NativeAd_getAdvertiserName_178fa147631623ba6eba66241eb59bdd(this.nativeAd));
        }
        if (!TextUtils.isEmpty(safedk_NativeAd_getAdBodyText_a0cdcc0314f36b0658a3db4932a875a0(this.nativeAd))) {
            description.setText(safedk_NativeAd_getAdBodyText_a0cdcc0314f36b0658a3db4932a875a0(this.nativeAd));
        } else {
            description.setVisibility(8);
        }
        if (!TextUtils.isEmpty(safedk_NativeAd_getAdCallToAction_31ca752a6053c59b2e06d68825612cc4(this.nativeAd))) {
            callToAction.setText(safedk_NativeAd_getAdCallToAction_31ca752a6053c59b2e06d68825612cc4(this.nativeAd));
            clickableViews.add(callToAction);
        }
        MediaView mediaView = new MediaView(activity.getApplicationContext());
        clickableViews.add(mediaView);
        safedk_NativeAd_registerViewForInteraction_1577d65edec54f26d40f428db96429ee(this.nativeAd, nativeAdContainer, mediaView, iconView, clickableViews);
        if (mediaView == null) {
            return true;
        }
        mediaContainer.addView(mediaView);
        return true;
    }

    @Override // com.outfit7.ads.adapters.NativeAdapter
    public void closeNativeAd() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        if (!super.isTestMode()) {
            return ((GridParams) getGridParams()).placement;
        }
        Logger.debug(TAG, "getPlacementId test");
        String id = getTestID(getApplicationContext());
        Logger.debug(TAG, "id = %s", (Object) id);
        if (id != null) {
            Logger.debug(TAG, "addTestDeviceID");
            safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(id);
        }
        return "237613769760602_706286619559979";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    @Override // com.facebook.ads.AdListener
    public void onError(Ad ad, AdError adError) {
        Logger.debug(TAG, "onAdError: %s", (Object) safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(adError));
        super.onAdLoadFailed(O7LoadStatus.NO_FILL);
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(Ad ad) {
        if (this.nativeAd != null) {
            safedk_NativeAd_unregisterView_b96ac16887b4187843c0859fec8bb6f9(this.nativeAd);
            super.onAdLoadSuccess();
        } else {
            super.onAdLoadFailed(O7LoadStatus.OTHER);
        }
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(Ad ad) {
        super.onAdClicked();
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(Ad ad) {
        super.onAdShowSuccess();
    }

    @Override // com.facebook.ads.NativeAdListener
    public void onMediaDownloaded(Ad ad) {
        Logger.debug(TAG, "Native ad finished downloading all assets");
    }

    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        public GridParams() {
        }

        public GridParams(String placement) {
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }
}
