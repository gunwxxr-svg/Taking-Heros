package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinderBuilder;
import com.p002iqzone.android.nativeads.IQzoneNativeAd;
import com.p002iqzone.android.nativeads.InflatedIQZoneNativeViewBinderBuilder;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class IQZoneNativeAdapter extends NativeAdapter<GridParams> implements AdEventsListener {
    private static final String TAG = Logger.createTag(IQZoneNativeAdapter.class);
    private IQzoneNativeAd mIQZoneNativeAd;

    public static BaseIQZoneNativeViewBinderBuilder safedk_BaseIQZoneNativeViewBinderBuilder_iconImageId_e1cd623cf1e7afe17cf3fff8786093a7(BaseIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->iconImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->iconImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderIconImageId = p0.iconImageId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->iconImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderIconImageId;
    }

    public static BaseIQZoneNativeViewBinderBuilder safedk_BaseIQZoneNativeViewBinderBuilder_mainImageId_b0c31c9b54b28cc606be2cfb847c4d09(BaseIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->mainImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->mainImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderMainImageId = p0.mainImageId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->mainImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderMainImageId;
    }

    public static BaseIQZoneNativeViewBinderBuilder safedk_BaseIQZoneNativeViewBinderBuilder_privacyCallToActionId_f6e2cab4d2fe77fd20f6e2e26649181d(BaseIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->privacyCallToActionId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->privacyCallToActionId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderPrivacyCallToActionId = p0.privacyCallToActionId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->privacyCallToActionId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderPrivacyCallToActionId;
    }

    public static BaseIQZoneNativeViewBinderBuilder safedk_BaseIQZoneNativeViewBinderBuilder_privacyInformationIconImageId_e5bedf7ed8be66af596d4aed6d84fa20(BaseIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->privacyInformationIconImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->privacyInformationIconImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderPrivacyInformationIconImageId = p0.privacyInformationIconImageId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->privacyInformationIconImageId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderPrivacyInformationIconImageId;
    }

    public static BaseIQZoneNativeViewBinderBuilder safedk_BaseIQZoneNativeViewBinderBuilder_textId_c239a752a201bcdec55daea05679361b(BaseIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->textId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->textId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderTextId = p0.textId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->textId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderTextId;
    }

    public static BaseIQZoneNativeViewBinderBuilder safedk_BaseIQZoneNativeViewBinderBuilder_titleId_a8f273458f2d0e99097311bd009f983c(BaseIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->titleId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->titleId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderTitleId = p0.titleId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;->titleId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderTitleId;
    }

    public static IQzoneNativeAd safedk_IQzoneNativeAd_init_c5cf9381e17ca9cff8092559c291cd6b(Activity p0, String p1, AdEventsListener p2, HashMap p3, BaseIQZoneNativeViewBinder p4) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/IQzoneNativeAd;-><init>(Landroid/app/Activity;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;Ljava/util/HashMap;Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/IQzoneNativeAd;-><init>(Landroid/app/Activity;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;Ljava/util/HashMap;Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;)V");
        IQzoneNativeAd iQzoneNativeAd = new IQzoneNativeAd(p0, p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/IQzoneNativeAd;-><init>(Landroid/app/Activity;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;Ljava/util/HashMap;Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;)V");
        return iQzoneNativeAd;
    }

    public static void safedk_IQzoneNativeAd_loadVerifiedPreloadedAd_cb90dd1e8f129be680a4561cc8aa4da6(IQzoneNativeAd p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/IQzoneNativeAd;->loadVerifiedPreloadedAd()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/IQzoneNativeAd;->loadVerifiedPreloadedAd()V");
            p0.loadVerifiedPreloadedAd();
            startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/IQzoneNativeAd;->loadVerifiedPreloadedAd()V");
        }
    }

    public static void safedk_IQzoneNativeAd_onAttached_598fd4485b5c18d0f16f097312f111e2(IQzoneNativeAd p0, Activity p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/IQzoneNativeAd;->onAttached(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/IQzoneNativeAd;->onAttached(Landroid/app/Activity;)V");
            p0.onAttached(p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/IQzoneNativeAd;->onAttached(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_IQzoneNativeAd_onDetached_9aab27fa5e10c10a4eacfe52a2588468(IQzoneNativeAd p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/IQzoneNativeAd;->onDetached()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/IQzoneNativeAd;->onDetached()V");
            p0.onDetached();
            startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/IQzoneNativeAd;->onDetached()V");
        }
    }

    public static void safedk_IQzoneNativeAd_renderVerifiedPreloadedAd_b4168423ce21999a6a24f5ab8f511b6a(IQzoneNativeAd p0, BaseIQZoneNativeViewBinder p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/IQzoneNativeAd;->renderVerifiedPreloadedAd(Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/IQzoneNativeAd;->renderVerifiedPreloadedAd(Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;)V");
            p0.renderVerifiedPreloadedAd(p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/IQzoneNativeAd;->renderVerifiedPreloadedAd(Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;)V");
        }
    }

    public static BaseIQZoneNativeViewBinder safedk_InflatedIQZoneNativeViewBinderBuilder_build_ac6d25aa618399ccc2674a5abbbc5581(InflatedIQZoneNativeViewBinderBuilder p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;->build()Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;->build()Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;");
        BaseIQZoneNativeViewBinder baseIQZoneNativeViewBinderBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;->build()Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinder;");
        return baseIQZoneNativeViewBinderBuild;
    }

    public static BaseIQZoneNativeViewBinderBuilder safedk_InflatedIQZoneNativeViewBinderBuilder_callToActionId_c140edf06914804d07b5b76352072924(InflatedIQZoneNativeViewBinderBuilder p0, Integer p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;->callToActionId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;->callToActionId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        BaseIQZoneNativeViewBinderBuilder baseIQZoneNativeViewBinderBuilderCallToActionId = p0.callToActionId(p1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;->callToActionId(Ljava/lang/Integer;)Lcom/iqzone/android/nativeads/BaseIQZoneNativeViewBinderBuilder;");
        return baseIQZoneNativeViewBinderBuilderCallToActionId;
    }

    public static InflatedIQZoneNativeViewBinderBuilder safedk_InflatedIQZoneNativeViewBinderBuilder_init_32b4b8d04ce24e865ebf22c7d7f828b6(View p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;-><init>(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;-><init>(Landroid/view/View;)V");
        InflatedIQZoneNativeViewBinderBuilder inflatedIQZoneNativeViewBinderBuilder = new InflatedIQZoneNativeViewBinderBuilder(p0);
        startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/InflatedIQZoneNativeViewBinderBuilder;-><init>(Landroid/view/View;)V");
        return inflatedIQZoneNativeViewBinderBuilder;
    }

    public IQZoneNativeAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adLoaded() {
        super.onAdLoadSuccess();
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        super.onAdLoadFailed(O7LoadStatus.BANNER_NO_FILL);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        super.onAdShowSuccess();
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(boolean skipped) {
        boolean reward = !skipped;
        super.onAdClosed(reward);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        Logger.debug(TAG, "setup()");
        IQZoneManager.updateGDPR(this);
    }

    @Override // com.outfit7.ads.adapters.NativeAdapter
    public boolean showNativeAd(Activity activity, Map<String, View> adViews) {
        Logger.debug(TAG, "showNativeAd()");
        ImageView iconView = (ImageView) adViews.get("NativeAdsIconView");
        TextView titleView = (TextView) adViews.get("NativeAdsTitleLabel");
        TextView description = (TextView) adViews.get("NativeAdsDescriptionLabel");
        Button callToAction = (Button) adViews.get("NativeAdsCtaButton");
        LinearLayout mediaContainer = (LinearLayout) adViews.get("NativeAdsMediaView");
        LinearLayout nativeAdContainer = (LinearLayout) adViews.get("NativeAdsContainerView");
        ImageView privacyInfo = new ImageView(activity);
        privacyInfo.setId(View.generateViewId());
        TextView privacyInfoCall = new TextView(activity);
        privacyInfoCall.setId(View.generateViewId());
        InflatedIQZoneNativeViewBinderBuilder binderBuilder = safedk_InflatedIQZoneNativeViewBinderBuilder_init_32b4b8d04ce24e865ebf22c7d7f828b6(nativeAdContainer);
        safedk_BaseIQZoneNativeViewBinderBuilder_privacyCallToActionId_f6e2cab4d2fe77fd20f6e2e26649181d(safedk_BaseIQZoneNativeViewBinderBuilder_privacyInformationIconImageId_e5bedf7ed8be66af596d4aed6d84fa20(safedk_BaseIQZoneNativeViewBinderBuilder_mainImageId_b0c31c9b54b28cc606be2cfb847c4d09(safedk_BaseIQZoneNativeViewBinderBuilder_titleId_a8f273458f2d0e99097311bd009f983c(safedk_BaseIQZoneNativeViewBinderBuilder_textId_c239a752a201bcdec55daea05679361b(safedk_BaseIQZoneNativeViewBinderBuilder_iconImageId_e1cd623cf1e7afe17cf3fff8786093a7(safedk_InflatedIQZoneNativeViewBinderBuilder_callToActionId_c140edf06914804d07b5b76352072924(binderBuilder, Integer.valueOf(callToAction.getId())), Integer.valueOf(iconView.getId())), Integer.valueOf(description.getId())), Integer.valueOf(titleView.getId())), Integer.valueOf(mediaContainer.getId())), Integer.valueOf(privacyInfo.getId())), Integer.valueOf(privacyInfoCall.getId()));
        if (this.mIQZoneNativeAd != null) {
            safedk_IQzoneNativeAd_renderVerifiedPreloadedAd_b4168423ce21999a6a24f5ab8f511b6a(this.mIQZoneNativeAd, safedk_InflatedIQZoneNativeViewBinderBuilder_build_ac6d25aa618399ccc2674a5abbbc5581(binderBuilder));
        }
        super.onAdShowSuccess();
        return true;
    }

    @Override // com.outfit7.ads.adapters.NativeAdapter
    public void closeNativeAd() {
        safedk_IQzoneNativeAd_onDetached_9aab27fa5e10c10a4eacfe52a2588468(this.mIQZoneNativeAd);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Logger.debug(TAG, "fetch()");
        IQZoneManager.updateGDPR(this);
        this.mIQZoneNativeAd = safedk_IQzoneNativeAd_init_c5cf9381e17ca9cff8092559c291cd6b(activity, getPlacementId(), this, new HashMap(), null);
        safedk_IQzoneNativeAd_onAttached_598fd4485b5c18d0f16f097312f111e2(this.mIQZoneNativeAd, activity);
        safedk_IQzoneNativeAd_loadVerifiedPreloadedAd_cb90dd1e8f129be680a4561cc8aa4da6(this.mIQZoneNativeAd);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return isTestMode() ? "WFltc1NQaUEzN1hCRkw0Zk9RWmhlTWkwbUlmd1NFRGNGS296U29YRkw3QVdGTDlx" : ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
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
