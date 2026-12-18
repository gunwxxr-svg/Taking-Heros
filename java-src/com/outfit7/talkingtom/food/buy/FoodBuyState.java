package com.outfit7.talkingtom.food.buy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import com.outfit7.ads.O7Ads;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.O7AdsManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.iap.IapPack;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.food.FoodPack;
import com.outfit7.talkingtom.food.FoodStockChangeEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.springframework.util.CollectionUtils;

/* JADX INFO: loaded from: classes2.dex */
public class FoodBuyState extends UiState implements EventListener {
    private static final int DEFAULT_FOOD_AMOUNT = 1;
    public static final int LOADING_CLIP_TIMEOUT = 20000;
    private List<FoodBuyItem> buyItems;
    private Handler handler;
    private Runnable handlerRunnable;
    private FoodPack lastFreeFoodPack;
    private FoodBuyViewHelper viewHelper;
    private boolean handlerStarted = false;
    private boolean eventClipShownReported = false;

    public static boolean safedk_CollectionUtils_isEmpty_f13c11ed158373b8f4a40241a84ceaaa(Map p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/CollectionUtils;->isEmpty(Ljava/util/Map;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/CollectionUtils;->isEmpty(Ljava/util/Map;)Z");
        boolean zIsEmpty = CollectionUtils.isEmpty((Map<?, ?>) p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/CollectionUtils;->isEmpty(Ljava/util/Map;)Z");
        return zIsEmpty;
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        switch ((WardrobeAction) action) {
            case FORWARD:
                List<FoodBuyItem> buyItems = prepareBuyItems();
                this.viewHelper.getBuyView().updateView(buyItems);
                break;
            case BACK:
                if (callerState == this) {
                    clearData();
                    removeSetWaitClipLoaded();
                    this.viewHelper.close();
                    return;
                }
                Preconditions.checkState(callerState == this.viewHelper.getOffersState(), "Invalid caller state %s", callerState);
                break;
                break;
            case CLOSE:
                clearData();
                removeSetWaitClipLoaded();
                this.viewHelper.close();
                return;
            case BUY_GC_ITEM:
                Preconditions.checkState(callerState == this, "Invalid caller state %s", callerState);
                itemClicked((FoodBuyItem) actionObject);
                return;
            case OPEN_OFFERS:
                Preconditions.checkState(callerState == this, "Invalid caller state %s", callerState);
                if (!this.viewHelper.getMainProxy().startSpecialOffers()) {
                    this.viewHelper.getStateManager().fireAction(this.viewHelper.getOffersState(), WardrobeAction.FORWARD);
                    return;
                }
                return;
            default:
                throwOnUnknownAction(action, callerState);
                break;
        }
        int foodNumber = this.viewHelper.getFoodManager().getNumber();
        this.viewHelper.getBuyView().updateNumber(foodNumber);
        this.viewHelper.showBuyGCView();
    }

    private void clearData() {
        this.buyItems = null;
    }

    private List<FoodBuyItem> prepareBuyItems() {
        this.buyItems = new LinkedList();
        Map<String, IapPack> iapPackMap = this.viewHelper.getIapPackManager().getIapPackMap();
        if (safedk_CollectionUtils_isEmpty_f13c11ed158373b8f4a40241a84ceaaa(iapPackMap)) {
            return this.buyItems;
        }
        Context context = this.viewHelper.getMainProxy();
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        for (IapPack iapPack : iapPackMap.values()) {
            FoodBuyItem item = resolveIapPack(context, prefs, iapPack);
            if (item != null) {
                this.buyItems.add(item);
            }
        }
        if (!this.viewHelper.getMainProxy().getPurchaseManager().isBillingAvailable()) {
            return this.buyItems;
        }
        List<FoodBuyItem> limitedItems = new LinkedList<>();
        try {
            Integer.parseInt(prefs.getString("iapFreeOffersCount", "1"));
        } catch (Exception e) {
        }
        FoodBuyItem firstItem = getNextFreeItem(null, this.buyItems);
        if (firstItem != null) {
            limitedItems.add(firstItem);
        }
        for (FoodBuyItem item2 : this.buyItems) {
            if (!item2.getPack().isFree() && (limitedItems.size() <= 0 || item2.getPack() != FoodPack.PLUS100)) {
                limitedItems.add(item2);
            }
        }
        return limitedItems;
    }

    private FoodBuyItem getNextFreeItem(FoodPack lastPack, List<FoodBuyItem> buyItems) {
        boolean wasLastPack = false;
        FoodBuyItem firstFreeItem = null;
        for (FoodBuyItem item : buyItems) {
            if (item.getPack().isFree()) {
                if (firstFreeItem == null) {
                    firstFreeItem = item;
                }
                if (!wasLastPack && lastPack != null) {
                    if (item.getPack() == lastPack) {
                        wasLastPack = true;
                    }
                } else {
                    return item;
                }
            }
        }
        return firstFreeItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItem(FoodBuyItem buyItem) {
        if (this.viewHelper != null && this.viewHelper.getBuyView() != null && this.buyItems != null) {
            getViewHelper().getBuyView().purchaseScreenVideoSpinnerSetup(false);
            this.buyItems.remove(buyItem);
            if (this.lastFreeFoodPack == buyItem.getPack()) {
                this.lastFreeFoodPack = null;
            }
            ArrayList<FoodBuyItem> newFilteredList = new ArrayList<>();
            for (FoodBuyItem item : this.buyItems) {
                if (item.getPack() != FoodPack.CLIP) {
                    newFilteredList.add(item);
                }
            }
            getViewHelper().getBuyView().updateView(newFilteredList);
        }
    }

    private FoodBuyItem resolveIapPack(Context context, SharedPreferences prefs, IapPack pack) {
        Integer amount;
        String iapId = pack.getId();
        FoodPack fPack = FoodPack.valueFromId(iapId);
        if (fPack != null) {
            switch (fPack) {
                case PLUS100:
                case PLUS400:
                    if (!this.viewHelper.getMainProxy().getPurchaseManager().isBillingAvailable() || (amount = this.viewHelper.getFoodPurchaseHelper().getFoodAmount(fPack)) == null || amount.intValue() <= 0) {
                        return null;
                    }
                    String price = this.viewHelper.getFoodPurchaseHelper().getFoodPackPrice(fPack);
                    return new FoodBuyItem(price, amount, fPack, this.viewHelper.getFoodPurchaseHelper().getFoodAmountText(fPack));
                case UNLIMITED:
                    if (!this.viewHelper.getMainProxy().getPurchaseManager().isBillingAvailable()) {
                        return null;
                    }
                    String price2 = this.viewHelper.getFoodPurchaseHelper().getFoodPackPrice(fPack);
                    return new FoodBuyItem(price2, null, fPack, null);
                default:
                    return null;
            }
        }
        return resolveClips(iapId);
    }

    private FoodBuyItem resolveFreePack(FoodPack pack) {
        Integer amount = this.viewHelper.getFoodPurchaseHelper().getFoodAmount(pack);
        if (amount == null || amount.intValue() <= 0) {
            return null;
        }
        return new FoodBuyItem(null, amount, pack, null);
    }

    private FoodBuyItem resolveClips(String iapId) {
        String id;
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            if (this.viewHelper.getMainProxy().mO7adsManager == null || !O7Ads.getRewardedVideos().isLoaded()) {
                return null;
            }
        } else if (this.viewHelper.getMainProxy().getClipManager() == null || this.viewHelper.getMainProxy().getClipManager().getCurrentProvider() == null) {
            return null;
        }
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            id = O7Ads.getRewardedVideos().getProviderBEIdentifier();
        } else {
            id = this.viewHelper.getMainProxy().getClipManager().getCurrentProvider().getProviderID();
            if (!this.viewHelper.getMainProxy().getClipManager().haveClip()) {
                return null;
            }
        }
        if (!iapId.equalsIgnoreCase(id) && !TalkingFriendsApplication.isInDebugMode()) {
            return null;
        }
        Integer amount = this.viewHelper.getIapPackManager().getAmount(iapId, "food");
        if (amount == null || amount.intValue() <= 0) {
            amount = 1;
        }
        if (!this.eventClipShownReported) {
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventShowVideoOffers, "p1", "iap", "p2", id, "p3", ((Main) TalkingFriendsApplication.getMainActivity()).getVideoOfferedCounter() + "");
            this.eventClipShownReported = true;
        }
        return new FoodBuyItem(null, null, FoodPack.CLIP, amount + "+");
    }

