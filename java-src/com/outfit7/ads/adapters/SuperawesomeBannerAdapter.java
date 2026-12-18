package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAEvent;
import tv.superawesome.sdk.publisher.SAInterface;

/* JADX INFO: loaded from: classes.dex */
public class SuperawesomeBannerAdapter extends BannerAdapter<GridParams> implements SAInterface {
    private static final String TAG = Logger.createTag(SuperawesomeBannerAdapter.class);
    private Activity activity;
    private SABannerAd saBannerAd;

    public static void safedk_SABannerAd_enableTestMode_3e687e4e4d498ef6b4ced54c479a4b24(SABannerAd p0) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SABannerAd;->enableTestMode()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->enableTestMode()V");
            p0.enableTestMode();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->enableTestMode()V");
        }
    }

    public static boolean safedk_SABannerAd_hasAdAvailable_7cbea22fc06a4f666f91c9d6ffe8f6fc(SABannerAd p0) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SABannerAd;->hasAdAvailable()Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->hasAdAvailable()Z");
        boolean zHasAdAvailable = p0.hasAdAvailable();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->hasAdAvailable()Z");
        return zHasAdAvailable;
    }

    public static void safedk_SABannerAd_load_7a66f8d88f156ad6af0741a498de264e(SABannerAd p0, int p1) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SABannerAd;->load(I)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->load(I)V");
            p0.load(p1);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->load(I)V");
        }
    }

    public static void safedk_SABannerAd_play_9972cf9305c9d6171a5715778afb1f58(SABannerAd p0, Context p1) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SABannerAd;->play(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->play(Landroid/content/Context;)V");
            p0.play(p1);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->play(Landroid/content/Context;)V");
        }
    }

    public static void safedk_SABannerAd_setListener_1e0f95ef2bb54139309ce43e75e834f9(SABannerAd p0, SAInterface p1) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SABannerAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
        }
    }

    public static int safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(SAEvent p0) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAEvent;->ordinal()I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->ordinal()I");
        int iOrdinal = p0.ordinal();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->ordinal()I");
        return iOrdinal;
    }

    public SuperawesomeBannerAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        this.activity = activity;
    }

    @Override // com.outfit7.ads.adapters.BannerAdapter
    public View getView() {
        if (safedk_SABannerAd_hasAdAvailable_7cbea22fc06a4f666f91c9d6ffe8f6fc(this.saBannerAd)) {
            safedk_SABannerAd_play_9972cf9305c9d6171a5715778afb1f58(this.saBannerAd, this.activity);
        }
        return this.saBannerAd;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        SuperawesomeManager.getInstance().init(activity);
        this.saBannerAd = new SABannerAd(activity);
        safedk_SABannerAd_setListener_1e0f95ef2bb54139309ce43e75e834f9(this.saBannerAd, this);
        if (isTestMode()) {
            safedk_SABannerAd_enableTestMode_3e687e4e4d498ef6b4ced54c479a4b24(this.saBannerAd);
        }
        safedk_SABannerAd_load_7a66f8d88f156ad6af0741a498de264e(this.saBannerAd, getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getId() {
        if (isTestMode()) {
            return 30471;
        }
        return ((GridParams) getGridParams()).id.intValue();
    }

    /* JADX INFO: renamed from: com.outfit7.ads.adapters.SuperawesomeBannerAdapter$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$sdk$publisher$SAEvent = new int[SAEvent.values().length];

        public static int safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(SAEvent p0) {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAEvent;->ordinal()I");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->ordinal()I");
            int iOrdinal = p0.ordinal();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->ordinal()I");
            return iOrdinal;
        }

        public static SAEvent safedk_getSField_SAEvent_adClicked_7627984e1788531c92d8be833513f9e5() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adClicked:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adClicked:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adClicked;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adClicked:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adClosed_05f5717f335347643b9f27b981296faf() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adClosed:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adClosed:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adClosed;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adClosed:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adEmpty_65edc585408377de4ac35c6a59a147bb() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adEmpty:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adEmpty:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adEmpty;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adEmpty:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adEnded_7ee454f4b1aee9d891dd16e43575ee87() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adEnded:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adEnded:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adEnded;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adEnded:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adFailedToLoad_b1ba8b6e025aa1e51cc6efbadde0af43() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adFailedToLoad:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adFailedToLoad:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adFailedToLoad;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adFailedToLoad:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adFailedToShow_247383a0f70824e20f30c8fd34539345() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adFailedToShow:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adFailedToShow:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adFailedToShow;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adFailedToShow:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adLoaded_a3e03e90f7e422b133f15b9ba28fa36a() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adLoaded:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adLoaded:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adLoaded;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adLoaded:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        public static SAEvent safedk_getSField_SAEvent_adShown_afcd2155b0232f32b4729d2b9236407c() {
            com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: SField> Ltv/superawesome/sdk/publisher/SAEvent;->adShown:Ltv/superawesome/sdk/publisher/SAEvent;");
            if (!DexBridge.isSDKEnabled("tv.superawesome")) {
                return (SAEvent) DexBridge.generateEmptyObject("Ltv/superawesome/sdk/publisher/SAEvent;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;->adShown:Ltv/superawesome/sdk/publisher/SAEvent;");
            SAEvent sAEvent = SAEvent.adShown;
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;->adShown:Ltv/superawesome/sdk/publisher/SAEvent;");
            return sAEvent;
        }

        static {
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adLoaded_a3e03e90f7e422b133f15b9ba28fa36a())] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adEmpty_65edc585408377de4ac35c6a59a147bb())] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adFailedToLoad_b1ba8b6e025aa1e51cc6efbadde0af43())] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adShown_afcd2155b0232f32b4729d2b9236407c())] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adFailedToShow_247383a0f70824e20f30c8fd34539345())] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adClicked_7627984e1788531c92d8be833513f9e5())] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adEnded_7ee454f4b1aee9d891dd16e43575ee87())] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(safedk_getSField_SAEvent_adClosed_05f5717f335347643b9f27b981296faf())] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    @Override // tv.superawesome.sdk.publisher.SAInterface
    public void onEvent(int i, SAEvent saEvent) {
        switch (AnonymousClass1.$SwitchMap$tv$superawesome$sdk$publisher$SAEvent[safedk_SAEvent_ordinal_aef693ff99c0a98ab78e56e8a932e41c(saEvent)]) {
            case 1:
                Logger.debug(TAG, "adLoaded");
                onAdLoadSuccess();
                break;
            case 2:
                Logger.debug(TAG, "adEmpty");
                onAdLoadFailed(O7LoadStatus.NO_FILL);
                break;
            case 3:
                Logger.debug(TAG, "adFailedToLoad");
                super.onAdLoadFailed(O7LoadStatus.OTHER);
                break;
            case 4:
                Logger.debug(TAG, "adShown()");
                onAdShowSuccess();
                break;
            case 5:
                Logger.debug(TAG, "adFailedToShow");
                onAdShowFail();
                break;
            case 6:
                Logger.debug(TAG, "adClicked");
                onAdClicked();
                break;
            case 8:
                Logger.debug(TAG, "adClosed");
                onAdClosed(false);
                break;
        }
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return getId() + "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public Integer id;

        public GridParams() {
            this.id = Integer.MIN_VALUE;
        }

        public GridParams(Integer id) {
            this.id = Integer.MIN_VALUE;
            this.id = id;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "id=" + this.id.toString();
        }
    }
}
