package com.outfit7.talkingfriends.vca;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.addon.AddOn;
import com.outfit7.talkingfriends.addon.StoreInventory;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.context.InitializingBean;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class VcaManager implements InitializingBean {
    private static final String HASH_FAIL_RECEIPT_ADDONS = "UkVDRUlQVEhBU0gyMDI=";
    private static final String HASH_FAIL_RECEIPT_GRID = "UkVDRUlQVEhBU0gyMDM=";
    private static final String TAG = VcaManager.class.getName();
    private VcaAccount account;
    private AddOnStock addOnStock;
    private final Context context;
    private EventBus eventBus;
    private boolean newState;
    private VcaSaveStateHelper saveStateHelper;
    private StoreInventory storeInventory;

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    public VcaManager(Context context) {
        this.context = context;
    }

    @Override // com.outfit7.talkingfriends.context.InitializingBean
    public void afterPropertiesSet() {
        this.saveStateHelper = new VcaSaveStateHelper(this.context);
        Preconditions.checkNotNull(this.eventBus, "eventBus must not be null");
        Preconditions.checkNotNull(this.storeInventory, "storeInventory must not be null");
    }

    public void setup() {
        if (this.storeInventory.isReady()) {
            if (this.account == null || this.addOnStock == null) {
                this.account = loadAccount();
                if (this.account == null) {
                    this.account = new VcaAccount();
                    this.newState = true;
                }
                this.addOnStock = loadAddOnStock();
                if (this.addOnStock == null) {
                    this.addOnStock = new AddOnStock();
                }
            }
        }
    }

    public boolean hasBoughtGoldCoins() {
        return this.account != null && this.account.getTotalPurchased() > 0;
    }

    public void buyConsumableAddOnAtFullPrice(AddOn addOn) {
        int oldBalance = this.account.getBalance();
        int price = addOn.getPrice();
        this.account.debit(price);
        VcaTransaction transaction = new VcaTransaction(addOn.getId(), "addon-p", -price, Integer.valueOf(this.account.getBalance()));
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerCommonEvents.eventAddonP, "p2", addOn.getId(), "p3", (-price) + "", "p4", this.account.getBalance() + "");
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    public void buyAddOnAtFullPrice(AddOn addOn) {
        int oldBalance = this.account.getBalance();
        int price = addOn.getPrice();
        this.account.debit(price);
        this.addOnStock.add(addOn.getId());
        VcaTransaction transaction = new VcaTransaction(addOn.getId(), "addon-p", -price, Integer.valueOf(this.account.getBalance()));
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerCommonEvents.eventAddonP, "p2", addOn.getId(), "p3", (-price) + "", "p4", this.account.getBalance() + "");
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    public void sellAddOnAtDiscountPrice(AddOn addOn) {
        int oldBalance = this.account.getBalance();
        int price = addOn.calculateReturnPrice();
        this.account.credit(price);
        this.addOnStock.remove(addOn.getId());
        VcaTransaction transaction = new VcaTransaction(addOn.getId(), "addon-r", price, Integer.valueOf(this.account.getBalance()));
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerCommonEvents.eventAddonR, "p2", addOn.getId(), "p3", price + "", "p4", this.account.getBalance() + "");
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    public void seizeAddOnsAtFullPrice(Collection<AddOn> addOns) {
        if (!addOns.isEmpty()) {
            int oldBalance = this.account.getBalance();
            List<VcaTransaction> transactions = new ArrayList<>(addOns.size());
            for (AddOn addOn : addOns) {
                int price = addOn.getPrice();
                this.account.credit(price);
                this.addOnStock.remove(addOn.getId());
                VcaTransaction transaction = new VcaTransaction(addOn.getId(), "addon-lf", price, Integer.valueOf(this.account.getBalance()));
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerCommonEvents.eventAddonLF, "p2", addOn.getId(), "p3", price + "", "p4", this.account.getBalance() + "");
                transactions.add(transaction);
            }
            this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transactions, (VcaReceipt) null, (PurchaseStateChangeData) null);
            fireBalanceChangeEvent(oldBalance);
        }
    }

    public void withdrawAddOnAtFullPrice(AddOn addOn) {
        int oldBalance = this.account.getBalance();
        int price = addOn.getPrice();
        this.account.credit(price);
        this.addOnStock.remove(addOn.getId());
        VcaTransaction transaction = new VcaTransaction(addOn.getId(), "addon-lf", price, Integer.valueOf(this.account.getBalance()));
        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerCommonEvents.eventAddonLF, "p2", addOn.getId(), "p3", price + "", "p4", this.account.getBalance() + "");
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    public void purchasedGoldCoins(String gcId, String receiptData, PurchaseStateChangeData purchaseData, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(gcId), "gcId must not be empty");
        int oldBalance = this.account.getBalance();
        this.account.credit(amount);
        this.account.purchased(amount);
        VcaTransaction transaction = new VcaTransaction(gcId, "gc", amount, Integer.valueOf(this.account.getBalance()));
        VcaReceipt receipt = null;
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData)) {
            receipt = new VcaReceipt(receiptData);
        }
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, receipt, purchaseData);
        fireBalanceChangeEvent(oldBalance);
    }

    public void gotFreeGoldCoins(String gcId, String receiptData, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(gcId), "gcId must not be empty");
        int oldBalance = this.account.getBalance();
        this.account.credit(amount);
        VcaTransaction transaction = new VcaTransaction(gcId, "gc", amount, Integer.valueOf(this.account.getBalance()));
        VcaReceipt receipt = null;
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData)) {
            receipt = new VcaReceipt(receiptData);
        }
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, receipt, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    public void adjustGoldCoins(String gcId, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(gcId), "gcId must not be empty");
        int oldBalance = this.account.getBalance();
        this.account.credit(amount);
        VcaTransaction transaction = new VcaTransaction(gcId, "gc", amount, Integer.valueOf(this.account.getBalance()));
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    public void refundedGoldCoins(String gcId, String receiptData, PurchaseStateChangeData purchaseData, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(gcId), "gcId must not be empty");
        int oldBalance = this.account.getBalance();
        this.account.debit(amount);
        this.account.refunded(amount);
        VcaTransaction transaction = new VcaTransaction(gcId, "gc", -amount, Integer.valueOf(this.account.getBalance()));
        VcaReceipt receipt = null;
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData)) {
            receipt = new VcaReceipt(receiptData);
        }
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, receipt, purchaseData);
        fireBalanceChangeEvent(oldBalance);
    }

    public void takeAwayFreeGoldCoins(String gcId, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(gcId), "gcId must not be empty");
        int oldBalance = this.account.getBalance();
        this.account.debit(amount);
        VcaTransaction transaction = new VcaTransaction(gcId, "gc", -amount, Integer.valueOf(this.account.getBalance()));
        this.saveStateHelper.postSaveStateChange(this.account, this.addOnStock, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireBalanceChangeEvent(oldBalance);
    }

    private void fireBalanceChangeEvent(int oldBalance) {
        VcaBalanceChangeEvent event = new VcaBalanceChangeEvent(this.account.getBalance(), oldBalance);
        this.eventBus.fireEvent(-400, event);
    }

    public boolean hasEnoughGoldCoinsToBuy(AddOn addOn) {
        return this.account.canDebit(addOn.getPrice());
    }

    private VcaAccount loadAccount() {
        VcaAccount account;
        Pair<VcaAccount, Boolean> pair = this.saveStateHelper.loadAccount(true);
        if (pair == null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Parsing VCA account from GRID");
            SharedPreferences prefs = this.context.getSharedPreferences("prefs", 0);
            String balanceAndStockJson = prefs.getString(GridManager.JSON_BALANCE_AND_STOCK, null);
            if (balanceAndStockJson == null) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "No VCA account in GRID");
                return null;
            }
            try {
                JSONObject basObj = new JSONObject(balanceAndStockJson);
                int balance = basObj.getInt("gcBalance");
                int totalPurchased = basObj.getInt("gcTotalPurchased");
                boolean fbLikeRewarded = basObj.getBoolean("fbLikeRewarded");
                boolean newsletterRewarded = basObj.getBoolean("newsletterRewarded");
                boolean pushRewarded = basObj.getBoolean("pushRewarded");
                boolean twitterFollowRewarded = basObj.has("twitterFollowRewarded") && basObj.getBoolean("twitterFollowRewarded");
                boolean youtubeSubscribeRewarded = basObj.has("youtubeSubscribeRewarded") && basObj.getBoolean("youtubeSubscribeRewarded");
                account = new VcaAccount(balance, totalPurchased, fbLikeRewarded, newsletterRewarded, pushRewarded, twitterFollowRewarded, youtubeSubscribeRewarded);
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "Cannot unmarshall balance " + balanceAndStockJson, (Throwable) e);
                return null;
            }
        } else {
            account = (VcaAccount) pair.first;
            if (!((Boolean) pair.second).booleanValue()) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "VCA account hash mismatch");
                reportAddOnsHashFailure();
            }
        }
        if (TalkingFriendsApplication.isInDebugMode()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, account.toString());
            return account;
        }
        return account;
    }

    private AddOnStock loadAddOnStock() {
        AddOnStock stock;
        Pair<AddOnStock, Boolean> pair = this.saveStateHelper.loadAddOnStock(true);
        if (pair == null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Parsing add-on stock from GRID");
            SharedPreferences prefs = this.context.getSharedPreferences("prefs", 0);
            String balanceAndStockJson = prefs.getString(GridManager.JSON_BALANCE_AND_STOCK, null);
            if (balanceAndStockJson == null) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "No add-on stock in GRID");
                return null;
            }
            try {
                JSONObject basObj = new JSONObject(balanceAndStockJson);
                String[] list = RESTClient.JSONArrayOrStringToStringArray(basObj, "addOnStock", false);
                stock = new AddOnStock(list);
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "Cannot unmarshall add-on stock " + balanceAndStockJson, (Throwable) e);
                return null;
            }
        } else {
            stock = (AddOnStock) pair.first;
            if (!((Boolean) pair.second).booleanValue()) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "Add-on stock hash mismatch");
                reportAddOnsHashFailure();
            }
        }
        if (TalkingFriendsApplication.isInDebugMode()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, stock.toString());
            return stock;
        }
        return stock;
    }

    public void sendStateToBackend() {
        this.saveStateHelper.postSendUpdateState();
    }

    public void sendAdjustedStateToBackend(TaskFeedback<Void> feedback) {
        this.saveStateHelper.postSaveState(this.account, this.addOnStock);
        this.saveStateHelper.postSendAdjustedState(feedback);
    }

    public void reportGridHashFailure() {
        reportHashFailure(HASH_FAIL_RECEIPT_GRID);
    }

    private void reportAddOnsHashFailure() {
        reportHashFailure(HASH_FAIL_RECEIPT_ADDONS);
    }

    private void reportHashFailure(String receiptData) {
        VcaReceipt receipt = new VcaReceipt(receiptData);
        this.saveStateHelper.postSaveReceipt(receipt);
    }

    public Map<String, PurchaseManager.PurchaseState> getAllProcessedPurchases() {
        return this.saveStateHelper.loadAllProcessedPurchases();
    }

    public boolean isReady() {
        return (this.account == null || this.addOnStock == null) ? false : true;
    }

    public VcaAccount getAccount() {
        return this.account;
    }

    public void setNewState(boolean newState) {
        this.newState = newState;
    }

    public boolean isNewState() {
        return this.newState;
    }

    public EventBus getEventBus() {
        return this.eventBus;
    }

    public void setEventBus(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public StoreInventory getStoreInventory() {
        return this.storeInventory;
    }

    public void setStoreInventory(StoreInventory storeInventory) {
        this.storeInventory = storeInventory;
    }

    public AddOnStock getAddOnStock() {
        return this.addOnStock;
    }
}
