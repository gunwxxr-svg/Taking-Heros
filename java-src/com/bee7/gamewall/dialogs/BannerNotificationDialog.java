package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.gamewall.BannerNotification;
import com.bee7.gamewall.BannerNotificationWithReward;
import com.bee7.gamewall.GameWallImpl;
import com.bee7.gamewall.R;
import com.bee7.gamewall.assets.AssetsManager;
import com.bee7.gamewall.assets.AssetsManagerSetBitmapTask;
import com.bee7.gamewall.assets.UnscaledBitmapLoader;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.sdk.common.util.SharedPreferencesNotificationsHelper;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class BannerNotificationDialog extends Bee7Dialog {
    private static final String TAG = null;
    LinearLayout bannerLayout;
    private BannerNotification bannerNotification;
    private BannerNotificationPosition bannerNotificationPosition;
    ImageView closeIcon;
    RelativeLayout emptySpace;
    private boolean first;
    private Handler mHandler;
    private DefaultPublisher mPublisher;
    private Runnable mStatusChecker;
    private int numberOfOffersInBannerNotification;
    private SharedPreferencesNotificationsHelper sharedPreferencesNotificationsHelper;
    private boolean videoBannerNotification;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/BannerNotificationDialog;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/BannerNotificationDialog;-><clinit>()V");
            safedk_BannerNotificationDialog_clinit_8805d6bedbdc3ca9e3ae70824281281f();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/BannerNotificationDialog;-><clinit>()V");
        }
    }

    static void safedk_BannerNotificationDialog_clinit_8805d6bedbdc3ca9e3ae70824281281f() {
        TAG = BannerNotificationDialog.class.getName();
    }

    public BannerNotificationDialog(Context context, BannerNotificationPosition _bannerNotificationPosition, BannerNotification _bannerNotification, DefaultPublisher mPublisher) {
        super(context, false);
        this.numberOfOffersInBannerNotification = 0;
        this.videoBannerNotification = false;
        this.first = true;
        this.bannerNotificationPosition = _bannerNotificationPosition;
        this.bannerNotification = _bannerNotification;
        this.sharedPreferencesNotificationsHelper = new SharedPreferencesNotificationsHelper(context, mPublisher);
        this.mPublisher = mPublisher;
        if (this.bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REWARD) {
            this.sharedPreferencesNotificationsHelper.getNextRewardNotificationLayout(BannerNotification.NUMBER_OF_REWARD_BANNER_NOTIFICATIONS_LAYOUTS);
            setContentView(R.layout.gamewall_banner_notification_reward_0);
            this.numberOfOffersInBannerNotification = 1;
        } else if (this.bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.LOW_CURRENCY || this.bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REMINDER) {
            switch (this.sharedPreferencesNotificationsHelper.getNextNotificationLayout(BannerNotification.NUMBER_OF_BANNER_NOTIFICATIONS_LAYOUTS)) {
                case 0:
                    setContentView(R.layout.gamewall_banner_notification_0);
                    this.numberOfOffersInBannerNotification = 1;
                    break;
                case 1:
                    setContentView(R.layout.gamewall_banner_notification_1);
                    this.numberOfOffersInBannerNotification = 1;
                    if (Utils.isHardwareVideoCapable()) {
                        this.videoBannerNotification = true;
                        break;
                    }
                case 2:
                    setContentView(R.layout.gamewall_banner_notification_2);
                    this.numberOfOffersInBannerNotification = 3;
                    break;
                default:
                    setContentView(R.layout.gamewall_banner_notification_0);
                    this.numberOfOffersInBannerNotification = 1;
                    break;
            }
        }
        List<AppOffer> offers = mPublisher.getNextOffersForBannerNotification(this.numberOfOffersInBannerNotification, this.videoBannerNotification, 0, false);
        for (int i = 0; i < offers.size(); i++) {
            AppOffer appOffer = offers.get(i);
            int maxDailyRewardFreq = mPublisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq();
            AppOffersModel.VideoPrequalType videoPrequaificationlType = mPublisher.getAppOffersModel().getVideoPrequaificationlType();
            SharedPreferencesRewardsHelper rewardsHelper = new SharedPreferencesRewardsHelper(context, maxDailyRewardFreq);
            boolean rewardAlreadyGiven = rewardsHelper.hasBeenRewardAlreadyGiven(appOffer.getId(), appOffer.getCampaignId());
            if (appOffer.getVideoReward() > 0 && !rewardAlreadyGiven && (videoPrequaificationlType == AppOffersModel.VideoPrequalType.NO_VIDEO || videoPrequaificationlType == AppOffersModel.VideoPrequalType.FULLSCREEN_NO_REWARD || videoPrequaificationlType == AppOffersModel.VideoPrequalType.INLINE_NO_REWARD)) {
                offers.remove(i);
            }
        }
        if (offers.isEmpty() && this.videoBannerNotification) {
            this.videoBannerNotification = false;
            setContentView(R.layout.gamewall_banner_notification_0);
            this.numberOfOffersInBannerNotification = 1;
            offers = mPublisher.getNextOffersForBannerNotification(this.numberOfOffersInBannerNotification, this.videoBannerNotification, 0, false);
        }
        this.sharedPreferencesNotificationsHelper.saveUsedOffers(offers);
        if (offers.isEmpty()) {
            this.numberOfOffersInBannerNotification = 0;
        }
        this.bannerLayout = (LinearLayout) findViewById(R.id.banner_notification_layout);
        this.closeIcon = (ImageView) findViewById(R.id.banner_notification_close);
        this.emptySpace = (RelativeLayout) findViewById(R.id.banner_notification_parent_layout);
        setAnimations();
        setClickListeners();
        makeshiftGif(findViewById(R.id.bee7_banner_notification_button), getContext().getResources().getDrawable(R.drawable.bee7_banner_btn), getContext().getResources().getDrawable(R.drawable.bee7_banner_btn_pressed));
        if (this.bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REWARD) {
            ImageView offerIcon = (ImageView) findViewById(R.id.banner_notification_offer_icon);
            TextView textReward = (TextView) findViewById(R.id.banner_notification_reward);
            BannerNotificationWithReward bannerNotificationWithReward = (BannerNotificationWithReward) this.bannerNotification;
            if (offerIcon != null) {
                offerIcon.setImageBitmap(bannerNotificationWithReward.getAppIcon());
            }
            if (textReward != null) {
                textReward.setText(bannerNotificationWithReward.getRewardText());
            }
        } else {
            ImageView offerIcon2 = (ImageView) findViewById(R.id.banner_notification_offer_icon);
            ImageView offerIcon1 = (ImageView) findViewById(R.id.banner_notification_offer_icon_2);
            ImageView offerIcon3 = (ImageView) findViewById(R.id.banner_notification_offer_icon_3);
            TextView banner_notification_reward = (TextView) findViewById(R.id.banner_notification_reward);
            if (this.videoBannerNotification && banner_notification_reward != null) {
                banner_notification_reward.setText("Earn " + ((int) (offers.get(0).getVideoReward() * mPublisher.getExchangeRate())));
            }
            for (int i2 = 0; i2 < this.numberOfOffersInBannerNotification; i2++) {
                switch (i2) {
                    case 0:
                        if (offers.size() >= 1) {
                            setIcon(offerIcon2, offers.get(i2));
                        }
                        break;
                    case 1:
                        if (offers.size() >= 2) {
                            AppOffer appOffer2 = offers.get(i2);
                            setIcon(offerIcon1, appOffer2);
                        }
                        break;
                    case 2:
                        if (offers.size() >= 3) {
                            AppOffer appOffer3 = offers.get(i2);
                            setIcon(offerIcon3, appOffer3);
                        }
                        break;
                }
            }
        }
        setCanceledOnTouchOutside(false);
    }

    private void setIcon(ImageView offerIcon, AppOffer appOffer) {
        AppOffer.IconUrlSize iconUrlSize = GameWallImpl.getAppOfIconUrlSize(offerIcon.getContext().getResources());
        UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(offerIcon.getContext().getResources().getString(R.string.bee7_gamewallSourceIconDPI));
        AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(appOffer.getIconUrl(iconUrlSize), getContext()) { // from class: com.bee7.gamewall.dialogs.BannerNotificationDialog.1
            @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
            public void bitmapLoadedPost(Bitmap bitmap) {
                ImageView offerImageView = (ImageView) getParams();
                if (offerImageView == null) {
                    com.bee7.sdk.common.util.Logger.debug("", "icon == null", new Object[0]);
                } else {
                    offerImageView.setImageBitmap(bitmap);
                }
            }
        };
        task.setParams(offerIcon);
        task.setSourceImageDPI(screenDPI);
        AssetsManager.getInstance().runIconTask(task);
    }

    private void setClickListeners() {
        if (this.bannerLayout != null) {
            this.bannerLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.BannerNotificationDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    BannerNotificationDialog.this.dismiss();
                }
            });
        }
        if (this.closeIcon != null) {
            this.closeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.BannerNotificationDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    BannerNotificationDialog.this.dismiss();
                }
            });
        }
        if (this.emptySpace != null) {
            this.emptySpace.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.BannerNotificationDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    BannerNotificationDialog.this.dismiss();
                }
            });
        }
    }

    private void setAnimations() {
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.bannerLayout.getLayoutParams();
        if (this.bannerNotificationPosition == BannerNotificationPosition.TOP_DOWN) {
            getWindow().setWindowAnimations(R.style.Bee7BannerNotificationAnimationTopDown);
            params.addRule(10);
        } else if (this.bannerNotificationPosition == BannerNotificationPosition.BOTTOM_UP) {
            getWindow().setWindowAnimations(R.style.Bee7BannerNotificationAnimationBottomUp);
            params.addRule(12);
        }
        this.bannerLayout.setLayoutParams(params);
    }

    private void makeshiftGif(final View view, final Drawable drawable, final Drawable drawable1) {
        if (view != null) {
            this.mHandler = new Handler();
            this.mStatusChecker = new Runnable() { // from class: com.bee7.gamewall.dialogs.BannerNotificationDialog.5
                @Override // java.lang.Runnable
                public void run() {
                    if (view != null) {
                        if (BannerNotificationDialog.this.first) {
                            view.setBackgroundDrawable(drawable1);
                            BannerNotificationDialog.this.first = false;
                        } else {
                            view.setBackgroundDrawable(drawable);
                            BannerNotificationDialog.this.first = true;
                        }
                        view.setPadding(BannerNotificationDialog.this.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_horizontal), BannerNotificationDialog.this.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_vertical), BannerNotificationDialog.this.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_horizontal), BannerNotificationDialog.this.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_vertical));
                        BannerNotificationDialog.this.mHandler.postDelayed(BannerNotificationDialog.this.mStatusChecker, 450L);
                    }
                }
            };
            this.mStatusChecker.run();
            final Runnable finalMStatusChecker = this.mStatusChecker;
            setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bee7.gamewall.dialogs.BannerNotificationDialog.6
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialog) {
                    BannerNotificationDialog.this.mHandler.removeCallbacks(finalMStatusChecker);
                }
            });
        }
    }
}
