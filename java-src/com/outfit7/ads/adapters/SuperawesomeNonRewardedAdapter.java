package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import tv.superawesome.sdk.publisher.SAEvent;
import tv.superawesome.sdk.publisher.SAInterface;
import tv.superawesome.sdk.publisher.SAInterstitialAd;

/* JADX INFO: loaded from: classes2.dex */
public class SuperawesomeNonRewardedAdapter extends FullpageAdapter<GridParams> implements SAInterface {
    private static final String TAG = Logger.createTag(SuperawesomeNonRewardedAdapter.class);
    private SAInterstitialAd saInterstitialAd;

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

    public static void safedk_SAInterstitialAd_enableBackButton_3804434f9e7afb7e4a74bc78e6d13956() {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->enableBackButton()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->enableBackButton()V");
            SAInterstitialAd.enableBackButton();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->enableBackButton()V");
        }
    }

    public static void safedk_SAInterstitialAd_enableTestMode_73ca7f1d6c13a8d2fb6a8e98532a275f() {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->enableTestMode()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->enableTestMode()V");
            SAInterstitialAd.enableTestMode();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->enableTestMode()V");
        }
    }

    public static boolean safedk_SAInterstitialAd_hasAdAvailable_20be6f3c4f63c2628b530ac96f5556c0(int p0) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->hasAdAvailable(I)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->hasAdAvailable(I)Z");
        boolean zHasAdAvailable = SAInterstitialAd.hasAdAvailable(p0);
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->hasAdAvailable(I)Z");
        return zHasAdAvailable;
    }

    public static SAInterstitialAd safedk_SAInterstitialAd_init_e1c8ed0291b7f300cc6781457862ce33() {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V");
        SAInterstitialAd sAInterstitialAd = new SAInterstitialAd();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V");
        return sAInterstitialAd;
    }

    public static void safedk_SAInterstitialAd_load_b4223cc9ddb1b1ac3eed1968c62d1ab3(int p0, Context p1) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->load(ILandroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->load(ILandroid/content/Context;)V");
            SAInterstitialAd.load(p0, p1);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->load(ILandroid/content/Context;)V");
        }
    }

    public static void safedk_SAInterstitialAd_play_2b036425fb3b545702dce6884a65bf1a(int p0, Context p1) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->play(ILandroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->play(ILandroid/content/Context;)V");
            SAInterstitialAd.play(p0, p1);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->play(ILandroid/content/Context;)V");
        }
    }

    public static void safedk_SAInterstitialAd_setListener_4a0d766efe7104d75073637e3c78fae1(SAInterface p0) {
        com.safedk.android.utils.Logger.d("SuperAwesome|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
            SAInterstitialAd.setListener(p0);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
        }
    }

    public SuperawesomeNonRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        SuperawesomeManager.getInstance().init(activity);
        this.saInterstitialAd = safedk_SAInterstitialAd_init_e1c8ed0291b7f300cc6781457862ce33();
        SAInterstitialAd sAInterstitialAd = this.saInterstitialAd;
        safedk_SAInterstitialAd_setListener_4a0d766efe7104d75073637e3c78fae1(this);
        if (isTestMode()) {
            safedk_SAInterstitialAd_enableTestMode_73ca7f1d6c13a8d2fb6a8e98532a275f();
        }
        safedk_SAInterstitialAd_enableBackButton_3804434f9e7afb7e4a74bc78e6d13956();
        safedk_SAInterstitialAd_load_b4223cc9ddb1b1ac3eed1968c62d1ab3(getId(), activity);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        SAInterstitialAd sAInterstitialAd = this.saInterstitialAd;
        if (safedk_SAInterstitialAd_hasAdAvailable_20be6f3c4f63c2628b530ac96f5556c0(getId())) {
            SAInterstitialAd sAInterstitialAd2 = this.saInterstitialAd;
            safedk_SAInterstitialAd_play_2b036425fb3b545702dce6884a65bf1a(getId(), activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getId() {
        if (isTestMode()) {
            return 30473;
        }
        return ((GridParams) getGridParams()).id.intValue();
    }

    /* JADX INFO: renamed from: com.outfit7.ads.adapters.SuperawesomeNonRewardedAdapter$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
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

    /* JADX INFO: loaded from: classes.dex */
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
