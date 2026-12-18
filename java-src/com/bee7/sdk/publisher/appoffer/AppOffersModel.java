package com.bee7.sdk.publisher.appoffer;

import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public interface AppOffersModel extends NonObfuscatable {
    void addAppOffersModelListener(AppOffersModelListener appOffersModelListener);

    void checkOffersState();

    int getAppOffersSize();

    AppOffer getCurrentAppOffer(String str);

    List<AppOffer> getCurrentOrderedAppOffers(AppOffersState appOffersState);

    JSONArray getCurrentOrderedJsonAppOffers(AppOffersState appOffersState);

    String getExternalOffersPlacementId();

    GameWallConfiguration getGameWallConfiguration();

    int getImpressionsCap();

    Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> getLayoutUnitTypeMap();

    int getNumberOfExternalOffersSlots();

    int getRewardAmount();

    int getRewardInterval();

    VideoButtonPosition getVideoButtonPosition();

    VideoPrequalType getVideoPrequaificationlType();

    GameWallConfiguration.VideoPrequalGlobalConfig getVideoPrequalGlobalConfig();

    boolean hasAnyAppOffers();

    boolean isAutoPlayEnabled();

    boolean isListOtherOffers();

    boolean isRewardIconEnabled();

    Boolean isShowInnerAppsFirst();

    boolean isShowNext();

    boolean isTopVideo();

    boolean isVideoImpOnStart();

    boolean isVideoUnitMode();

    void removeAppOffersModelListener(AppOffersModelListener appOffersModelListener);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class AppOffersState implements NonObfuscatable {
        private static final /* synthetic */ AppOffersState[] $VALUES = null;
        public static final AppOffersState ANY = null;
        public static final AppOffersState CONNECTED_AND_PENDING_INSTALL = null;
        public static final AppOffersState CONNECTED_ONLY = null;
        public static final AppOffersState NOT_CONNECTED_AND_PENDING_INSTALL = null;
        public static final AppOffersState NOT_CONNECTED_ONLY = null;
        public static final AppOffersState NOT_PENDING_INSTALL = null;
        public static final AppOffersState PENDING_INSTALL_ONLY = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$AppOffersState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$AppOffersState;-><clinit>()V");
            safedk_AppOffersModel$AppOffersState_clinit_a16b5ff39dfd71f3ac8cc1f3a375f05f();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$AppOffersState;-><clinit>()V");
        }

        private AppOffersState(String str, int i) {
            super(str, i);
        }

        public static AppOffersState valueOf(String name) {
            return (AppOffersState) Enum.valueOf(AppOffersState.class, name);
        }

        public static AppOffersState[] values() {
            return (AppOffersState[]) $VALUES.clone();
        }

        static void safedk_AppOffersModel$AppOffersState_clinit_a16b5ff39dfd71f3ac8cc1f3a375f05f() {
            ANY = new AppOffersState("ANY", 0);
            NOT_CONNECTED_ONLY = new AppOffersState("NOT_CONNECTED_ONLY", 1);
            PENDING_INSTALL_ONLY = new AppOffersState("PENDING_INSTALL_ONLY", 2);
            CONNECTED_ONLY = new AppOffersState("CONNECTED_ONLY", 3);
            NOT_CONNECTED_AND_PENDING_INSTALL = new AppOffersState("NOT_CONNECTED_AND_PENDING_INSTALL", 4);
            CONNECTED_AND_PENDING_INSTALL = new AppOffersState("CONNECTED_AND_PENDING_INSTALL", 5);
            NOT_PENDING_INSTALL = new AppOffersState("NOT_PENDING_INSTALL", 6);
            $VALUES = new AppOffersState[]{ANY, NOT_CONNECTED_ONLY, PENDING_INSTALL_ONLY, CONNECTED_ONLY, NOT_CONNECTED_AND_PENDING_INSTALL, CONNECTED_AND_PENDING_INSTALL, NOT_PENDING_INSTALL};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class VideoPrequalType implements NonObfuscatable, Serializable {
        private static final /* synthetic */ VideoPrequalType[] $VALUES = null;
        public static final VideoPrequalType FULLSCREEN_NO_REWARD = null;
        public static final VideoPrequalType FULLSCREEN_REWARD = null;
        public static final VideoPrequalType INLINE_NO_REWARD = null;
        public static final VideoPrequalType INLINE_REWARD = null;
        public static final VideoPrequalType NO_VIDEO = null;
        private String type;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;-><clinit>()V");
            safedk_AppOffersModel$VideoPrequalType_clinit_5e2ffa2f97ed9930b05041d230e8089d();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;-><clinit>()V");
        }

        public static VideoPrequalType valueOf(String name) {
            return (VideoPrequalType) Enum.valueOf(VideoPrequalType.class, name);
        }

        public static VideoPrequalType[] values() {
            return (VideoPrequalType[]) $VALUES.clone();
        }

        static void safedk_AppOffersModel$VideoPrequalType_clinit_5e2ffa2f97ed9930b05041d230e8089d() {
            NO_VIDEO = new VideoPrequalType("NO_VIDEO", 0, "NO_VIDEO");
            FULLSCREEN_REWARD = new VideoPrequalType("FULLSCREEN_REWARD", 1, "FULLSCREEN_REWARD");
            FULLSCREEN_NO_REWARD = new VideoPrequalType("FULLSCREEN_NO_REWARD", 2, "FULLSCREEN_NO_REWARD");
            INLINE_REWARD = new VideoPrequalType("INLINE_REWARD", 3, "INLINE_REWARD");
            INLINE_NO_REWARD = new VideoPrequalType("INLINE_NO_REWARD", 4, "INLINE_NO_REWARD");
            $VALUES = new VideoPrequalType[]{NO_VIDEO, FULLSCREEN_REWARD, FULLSCREEN_NO_REWARD, INLINE_REWARD, INLINE_NO_REWARD};
        }

        private VideoPrequalType(String str, int i, String type) {
            super(str, i);
            this.type = type;
        }

        public String getVideoPrequalType() {
            return this.type;
        }

        public static VideoPrequalType parseVideoPrequalType(String type) {
            if (type.equalsIgnoreCase("NO_VIDEO")) {
                return NO_VIDEO;
            }
            if (type.equalsIgnoreCase("FULLSCREEN_REWARD")) {
                return FULLSCREEN_REWARD;
            }
            if (type.equalsIgnoreCase("FULLSCREEN_NO_REWARD")) {
                return FULLSCREEN_NO_REWARD;
            }
            if (type.equalsIgnoreCase("INLINE_REWARD")) {
                return INLINE_REWARD;
            }
            if (type.equalsIgnoreCase("INLINE_NO_REWARD")) {
                return INLINE_NO_REWARD;
            }
            return NO_VIDEO;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class VideoButtonPosition implements NonObfuscatable, Serializable {
        private static final /* synthetic */ VideoButtonPosition[] $VALUES = null;
        public static final VideoButtonPosition LEFT = null;
        public static final VideoButtonPosition RIGHT = null;
        private String position;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;-><clinit>()V");
            safedk_AppOffersModel$VideoButtonPosition_clinit_aba1f8bf0cd77bfec210d7e62c476270();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;-><clinit>()V");
        }

        public static VideoButtonPosition valueOf(String name) {
            return (VideoButtonPosition) Enum.valueOf(VideoButtonPosition.class, name);
        }

        public static VideoButtonPosition[] values() {
            return (VideoButtonPosition[]) $VALUES.clone();
        }

        static void safedk_AppOffersModel$VideoButtonPosition_clinit_aba1f8bf0cd77bfec210d7e62c476270() {
            RIGHT = new VideoButtonPosition("RIGHT", 0, "RIGHT");
            LEFT = new VideoButtonPosition("LEFT", 1, "LEFT");
            $VALUES = new VideoButtonPosition[]{RIGHT, LEFT};
        }

        private VideoButtonPosition(String str, int i, String position) {
            super(str, i);
            this.position = position;
        }

        public String getVideoButtonPosition() {
            return this.position;
        }

        public static VideoButtonPosition parseVideoButtonPosition(String position) {
            if (position.equalsIgnoreCase("RIGHT")) {
                return RIGHT;
            }
            if (position.equalsIgnoreCase("LEFT")) {
                return LEFT;
            }
            return RIGHT;
        }
    }
}
