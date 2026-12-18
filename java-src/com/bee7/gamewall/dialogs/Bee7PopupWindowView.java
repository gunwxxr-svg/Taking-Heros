package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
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
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
public class Bee7PopupWindowView {
    private static final int CLICK_ANIM_CLICKS = 4;
    private static final int CLICK_ANIM_INTERVAL = 120;
    private static final int CLICK_ANIM_START = 2000;
    private static final String TAG = null;
    public static float bottomPaddingRatio;
    public static float btnCloseScale;
    public static int typefaceStyle;
    LinearLayout bannerLayout;
    ImageView closeIcon;
    private View contentView;
    private Bee7PopupManager.GamewallBannerInterface gamewallBannerInterface;
    private int layoutType;
    private Handler mHandler;
    private Runnable mStatusChecker;
    private boolean animFirst = true;
    private int animClicks = 0;
    private boolean animFirstRun = false;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/Bee7PopupWindowView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/Bee7PopupWindowView;-><clinit>()V");
            safedk_Bee7PopupWindowView_clinit_391fc165b2a264fab48238adc16b736e();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/Bee7PopupWindowView;-><clinit>()V");
        }
    }

    static /* synthetic */ int access$308(Bee7PopupWindowView x0) {
        int i = x0.animClicks;
        x0.animClicks = i + 1;
        return i;
    }

    static void safedk_Bee7PopupWindowView_clinit_391fc165b2a264fab48238adc16b736e() {
        TAG = Bee7PopupWindowView.class.getName();
        btnCloseScale = 1.0f;
        bottomPaddingRatio = 0.0f;
        typefaceStyle = -1;
    }

    public Bee7PopupWindowView(Context context, BannerNotification bannerNotification, DefaultPublisher mPublisher, Bee7PopupManager.GamewallBannerInterface gamewallBannerInterface) {
        this.gamewallBannerInterface = gamewallBannerInterface;
        SharedPreferencesNotificationsHelper sharedPreferencesNotificationsHelper = new SharedPreferencesNotificationsHelper(context, mPublisher);
        this.layoutType = 0;
        int layout = R.layout.gamewall_banner_notification_0;
        int numberOfOffersInBannerNotification = 0;
        boolean videoBannerNotification = false;
        if (bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REWARD) {
            sharedPreferencesNotificationsHelper.getNextRewardNotificationLayout(BannerNotification.NUMBER_OF_REWARD_BANNER_NOTIFICATIONS_LAYOUTS);
            this.layoutType = 3;
            layout = R.layout.gamewall_banner_notification_reward_0;
            numberOfOffersInBannerNotification = 1;
        } else if (bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.LOW_CURRENCY || bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REMINDER) {
            switch (sharedPreferencesNotificationsHelper.getNextNotificationLayout(BannerNotification.NUMBER_OF_BANNER_NOTIFICATIONS_LAYOUTS)) {
                case 0:
                    this.layoutType = 0;
                    layout = R.layout.gamewall_banner_notification_0;
                    numberOfOffersInBannerNotification = 1;
                    break;
                case 1:
                    this.layoutType = 1;
                    layout = R.layout.gamewall_banner_notification_1;
                    numberOfOffersInBannerNotification = 1;
                    if (Utils.isHardwareVideoCapable()) {
                        videoBannerNotification = true;
                        break;
                    }
                case 2:
                    this.layoutType = 2;
                    layout = R.layout.gamewall_banner_notification_2;
                    numberOfOffersInBannerNotification = 3;
                    break;
                default:
                    this.layoutType = 0;
                    layout = R.layout.gamewall_banner_notification_0;
                    numberOfOffersInBannerNotification = 1;
                    break;
            }
        }
        List<AppOffer> offers = mPublisher.getNextOffersForBannerNotification(numberOfOffersInBannerNotification, videoBannerNotification, com.bee7.gamewall.Utils.getNumberOfItemsInGwUnitListHolder(context), com.bee7.gamewall.Utils.isPortrate(context));
        com.bee7.sdk.common.util.Logger.debug(TAG, "numberOfShownOffers offers " + offers.size(), new Object[0]);
        if (videoBannerNotification) {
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
        }
        if (offers.isEmpty() && videoBannerNotification) {
            videoBannerNotification = false;
            this.layoutType = 0;
            layout = R.layout.gamewall_banner_notification_0;
            numberOfOffersInBannerNotification = 1;
            offers = mPublisher.getNextOffersForBannerNotification(1, false, com.bee7.gamewall.Utils.getNumberOfItemsInGwUnitListHolder(context), com.bee7.gamewall.Utils.isPortrate(context));
        }
        if (this.layoutType == 2 && offers.size() < 3) {
            videoBannerNotification = false;
            this.layoutType = 0;
            layout = R.layout.gamewall_banner_notification_0;
            numberOfOffersInBannerNotification = 1;
        }
        LayoutInflater inflater = LayoutInflater.from(context);
        this.contentView = inflater.inflate(layout, (ViewGroup) null);
        sharedPreferencesNotificationsHelper.saveUsedOffers(offers);
        if (offers.isEmpty()) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Offers list is empty", new Object[0]);
            numberOfOffersInBannerNotification = 0;
        }
        this.bannerLayout = (LinearLayout) this.contentView.findViewById(R.id.banner_notification_layout);
        this.closeIcon = (ImageView) this.contentView.findViewById(R.id.banner_notification_close);
        this.bannerLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bee7.gamewall.dialogs.Bee7PopupWindowView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int lp;
                com.bee7.sdk.common.util.Logger.debug("==1300==", "onGlobalLayout, w = " + Bee7PopupWindowView.this.bannerLayout.getWidth(), new Object[0]);
                com.bee7.sdk.common.util.Logger.debug("==1300==", "onGlobalLayout, h = " + Bee7PopupWindowView.this.bannerLayout.getHeight(), new Object[0]);
                ImageView offerIcon = (ImageView) Bee7PopupWindowView.this.bannerLayout.findViewById(R.id.banner_notification_offer_icon);
                com.bee7.sdk.common.util.Logger.debug("==1300==", "offerIcon, h = " + offerIcon.getHeight(), new Object[0]);
                int bp = (int) (Bee7PopupWindowView.this.bannerLayout.getHeight() * Bee7PopupWindowView.bottomPaddingRatio);
                int h = Bee7PopupWindowView.this.bannerLayout.getHeight() - bp;
                int lp2 = (h - offerIcon.getHeight()) / 2;
                ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) offerIcon.getLayoutParams();
                if (params instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout rl = (RelativeLayout) offerIcon.getParent();
                    ImageView iv = (ImageView) rl.getChildAt(0);
                    iv.setScaleType(ImageView.ScaleType.FIT_XY);
                    ViewGroup.MarginLayoutParams ivparams = (ViewGroup.MarginLayoutParams) iv.getLayoutParams();
                    ivparams.height = -1;
                    ivparams.width = -1;
                    ViewGroup.MarginLayoutParams pparams = (ViewGroup.MarginLayoutParams) rl.getLayoutParams();
                    pparams.width = (int) (params.width * 0.9122807f);
                    pparams.height = (int) (params.height * 1.0367647f);
                    params.width = (int) (params.width * 0.75f);
                    params.height = (int) (params.height * 0.75f);
                    lp = lp2 - pparams.leftMargin;
                    bp = (int) (bp * 0.9816176f);
                } else {
                    lp = lp2 - params.leftMargin;
                }
                if (lp < 0) {
                    lp = 0;
                }
                com.bee7.sdk.common.util.Logger.debug("==1300==", "lp = " + lp, new Object[0]);
                Bee7PopupWindowView.this.bannerLayout.setPadding(lp, Bee7PopupWindowView.this.bannerLayout.getPaddingTop(), Bee7PopupWindowView.this.bannerLayout.getPaddingRight(), bp);
                for (int i2 = 0; Bee7PopupWindowView.typefaceStyle != -1 && i2 < Bee7PopupWindowView.this.bannerLayout.getChildCount(); i2++) {
                    View v = Bee7PopupWindowView.this.bannerLayout.getChildAt(i2);
                    if (v instanceof TextView) {
                        TextView tv2 = (TextView) v;
                        tv2.setTypeface(Typeface.create(tv2.getTypeface(), Bee7PopupWindowView.typefaceStyle));
                        break;
                    }
                }
                Bee7PopupWindowView.this.bannerLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        if (btnCloseScale > 1.0f) {
            com.bee7.sdk.common.util.Logger.debug("==1300==", "set up close btn", new Object[0]);
            this.closeIcon.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) this.closeIcon.getLayoutParams();
            this.bannerLayout.setPadding(0, 0, (int) (lp.width * (btnCloseScale - 0.7f)), 0);
            lp.width = (int) (lp.width * btnCloseScale);
            lp.height = (int) (lp.height * btnCloseScale);
            lp.rightMargin = (int) (lp.width * 0.1f);
            lp.topMargin = (int) (lp.height * 0.1f);
        }
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        if (dm != null) {
            float ratio = Math.max(dm.heightPixels, dm.widthPixels) / Math.min(dm.heightPixels, dm.widthPixels);
            if (ratio > 1.8f) {
                RelativeLayout.LayoutParams lp2 = (RelativeLayout.LayoutParams) this.closeIcon.getLayoutParams();
                lp2.rightMargin = lp2.width / 2;
                this.closeIcon.setLayoutParams(lp2);
            }
        }
        setClickListeners();
        makeshiftGif(this.contentView.findViewById(R.id.bee7_banner_notification_button), context.getResources().getDrawable(R.drawable.bee7_banner_btn), context.getResources().getDrawable(R.drawable.bee7_banner_btn_pressed));
        if (bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REWARD) {
            if (Utils.isDevBackendEnabled(context)) {
                TextView debugText = new TextView(context);
                debugText.setText("REWARD");
                debugText.setBackgroundColor(Color.parseColor("#96FFFFFF"));
                RelativeLayout parent = (RelativeLayout) this.contentView.findViewById(R.id.banner_notification_parent_layout);
                if (debugText != null) {
                    parent.addView(debugText);
                }
            }
            ImageView offerIcon = (ImageView) this.contentView.findViewById(R.id.banner_notification_offer_icon);
            TextView textReward = (TextView) this.contentView.findViewById(R.id.banner_notification_reward);
            BannerNotificationWithReward bannerNotificationWithReward = (BannerNotificationWithReward) bannerNotification;
            if (offerIcon != null && bannerNotificationWithReward != null) {
                if (bannerNotificationWithReward.getAppIcon() != null) {
                    offerIcon.setImageBitmap(bannerNotificationWithReward.getAppIcon());
                } else {
                    offerIcon.setImageDrawable(offerIcon.getResources().getDrawable(R.drawable.default_game_icon));
                }
                if (bannerNotificationWithReward.getReward() != null && bannerNotificationWithReward.getReward().isHidden()) {
                    offerIcon.setVisibility(4);
                    LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) offerIcon.getLayoutParams();
                    params.width = getView().getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_icon_margin);
                    params.setMargins(0, 0, 0, 0);
                    offerIcon.setLayoutParams(params);
                }
            }
            if (textReward != null) {
                textReward.setText(bannerNotificationWithReward.getRewardText());
                return;
            }
            return;
        }
        if (Utils.isDevBackendEnabled(context)) {
            TextView debugText2 = new TextView(context);
            if (bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.REMINDER) {
                debugText2.setText("REMINDER");
            } else if (bannerNotification.getBannerNotificationType() == BannerNotification.BannerNotificationType.LOW_CURRENCY) {
                debugText2.setText("LOW_CURRENCY");
            }
            debugText2.setBackgroundColor(Color.parseColor("#96FFFFFF"));
            RelativeLayout parent2 = (RelativeLayout) this.contentView.findViewById(R.id.banner_notification_parent_layout);
            if (debugText2 != null) {
                parent2.addView(debugText2);
            }
        }
        ImageView offerIcon2 = (ImageView) this.contentView.findViewById(R.id.banner_notification_offer_icon);
        ImageView offerIcon1 = (ImageView) this.contentView.findViewById(R.id.banner_notification_offer_icon_2);
        ImageView offerIcon3 = (ImageView) this.contentView.findViewById(R.id.banner_notification_offer_icon_3);
        TextView banner_notification_reward = (TextView) this.contentView.findViewById(R.id.banner_notification_reward);
        if (videoBannerNotification && banner_notification_reward != null) {
            banner_notification_reward.setText(this.contentView.getContext().getString(R.string.bee7_banner_notification_earn) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((int) (offers.get(0).getVideoReward() * mPublisher.getExchangeRate())));
        }
        for (int i2 = 0; i2 < numberOfOffersInBannerNotification; i2++) {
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

    public View getView() {
        return this.contentView;
    }

    private void setIcon(ImageView offerIcon, AppOffer appOffer) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setting icon for " + appOffer.getLocalizedName(), new Object[0]);
        AppOffer.IconUrlSize iconUrlSize = GameWallImpl.getAppOfIconUrlSize(offerIcon.getContext().getResources());
        UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(offerIcon.getContext().getResources().getString(R.string.bee7_gamewallSourceIconDPI));
        AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(appOffer.getIconUrl(iconUrlSize), offerIcon.getContext()) { // from class: com.bee7.gamewall.dialogs.Bee7PopupWindowView.2
            @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
            public void bitmapLoadedPost(Bitmap bitmap) {
                ImageView offerImageView = (ImageView) getParams();
                if (offerImageView == null) {
                    com.bee7.sdk.common.util.Logger.debug(Bee7PopupWindowView.TAG, "icon == null", new Object[0]);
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
            this.bannerLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.Bee7PopupWindowView.3
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (Bee7PopupWindowView.this.gamewallBannerInterface != null) {
                        Bee7PopupWindowView.this.gamewallBannerInterface.OnBannerClick();
                    }
                }
            });
        }
        if (this.closeIcon != null) {
            this.closeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.Bee7PopupWindowView.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (Bee7PopupWindowView.this.gamewallBannerInterface != null) {
                        Bee7PopupWindowView.this.gamewallBannerInterface.OnCloseClick();
                    }
                }
            });
        }
    }

    private void makeshiftGif(final View view, final Drawable drawable, final Drawable drawablePressed) {
        if (view != null) {
            this.mHandler = new Handler();
            this.mStatusChecker = new Runnable() { // from class: com.bee7.gamewall.dialogs.Bee7PopupWindowView.5
                @Override // java.lang.Runnable
                public void run() {
                    if (view != null) {
                        if (Bee7PopupWindowView.this.animFirst) {
                            if (Build.VERSION.SDK_INT >= 16) {
                                view.setBackground(drawable);
                            } else {
                                view.setBackgroundDrawable(drawable);
                            }
                            Bee7PopupWindowView.this.animFirst = false;
                        } else {
                            Bee7PopupWindowView.access$308(Bee7PopupWindowView.this);
                            if (Bee7PopupWindowView.this.animClicks <= 4) {
                                if (Build.VERSION.SDK_INT >= 16) {
                                    view.setBackground(drawablePressed);
                                } else {
                                    view.setBackgroundDrawable(drawablePressed);
                                }
                            }
                            Bee7PopupWindowView.this.animFirst = true;
                        }
                        view.setPadding(view.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_horizontal), view.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_vertical), view.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_horizontal), view.getContext().getResources().getDimensionPixelSize(R.dimen.bee7_banner_notification_button_padding_vertical));
                        if (Bee7PopupWindowView.this.animFirstRun) {
                            Bee7PopupWindowView.this.mHandler.postDelayed(Bee7PopupWindowView.this.mStatusChecker, 120L);
                        } else {
                            Bee7PopupWindowView.this.mHandler.postDelayed(Bee7PopupWindowView.this.mStatusChecker, 2000L);
                            Bee7PopupWindowView.this.animFirstRun = true;
                        }
                    }
                }
            };
            this.mStatusChecker.run();
        }
    }

    public int getLayoutType() {
        return this.layoutType;
    }
}
