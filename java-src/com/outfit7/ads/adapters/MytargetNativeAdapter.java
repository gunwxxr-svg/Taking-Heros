package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.factories.NativeViewsFactory;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.v;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MytargetNativeAdapter extends NativeAdapter<GridParams> {
    private static final String TAG = Logger.createTag(MytargetNativeAdapter.class);
    private static final int TEST_PLACEMENT = 6590;
    private NativeAd.NativeAdListener listener;
    private NativeAd nativeAd;

    public static Bitmap safedk_ImageData_getBitmap_c67661495a2ffdabb2e4e042b3eff405(ImageData p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/common/models/ImageData;->getBitmap()Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/common/models/ImageData;->getBitmap()Landroid/graphics/Bitmap;");
        Bitmap bitmap = p0.getBitmap();
        startTimeStats.stopMeasure("Lcom/my/target/common/models/ImageData;->getBitmap()Landroid/graphics/Bitmap;");
        return bitmap;
    }

    public static NativePromoBanner safedk_NativeAd_getBanner_322ff54f9be86ca6e1355765ac264be0(NativeAd p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/NativeAd;->getBanner()Lcom/my/target/nativeads/banners/NativePromoBanner;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/NativeAd;->getBanner()Lcom/my/target/nativeads/banners/NativePromoBanner;");
        NativePromoBanner banner = p0.getBanner();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/NativeAd;->getBanner()Lcom/my/target/nativeads/banners/NativePromoBanner;");
        return banner;
    }

    public static NativeAd safedk_NativeAd_init_ec9d7ed92690244f4727c58cfe60113f(int p0, Context p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/NativeAd;-><init>(ILandroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/NativeAd;-><init>(ILandroid/content/Context;)V");
        NativeAd nativeAd = new NativeAd(p0, p1);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/NativeAd;-><init>(ILandroid/content/Context;)V");
        return nativeAd;
    }

    public static void safedk_NativeAd_loadImageToView_592b5c9e59c5a143a9386d6f7a1fa495(ImageData p0, ImageView p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/NativeAd;->loadImageToView(Lcom/my/target/common/models/ImageData;Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/NativeAd;->loadImageToView(Lcom/my/target/common/models/ImageData;Landroid/widget/ImageView;)V");
            NativeAd.loadImageToView(p0, p1);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/NativeAd;->loadImageToView(Lcom/my/target/common/models/ImageData;Landroid/widget/ImageView;)V");
        }
    }

    public static void safedk_NativeAd_load_a99d5f3dc5f97a862ed8ff7fdcfc9698(NativeAd p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/NativeAd;->load()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/NativeAd;->load()V");
            p0.load();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/NativeAd;->load()V");
        }
    }

    public static void safedk_NativeAd_registerView_40a9ffb48ceb66ff86b69acbb81dc2ea(NativeAd p0, View p1, List p2) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/NativeAd;->registerView(Landroid/view/View;Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/NativeAd;->registerView(Landroid/view/View;Ljava/util/List;)V");
            p0.registerView(p1, p2);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/NativeAd;->registerView(Landroid/view/View;Ljava/util/List;)V");
        }
    }

    public static void safedk_NativeAd_setListener_da609173327ce2220e4a97cc601f3501(NativeAd p0, NativeAd.NativeAdListener p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/NativeAd;->setListener(Lcom/my/target/nativeads/NativeAd$NativeAdListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/NativeAd;->setListener(Lcom/my/target/nativeads/NativeAd$NativeAdListener;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/NativeAd;->setListener(Lcom/my/target/nativeads/NativeAd$NativeAdListener;)V");
        }
    }

    public static String safedk_NativePromoBanner_getCtaText_18a6c7d11777ab136992a3c1caab496b(NativePromoBanner p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/banners/NativePromoBanner;->getCtaText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/banners/NativePromoBanner;->getCtaText()Ljava/lang/String;");
        String ctaText = p0.getCtaText();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/banners/NativePromoBanner;->getCtaText()Ljava/lang/String;");
        return ctaText;
    }

    public static String safedk_NativePromoBanner_getDescription_22f031f99e47bc18423e044c360704df(NativePromoBanner p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/banners/NativePromoBanner;->getDescription()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/banners/NativePromoBanner;->getDescription()Ljava/lang/String;");
        String description = p0.getDescription();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/banners/NativePromoBanner;->getDescription()Ljava/lang/String;");
        return description;
    }

    public static ImageData safedk_NativePromoBanner_getIcon_d2a9c2b29d76a25d2cbf6071bccbd518(NativePromoBanner p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/banners/NativePromoBanner;->getIcon()Lcom/my/target/common/models/ImageData;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ImageData) DexBridge.generateEmptyObject("Lcom/my/target/common/models/ImageData;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/banners/NativePromoBanner;->getIcon()Lcom/my/target/common/models/ImageData;");
        ImageData icon = p0.getIcon();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/banners/NativePromoBanner;->getIcon()Lcom/my/target/common/models/ImageData;");
        return icon;
    }

    public static String safedk_NativePromoBanner_getTitle_8026ca1db0a3c37bd6a196bd498f6a55(NativePromoBanner p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/banners/NativePromoBanner;->getTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/banners/NativePromoBanner;->getTitle()Ljava/lang/String;");
        String title = p0.getTitle();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/banners/NativePromoBanner;->getTitle()Ljava/lang/String;");
        return title;
    }

    public static MediaAdView safedk_NativeViewsFactory_getMediaAdView_8ca8eae3488bcadd853f86dcfb297422(Context p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/nativeads/factories/NativeViewsFactory;->getMediaAdView(Landroid/content/Context;)Lcom/my/target/nativeads/views/MediaAdView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (MediaAdView) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/MediaAdView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/factories/NativeViewsFactory;->getMediaAdView(Landroid/content/Context;)Lcom/my/target/nativeads/views/MediaAdView;");
        MediaAdView mediaAdView = NativeViewsFactory.getMediaAdView(p0);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/factories/NativeViewsFactory;->getMediaAdView(Landroid/content/Context;)Lcom/my/target/nativeads/views/MediaAdView;");
        return mediaAdView;
    }

    public MytargetNativeAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        this.listener = new NativeAd.NativeAdListener() { // from class: com.outfit7.ads.adapters.MytargetNativeAdapter.1
            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onLoad(NativeAd ad) {
                Logger.debug(MytargetNativeAdapter.TAG, "onLoad");
                MytargetNativeAdapter.this.onAdLoadSuccess();
            }

            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onNoAd(String s, NativeAd ad) {
                Logger.debug(MytargetNativeAdapter.TAG, v.aK);
                MytargetNativeAdapter.this.onAdLoadFailed(O7LoadStatus.OTHER);
            }

            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onClick(NativeAd ad) {
                Logger.debug(MytargetNativeAdapter.TAG, "onClick");
                MytargetNativeAdapter.this.onAdClicked();
            }

            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onShow(NativeAd ad) {
                Logger.debug(MytargetNativeAdapter.TAG, "onShow");
                MytargetNativeAdapter.this.onAdShowSuccess();
            }

            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onVideoPlay(NativeAd ad) {
            }

            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onVideoPause(NativeAd ad) {
            }

            @Override // com.my.target.nativeads.NativeAd.NativeAdListener
            public void onVideoComplete(NativeAd ad) {
                Logger.debug(MytargetNativeAdapter.TAG, "onVideoComplete");
                MytargetNativeAdapter.this.onAdClosed(false);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        MytargetManager.updateGDPR(this);
        this.nativeAd = safedk_NativeAd_init_ec9d7ed92690244f4727c58cfe60113f(isTestMode() ? TEST_PLACEMENT : ((GridParams) getGridParams()).appid, activity);
        safedk_NativeAd_setListener_da609173327ce2220e4a97cc601f3501(this.nativeAd, this.listener);
        safedk_NativeAd_load_a99d5f3dc5f97a862ed8ff7fdcfc9698(this.nativeAd);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
    }

    @Override // com.outfit7.ads.adapters.NativeAdapter
    public boolean showNativeAd(Activity activity, Map<String, View> adViews) {
        Logger.debug(TAG, "showNativeAd()");
        if (this.nativeAd == null) {
            onAdShowFail();
            return false;
        }
        ArrayList<View> clickableViews = new ArrayList<>();
        ImageView iconView = (ImageView) adViews.get("NativeAdsIconView");
        TextView titleView = (TextView) adViews.get("NativeAdsTitleLabel");
        TextView description = (TextView) adViews.get("NativeAdsDescriptionLabel");
        Button callToAction = (Button) adViews.get("NativeAdsCtaButton");
        LinearLayout mediaContainer = (LinearLayout) adViews.get("NativeAdsMediaView");
        NativePromoBanner banner = safedk_NativeAd_getBanner_322ff54f9be86ca6e1355765ac264be0(this.nativeAd);
        String myTargetTitle = safedk_NativePromoBanner_getTitle_8026ca1db0a3c37bd6a196bd498f6a55(banner);
        String myTargetDescription = safedk_NativePromoBanner_getDescription_22f031f99e47bc18423e044c360704df(banner);
        ImageData myTargetIcon = safedk_NativePromoBanner_getIcon_d2a9c2b29d76a25d2cbf6071bccbd518(banner);
        String myTargetCtaText = safedk_NativePromoBanner_getCtaText_18a6c7d11777ab136992a3c1caab496b(banner);
        titleView.setText(myTargetTitle);
        description.setText(myTargetDescription);
        callToAction.setText(myTargetCtaText);
        iconView.setImageBitmap(safedk_ImageData_getBitmap_c67661495a2ffdabb2e4e042b3eff405(myTargetIcon));
        MediaAdView mediaView = safedk_NativeViewsFactory_getMediaAdView_8ca8eae3488bcadd853f86dcfb297422(activity);
        if (mediaView != null) {
            mediaContainer.addView(mediaView);
        }
        clickableViews.add(iconView);
        clickableViews.add(mediaView);
        clickableViews.add(callToAction);
        safedk_NativeAd_registerView_40a9ffb48ceb66ff86b69acbb81dc2ea(this.nativeAd, mediaContainer, clickableViews);
        safedk_NativeAd_loadImageToView_592b5c9e59c5a143a9386d6f7a1fa495(myTargetIcon, iconView);
        return true;
    }

    @Override // com.outfit7.ads.adapters.NativeAdapter
    public void closeNativeAd() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).appid + "";
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public int appid;

        public GridParams() {
            this.appid = 0;
        }

        public GridParams(int appid) {
            this.appid = 0;
            this.appid = appid;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "appid=" + this.appid;
        }
    }
}
