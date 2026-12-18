package com.outfit7.talkingfriends.vca;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import com.android.vending.billing.Base64;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.push.PushHandler;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.MsgElt;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.addon.AddOnManager;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.event.ActivityResult;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.iap.IapPackManager;
import com.outfit7.talkingfriends.task.TaskFeedback;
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
import org.json.JSONObject;
import org.springframework.util.CollectionUtils;

/* JADX INFO: loaded from: classes2.dex */
public class GoldCoinsPurchaseHelper implements EventListener {
    private static final long DAILY_REWARD_LIMIT_MS = 64800000;
    private static final String PREF_LAST_DAILY_REWARD_MS = "lastDailyGcRewardMs";
    private static final String TAG = GoldCoinsPurchaseHelper.class.getName();
    private final MainProxy activity;
    private AddOnManager addOnManager;
    private boolean bubbleEnabled;
    private final EventBus eventBus;
    private Set<Object> goldCoinsQueue;
    private final IapPackManager iapPackManager;
    private int pendingBubbleAmount;
    private Bitmap pendingBubbleAppIcon;
    private boolean pendingBubbleIsFree;
    private final PurchaseManager purchaseManager;
    private final VcaManager vcaManager;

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

    public GoldCoinsPurchaseHelper(MainProxy activity, EventBus eventBus, PurchaseManager purchaseManager, VcaManager vcaManager, IapPackManager iapPackManager, AddOnManager addOnManager) {
        this(activity, eventBus, purchaseManager, vcaManager, iapPackManager);
        this.addOnManager = addOnManager;
        Preconditions.checkNotNull(addOnManager, "addOnManager must not be null");
    }

    public GoldCoinsPurchaseHelper(MainProxy activity, EventBus eventBus, PurchaseManager purchaseManager, VcaManager vcaManager, IapPackManager iapPackManager) {
        this.bubbleEnabled = true;
        this.pendingBubbleAmount = 0;
        this.pendingBubbleIsFree = false;
        this.activity = activity;
        this.eventBus = eventBus;
        this.purchaseManager = purchaseManager;
        this.vcaManager = vcaManager;
        this.iapPackManager = iapPackManager;
        this.addOnManager = null;
        Preconditions.checkNotNull(activity, "activity must not be null");
        Preconditions.checkNotNull(purchaseManager, "purchaseManager must not be null");
        Preconditions.checkNotNull(vcaManager, "vcaManager must not be null");
        Preconditions.checkNotNull(iapPackManager, "iapPackManager must not be null");
        eventBus.addListener(-202, this);
        eventBus.addListener(CommonEvents.PUSH_REGISTRATION, this);
        eventBus.addListener(CommonEvents.NEWSLETTER_SUBSCRIPTION, this);
        eventBus.addListener(-9, this);
    }

