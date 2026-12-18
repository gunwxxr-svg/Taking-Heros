package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.gamewall.views.Bee7Button;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class GameWallUnitOfferExternal extends GameWallUnitOffer {
    public static final String NativeAdsAdChoicesView = "NativeAdsAdChoicesView";
    public static final String NativeAdsAdFlagView = "NativeAdsAdFlagView";
    public static final String NativeAdsCallToActionButton = "NativeAdsCtaButton";
    public static final String NativeAdsContainerView = "NativeAdsContainerView";
    public static final String NativeAdsDescriptionLabel = "NativeAdsDescriptionLabel";
    public static final String NativeAdsIconView = "NativeAdsIconView";
    public static final String NativeAdsIsPortrait = "NativeAdsIsPortrait";
    public static final String NativeAdsMediaView = "NativeAdsMediaView";
    public static final String NativeAdsTitleLabel = "NativeAdsTitleLabel";
    private static final String TAG = null;
    private LinearLayout adChoices;
    private TextView adText;
    private LinearLayout container;
    private Bee7Button ctaBtn;
    private TextView description;
    private LinearLayout mediaView;
    private Publisher publisher;
    private LinearLayout titleLayout;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><clinit>()V");
            safedk_GameWallUnitOfferExternal_clinit_6a92f57746960712c841afb5e705adfc();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOfferExternal(Context context, Publisher publisher, AppOffer _appOffer, GameWallConfiguration.UnitType _unitType, int _index, int _indexV, int _column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, publisher, _appOffer, _unitType, _index, _indexV, _column, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V");
    }

    private void init() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->init()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->init()V");
            safedk_GameWallUnitOfferExternal_init_86a3a571ae1b7c8424e0e554a9c0cdaf();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->init()V");
        }
    }

    public Map<String, View> getAdViews() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getAdViews()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getAdViews()Ljava/util/Map;");
        Map<String, View> mapSafedk_GameWallUnitOfferExternal_getAdViews_19f47e69e23b3685d10a7f07e730fc89 = safedk_GameWallUnitOfferExternal_getAdViews_19f47e69e23b3685d10a7f07e730fc89();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getAdViews()Ljava/util/Map;");
        return mapSafedk_GameWallUnitOfferExternal_getAdViews_19f47e69e23b3685d10a7f07e730fc89;
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOffer getAppOffer(String ignored) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallUnitOfferExternal_getAppOffer_2d99670b4bfd9bb356a0dab1dea1caca = safedk_GameWallUnitOfferExternal_getAppOffer_2d99670b4bfd9bb356a0dab1dea1caca(ignored);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallUnitOfferExternal_getAppOffer_2d99670b4bfd9bb356a0dab1dea1caca;
    }

    public Map<String, Object> getParams() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getParams()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getParams()Ljava/util/Map;");
        Map<String, Object> mapSafedk_GameWallUnitOfferExternal_getParams_3201d64eb55ff3ef7dfdb26156dbff63 = safedk_GameWallUnitOfferExternal_getParams_3201d64eb55ff3ef7dfdb26156dbff63();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->getParams()Ljava/util/Map;");
        return mapSafedk_GameWallUnitOfferExternal_getParams_3201d64eb55ff3ef7dfdb26156dbff63;
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setMediaViewSize(int width, int height) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->setMediaViewSize(II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->setMediaViewSize(II)V");
            safedk_GameWallUnitOfferExternal_setMediaViewSize_0d096e5560ad809ffe7683ddb9479576(width, height);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->setMediaViewSize(II)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->update()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->update()V");
            safedk_GameWallUnitOfferExternal_update_6c8290653a0011d425ddbec0c5361188();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->update()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit
    public void update(AppOffer _appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.update(_appOffer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferExternal;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        safedk_GameWallUnitOfferExternal_update_8bef6f6df383623c3c19ae65c9eb5450(_appOffer);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferExternal;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
    }

    static void safedk_GameWallUnitOfferExternal_clinit_6a92f57746960712c841afb5e705adfc() {
        TAG = GameWallUnitOfferBanner.class.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOfferExternal(Context p1, Publisher p2, AppOffer p3, GameWallConfiguration.UnitType p4, int p5, int p6, int p7, StartTimeStats p8) {
        int topOffset;
        super(p1, p3, 0, null, null, null, p4, AppOffersModel.VideoButtonPosition.LEFT, p5, p6, p7);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOfferExternal;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V")) {
            return;
        }
        super(p1, p3, 0, null, null, null, p4, AppOffersModel.VideoButtonPosition.LEFT, p5, p6, p7);
        com.bee7.sdk.common.util.Logger.debug(TAG, "instantiating GameWallUnitOfferExternal " + this.appOffer.getId(), new Object[0]);
        this.publisher = p2;
        init();
        if (this.index == 0 && (topOffset = getResources().getDimensionPixelSize(R.dimen.bee7_video_top_offset)) > 0) {
            View unitView = findViewById(R.id.gameWallUnitExternal);
            unitView.setPadding(unitView.getPaddingLeft(), unitView.getPaddingTop() + topOffset, unitView.getPaddingRight(), unitView.getPaddingBottom());
        }
        update(p3);
    }

    private void safedk_GameWallUnitOfferExternal_init_86a3a571ae1b7c8424e0e554a9c0cdaf() {
        inflate(getContext(), R.layout.gamewall_unit_offer_external, this);
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.spinner = (ProgressBar) findViewById(R.id.gamewallGamesListItemSpinner);
        this.title = (TextView) findViewById(R.id.gamewallGamesListItemTitle);
        this.description = (TextView) findViewById(R.id.gamewallGamesListItemDescription);
        this.titleLayout = (LinearLayout) findViewById(R.id.gamewallGamesListItemTitleLayout);
        this.adText = (TextView) findViewById(R.id.gamewallGamesListItemAdText);
        this.ctaBtn = (Bee7Button) findViewById(R.id.external_offer_button);
        this.adChoices = (LinearLayout) findViewById(R.id.ad_choices_container);
        this.mediaView = (LinearLayout) findViewById(R.id.bee7_mediaContainer);
        this.container = (LinearLayout) findViewById(R.id.gameWallUnitExternalContainer);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (com.bee7.sdk.common.util.Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.title.setTypeface(typeface);
                this.description.setTypeface(typeface);
                this.ctaBtn.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
    }

    public void safedk_GameWallUnitOfferExternal_update_8bef6f6df383623c3c19ae65c9eb5450(AppOffer p0) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "update " + this.appOffer.getId(), new Object[0]);
        super.update(p0);
        this.description.setVisibility(0);
        if (this.appOffer.getLocalizedDescription() != null) {
            this.description.setText(this.appOffer.getLocalizedDescription());
        }
        if (this.adText != null && !com.bee7.sdk.common.util.Utils.isZhCn()) {
            this.adText.setVisibility(0);
        }
        if (this.ctaBtn != null && ((Bee7ExternalOffer) p0).getCtaText() != null) {
            this.ctaBtn.setText(((Bee7ExternalOffer) p0).getCtaText());
        }
        this.icon.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferExternal.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
    }

    public void safedk_GameWallUnitOfferExternal_update_6c8290653a0011d425ddbec0c5361188() {
        update(this.appOffer);
    }

    public AppOffer safedk_GameWallUnitOfferExternal_getAppOffer_2d99670b4bfd9bb356a0dab1dea1caca(String p0) {
        return this.appOffer;
    }

    public Map<String, View> safedk_GameWallUnitOfferExternal_getAdViews_19f47e69e23b3685d10a7f07e730fc89() {
        HashMap<String, View> res = new HashMap<>(8);
        if (this.container != null) {
            res.put("NativeAdsContainerView", this.container);
        }
        if (this.mediaView != null) {
            res.put("NativeAdsMediaView", this.mediaView);
        }
        if (this.icon != null) {
            res.put("NativeAdsIconView", this.icon);
        }
        if (this.title != null) {
            res.put("NativeAdsTitleLabel", this.title);
        }
        if (this.description != null) {
            res.put("NativeAdsDescriptionLabel", this.description);
        }
        if (this.ctaBtn != null) {
            res.put("NativeAdsCtaButton", this.ctaBtn);
        }
        if (this.adChoices != null) {
            res.put("NativeAdsAdChoicesView", this.adChoices);
        }
        if (this.adText != null) {
            res.put("NativeAdsAdFlagView", this.adText);
        }
        return res;
    }

    public Map<String, Object> safedk_GameWallUnitOfferExternal_getParams_3201d64eb55ff3ef7dfdb26156dbff63() {
        HashMap<String, Object> res = new HashMap<>(1);
        return res;
    }

    public void safedk_GameWallUnitOfferExternal_setMediaViewSize_0d096e5560ad809ffe7683ddb9479576(int p0, int p1) {
        if (this.mediaView != null) {
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) this.mediaView.getLayoutParams();
            if (Utils.isPortrate(getContext())) {
                lp.width = p0;
                lp.height = (int) ((p0 / 16.0f) * 9.0f);
            } else {
                lp.height = p1 / 2;
                lp.width = (int) ((lp.height * 16.0f) / 9.0f);
                DisplayMetrics dm = getContext().getResources().getDisplayMetrics();
                if (dm != null) {
                    float ratio = Math.min(dm.heightPixels, dm.widthPixels) / Math.max(dm.heightPixels, dm.widthPixels);
                    if (ratio > 0.7f) {
                        lp.width = p0 / 2;
                        lp.height = (int) ((lp.width / 16.0f) * 9.0f);
                    }
                }
            }
            this.mediaView.setLayoutParams(lp);
        }
    }
}
