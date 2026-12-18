package com.outfit7.talkingtom.food;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import com.android.vending.billing.Base64;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.AppleConstantsExtended;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.MsgElt;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.iap.IapPackManager;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.R;
import com.outfit7.util.NotifyMessage;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.util.CollectionUtils;

/* JADX INFO: loaded from: classes2.dex */
public class FoodPurchaseHelper implements EventListener {
    private static final String TAG = FoodPurchaseHelper.class.getName();
    private final EventBus eventBus;
    private final FoodManager foodManager;
    private Set<Object> foodQueue;
    private final IapPackManager iapPackManager;
    private final Main main;
    private Bitmap pendingBubbleAppIcon;
    private final PurchaseManager purchaseManager;
    private O7CommonOkAlertDialog videoRewardDialog;
    private boolean bubbleEnabled = true;
    private int pendingBubbleAmount = 0;
    private boolean pendingBubbleIsFree = false;
    private int watchAnotherAmount = 0;

    public static String safedk_Base64_encodeWebSafe_862ed34cdaf197b29802af5697084f79(byte[] p0, boolean p1) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Base64;->encodeWebSafe([BZ)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Base64;->encodeWebSafe([BZ)Ljava/lang/String;");
        String strEncodeWebSafe = Base64.encodeWebSafe(p0, p1);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/Base64;->encodeWebSafe([BZ)Ljava/lang/String;");
        return strEncodeWebSafe;
    }

    public static boolean safedk_CollectionUtils_isEmpty_bb683bbbe8ae071afba25fb1663ff464(Collection p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/CollectionUtils;->isEmpty(Ljava/util/Collection;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/CollectionUtils;->isEmpty(Ljava/util/Collection;)Z");
        boolean zIsEmpty = CollectionUtils.isEmpty((Collection<?>) p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/CollectionUtils;->isEmpty(Ljava/util/Collection;)Z");
        return zIsEmpty;
    }

    public FoodPurchaseHelper(Main main, EventBus eventBus, PurchaseManager purchaseManager, FoodManager foodManager, IapPackManager iapPackManager) {
        this.main = main;
        this.eventBus = eventBus;
        this.purchaseManager = purchaseManager;
        this.foodManager = foodManager;
        this.iapPackManager = iapPackManager;
        Preconditions.checkNotNull(main, "main must not be null");
        Preconditions.checkNotNull(purchaseManager, "purchaseManager must not be null");
        Preconditions.checkNotNull(foodManager, "foodManager must not be null");
        Preconditions.checkNotNull(iapPackManager, "iapPackManager must not be null");
        eventBus.addListener(-202, this);
        eventBus.addListener(-1, this);
    }

    public void processEnqueuedItems() {
        boolean enqueued;
        if (!safedk_CollectionUtils_isEmpty_bb683bbbe8ae071afba25fb1663ff464(this.foodQueue)) {
            Iterator<Object> i = this.foodQueue.iterator();
            while (i.hasNext()) {
                Object obj = i.next();
                if (obj instanceof FoodPackReward) {
                    FoodPackReward reward = (FoodPackReward) obj;
                    enqueued = rewardFoodPack(reward);
                } else if (obj instanceof FoodOfferReward) {
                    FoodOfferReward reward2 = (FoodOfferReward) obj;
                    enqueued = rewardOfferFood(reward2);
                } else if (obj instanceof FoodPackSeizure) {
                    FoodPackSeizure seizure = (FoodPackSeizure) obj;
                    enqueued = seizeFoodPack(seizure);
                } else {
                    throw new IllegalArgumentException("Unkown object " + obj);
                }
                if (!enqueued) {
                    i.remove();
                }
            }
        }
    }

    public void checkForChangedPurchases() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "checkForChangedPurchases()!");
        List<PurchaseStateChangeData> historyItems = this.purchaseManager.readAllOrders();
        if (!historyItems.isEmpty()) {
            Map<String, PurchaseManager.PurchaseState> processedItems = this.foodManager.getAllProcessedPurchases();
            for (PurchaseStateChangeData purchaseData : historyItems) {
                if (processedItems == null) {
                    com.outfit7.funnetworks.util.Logger.debug(TAG, "checkForChangedPurchases() #1");
                    onPurchase(purchaseData, true);
                } else {
                    PurchaseManager.PurchaseState state = processedItems.get(purchaseData.getOrderId());
                    if (state == null || state != purchaseData.getPurchaseState()) {
                        com.outfit7.funnetworks.util.Logger.debug(TAG, "checkForChangedPurchases() #2");
                        onPurchase(purchaseData, true);
                    }
                }
            }
        }
    }

    public String getFoodPackPrice(FoodPack fPack) {
        return this.iapPackManager.getPrice(fPack.getId());
    }

    public Integer getFoodAmount(FoodPack fPack) {
        return getFoodAmount(fPack, null);
    }

    public Integer getFoodAmount(FoodPack fPack, String bonusId) {
        return (bonusId == null || bonusId.equals("")) ? this.iapPackManager.getAmount(fPack.getId(), "food") : this.iapPackManager.getAmount(fPack.getId() + "-" + bonusId, "food");
    }

    public String getFoodAmountText(FoodPack fPack) {
        return this.iapPackManager.getAmountText(fPack.getId(), "food");
    }

    public void buy(FoodPack pack) {
        String iapId = pack.getId();
        if (this.purchaseManager.buy(iapId)) {
            SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
            prefs.edit().putInt(AppleConstantsExtended.kEventInAppFirstTimeParameterPurchaseOpen, prefs.getInt(AppleConstantsExtended.kEventInAppFirstTimeParameterPurchaseOpen, 0) + 1).apply();
        }
    }

    public void rewardFoodPack(FoodPack pack) {
        rewardFoodPack(new FoodPackReward(pack, null, null));
    }

    public boolean rewardFoodPack(FoodPackReward reward) {
        if (!this.iapPackManager.isReady() || !this.foodManager.isReady()) {
            if (this.foodQueue == null) {
                this.foodQueue = new LinkedHashSet();
            }
            this.foodQueue.add(reward);
            return true;
        }
        Bitmap bitmap = null;
        FoodPack fPack = reward.getFoodPack();
        String bonusId = reward.getBonusId();
        Integer amount = getFoodAmount(fPack, bonusId);
        if (amount == null) {
            amount = getFoodAmount(fPack);
        }
        if (amount == null || amount.intValue() <= 0) {
            return false;
        }
        String fId = fPack.getId();
        String receipt = reward.getReceiptData();
        switch (fPack) {
            case FIRST_INSTALL:
            case DAILY_REWARD:
            case PUSH:
                this.foodManager.gotFreeFood(fId, receipt, amount.intValue());
                this.main.getEventTracker().logEvent(EventTrackerCommonEvents.eventOffersInt, "p1", "food", "p2", fId, "p3", amount + "", "p4", getFoodManager().getState().getNumber() + "");
                bitmap = Util.drawableToBitmap(this.main.getResources().getDrawable(R.drawable.popup_food_image));
                break;
            case PLUS100:
                bitmap = Util.drawableToBitmap(this.main.getResources().getDrawable(R.drawable.snack_popup_small));
                this.foodManager.purchasedFood(fId, receipt, reward.getPurchaseData(), amount.intValue());
                break;
            case PLUS400:
                bitmap = Util.drawableToBitmap(this.main.getResources().getDrawable(R.drawable.snack_popup_medium));
                this.foodManager.purchasedFood(fId, receipt, reward.getPurchaseData(), amount.intValue());
                break;
            case UNLIMITED:
                break;
            default:
                throw new IllegalArgumentException("Unknown food pack " + fPack);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Rewarded " + amount + " food from " + reward);
        if (fPack == FoodPack.FIRST_INSTALL) {
            return false;
        }
        showBubble(amount.intValue(), fPack.isFree(), bitmap);
        return false;
    }

    public void rewardOfferFood(String offerProviderId, int amount) {
        rewardOfferFood(new FoodOfferReward(offerProviderId, amount, false));
    }

    public void rewardOfferFood(String offerProviderId, int amount, Bitmap appIcon) {
        rewardOfferFood(new FoodOfferReward(offerProviderId, amount, false, appIcon));
    }

    public boolean rewardOfferFood(FoodOfferReward reward) {
        int amount = reward.getAmount();
        if (amount <= 0) {
            return false;
        }
        if (!this.foodManager.isReady()) {
            if (this.foodQueue == null) {
                this.foodQueue = new LinkedHashSet();
            }
            this.foodQueue.add(reward);
            return true;
        }
        this.foodManager.gotFreeFood(reward.getOfferProviderId(), null, amount);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Got " + amount + " offer food from " + reward);
        if (reward.isShowBubble()) {
            showBubble(amount, true, reward.getAppIcon());
            return false;
        }
        this.watchAnotherAmount = amount;
        return false;
    }

    public void seizeFoodPack(FoodPack pack) {
        seizeFoodPack(new FoodPackSeizure(pack, null, null));
    }

    public boolean seizeFoodPack(FoodPackSeizure seizure) {
        if (!this.iapPackManager.isReady() || !this.foodManager.isReady()) {
            if (this.foodQueue == null) {
                this.foodQueue = new LinkedHashSet();
            }
            this.foodQueue.add(seizure);
            return true;
        }
        FoodPack pack = seizure.getFoodPack();
        Integer amount = getFoodAmount(pack);
        if (amount == null || amount.intValue() <= 0) {
            return false;
        }
        String fId = pack.getId();
        switch (pack) {
            case PLUS100:
            case PLUS400:
                this.foodManager.refundedFood(fId, seizure.getReceiptData(), seizure.getPurchaseData(), amount.intValue());
                break;
            case UNLIMITED:
                break;
            default:
                throw new IllegalArgumentException("Unknown food pack " + pack);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Seized " + amount + " food with " + pack);
        showBubble(-amount.intValue(), false);
        return false;
    }

    private void showBubble(int amount, boolean free) {
        showBubble(amount, free, null);
    }

    private void showBubble(int amount, boolean free, Bitmap appIcon) {
        if (amount != 0 && !this.main.isFullVersion(false)) {
            if (!this.bubbleEnabled) {
                this.pendingBubbleAmount += amount;
                if (free) {
                    this.pendingBubbleIsFree = true;
                }
                if (this.pendingBubbleAmount < 0) {
                    this.pendingBubbleIsFree = false;
                }
                this.pendingBubbleAppIcon = appIcon;
                return;
            }
            this.pendingBubbleAmount = 0;
            this.pendingBubbleIsFree = false;
            this.pendingBubbleAppIcon = null;
            NotifyMessage bubble = new NotifyMessage(this.main, free);
            bubble.setCustomBackground(true, R.drawable.dialog_background);
            bubble.setCustomFont(this.main.getString(R.string.info_web_screen_extra_bold_typeface), this.main.getString(R.string.info_web_screen_semi_bold_typeface));
            String msg = String.format("+%d ", Integer.valueOf(amount));
            bubble.addMsg(MsgElt.MessageType.REWARD_BUBBLE, R.drawable.snack_purchase_small, msg, appIcon);
            bubble.queueOnStoppedQueue = true;
            MainProxy.messageQueue.addMessage(bubble);
        }
    }

    public void setBubbleEnabled(boolean enabled) {
        this.bubbleEnabled = enabled;
    }

    public void triggerPendingBubble() {
        setBubbleEnabled(true);
        showBubble(this.pendingBubbleAmount, this.pendingBubbleIsFree, this.pendingBubbleAppIcon);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -202:
                PurchaseStateChangeData data = (PurchaseStateChangeData) eventData;
                onPurchase(data, false);
                return;
            case -1:
                return;
            default:
                throw new IllegalArgumentException("Unknown eventId " + eventId);
        }
    }

    private void onPurchase(PurchaseStateChangeData data, boolean fromCheckForChangedPurchases) {
        String id = data.getItemId();
        String bonusId = data.getDeveloperPayload();
        FoodPack fPack = FoodPack.valueFromId(id);
        if (fPack != null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Food purchase state change: " + data);
            String orderJ = "{ \"store\": \"" + this.purchaseManager.getStoreName() + "\", \"orderId\": \"" + data.getOrderId() + "\", \"purchaseState\": \"" + data.getPurchaseState() + "\", \"ts\": \"" + data.getPurchaseTime() + "\" }";
            String orderB = safedk_Base64_encodeWebSafe_862ed34cdaf197b29802af5697084f79(orderJ.getBytes(), false);
            switch (data.getPurchaseState()) {
                case PURCHASED:
                    if (fPack == FoodPack.UNLIMITED) {
                        this.foodManager.purchasedInfinity(orderB, fromCheckForChangedPurchases, data);
                    } else {
                        rewardFoodPack(new FoodPackReward(fPack, orderB, data, bonusId));
                    }
                    break;
            }
        }
    }

    public FoodManager getFoodManager() {
        return this.foodManager;
    }

    public int getWatchAnotherAmount() {
        return this.watchAnotherAmount;
    }

    public void setWatchAnotherAmount(int watchAnotherAmount) {
        this.watchAnotherAmount = watchAnotherAmount;
    }

    public void setVideoRewardDialog(O7CommonOkAlertDialog videoRewardDialog) {
        this.videoRewardDialog = videoRewardDialog;
    }

    public O7CommonOkAlertDialog getVideoRewardDialog() {
        return this.videoRewardDialog;
    }
}