    public void processEnqueuedItems() {
        boolean enqueued;
        if (!safedk_CollectionUtils_isEmpty_bb683bbbe8ae071afba25fb1663ff464(this.goldCoinsQueue)) {
            Iterator<Object> i = this.goldCoinsQueue.iterator();
            while (i.hasNext()) {
                Object obj = i.next();
                if (obj instanceof GoldCoinsPackReward) {
                    GoldCoinsPackReward reward = (GoldCoinsPackReward) obj;
                    enqueued = rewardGoldCoinsPack(reward);
                } else if (obj instanceof GoldCoinsOfferReward) {
                    GoldCoinsOfferReward reward2 = (GoldCoinsOfferReward) obj;
                    enqueued = rewardOfferGoldCoins(reward2);
                } else if (obj instanceof GoldCoinsPackSeizure) {
                    GoldCoinsPackSeizure seizure = (GoldCoinsPackSeizure) obj;
                    enqueued = seizeGoldCoinsPack(seizure);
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
        List<PurchaseStateChangeData> historyItems = this.purchaseManager.readAllOrders();
        if (!historyItems.isEmpty()) {
            Map<String, PurchaseManager.PurchaseState> processedItems = this.vcaManager.getAllProcessedPurchases();
            for (PurchaseStateChangeData purchaseData : historyItems) {
                if (processedItems == null) {
                    onPurchase(purchaseData);
                } else {
                    PurchaseManager.PurchaseState state = processedItems.get(purchaseData.getOrderId());
                    if (state == null || state != purchaseData.getPurchaseState()) {
                        onPurchase(purchaseData);
                    }
                }
            }
        }
    }

    public String getGoldCoinsPackPrice(GoldCoinsPack gcPack) {
        return this.iapPackManager.getPrice(gcPack.getFullId(this.activity));
    }

    public Integer getGoldCoinsAmount(GoldCoinsPack gcPack) {
        return getGoldCoinsAmount(gcPack, null);
    }

    public Integer getGoldCoinsAmount(GoldCoinsPack gcPack, String bonusId) {
        return (bonusId == null || bonusId.equals("")) ? this.iapPackManager.getAmount(gcPack.getFullId(this.activity), "coins") : this.iapPackManager.getAmount(gcPack.getFullId(this.activity) + "-" + bonusId, "coins");
    }

    public String getGoldCoinsAmountText(GoldCoinsPack gcPack) {
        return this.iapPackManager.getAmountText(gcPack.getFullId(this.activity), "coins");
    }

    public void buy(GoldCoinsPack pack) {
        String iapId = pack.getFullId(this.activity);
        this.purchaseManager.buy(iapId);
    }

    public void rewardGoldCoinsPack(GoldCoinsPack gcPack) {
        rewardGoldCoinsPack(new GoldCoinsPackReward(gcPack, null, null));
    }

    public boolean rewardGoldCoinsPack(GoldCoinsPackReward reward) {
        if (!this.iapPackManager.isReady() || !this.vcaManager.isReady()) {
            if (this.goldCoinsQueue == null) {
                this.goldCoinsQueue = new LinkedHashSet();
            }
            this.goldCoinsQueue.add(reward);
            return true;
        }
        GoldCoinsPack gcPack = reward.getGoldCoinsPack();
        String bonusId = reward.getBonusId();
        Integer amount = getGoldCoinsAmount(gcPack, bonusId);
        if (amount == null) {
            amount = getGoldCoinsAmount(gcPack);
        }
        if (amount == null || amount.intValue() < 0) {
            return false;
        }
        String gcId = gcPack.getFullId(this.activity);
        String receipt = reward.getReceiptData();
        switch (gcPack) {
            case DAILY:
                this.vcaManager.gotFreeGoldCoins(gcId, receipt, amount.intValue());
                this.activity.getEventTracker().logEvent("daily-reward", "gc", "p1", "gc", "p3", "" + amount, "p4", "" + this.vcaManager.getAccount().getBalance());
                break;
            case FIRST_INSTALL:
            case DAILY_REMINDER:
            case PUSH:
            case WHEEL_OF_FORTUNE:
                this.vcaManager.gotFreeGoldCoins(gcId, receipt, amount.intValue());
                this.activity.getEventTracker().logEvent(EventTrackerCommonEvents.eventOffersInt, "p2", gcPack.getId(), "p3", amount + "", "p4", this.vcaManager.getAccount().getBalance() + "");
                break;
            case FACEBOOK_LIKE:
                if (this.vcaManager.getAccount().isFacebookLikeRewarded()) {
                    return false;
                }
                this.vcaManager.getAccount().setFacebookLikeRewarded(true);
                this.vcaManager.gotFreeGoldCoins(gcId, receipt, amount.intValue());
                this.activity.getEventTracker().logEvent(EventTrackerCommonEvents.eventOffersInt, "p2", gcPack.getId(), "p3", amount + "", "p4", this.vcaManager.getAccount().getBalance() + "");
                break;
                break;
            case SUBSCRIBE_TO_PUSH:
                if (this.vcaManager.getAccount().isPushRewarded()) {
                    return false;
                }
                this.vcaManager.getAccount().setPushRewarded(true);
                this.vcaManager.gotFreeGoldCoins(gcId, receipt, amount.intValue());
                this.activity.getEventTracker().logEvent(EventTrackerCommonEvents.eventOffersInt, "p2", gcPack.getId(), "p3", amount + "", "p4", this.vcaManager.getAccount().getBalance() + "");
                break;
                break;
            case TWITTER_FOLLOW:
                if (this.vcaManager.getAccount().isTwitterFollowRewarded()) {
                    return false;
                }
                this.vcaManager.getAccount().setTwitterFollowRewarded(true);
                this.vcaManager.gotFreeGoldCoins(gcId, receipt, amount.intValue());
                this.activity.getEventTracker().logEvent(EventTrackerCommonEvents.eventOffersInt, "p2", gcPack.getId(), "p3", amount + "", "p4", this.vcaManager.getAccount().getBalance() + "");
                break;
                break;
            case YOUTUBE_SUBSCRIBE:
                if (this.vcaManager.getAccount().isYouTubeSubscribeRewarded()) {
                    return false;
                }
                this.vcaManager.getAccount().setYouTubeSubscribeRewarded(true);
                this.vcaManager.gotFreeGoldCoins(gcId, receipt, amount.intValue());
                this.activity.getEventTracker().logEvent(EventTrackerCommonEvents.eventOffersInt, "p2", gcPack.getId(), "p3", amount + "", "p4", this.vcaManager.getAccount().getBalance() + "");
                break;
                break;
            case STACK:
            case POUCH:
            case BAG:
            case CHEST:
            case VAULT:
                this.vcaManager.purchasedGoldCoins(gcId, receipt, reward.getPurchaseData(), amount.intValue());
                break;
            default:
                throw new IllegalArgumentException("Unknown gold coins pack " + gcPack);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Rewarded " + amount + " gold coins from " + reward);
        showBubble(amount.intValue(), gcPack.isFree());
        return false;
    }

    public void rewardOfferGoldCoins(String offerProviderId, int amount) {
        rewardOfferGoldCoins(offerProviderId, amount, null);
    }

    public void rewardOfferGoldCoins(String offerProviderId, int amount, Bitmap appIcon) {
        rewardOfferGoldCoins(new GoldCoinsOfferReward(offerProviderId, amount, appIcon));
    }

    public boolean rewardOfferGoldCoins(GoldCoinsOfferReward reward) {
        int amount = reward.getAmount();
        if (amount < 0) {
            return false;
        }
        if (!this.vcaManager.isReady()) {
            if (this.goldCoinsQueue == null) {
                this.goldCoinsQueue = new LinkedHashSet();
            }
            this.goldCoinsQueue.add(reward);
            return true;
        }
        this.vcaManager.gotFreeGoldCoins(reward.getOfferProviderId(), null, amount);
        if (!reward.isShowRewardBubble()) {
            return false;
        }
        showBubble(amount, GoldCoinsPack.OFFER.isFree(), reward.getAppIcon());
        return false;
    }

    public void seizeGoldCoinsPack(GoldCoinsPack gcPack) {
        seizeGoldCoinsPack(new GoldCoinsPackSeizure(gcPack, null, null));
    }

    public boolean seizeGoldCoinsPack(GoldCoinsPackSeizure seizure) {
        if (!this.iapPackManager.isReady() || !this.vcaManager.isReady()) {
            if (this.goldCoinsQueue == null) {
                this.goldCoinsQueue = new LinkedHashSet();
            }
            this.goldCoinsQueue.add(seizure);
            return true;
        }
        GoldCoinsPack gcPack = seizure.getGoldCoinsPack();
        Integer amount = getGoldCoinsAmount(gcPack);
        if (amount == null || amount.intValue() < 0) {
            return false;
        }
        int balance = this.vcaManager.getAccount().getBalance();
        if (balance < amount.intValue() && this.addOnManager != null) {
            this.addOnManager.seizeAddOns(amount.intValue() - balance);
        }
        String gcId = gcPack.getFullId(this.activity);
        switch (gcPack) {
            case SUBSCRIBE_TO_PUSH:
                if (!this.vcaManager.getAccount().isPushRewarded()) {
                    return false;
                }
                this.vcaManager.getAccount().setPushRewarded(false);
                this.vcaManager.takeAwayFreeGoldCoins(gcId, amount.intValue());
                break;
                break;
            case TWITTER_FOLLOW:
            case YOUTUBE_SUBSCRIBE:
            default:
                throw new IllegalArgumentException("Unknown gold coins pack " + gcPack);
            case STACK:
            case POUCH:
            case BAG:
            case CHEST:
            case VAULT:
                this.vcaManager.refundedGoldCoins(gcId, seizure.getReceiptData(), seizure.getPurchaseData(), amount.intValue());
                break;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Seized " + amount + " gold coins with " + gcPack);
        showBubble(-amount.intValue(), false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBubble(int amount, boolean isFree) {
        showBubble(amount, isFree, null);
    }

    private void showBubble(int amount, boolean isFree, Bitmap appIcon) {
        if (amount != 0 && TalkingFriendsApplication.getSettings().allowWardrobe()) {
            if (!this.bubbleEnabled) {
                this.pendingBubbleAmount += amount;
                if (isFree) {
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
            NotifyMessage gcMsg = new NotifyMessage(this.activity, isFree);
            String pathToFont = TalkingFriendsApplication.getMainActivity().getResources().getString(R.string.custom_bubble_font);
            if (pathToFont != null && !pathToFont.equals("")) {
                gcMsg.setCustomFont(pathToFont);
            }
            String msg = String.format("%+,d", Integer.valueOf(amount));
            gcMsg.addMsg(MsgElt.MessageType.REWARD_BUBBLE, R.drawable.wardrobe_reward_coins, msg, appIcon);
            gcMsg.queueOnStoppedQueue = true;
            MainProxy.messageQueue.addMessage(gcMsg);
        }
    }

    public void setBubbleEnabled(boolean enabled) {
        this.bubbleEnabled = enabled;
    }

    public void triggerPendingBubble() {
        setBubbleEnabled(true);
        showBubble(this.pendingBubbleAmount, this.pendingBubbleIsFree, this.pendingBubbleAppIcon);
    }

    public void checkAndGiveDailyGoldCoinsReward() {
        SharedPreferences prefs = this.activity.getSharedPreferences("prefs", 0);
        long lastTime = prefs.getLong(PREF_LAST_DAILY_REWARD_MS, 0L);
        long currTime = System.currentTimeMillis();
        if (lastTime > 0) {
            long dDays = (currTime - lastTime) / 64800000;
            if (dDays > 0) {
                rewardGoldCoinsPack(GoldCoinsPack.DAILY);
            } else {
                return;
            }
        }
        prefs.edit().putLong(PREF_LAST_DAILY_REWARD_MS, currTime).apply();
    }

    public void checkAndGiveAdjustedGoldCoins() {
        SharedPreferences prefs = this.activity.getSharedPreferences("prefs", 0);
        String balanceAndStockJson = prefs.getString(GridManager.JSON_BALANCE_AND_STOCK, null);
        if (balanceAndStockJson == null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "No VCA account in GRID");
            return;
        }
        try {
            JSONObject basObj = new JSONObject(balanceAndStockJson);
            final int amount = basObj.getInt("gcAdjust");
            if (amount != 0) {
                TaskFeedback<Void> feedback = new TaskFeedback<Void>() { // from class: com.outfit7.talkingfriends.vca.GoldCoinsPurchaseHelper.1
                    @Override // com.outfit7.talkingfriends.task.TaskFeedback
                    public void onStart() {
                    }

                    @Override // com.outfit7.talkingfriends.task.TaskFeedback
                    public void onCancel() {
                        com.outfit7.funnetworks.util.Logger.info(GoldCoinsPurchaseHelper.TAG, "Cannot adjust " + amount + " gold coins for now. Postponed");
                    }

                    @Override // com.outfit7.talkingfriends.task.TaskFeedback
                    public void onFinish(Void result) {
                        GoldCoinsPurchaseHelper.this.vcaManager.adjustGoldCoins("gcAdjust", amount);
                        com.outfit7.funnetworks.util.Logger.debug(GoldCoinsPurchaseHelper.TAG, "Adjusted " + amount + " gold coins");
                        GoldCoinsPurchaseHelper.this.activity.getEventTracker().logEvent(EventTrackerCommonEvents.eventAdjust, "p3", amount + "", "p4", GoldCoinsPurchaseHelper.this.vcaManager.getAccount().getBalance() + "");
                        GoldCoinsPurchaseHelper.this.showBubble(amount, false);
                        GoldCoinsPurchaseHelper.this.vcaManager.sendStateToBackend();
                    }

                    @Override // com.outfit7.talkingfriends.task.TaskFeedback
                    public void onError(Exception e) {
                        com.outfit7.funnetworks.util.Logger.warning(GoldCoinsPurchaseHelper.TAG, "Cannot adjust " + amount + " gold coins for now", (Throwable) e);
                    }
                };
                this.vcaManager.sendAdjustedStateToBackend(feedback);
            }
        } catch (Exception e) {
        }
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -202:
                PurchaseStateChangeData data = (PurchaseStateChangeData) eventData;
                onPurchase(data);
                return;
            case CommonEvents.PUSH_REGISTRATION /* -150 */:
                boolean registered = ((Boolean) eventData).booleanValue();
                if (registered) {
                    rewardGoldCoinsPack(GoldCoinsPack.SUBSCRIBE_TO_PUSH);
                    return;
                } else {
                    seizeGoldCoinsPack(GoldCoinsPack.SUBSCRIBE_TO_PUSH);
                    return;
                }
            case -9:
                ActivityResult result = (ActivityResult) eventData;
                switch (result.getRequestCode()) {
                    case 10:
                        rewardGoldCoinsPack(GoldCoinsPack.FACEBOOK_LIKE);
                        return;
                    case 11:
                    default:
                        return;
                    case 12:
                        this.eventBus.postEvent(-11);
                        return;
                    case 13:
                        rewardGoldCoinsPack(GoldCoinsPack.TWITTER_FOLLOW);
                        return;
                    case 14:
                        rewardGoldCoinsPack(GoldCoinsPack.YOUTUBE_SUBSCRIBE);
                        return;
                }
            default:
                throw new IllegalArgumentException("Unknown eventId " + eventId);
        }
    }

    private void onPurchase(PurchaseStateChangeData data) {
        String id = data.getItemId();
        String bonusId = data.getDeveloperPayload();
        GoldCoinsPack gcPack = GoldCoinsPack.valueFromId(this.activity, id);
        if (gcPack != null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Gold coins purchase state change: " + data);
            String orderJ = "{ \"store\": \"" + this.purchaseManager.getStoreName() + "\", \"orderId\": \"" + data.getOrderId() + "\", \"purchaseState\": \"" + data.getPurchaseState() + "\", \"ts\": \"" + data.getPurchaseTime() + "\" }";
            String orderB = safedk_Base64_encodeWebSafe_862ed34cdaf197b29802af5697084f79(orderJ.getBytes(), false);
            switch (data.getPurchaseState()) {
                case PURCHASED:
                    rewardGoldCoinsPack(new GoldCoinsPackReward(gcPack, orderB, data, bonusId));
                    break;
            }
        }
    }

    public boolean checkPushAndNewsletterStatus() {
        if (TalkingFriendsApplication.getSettings().allowPush() && Build.VERSION.SDK_INT >= 8 && TalkingFriendsApplication.isSubscribedToPushNotifications(this.activity)) {
            if (!this.vcaManager.getAccount().isPushRewarded()) {
                this.eventBus.fireEvent(CommonEvents.PUSH_REGISTRATION, true);
            }
        } else if (this.vcaManager.getAccount().isPushRewarded()) {
            PushHandler.register(this.activity);
            SharedPreferences settings = this.activity.getSharedPreferences(this.activity.getPreferencesName(), 0);
            settings.edit().putBoolean("notifications", true).apply();
            SharedPreferences settings2 = this.activity.getSharedPreferences("prefs", 0);
            settings2.edit().putBoolean("askedNotifications", true).apply();
            return true;
        }
        return false;
    }
}
