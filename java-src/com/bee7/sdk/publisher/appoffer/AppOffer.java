package com.bee7.sdk.publisher.appoffer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface AppOffer extends NonObfuscatable {
    double getAdjScore();

    long getCampaignId();

    String getCreativeUrl();

    void getDefaultIconBitmap(Context context, IconUrlSize iconUrlSize, AppOfferDefaultIconListener appOfferDefaultIconListener);

    double getFreqCapProbImpForIdx(int i);

    Drawable getIconDrawable();

    URL getIconUrl(IconUrlSize iconUrlSize);

    String getId();

    int getImpCnt();

    double getImpProb();

    long getLastPlayedTimestamp(Context context);

    String getLocalizedDescription();

    String getLocalizedName();

    String getLocalizedShortName();

    FrequencyCappingConfiguration.OfferType getOfferType();

    int getPriority();

    double getScore();

    State getState();

    @Deprecated
    boolean getTestMode();

    double getUserRating();

    int getVideoReward();

    String getVideoUrl();

    boolean isInnerApp();

    boolean isShowGameWallTitle();

    void setPriority(int i);

    boolean showUserRatings();

    boolean showVideoButton();

    void startInnerApp();

    JSONObject toJson();

    void updateLastPlayedTimestamp(Context context);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class State implements NonObfuscatable {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State CONNECTED = null;
        public static final State NOT_CONNECTED = null;
        public static final State NOT_CONNECTED_PENDING_INSTALL = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;-><clinit>()V");
            safedk_AppOffer$State_clinit_bc92bb0b8fc6e225cc7ba2371ef04ca0();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;-><clinit>()V");
        }

        private State(String str, int i) {
            super(str, i);
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static void safedk_AppOffer$State_clinit_bc92bb0b8fc6e225cc7ba2371ef04ca0() {
            NOT_CONNECTED = new State("NOT_CONNECTED", 0);
            NOT_CONNECTED_PENDING_INSTALL = new State("NOT_CONNECTED_PENDING_INSTALL", 1);
            CONNECTED = new State("CONNECTED", 2);
            $VALUES = new State[]{NOT_CONNECTED, NOT_CONNECTED_PENDING_INSTALL, CONNECTED};
        }

        @Override // java.lang.Enum
        public String toString() {
            switch (AnonymousClass1.$SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$State[ordinal()]) {
                case 1:
                    return "not_connected";
                case 2:
                    return "not_connected_pending_install";
                case 3:
                    return "connected";
                default:
                    throw new IllegalStateException("Unknown state: " + this);
            }
        }
    }

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.appoffer.AppOffer$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$State = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffer$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffer$1;-><clinit>()V");
                safedk_AppOffer$1_clinit_6fa19e3cbdaf3af13d875b15f630c496();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffer$1;-><clinit>()V");
            }
        }

        static void safedk_AppOffer$1_clinit_6fa19e3cbdaf3af13d875b15f630c496() {
            $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$State = new int[State.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$State[State.NOT_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$State[State.NOT_CONNECTED_PENDING_INSTALL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$State[State.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class IconUrlSize implements NonObfuscatable {
        private static final /* synthetic */ IconUrlSize[] $VALUES = null;
        public static final IconUrlSize LARGE = null;
        public static final IconUrlSize SMALL = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffer$IconUrlSize;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffer$IconUrlSize;-><clinit>()V");
            safedk_AppOffer$IconUrlSize_clinit_57c90f1ce5694468b11616ba7a8ae042();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffer$IconUrlSize;-><clinit>()V");
        }

        private IconUrlSize(String str, int i) {
            super(str, i);
        }

        public static IconUrlSize valueOf(String name) {
            return (IconUrlSize) Enum.valueOf(IconUrlSize.class, name);
        }

        public static IconUrlSize[] values() {
            return (IconUrlSize[]) $VALUES.clone();
        }

        static void safedk_AppOffer$IconUrlSize_clinit_57c90f1ce5694468b11616ba7a8ae042() {
            SMALL = new IconUrlSize("SMALL", 0);
            LARGE = new IconUrlSize("LARGE", 1);
            $VALUES = new IconUrlSize[]{SMALL, LARGE};
        }
    }
}
