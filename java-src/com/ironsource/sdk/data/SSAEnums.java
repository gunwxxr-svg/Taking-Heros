package com.ironsource.sdk.data;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public class SSAEnums {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class DebugMode {
        private static final /* synthetic */ DebugMode[] $VALUES = null;
        public static final DebugMode MODE_0 = null;
        public static final DebugMode MODE_1 = null;
        public static final DebugMode MODE_2 = null;
        public static final DebugMode MODE_3 = null;
        private int value;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/data/SSAEnums$DebugMode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/data/SSAEnums$DebugMode;-><clinit>()V");
            safedk_SSAEnums$DebugMode_clinit_fdccdadf0599ce51a086ce3ec2ec66ed();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/data/SSAEnums$DebugMode;-><clinit>()V");
        }

        public static DebugMode valueOf(String name) {
            return (DebugMode) Enum.valueOf(DebugMode.class, name);
        }

        public static DebugMode[] values() {
            return (DebugMode[]) $VALUES.clone();
        }

        static void safedk_SSAEnums$DebugMode_clinit_fdccdadf0599ce51a086ce3ec2ec66ed() {
            MODE_0 = new DebugMode("MODE_0", 0, 0);
            MODE_1 = new DebugMode("MODE_1", 1, 1);
            MODE_2 = new DebugMode("MODE_2", 2, 2);
            MODE_3 = new DebugMode("MODE_3", 3, 3);
            $VALUES = new DebugMode[]{MODE_0, MODE_1, MODE_2, MODE_3};
        }

        private DebugMode(String str, int i, int value) {
            super(str, i);
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class ProductType {
        private static final /* synthetic */ ProductType[] $VALUES = null;
        public static final ProductType Interstitial = null;
        public static final ProductType OfferWall = null;
        public static final ProductType OfferWallCredits = null;
        public static final ProductType RewardedVideo = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/data/SSAEnums$ProductType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/data/SSAEnums$ProductType;-><clinit>()V");
            safedk_SSAEnums$ProductType_clinit_267e9648ca6992077f448ca571f1a85f();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/data/SSAEnums$ProductType;-><clinit>()V");
        }

        private ProductType(String str, int i) {
            super(str, i);
        }

        public static ProductType valueOf(String name) {
            return (ProductType) Enum.valueOf(ProductType.class, name);
        }

        public static ProductType[] values() {
            return (ProductType[]) $VALUES.clone();
        }

        static void safedk_SSAEnums$ProductType_clinit_267e9648ca6992077f448ca571f1a85f() {
            OfferWall = new ProductType(Constants.ParametersKeys.OFFER_WALL, 0);
            Interstitial = new ProductType("Interstitial", 1);
            OfferWallCredits = new ProductType("OfferWallCredits", 2);
            RewardedVideo = new ProductType("RewardedVideo", 3);
            $VALUES = new ProductType[]{OfferWall, Interstitial, OfferWallCredits, RewardedVideo};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class BackButtonState {
        private static final /* synthetic */ BackButtonState[] $VALUES = null;
        public static final BackButtonState Controller = null;
        public static final BackButtonState Device = null;
        public static final BackButtonState None = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/data/SSAEnums$BackButtonState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/data/SSAEnums$BackButtonState;-><clinit>()V");
            safedk_SSAEnums$BackButtonState_clinit_d21a01a225af2511e4857a5d3edacdb3();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/data/SSAEnums$BackButtonState;-><clinit>()V");
        }

        private BackButtonState(String str, int i) {
            super(str, i);
        }

        public static BackButtonState valueOf(String name) {
            return (BackButtonState) Enum.valueOf(BackButtonState.class, name);
        }

        public static BackButtonState[] values() {
            return (BackButtonState[]) $VALUES.clone();
        }

        static void safedk_SSAEnums$BackButtonState_clinit_d21a01a225af2511e4857a5d3edacdb3() {
            None = new BackButtonState("None", 0);
            Device = new BackButtonState("Device", 1);
            Controller = new BackButtonState("Controller", 2);
            $VALUES = new BackButtonState[]{None, Device, Controller};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class ControllerState {
        private static final /* synthetic */ ControllerState[] $VALUES = null;
        public static final ControllerState Failed = null;
        public static final ControllerState FailedToDownload = null;
        public static final ControllerState FailedToLoad = null;
        public static final ControllerState Loaded = null;
        public static final ControllerState None = null;
        public static final ControllerState Ready = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/data/SSAEnums$ControllerState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/data/SSAEnums$ControllerState;-><clinit>()V");
            safedk_SSAEnums$ControllerState_clinit_f1222a4a5219fbdceb24fc4755cbdcb8();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/data/SSAEnums$ControllerState;-><clinit>()V");
        }

        private ControllerState(String str, int i) {
            super(str, i);
        }

        public static ControllerState valueOf(String name) {
            return (ControllerState) Enum.valueOf(ControllerState.class, name);
        }

        public static ControllerState[] values() {
            return (ControllerState[]) $VALUES.clone();
        }

        static void safedk_SSAEnums$ControllerState_clinit_f1222a4a5219fbdceb24fc4755cbdcb8() {
            None = new ControllerState("None", 0);
            FailedToDownload = new ControllerState("FailedToDownload", 1);
            FailedToLoad = new ControllerState("FailedToLoad", 2);
            Loaded = new ControllerState("Loaded", 3);
            Ready = new ControllerState("Ready", 4);
            Failed = new ControllerState("Failed", 5);
            $VALUES = new ControllerState[]{None, FailedToDownload, FailedToLoad, Loaded, Ready, Failed};
        }
    }
}
