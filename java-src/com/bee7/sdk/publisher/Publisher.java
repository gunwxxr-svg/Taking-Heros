package com.bee7.sdk.publisher;

import android.net.Uri;
import com.bee7.sdk.common.Bee7;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.NotEnabledException;
import com.bee7.sdk.common.OnReportingIdChangeListener;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.RewardCollection;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface Publisher extends Bee7 {
    void cancelAppOffer();

    void claimLocalReward(Uri uri, TaskFeedback<Reward> taskFeedback) throws NotEnabledException;

    void claimReward(Uri uri, TaskFeedback<RewardCollection> taskFeedback) throws NotEnabledException;

    void clearDeviceState(String str, String str2, TaskFeedback<String> taskFeedback);

    void disableProgressIndicator();

    void forceRefresheConfiguration(TaskFeedback<Boolean> taskFeedback);

    Reward generateVideoReward(AppOffer appOffer);

    AppOffersModel getAppOffersModel();

    float getExchangeRate();

    void onAppOffersImpression(String str);

    void onAppOffersImpression(List<AppOfferWithResult> list);

    void onBannerNotificationEvent(int i, int i2, int i3);

    void onExternalOfferClick(AppOfferWithResult appOfferWithResult);

    void onExternalOfferImpression(AppOfferWithResult appOfferWithResult);

    void onGameWallButtonImpression();

    void onGameWallCloseImpression();

    void onGameWallImpression();

    void onVideoFailedEvent(String str, String str2, boolean z);

    void onVideoFullscreenEvent(String str);

    void onVideoMuteEvent(String str, boolean z);

    void onVideoPrequalificationWatched(String str, int i, long j, String str2);

    void onVideoReplayEvent(String str);

    void onVideoStartEvent(String str);

    void requestAppOffersOfType(AppOffersType appOffersType);

    void setAgeGate(boolean z);

    void setAgeGate(boolean z, int i);

    void setOnReportingIdChangeListener(OnReportingIdChangeListener onReportingIdChangeListener);

    void setStoreId(String str);

    void setTestVariant(String str);

    void setUserGender(int i);

    void startAppOffer(AppOffer appOffer, TaskFeedback<Void> taskFeedback) throws NotEnabledException;

    void startAppOffer(AppOffer appOffer, AppOfferWithResult appOfferWithResult, TaskFeedback<Void> taskFeedback) throws NotEnabledException;

    void startAppOffer(AppOffer appOffer, AppOfferWithResult appOfferWithResult, TaskFeedback<Void> taskFeedback, long j) throws NotEnabledException;

    void startAppOffer(String str, TaskFeedback<Void> taskFeedback) throws NotEnabledException;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AppOfferStartOrigin implements NonObfuscatable {
        private static final /* synthetic */ AppOfferStartOrigin[] $VALUES = null;
        public static final AppOfferStartOrigin DEFAULT_BTN = null;
        public static final AppOfferStartOrigin DEFAULT_VIDEO_BTN = null;
        public static final AppOfferStartOrigin DIALOG_OFFER_ICON = null;
        public static final AppOfferStartOrigin DIALOG_OFFER_TEXT = null;
        public static final AppOfferStartOrigin DIALOG_VIDEO = null;
        public static final AppOfferStartOrigin DIALOG_VIDEO_BTN = null;
        public static final AppOfferStartOrigin DIALOG_VIDEO_ICON_BTN = null;
        public static final AppOfferStartOrigin DIALOG_VIDEO_IMG_BTN = null;
        public static final AppOfferStartOrigin INLINE_VIDEO = null;
        public static final AppOfferStartOrigin INLINE_VIDEO_BTN = null;
        public static final AppOfferStartOrigin INLINE_VIDEO_IMG_BTN = null;
        public static final AppOfferStartOrigin OFFER_ICON = null;
        public static final AppOfferStartOrigin OFFER_TEXT = null;
        public static final AppOfferStartOrigin VIDEO_BTN = null;
        public static final AppOfferStartOrigin VIDEO_ICON_BTN = null;
        public static final AppOfferStartOrigin VIDEO_IMG_BTN = null;
        private final int value;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/Publisher$AppOfferStartOrigin;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/Publisher$AppOfferStartOrigin;-><clinit>()V");
            safedk_Publisher$AppOfferStartOrigin_clinit_80daf43a87b8f509d090381eb65fd60d();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/Publisher$AppOfferStartOrigin;-><clinit>()V");
        }

        public static AppOfferStartOrigin valueOf(String name) {
            return (AppOfferStartOrigin) Enum.valueOf(AppOfferStartOrigin.class, name);
        }

        public static AppOfferStartOrigin[] values() {
            return (AppOfferStartOrigin[]) $VALUES.clone();
        }

        static void safedk_Publisher$AppOfferStartOrigin_clinit_80daf43a87b8f509d090381eb65fd60d() {
            DEFAULT_BTN = new AppOfferStartOrigin("DEFAULT_BTN", 0, 0);
            DEFAULT_VIDEO_BTN = new AppOfferStartOrigin("DEFAULT_VIDEO_BTN", 1, 1);
            INLINE_VIDEO_BTN = new AppOfferStartOrigin("INLINE_VIDEO_BTN", 2, 2);
            INLINE_VIDEO_IMG_BTN = new AppOfferStartOrigin("INLINE_VIDEO_IMG_BTN", 3, 3);
            VIDEO_BTN = new AppOfferStartOrigin("VIDEO_BTN", 4, 4);
            VIDEO_IMG_BTN = new AppOfferStartOrigin("VIDEO_IMG_BTN", 5, 5);
            VIDEO_ICON_BTN = new AppOfferStartOrigin("VIDEO_ICON_BTN", 6, 6);
            OFFER_ICON = new AppOfferStartOrigin("OFFER_ICON", 7, 7);
            OFFER_TEXT = new AppOfferStartOrigin("OFFER_TEXT", 8, 8);
            INLINE_VIDEO = new AppOfferStartOrigin("INLINE_VIDEO", 9, 9);
            DIALOG_VIDEO_BTN = new AppOfferStartOrigin("DIALOG_VIDEO_BTN", 10, 10);
            DIALOG_OFFER_ICON = new AppOfferStartOrigin("DIALOG_OFFER_ICON", 11, 11);
            DIALOG_OFFER_TEXT = new AppOfferStartOrigin("DIALOG_OFFER_TEXT", 12, 12);
            DIALOG_VIDEO_IMG_BTN = new AppOfferStartOrigin("DIALOG_VIDEO_IMG_BTN", 13, 13);
            DIALOG_VIDEO_ICON_BTN = new AppOfferStartOrigin("DIALOG_VIDEO_ICON_BTN", 14, 14);
            DIALOG_VIDEO = new AppOfferStartOrigin("DIALOG_VIDEO", 15, 15);
            $VALUES = new AppOfferStartOrigin[]{DEFAULT_BTN, DEFAULT_VIDEO_BTN, INLINE_VIDEO_BTN, INLINE_VIDEO_IMG_BTN, VIDEO_BTN, VIDEO_IMG_BTN, VIDEO_ICON_BTN, OFFER_ICON, OFFER_TEXT, INLINE_VIDEO, DIALOG_VIDEO_BTN, DIALOG_OFFER_ICON, DIALOG_OFFER_TEXT, DIALOG_VIDEO_IMG_BTN, DIALOG_VIDEO_ICON_BTN, DIALOG_VIDEO};
        }

        private AppOfferStartOrigin(String str, int i, int value) {
            super(str, i);
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AppOffersType implements NonObfuscatable {
        private static final /* synthetic */ AppOffersType[] $VALUES = null;
        public static final AppOffersType ANY = null;
        public static final AppOffersType NONE = null;
        public static final AppOffersType OTHER = null;
        public static final AppOffersType XPROMO = null;
        private final int value;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/Publisher$AppOffersType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/Publisher$AppOffersType;-><clinit>()V");
            safedk_Publisher$AppOffersType_clinit_d6c0d45b1c1b12390e2b550c221bec6c();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/Publisher$AppOffersType;-><clinit>()V");
        }

        public static AppOffersType valueOf(String name) {
            return (AppOffersType) Enum.valueOf(AppOffersType.class, name);
        }

        public static AppOffersType[] values() {
            return (AppOffersType[]) $VALUES.clone();
        }

        static void safedk_Publisher$AppOffersType_clinit_d6c0d45b1c1b12390e2b550c221bec6c() {
            ANY = new AppOffersType("ANY", 0, 0);
            XPROMO = new AppOffersType("XPROMO", 1, 1);
            OTHER = new AppOffersType("OTHER", 2, 2);
            NONE = new AppOffersType(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 3, 3);
            $VALUES = new AppOffersType[]{ANY, XPROMO, OTHER, NONE};
        }

        private AppOffersType(String str, int i, int value) {
            super(str, i);
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }
}
