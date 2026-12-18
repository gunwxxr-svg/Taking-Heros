package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.gamewall.interfaces.Bee7InnerApp;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferV2;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class GameWallUnitOfferListItem extends GameWallUnitOffer {
    private static final String TAG = null;
    private TextView ad1Text;
    private RelativeLayout buttonVideoLayout;
    private float exchangeRate;
    private Bee7ImageView flagHot;
    private Bee7ImageView flagNew;
    ViewTreeObserver.OnGlobalLayoutListener globalListener;
    private AppOfferV2.IconEffectType iconEffect;
    private boolean iconEffectPlayed;
    private View iconLayout;
    private boolean immersiveMode;
    private TextView lockedIconText;
    private View.OnClickListener onClickListener;
    private Bee7ImageView vaultKey;
    private Bee7ImageView videoButton;
    private ImageView videoRewardIcon;
    private TextView videoRewardText;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><clinit>()V");
            safedk_GameWallUnitOfferListItem_clinit_fa91e289dbd1995f6eba54c0a5ee2115();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOfferListItem(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ Bee7ImageView access$000(GameWallUnitOfferListItem x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferListItem;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferListItem;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.videoButton;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferListItem;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ TextView access$100(GameWallUnitOfferListItem x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferListItem;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferListItem;)Landroid/widget/TextView;");
        TextView textView = x0.lockedIconText;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferListItem;)Landroid/widget/TextView;");
        return textView;
    }

    static /* synthetic */ void access$200(GameWallUnitOfferListItem x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferListItem;Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferListItem;Z)V");
            x0.setMarginForLockIcon(x1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferListItem;Z)V");
        }
    }

    static /* synthetic */ void access$300(GameWallUnitOfferListItem x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferListItem;Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferListItem;Z)V");
            x0.setFlagsTouchPaddingChange(x1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferListItem;Z)V");
        }
    }

    static /* synthetic */ String access$400() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$400()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$400()Ljava/lang/String;");
        String str = TAG;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->access$400()Ljava/lang/String;");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlagsTouchPaddingChange(boolean change) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->setFlagsTouchPaddingChange(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->setFlagsTouchPaddingChange(Z)V");
            safedk_GameWallUnitOfferListItem_setFlagsTouchPaddingChange_d92ef298285d6945301a4ddba0cf7a3d(change);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->setFlagsTouchPaddingChange(Z)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMarginForLockIcon(boolean pressed) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->setMarginForLockIcon(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->setMarginForLockIcon(Z)V");
            safedk_GameWallUnitOfferListItem_setMarginForLockIcon_f2e0c09995674bb447dce02b2175108f(pressed);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->setMarginForLockIcon(Z)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOffer getAppOffer(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallUnitOfferListItem_getAppOffer_f8935ab0bc5010aeddbca2e7a6037d45 = safedk_GameWallUnitOfferListItem_getAppOffer_f8935ab0bc5010aeddbca2e7a6037d45(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallUnitOfferListItem_getAppOffer_f8935ab0bc5010aeddbca2e7a6037d45;
    }

    public String getEllipsisedText(TextView textView) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->getEllipsisedText(Landroid/widget/TextView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->getEllipsisedText(Landroid/widget/TextView;)Ljava/lang/String;");
        String strSafedk_GameWallUnitOfferListItem_getEllipsisedText_2449c66f2b9030786b7f98775c666bfb = safedk_GameWallUnitOfferListItem_getEllipsisedText_2449c66f2b9030786b7f98775c666bfb(textView);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->getEllipsisedText(Landroid/widget/TextView;)Ljava/lang/String;");
        return strSafedk_GameWallUnitOfferListItem_getEllipsisedText_2449c66f2b9030786b7f98775c666bfb;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->onFinishInflate()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onFinishInflate();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->onFinishInflate()V");
        safedk_GameWallUnitOfferListItem_onFinishInflate_4abe03d3070a9928bb94370956105dd0();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->onFinishInflate()V");
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean playIconEffect() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->playIconEffect()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->playIconEffect()Z");
        boolean zSafedk_GameWallUnitOfferListItem_playIconEffect_f761bcc73035e3999f997778c378731b = safedk_GameWallUnitOfferListItem_playIconEffect_f761bcc73035e3999f997778c378731b();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->playIconEffect()Z");
        return zSafedk_GameWallUnitOfferListItem_playIconEffect_f761bcc73035e3999f997778c378731b;
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update()V");
            safedk_GameWallUnitOfferListItem_update_ed4f53097a6fc64319261c570b581e34();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit
    public void update(AppOffer _appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.update(_appOffer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        safedk_GameWallUnitOfferListItem_update_1658188c9a9d14dac877d1af5a52630f(_appOffer);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
    }

    public void update(AppOffer _appOffer, OnOfferClickListener _onOfferClickListener, OnVideoClickListener _onVideoClickListener, AppOffersModel.VideoButtonPosition _videoButtonPosition, AppOffersModel.VideoPrequalType _videoPrequaificationlType, int maxDailyRewardFreq, GameWallConfiguration.UnitType _unitType, int index, int indexV, float exchangeRate, boolean immersiveMode) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIFZ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIFZ)V");
            safedk_GameWallUnitOfferListItem_update_10a394bb5cb24391d4ea9cfbd521c7cd(_appOffer, _onOfferClickListener, _onVideoClickListener, _videoButtonPosition, _videoPrequaificationlType, maxDailyRewardFreq, _unitType, index, indexV, exchangeRate, immersiveMode);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItem;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIFZ)V");
        }
    }

    static void safedk_GameWallUnitOfferListItem_clinit_fa91e289dbd1995f6eba54c0a5ee2115() {
        TAG = GameWallUnitOfferListItem.class.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOfferListItem(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOfferListItem;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.immersiveMode = false;
        this.globalListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.7
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT >= 16) {
                    GameWallUnitOfferListItem.this.getViewTreeObserver().removeOnGlobalLayoutListener(GameWallUnitOfferListItem.this.globalListener);
                } else {
                    GameWallUnitOfferListItem.this.getViewTreeObserver().removeGlobalOnLayoutListener(GameWallUnitOfferListItem.this.globalListener);
                }
                int margin = GameWallUnitOfferListItem.this.getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_list_item_text_horizontal_padding);
                GameWallUnitOfferListItem.this.title.setVisibility(4);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(GameWallUnitOfferListItem.this.title.getWidth() - (margin * 2), GameWallUnitOfferListItem.this.title.getHeight());
                params.setMargins(margin, 0, margin, 0);
                GameWallUnitOfferListItem.this.title.setLayoutParams(params);
                com.bee7.sdk.common.util.Logger.debug(GameWallUnitOfferListItem.access$400(), "onGlobalLayout title.setText " + GameWallUnitOfferListItem.this.appOffer.getLocalizedName(), new Object[0]);
                GameWallUnitOfferListItem.this.title.setText(GameWallUnitOfferListItem.this.appOffer.getLocalizedName());
                GameWallUnitOfferListItem.this.title.requestLayout();
                GameWallUnitOfferListItem.this.title.invalidate();
                GameWallUnitOfferListItem.this.title.post(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bee7.sdk.common.util.Logger.debug(GameWallUnitOfferListItem.access$400(), "onGlobalLayout post run title.setText " + GameWallUnitOfferListItem.this.getEllipsisedText(GameWallUnitOfferListItem.this.title), new Object[0]);
                        GameWallUnitOfferListItem.this.title.setText(GameWallUnitOfferListItem.this.getEllipsisedText(GameWallUnitOfferListItem.this.title));
                        GameWallUnitOfferListItem.this.title.setVisibility(0);
                    }
                });
            }
        };
        this.onClickListener = new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                synchronized (GameWallView.lastClickSync) {
                    if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        return;
                    }
                    GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                    if (GameWallUnitOfferListItem.this.appOffer.getState() == AppOffer.State.NOT_CONNECTED || GameWallUnitOfferListItem.this.appOffer.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) {
                        if (com.bee7.sdk.common.util.Utils.canVideoBePlayed(GameWallUnitOfferListItem.this.getContext(), GameWallUnitOfferListItem.this.appOffer, GameWallUnitOfferListItem.this.videoPrequaificationlType)) {
                            if (GameWallUnitOfferListItem.this.onVideoClickListener != null) {
                                GameWallUnitOfferListItem.this.onVideoClickListener.onVideoClick(GameWallUnitOfferListItem.this.appOffer, GameWallUnitOfferListItem.this.appOfferWithResult);
                            }
                        } else if (GameWallUnitOfferListItem.this.onOfferClickListener != null) {
                            GameWallUnitOfferListItem.this.onOfferClickListener.onOfferClick(GameWallUnitOfferListItem.this.appOffer, GameWallUnitOfferListItem.this.appOfferWithResult, false, Publisher.AppOfferStartOrigin.DEFAULT_BTN);
                        }
                    } else if (GameWallUnitOfferListItem.this.appOffer.getState() == AppOffer.State.CONNECTED && GameWallUnitOfferListItem.this.onOfferClickListener != null) {
                        GameWallUnitOfferListItem.this.onOfferClickListener.onOfferClick(GameWallUnitOfferListItem.this.appOffer, GameWallUnitOfferListItem.this.appOfferWithResult, false, Publisher.AppOfferStartOrigin.DEFAULT_BTN);
                    }
                }
            }
        };
    }

    protected void safedk_GameWallUnitOfferListItem_onFinishInflate_4abe03d3070a9928bb94370956105dd0() {
        super.onFinishInflate();
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.title = (TextView) findViewById(R.id.bee7_gamewallGamesListItemTitle);
        this.buttonVideoLayout = (RelativeLayout) findViewById(R.id.gamewallGamesListItemButtonVideoLayout);
        this.videoButton = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemButtonVideo);
        this.videoRewardText = (TextView) findViewById(R.id.gamewallGamesListItemVideoRewardText);
        this.videoRewardIcon = (ImageView) findViewById(R.id.gamewallGamesListItemVideoRewardIcon);
        this.spinner = (ProgressBar) findViewById(R.id.gamewallGamesListItemSpinner);
        this.lockedIconText = (TextView) findViewById(R.id.locked_icon);
        this.flagNew = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemFlagNew);
        this.flagHot = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemFlagHot);
        this.iconLayout = findViewById(R.id.icon_layout);
        this.ad1Text = (TextView) findViewById(R.id.gamewallGamesListItemAd1Text);
        this.vaultKey = (Bee7ImageView) findViewById(getResources().getIdentifier("bee7_vault_key_icon", "id", getContext().getPackageName()));
    }

    public void safedk_GameWallUnitOfferListItem_update_10a394bb5cb24391d4ea9cfbd521c7cd(AppOffer p0, OnOfferClickListener p1, OnVideoClickListener p2, AppOffersModel.VideoButtonPosition p3, AppOffersModel.VideoPrequalType p4, int p5, GameWallConfiguration.UnitType p6, int p7, int p8, float p9, boolean p10) {
        update(p0, p5, p1, p2, p4, p6, p3, p7, p8, 1);
        this.immersiveMode = p10;
        this.exchangeRate = p9;
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (com.bee7.sdk.common.util.Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.title.setTypeface(typeface);
                if (this.lockedIconText != null) {
                    this.lockedIconText.setTypeface(typeface);
                }
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalListener);
        this.icon.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                        GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(true);
                    }
                    if (GameWallUnitOfferListItem.access$100(GameWallUnitOfferListItem.this) != null && GameWallUnitOfferListItem.access$100(GameWallUnitOfferListItem.this).getVisibility() == 0) {
                        GameWallUnitOfferListItem.access$200(GameWallUnitOfferListItem.this, true);
                    }
                    GameWallUnitOfferListItem.access$300(GameWallUnitOfferListItem.this, true);
                } else if (event.getAction() == 1 || event.getAction() == 3) {
                    if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                        GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(false);
                    }
                    if (GameWallUnitOfferListItem.access$100(GameWallUnitOfferListItem.this) != null && GameWallUnitOfferListItem.access$100(GameWallUnitOfferListItem.this).getVisibility() == 0) {
                        GameWallUnitOfferListItem.access$200(GameWallUnitOfferListItem.this, false);
                    }
                    GameWallUnitOfferListItem.access$300(GameWallUnitOfferListItem.this, false);
                }
                return false;
            }
        });
        if (this.lockedIconText != null) {
            setMarginForLockIcon(false);
        }
        this.videoButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    if (GameWallUnitOfferListItem.this.icon != null) {
                        GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(true);
                    }
                    GameWallUnitOfferListItem.access$300(GameWallUnitOfferListItem.this, true);
                } else if (event.getAction() == 1 || event.getAction() == 3) {
                    if (GameWallUnitOfferListItem.this.icon != null) {
                        GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(false);
                    }
                    GameWallUnitOfferListItem.access$300(GameWallUnitOfferListItem.this, false);
                }
                return false;
            }
        });
        this.flagNew.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    if (GameWallUnitOfferListItem.this.icon != null) {
                        GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(true);
                    }
                    if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                        GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(true);
                    }
                } else if (event.getAction() == 1 || event.getAction() == 3) {
                    if (GameWallUnitOfferListItem.this.icon != null) {
                        GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(false);
                    }
                    if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                        GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(false);
                    }
                }
                return false;
            }
        });
        this.flagHot.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    if (GameWallUnitOfferListItem.this.icon != null) {
                        GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(true);
                    }
                    if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                        GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(true);
                    }
                } else if (event.getAction() == 1 || event.getAction() == 3) {
                    if (GameWallUnitOfferListItem.this.icon != null) {
                        GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(false);
                    }
                    if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                        GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(false);
                    }
                }
                return false;
            }
        });
        if (this.vaultKey != null) {
            this.vaultKey.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    if (event.getAction() == 0) {
                        if (GameWallUnitOfferListItem.this.icon != null) {
                            GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(true);
                        }
                        if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                            GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(true);
                        }
                    } else if (event.getAction() == 1 || event.getAction() == 3) {
                        if (GameWallUnitOfferListItem.this.icon != null) {
                            GameWallUnitOfferListItem.this.icon.setOnTouchPaddingChange(false);
                        }
                        if (GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this) != null) {
                            GameWallUnitOfferListItem.access$000(GameWallUnitOfferListItem.this).setOnTouchPaddingChange(false);
                        }
                    }
                    return false;
                }
            });
        }
        this.videoRewardIcon.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItem.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
        update(p0);
    }

    private void safedk_GameWallUnitOfferListItem_setFlagsTouchPaddingChange_d92ef298285d6945301a4ddba0cf7a3d(boolean p0) {
        if (this.flagNew != null && this.flagNew.getVisibility() == 0) {
            this.flagNew.setOnTouchPaddingChange(p0);
        }
        if (this.flagHot != null && this.flagHot.getVisibility() == 0) {
            this.flagHot.setOnTouchPaddingChange(p0);
        }
        if (this.vaultKey != null && this.vaultKey.getVisibility() == 0) {
            this.vaultKey.setOnTouchPaddingChange(p0);
        }
    }

    private void safedk_GameWallUnitOfferListItem_setMarginForLockIcon_f2e0c09995674bb447dce02b2175108f(boolean p0) {
        if (p0) {
            int totalSize = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_list_item_icon_size);
            int availableSizeHeight = (totalSize - getResources().getDimensionPixelSize(R.dimen.bee7_locked_minigame_icon_height)) / 2;
            int availableSizeWidth = (totalSize - getResources().getDimensionPixelSize(R.dimen.bee7_locked_minigame_icon_width)) / 2;
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.lockedIconText.getLayoutParams();
            params.setMargins(getResources().getDimensionPixelSize(R.dimen.bee7_touch_effect_offset) + availableSizeWidth, getResources().getDimensionPixelSize(R.dimen.bee7_touch_effect_offset) + availableSizeHeight, 0, 0);
            this.lockedIconText.setLayoutParams(params);
            return;
        }
        int totalSize2 = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_list_item_icon_size);
        int availableSizeHeight2 = (totalSize2 - getResources().getDimensionPixelSize(R.dimen.bee7_locked_minigame_icon_height)) / 2;
        int availableSizeWidth2 = (totalSize2 - getResources().getDimensionPixelSize(R.dimen.bee7_locked_minigame_icon_width)) / 2;
        RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) this.lockedIconText.getLayoutParams();
        params2.setMargins(availableSizeWidth2, availableSizeHeight2, 0, 0);
        this.lockedIconText.setLayoutParams(params2);
    }

    public void safedk_GameWallUnitOfferListItem_update_1658188c9a9d14dac877d1af5a52630f(AppOffer p0) {
        super.update(p0);
        this.icon.setOnClickListener(this.onClickListener);
        this.title.setOnClickListener(this.onClickListener);
        this.videoButton.setOnClickListener(this.onClickListener);
        this.flagNew.setOnClickListener(this.onClickListener);
        this.flagHot.setOnClickListener(this.onClickListener);
        if (this.vaultKey != null) {
            this.vaultKey.setOnClickListener(this.onClickListener);
        }
        if (this.ad1Text != null) {
            this.ad1Text.setVisibility(8);
        }
        if (this.appOffer instanceof Bee7ExternalOffer) {
            Bee7ExternalOffer extOffer = (Bee7ExternalOffer) this.appOffer;
            Drawable drawable = extOffer.getIcon().getConstantState().newDrawable();
            drawable.mutate();
            this.icon.setImageDrawable(drawable);
            this.videoRewardIcon.setVisibility(8);
            this.videoButton.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_dl_mini));
            this.videoButton.setVisibility(0);
            this.videoRewardText.setVisibility(8);
            if (this.ad1Text != null && !com.bee7.sdk.common.util.Utils.isZhCn()) {
                this.ad1Text.setVisibility(0);
            }
            extOffer.setIconLayout(this);
            if (extOffer.getOfferCallback() != null) {
                extOffer.getOfferCallback().onUpdate(extOffer);
            }
        } else if (this.appOffer.getState() == AppOffer.State.NOT_CONNECTED || this.appOffer.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) {
            if (com.bee7.sdk.common.util.Utils.canVideoBePlayed(getContext(), this.appOffer, this.videoPrequaificationlType)) {
                this.appOfferWithResult.setVideoOffered(true);
                if ((this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.INLINE_REWARD || this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.FULLSCREEN_REWARD) && !this.rewardAlreadyGiven) {
                    this.videoButton.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_play_mini));
                    if (this.appOffer.getVideoReward() > 0) {
                        this.videoRewardText.setVisibility(0);
                        this.videoRewardIcon.setVisibility(0);
                        this.videoRewardText.setText("+" + ((int) (this.appOffer.getVideoReward() * this.exchangeRate)));
                    } else {
                        this.videoRewardText.setVisibility(8);
                        this.videoRewardIcon.setVisibility(8);
                    }
                } else {
                    this.videoButton.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_play_mini));
                    this.videoRewardText.setVisibility(8);
                    this.videoRewardIcon.setVisibility(8);
                }
            } else {
                this.videoRewardText.setVisibility(8);
                this.videoRewardIcon.setVisibility(8);
                this.videoButton.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_dl_mini));
            }
            if (this.appOffer instanceof AppOfferV2) {
                AppOfferV2 ao = (AppOfferV2) this.appOffer;
                if (ao.getFlag() != null) {
                    if (ao.getFlag() == AppOfferV2.FlagType.NEW) {
                        this.flagNew.setVisibility(0);
                        this.flagHot.setVisibility(8);
                    } else {
                        this.flagNew.setVisibility(8);
                        this.flagHot.setVisibility(0);
                    }
                } else {
                    this.flagNew.setVisibility(8);
                    this.flagHot.setVisibility(8);
                }
                this.iconEffect = ao.getIconEffect();
                if (this.ad1Text != null && ao.isShowAdLabel() && !com.bee7.sdk.common.util.Utils.isZhCn()) {
                    this.ad1Text.setVisibility(0);
                }
            }
        } else if (this.appOffer.getState() == AppOffer.State.CONNECTED) {
            this.buttonVideoLayout.setVisibility(8);
            this.flagNew.setVisibility(8);
            this.flagHot.setVisibility(8);
            this.iconEffect = null;
        }
        if (this.appOffer instanceof Bee7InnerApp) {
            Bee7InnerApp innerApp = (Bee7InnerApp) this.appOffer;
            if (innerApp.isLocked()) {
                if (this.vaultKey != null) {
                    this.vaultKey.setVisibility(0);
                }
            } else if (this.vaultKey != null) {
                this.vaultKey.setVisibility(8);
            }
        }
    }

    public void safedk_GameWallUnitOfferListItem_update_ed4f53097a6fc64319261c570b581e34() {
        update(this.appOffer);
    }

    public boolean safedk_GameWallUnitOfferListItem_playIconEffect_f761bcc73035e3999f997778c378731b() {
        if (this.iconEffect == null || this.iconEffectPlayed) {
            return false;
        }
        this.iconEffectPlayed = true;
        try {
            if (this.iconEffect != AppOfferV2.IconEffectType.WOBBLE) {
                return true;
            }
            this.iconLayout.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.bee7_icon_wobble));
            if (this.flagNew.getVisibility() == 0) {
                this.flagNew.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.bee7_icon_wobble));
            }
            if (this.flagHot.getVisibility() != 0) {
                return true;
            }
            this.flagHot.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.bee7_icon_wobble));
            return true;
        } catch (Exception e) {
            return true;
        }
    }

    public AppOffer safedk_GameWallUnitOfferListItem_getAppOffer_f8935ab0bc5010aeddbca2e7a6037d45(String p0) {
        return this.appOffer;
    }

    public String safedk_GameWallUnitOfferListItem_getEllipsisedText_2449c66f2b9030786b7f98775c666bfb(TextView p0) {
        String text = p0.getText().toString();
        com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText: " + text, new Object[0]);
        int lines = p0.getLineCount();
        if (lines <= 1) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 00 returning: " + text, new Object[0]);
            return text;
        }
        int width = p0.getWidth();
        int length = text.length();
        TextUtils.TruncateAt where = TextUtils.TruncateAt.END;
        TextPaint paint = p0.getPaint();
        StringBuffer result = new StringBuffer();
        int start = 0;
        for (int hasLines = 0; hasLines < lines - 1; hasLines++) {
            int measuredChars = paint.breakText(text, start, length, true, width, null);
            if (measuredChars >= length - start) {
                result.append(text.substring(start));
                com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 10 result: " + result.toString(), new Object[0]);
                break;
            }
            int tmp = text.lastIndexOf(10, (start + measuredChars) - 1);
            if (tmp >= 0 && tmp < start + measuredChars) {
                result.append(text.substring(start, tmp + 1));
                com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 20 result: " + result.toString(), new Object[0]);
                start += tmp + 1;
            } else {
                int tmp2 = text.lastIndexOf(32, (start + measuredChars) - 1);
                if (tmp2 >= start) {
                    result.append(text.substring(start, tmp2 + 1));
                    com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 30 result: " + result.toString(), new Object[0]);
                    start += tmp2 + 1;
                } else {
                    result.append(text.substring(start, measuredChars));
                    com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 40 result: " + result.toString(), new Object[0]);
                    start += measuredChars;
                }
            }
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 50 start < length: " + start + " < " + length, new Object[0]);
        if (start < length && start != 0) {
            result.append(TextUtils.ellipsize(text.subSequence(start, length), paint, width, where));
            com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 55 result: " + result.toString(), new Object[0]);
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "getEllipsisedText 90 returning: " + result.toString(), new Object[0]);
        return result.toString();
    }
}