    private void itemClicked(FoodBuyItem buyItem) {
        FoodPack pack = buyItem.getPack();
        MainProxy mainProxy = this.viewHelper.getMainProxy();
        switch (pack) {
            case PLUS100:
            case PLUS400:
            case UNLIMITED:
                if (this.viewHelper.getFoodBuyItemClickEnabled()) {
                    this.viewHelper.setFoodBuyItemClickEnabled(false);
                    this.viewHelper.getFoodPurchaseHelper().buy(pack);
                    return;
                }
                return;
            case CLIP:
                getViewHelper().getBuyView().purchaseScreenVideoSpinnerSetup(true);
                ((Main) mainProxy).setClipLoaded(false);
                this.handlerStarted = false;
                String clipProvider = "";
                if (!O7AdsManager.USE_O7_ADS_LIBRARY && TalkingFriendsApplication.getMainActivity().getClipManager().getCurrentProvider() != null) {
                    clipProvider = TalkingFriendsApplication.getMainActivity().getClipManager().getCurrentProvider().getProviderID();
                }
                if (O7AdsManager.USE_O7_ADS_LIBRARY && TalkingFriendsApplication.getMainActivity().mO7adsManager != null && O7Ads.getRewardedVideos().isLoaded()) {
                    clipProvider = O7Ads.getRewardedVideos().getProviderBEIdentifier();
                }
                ((Main) TalkingFriendsApplication.getMainActivity()).setPreviousVideoOfferedCounter(((Main) TalkingFriendsApplication.getMainActivity()).getVideoOfferedCounter());
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventClickVideoOffers, "p1", "iap", "p2", clipProvider, "p3", ((Main) TalkingFriendsApplication.getMainActivity()).getVideoOfferedCounter() + "");
                ((Main) TalkingFriendsApplication.getMainActivity()).setVideoOfferedCounter(0);
                ((Main) TalkingFriendsApplication.getMainActivity()).setVideoClickOnHand(false);
                mainProxy.startClip();
                return;
            default:
                throw new IllegalStateException("Unknown pack " + pack);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean haveClipAsyncWithNewAdsLib() {
        return O7AdsManager.USE_O7_ADS_LIBRARY ? O7Ads.getRewardedVideos().isLoaded() : this.viewHelper.getMainProxy().getClipManager().haveClipASync();
    }

    public void setWaitClipLoaded(boolean clipLoaded) {
        this.handlerStarted = true;
        com.outfit7.funnetworks.util.Logger.debug("==CLIP_ERROR==", "setWaitClipLoaded -> clipLoaded = " + clipLoaded);
        if (clipLoaded && haveClipAsyncWithNewAdsLib()) {
            FoodBuyView buyView = getViewHelper().getBuyView();
            if (buyView != null) {
                buyView.purchaseScreenVideoSpinnerSetup(false);
            }
            O7CommonOkAlertDialog dialog = getViewHelper().getFoodPurchaseHelper().getVideoRewardDialog();
            if (dialog != null) {
                dialog.getAlertDialogView().setSpinner(1);
            }
            this.handlerStarted = false;
            return;
        }
        this.handler = new Handler();
        this.handlerRunnable = new Runnable() { // from class: com.outfit7.talkingtom.food.buy.FoodBuyState.1
            @Override // java.lang.Runnable
            public void run() {
                boolean hClip = FoodBuyState.this.haveClipAsyncWithNewAdsLib();
                com.outfit7.funnetworks.util.Logger.debug("==CLIP_ERROR==", "setWaitClipLoaded -> handler -> haveClip = " + hClip);
                if (!hClip && FoodBuyState.this.buyItems != null) {
                    for (FoodBuyItem item : FoodBuyState.this.buyItems) {
                        if (item != null && item.getPack() == FoodPack.CLIP) {
                            FoodBuyState.this.removeItem(item);
                            break;
                        }
                    }
                    O7CommonOkAlertDialog dialog2 = FoodBuyState.this.getViewHelper().getFoodPurchaseHelper().getVideoRewardDialog();
                    if (dialog2 != null) {
                        dialog2.getAlertDialogView().setSpinner(2);
                    }
                }
            }
        };
        this.handler.postDelayed(this.handlerRunnable, 20000L);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        if (isEntered()) {
            switch (eventId) {
                case 2:
                    FoodStockChangeEvent event = (FoodStockChangeEvent) eventData;
                    this.viewHelper.getBuyView().updateNumber(event.getNumber());
                    break;
            }
        }
    }

    public FoodBuyViewHelper getViewHelper() {
        return this.viewHelper;
    }

    public void setViewHelper(FoodBuyViewHelper viewHelper) {
        this.viewHelper = viewHelper;
    }

    public void removeSetWaitClipLoaded() {
        if (this.handler != null && this.handlerRunnable != null) {
            this.handler.removeCallbacks(this.handlerRunnable);
            this.handlerStarted = false;
        }
    }

    public boolean isHandlerStarted() {
        return this.handlerStarted;
    }

    public void setEventClipShownReported(boolean eventClipShownReported) {
        this.eventClipShownReported = eventClipShownReported;
    }
}
