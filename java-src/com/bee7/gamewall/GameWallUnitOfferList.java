package com.bee7.gamewall;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import com.bee7.gamewall.interfaces.Bee7InnerApp;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnRewardIconListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GameWallUnitOfferList extends GameWallUnit {
    private static final String TAG = null;
    private List<OfferTypePair> appOffers;
    private List<Object> items;
    private LinearLayout offersListView;
    private OnRewardIconListener rewardListener;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;-><clinit>()V");
            safedk_GameWallUnitOfferList_clinit_94630687fc7fc9737c87257e444fcc0d();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOfferList(Context context, List<OfferTypePair> list, OnOfferClickListener onOfferClickListener, OnVideoClickListener onVideoClickListener, AppOffersModel.VideoButtonPosition videoButtonPosition, AppOffersModel.VideoPrequalType videoPrequaificationlType, int maxDailyRewardFreq, int _index, int _column, boolean firstInColumnGroup, float exchangeRate, GameWallConfiguration.LayoutType layoutType, boolean immersiveMode, OnRewardIconListener rewardListener) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;IIIZFLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ZLcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, list, onOfferClickListener, onVideoClickListener, videoButtonPosition, videoPrequaificationlType, maxDailyRewardFreq, _index, _column, firstInColumnGroup, exchangeRate, layoutType, immersiveMode, rewardListener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;IIIZFLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ZLcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
    }

    public void cleanup() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->cleanup()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->cleanup()V");
            safedk_GameWallUnitOfferList_cleanup_db51b0a23be3bcbecea596b11663116a();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->cleanup()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOffer getAppOffer(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallUnitOfferList_getAppOffer_0e09e5f8f5598555920b886ef2ee9262 = safedk_GameWallUnitOfferList_getAppOffer_0e09e5f8f5598555920b886ef2ee9262(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallUnitOfferList_getAppOffer_0e09e5f8f5598555920b886ef2ee9262;
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOfferWithResult getAppOfferWithResult(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        AppOfferWithResult appOfferWithResultSafedk_GameWallUnitOfferList_getAppOfferWithResult_599a7bbdba826ccb45a91727bd3525e1 = safedk_GameWallUnitOfferList_getAppOfferWithResult_599a7bbdba826ccb45a91727bd3525e1(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        return appOfferWithResultSafedk_GameWallUnitOfferList_getAppOfferWithResult_599a7bbdba826ccb45a91727bd3525e1;
    }

    public List<AppOffer> getAppOffers(GameWallConfiguration.UnitType unitType) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOffers(Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOffers(Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;)Ljava/util/List;");
        List<AppOffer> listSafedk_GameWallUnitOfferList_getAppOffers_5ad0a780a7d1ce49b01e367b0dd90807 = safedk_GameWallUnitOfferList_getAppOffers_5ad0a780a7d1ce49b01e367b0dd90807(unitType);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->getAppOffers(Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;)Ljava/util/List;");
        return listSafedk_GameWallUnitOfferList_getAppOffers_5ad0a780a7d1ce49b01e367b0dd90807;
    }

    @Override // com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean playItemIconEffect() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->playItemIconEffect()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->playItemIconEffect()Z");
        boolean zSafedk_GameWallUnitOfferList_playItemIconEffect_1986279777e5295f36ce0973bd1f26d8 = safedk_GameWallUnitOfferList_playItemIconEffect_1986279777e5295f36ce0973bd1f26d8();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->playItemIconEffect()Z");
        return zSafedk_GameWallUnitOfferList_playItemIconEffect_1986279777e5295f36ce0973bd1f26d8;
    }

    public void setRewardListener(OnRewardIconListener rewardListener) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
            safedk_GameWallUnitOfferList_setRewardListener_ee7fcd8936acd9346bdd6dcd1ce0d5f1(rewardListener);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->update()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->update()V");
            safedk_GameWallUnitOfferList_update_8f9e3298a3a086a3ce3b8ef4743c5764();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->update()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update(AppOffer appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferList;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_GameWallUnitOfferList_update_3fa9791c9f7d0ea27915841352bcfa21(appOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferList;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    static void safedk_GameWallUnitOfferList_clinit_94630687fc7fc9737c87257e444fcc0d() {
        TAG = GameWallUnitOfferList.class.getName();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class OfferTypePair {
        AppOffer appOffer;
        GameWallConfiguration.UnitType unitType;

        public OfferTypePair(AppOffer appOffer, GameWallConfiguration.UnitType unitType) {
            this.appOffer = appOffer;
            this.unitType = unitType;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOfferList(Context p1, List p2, OnOfferClickListener p3, OnVideoClickListener p4, AppOffersModel.VideoButtonPosition p5, AppOffersModel.VideoPrequalType p6, int p7, int p8, int p9, boolean p10, float p11, GameWallConfiguration.LayoutType p12, boolean p13, OnRewardIconListener p14, StartTimeStats p15) {
        super(p1, p8, 0, p9);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferList;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;IIIZFLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ZLcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOfferList;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;IIIZFLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ZLcom/bee7/gamewall/interfaces/OnRewardIconListener;)V")) {
            return;
        }
        super(p1, p8, 0, p9);
        com.bee7.sdk.common.util.Logger.debug(TAG, "Instantiating GameWallUnitOfferList: row: " + this.index + ", column " + this.column + ", layoutType: " + p12 + ", " + Utils.convertToSimpleNames(p2), new Object[0]);
        this.appOffers = p2;
        this.rewardListener = p14;
        inflate(getContext(), R.layout.gamewall_unit_offer_list, this);
        this.offersListView = (LinearLayout) findViewById(R.id.GwUnitOfferListItem_listview);
        if (p10) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.offersListView.setBackground(getResources().getDrawable(R.drawable.bee7_content_bg));
            } else {
                this.offersListView.setBackgroundDrawable(getResources().getDrawable(R.drawable.bee7_content_bg));
            }
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.offersListView.getLayoutParams();
            params.height += getResources().getDimensionPixelSize(R.dimen.bee7_games_list_holder_padding_top);
            this.offersListView.setLayoutParams(params);
            this.offersListView.setPadding(this.offersListView.getPaddingLeft(), this.offersListView.getPaddingTop() + getResources().getDimensionPixelSize(R.dimen.bee7_games_list_holder_padding_top), this.offersListView.getPaddingRight(), this.offersListView.getPaddingBottom());
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.offersListView.setBackground(null);
        } else {
            this.offersListView.setBackgroundDrawable(null);
        }
        this.items = new ArrayList();
        boolean vaultAdded = false;
        int offerCnt = 0;
        for (int i = 0; i < this.offersListView.getChildCount(); i++) {
            final View item = this.offersListView.getChildAt(i);
            if (p2.size() > offerCnt) {
                if (item instanceof GameWallUnitOfferListItemInnerApp) {
                    AppOffer offerItem = ((OfferTypePair) p2.get(offerCnt)).appOffer;
                    if ((offerItem instanceof Bee7InnerApp) && (((Bee7InnerApp) offerItem).isVault() || ((Bee7InnerApp) offerItem).isReward())) {
                        vaultAdded = true;
                        if (((Bee7InnerApp) offerItem).isReward()) {
                            ((GameWallUnitOfferListItemInnerApp) item).setRewardListener(p14);
                        }
                        ((GameWallUnitOfferListItemInnerApp) item).update(offerItem, p3, p4, p5, p6, p7, ((OfferTypePair) p2.get(offerCnt)).unitType, this.index, i, p11, p13);
                        offerCnt++;
                    } else {
                        Handler handler = new Handler(Looper.getMainLooper());
                        handler.post(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOfferList.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((View) item).setVisibility(8);
                            }
                        });
                    }
                } else {
                    ((GameWallUnitOfferListItem) item).update(((OfferTypePair) p2.get(offerCnt)).appOffer, p3, p4, p5, p6, p7, ((OfferTypePair) p2.get(offerCnt)).unitType, this.index, i, p11, p13);
                    ((GameWallUnitOfferListItem) item).getAppOfferWithResult(null).setLayoutType(p12);
                    offerCnt++;
                }
            } else {
                final boolean vaultAddedFinal = vaultAdded;
                Handler handler2 = new Handler(Looper.getMainLooper());
                handler2.post(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOfferList.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ((View) item).setVisibility(vaultAddedFinal ? 8 : 4);
                    }
                });
            }
            this.items.add(item);
        }
    }

    public AppOffer safedk_GameWallUnitOfferList_getAppOffer_0e09e5f8f5598555920b886ef2ee9262(String p0) {
        for (Object item : this.items) {
            if (((GameWallUnitOffer) item).getAppOffer(null) != null && ((GameWallUnitOffer) item).getAppOffer(null).getId().equalsIgnoreCase(p0)) {
                return ((GameWallUnitOffer) item).getAppOffer(null);
            }
        }
        return null;
    }

    public AppOfferWithResult safedk_GameWallUnitOfferList_getAppOfferWithResult_599a7bbdba826ccb45a91727bd3525e1(String p0) {
        for (Object item : this.items) {
            if (item != null && ((GameWallUnitOffer) item).getAppOffer(null) != null && ((GameWallUnitOffer) item).getAppOffer(null).getId() != null && ((GameWallUnitOffer) item).getAppOffer(null).getId().equalsIgnoreCase(p0)) {
                return ((GameWallUnitOffer) item).getAppOfferWithResult(null);
            }
        }
        return null;
    }

    public void safedk_GameWallUnitOfferList_update_3fa9791c9f7d0ea27915841352bcfa21(AppOffer p0) {
        if (p0 != null) {
            for (int i = 0; i < this.offersListView.getChildCount(); i++) {
                View view = this.offersListView.getChildAt(i);
                if (view instanceof GameWallUnitOfferListItem) {
                    if (((GameWallUnitOfferListItem) view).getAppOffer(null) != null && ((GameWallUnitOfferListItem) view).getAppOffer(null).getId().equalsIgnoreCase(p0.getId())) {
                        ((GameWallUnitOfferListItem) view).update(p0);
                    }
                } else if ((view instanceof GameWallUnitOfferListItemInnerApp) && !((GameWallUnitOfferListItemInnerApp) view).isEmpty() && ((GameWallUnitOfferListItemInnerApp) view).getAppOffer(null).getId().equalsIgnoreCase(p0.getId())) {
                    ((GameWallUnitOfferListItemInnerApp) view).update(p0);
                }
            }
        }
    }

    public void safedk_GameWallUnitOfferList_update_8f9e3298a3a086a3ce3b8ef4743c5764() {
        for (int i = 0; i < this.offersListView.getChildCount(); i++) {
            View view = this.offersListView.getChildAt(i);
            if (view instanceof GameWallUnitOfferListItem) {
                if (!((GameWallUnitOfferListItem) view).isEmpty()) {
                    ((GameWallUnitOfferListItem) view).update();
                }
            } else if ((view instanceof GameWallUnitOfferListItemInnerApp) && !((GameWallUnitOfferListItemInnerApp) view).isEmpty()) {
                ((GameWallUnitOfferListItemInnerApp) view).update();
            }
        }
    }

    public List<AppOffer> safedk_GameWallUnitOfferList_getAppOffers_5ad0a780a7d1ce49b01e367b0dd90807(GameWallConfiguration.UnitType p0) {
        List<AppOffer> offers = new ArrayList<>();
        for (OfferTypePair offerTypePair : this.appOffers) {
            if (offerTypePair.unitType == p0) {
                offers.add(offerTypePair.appOffer);
            }
        }
        return offers;
    }

    public boolean safedk_GameWallUnitOfferList_playItemIconEffect_1986279777e5295f36ce0973bd1f26d8() {
        boolean played = false;
        for (int i = 0; i < this.offersListView.getChildCount(); i++) {
            View view = this.offersListView.getChildAt(i);
            if ((view instanceof GameWallUnitOfferListItem) && !((GameWallUnitOfferListItem) view).isEmpty() && (played = ((GameWallUnitOfferListItem) view).playIconEffect())) {
                break;
            }
        }
        return played;
    }

    public void safedk_GameWallUnitOfferList_cleanup_db51b0a23be3bcbecea596b11663116a() {
        if (this.offersListView != null) {
            for (int i = 0; i < this.offersListView.getChildCount(); i++) {
                View view = this.offersListView.getChildAt(i);
                if (view instanceof GameWallUnitOffer) {
                    ((GameWallUnitOffer) view).cleanup();
                }
            }
        }
    }

    public void safedk_GameWallUnitOfferList_setRewardListener_ee7fcd8936acd9346bdd6dcd1ce0d5f1(OnRewardIconListener p0) {
        this.rewardListener = p0;
    }
}
