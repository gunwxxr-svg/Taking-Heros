package com.outfit7.talkingtom.food;

import android.content.Context;
import android.util.Pair;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.context.InitializingBean;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.vca.VcaReceipt;
import com.outfit7.talkingfriends.vca.VcaTransaction;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.food.db.FoodSaveStateHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.Map;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class FoodManager implements InitializingBean {
    private static final String HASH_FAIL_RECEIPT_GRID = "UkVDRUlQVEhBU0gyMDM=";
    private static final String HASH_FAIL_RECEIPT_STATE = "UkVDRUlQVEhBU0gyMDI=";
    private static final String TAG = FoodManager.class.getName();
    private static final String TRANSACTION_TYPE = "food";
    private final Context context;
    private final EventBus eventBus;
    private boolean newState;
    private FoodSaveStateHelper saveStateHelper;
    private FoodState state;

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

    public FoodManager(Context context, EventBus eventBus) {
        this.context = context;
        this.eventBus = eventBus;
    }

    @Override // com.outfit7.talkingfriends.context.InitializingBean
    public void afterPropertiesSet() {
        this.saveStateHelper = new FoodSaveStateHelper(this.context);
        Preconditions.checkNotNull(this.eventBus, "eventBus must not be null");
        this.state = loadState();
        if (this.state == null) {
            this.state = new FoodState();
            this.state.changeNumber(6);
            this.newState = true;
        }
    }

    public void debug() {
        this.state.changeNumber(1);
    }

    public void purchasedFood(String fId, String receiptData, PurchaseStateChangeData purchaseData, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(fId), "fId must not be empty");
        Preconditions.checkState(amount >= 0, "Must purchased >= 0 food");
        int oldNumber = this.state.getNumber();
        this.state.changeNumber(amount);
        VcaTransaction transaction = new VcaTransaction(fId, TRANSACTION_TYPE, amount, Integer.valueOf(this.state.getNumber()));
        VcaReceipt receipt = null;
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData)) {
            receipt = new VcaReceipt(receiptData);
        }
        this.saveStateHelper.postSaveStateChange(this.state, transaction, receipt, purchaseData);
        fireNumberChangeEvent(oldNumber);
        ((Main) this.context).getEventTracker().logEvent(EventTrackerCommonEvents.eventIap, "p1", TRANSACTION_TYPE, "p2", fId, "p3", amount + "", "p4", this.state.getNumber() + "");
    }

    public void purchasedInfinity(String receiptData, boolean fromCheckForChangedPurchases, PurchaseStateChangeData purchaseData) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData), "receiptData must not be empty");
        VcaReceipt receipt = new VcaReceipt(receiptData);
        this.saveStateHelper.postSaveReceipt(receipt);
        if (!fromCheckForChangedPurchases) {
            ((Main) this.context).getEventTracker().logEvent(EventTrackerCommonEvents.eventIap, "p1", TRANSACTION_TYPE, "p2", FoodPack.UNLIMITED.getId());
        }
    }

    public void gotFreeFood(String fId, String receiptData, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(fId), "fId must not be empty");
        Preconditions.checkState(amount >= 0, "Must got >= 0 free food");
        int oldNumber = this.state.getNumber();
        this.state.changeNumber(amount);
        VcaTransaction transaction = new VcaTransaction(fId, TRANSACTION_TYPE, amount, Integer.valueOf(this.state.getNumber()));
        VcaReceipt receipt = null;
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData)) {
            receipt = new VcaReceipt(receiptData);
        }
        this.saveStateHelper.postSaveStateChange(this.state, transaction, receipt, (PurchaseStateChangeData) null);
        fireNumberChangeEvent(oldNumber);
    }

    public void consumedFood(int delta, boolean fireEvent) {
        int oldNumber = this.state.getNumber();
        this.state.changeNumber(delta);
        this.saveStateHelper.postSaveStateChange(this.state, (Collection<VcaTransaction>) null, (VcaReceipt) null, (PurchaseStateChangeData) null);
        if (fireEvent) {
            fireNumberChangeEvent(oldNumber);
        }
    }

    public void refundedFood(String fId, String receiptData, PurchaseStateChangeData purchaseData, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(fId), "fId must not be empty");
        Preconditions.checkState(amount >= 0, "Must refunded >= 0 food");
        int oldNumber = this.state.getNumber();
        this.state.changeNumber(-amount);
        VcaTransaction transaction = new VcaTransaction(fId, TRANSACTION_TYPE, -amount, Integer.valueOf(this.state.getNumber()));
        VcaReceipt receipt = null;
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(receiptData)) {
            receipt = new VcaReceipt(receiptData);
        }
        this.saveStateHelper.postSaveStateChange(this.state, transaction, receipt, purchaseData);
        fireNumberChangeEvent(oldNumber);
    }

    public void takeAwayFreeFood(String fId, int amount) {
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(fId), "fId must not be empty");
        Preconditions.checkState(amount >= 0, "Must take away >= 0 food");
        int oldNumber = this.state.getNumber();
        this.state.changeNumber(-amount);
        VcaTransaction transaction = new VcaTransaction(fId, TRANSACTION_TYPE, -amount, Integer.valueOf(this.state.getNumber()));
        this.saveStateHelper.postSaveStateChange(this.state, transaction, (VcaReceipt) null, (PurchaseStateChangeData) null);
        fireNumberChangeEvent(oldNumber);
    }

    private void fireNumberChangeEvent(int oldNumber) {
        if (this.state.getNumber() != oldNumber) {
            FoodStockChangeEvent event = new FoodStockChangeEvent(this.state.getNumber(), oldNumber);
            this.eventBus.fireEvent(2, event);
        }
    }

    private FoodState loadState() {
        Pair<FoodState, Boolean> pair = this.saveStateHelper.loadState(true);
        if (pair == null) {
            return null;
        }
        FoodState account = (FoodState) pair.first;
        if (!((Boolean) pair.second).booleanValue()) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Food state hash mismatch");
            reportStateHashFailure();
        }
        if (TalkingFriendsApplication.isInDebugMode()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, account.toString());
            return account;
        }
        return account;
    }

    public void sendChangesToBackend() {
        this.saveStateHelper.postSendChanges();
    }

    public void reportGridHashFailure() {
        reportHashFailure(HASH_FAIL_RECEIPT_GRID);
    }

    private void reportStateHashFailure() {
        reportHashFailure(HASH_FAIL_RECEIPT_STATE);
    }

    private void reportHashFailure(String receiptData) {
        VcaReceipt receipt = new VcaReceipt(receiptData);
        this.saveStateHelper.postSaveReceipt(receipt);
    }

    public Map<String, PurchaseManager.PurchaseState> getAllProcessedPurchases() {
        return this.saveStateHelper.loadAllProcessedPurchases();
    }

    public int getNumber() {
        return this.state.getNumber();
    }

    public boolean isPushRewarded() {
        return this.state.isPushRewarded();
    }

    public void setPushRewarded(boolean pushRewarded) {
        this.state.setPushRewarded(pushRewarded);
    }

    public boolean isReady() {
        return this.state != null;
    }

    public FoodState getState() {
        return this.state;
    }

    public void setNewState(boolean newState) {
        this.newState = newState;
    }

    public boolean isNewState() {
        return this.newState;
    }
}
