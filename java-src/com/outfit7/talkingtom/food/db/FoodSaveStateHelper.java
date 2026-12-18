package com.outfit7.talkingtom.food.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.db.DatabaseExecuteCallback;
import com.outfit7.talkingfriends.vca.VcaReceipt;
import com.outfit7.talkingfriends.vca.VcaTransaction;
import com.outfit7.talkingtom.food.FoodState;
import com.outfit7.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FoodSaveStateHelper {
    private static final long DATABASE_CLOSE_AFTER_MS = 60000;
    private static final String HANDLER_NAME = "FoodSaveStateHelper";
    private static final int SEND_TIMEOUT_MS = 30000;
    private static final String SIGNATURE_MAGIC = "O7Outfit7O7-report-transactions";
    private static final String STATE_URL = "https://apps.outfit7.com/rest/talkingFriends/v1/vca/report-transactions/";
    private static final String TAG = FoodSaveStateHelper.class.getName();
    private final Context context;
    private final FoodDatabase database;
    private final Runnable dbCloser;
    private final Handler handler;
    private Runnable sender;

    public FoodSaveStateHelper(Context context) {
        this.context = context;
        Preconditions.checkNotNull(context, "context must not be null");
        HandlerThread handlerThread = new HandlerThread(HANDLER_NAME, 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        this.handler = new Handler(looper);
        this.database = new FoodDatabase(context, Util.getUDID(context, false));
        this.dbCloser = new Runnable() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.1
            @Override // java.lang.Runnable
            public void run() {
                FoodSaveStateHelper.this.getDatabase().close();
            }
        };
    }

    public void postSaveStateChange(FoodState state, VcaTransaction newTransaction, VcaReceipt newReceipt, PurchaseStateChangeData purchaseData) {
        Preconditions.checkNotNull(newTransaction, "newTransaction must not be null");
        postSaveStateChange(state, Collections.singletonList(newTransaction), newReceipt, purchaseData);
    }

    public void postSaveStateChange(FoodState state, final Collection<VcaTransaction> newTransactions, final VcaReceipt newReceipt, final PurchaseStateChangeData purchaseData) {
        this.handler.removeCallbacks(this.dbCloser);
        final FoodState stateCopy = new FoodState(state);
        Runnable saver = new Runnable() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.2
            @Override // java.lang.Runnable
            public void run() {
                FoodSaveStateHelper.this.saveStateChange(stateCopy, newTransactions, newReceipt, purchaseData);
                FoodSaveStateHelper.this.handler.postDelayed(FoodSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(saver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveStateChange(final FoodState state, final Collection<VcaTransaction> newTransactions, final VcaReceipt newReceipt, final PurchaseStateChangeData purchaseData) {
        getDatabase().executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.3
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                FoodSaveStateHelper.this.getDatabase().getStateTable().putState(db, state);
                if (newTransactions != null) {
                    for (VcaTransaction t : newTransactions) {
                        FoodSaveStateHelper.this.getDatabase().getTransactionTable().add(db, t);
                    }
                }
                if (newReceipt != null) {
                    FoodSaveStateHelper.this.getDatabase().getReceiptTable().add(db, newReceipt);
                }
                if (purchaseData != null) {
                    FoodSaveStateHelper.this.getDatabase().getProcessedPurchaseTable().addOrUpdate(db, purchaseData.getOrderId(), purchaseData.getPurchaseState());
                    return null;
                }
                return null;
            }
        });
    }

    public void postSaveReceipt(final VcaReceipt newReceipt) {
        this.handler.removeCallbacks(this.dbCloser);
        Runnable saver = new Runnable() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.4
            @Override // java.lang.Runnable
            public void run() {
                FoodSaveStateHelper.this.saveReceipt(newReceipt);
                FoodSaveStateHelper.this.handler.postDelayed(FoodSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(saver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveReceipt(final VcaReceipt newReceipt) {
        getDatabase().executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.5
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                FoodSaveStateHelper.this.getDatabase().getReceiptTable().add(db, newReceipt);
                return null;
            }
        });
    }

    public Pair<FoodState, Boolean> loadState(final boolean checkHash) {
        Pair<FoodState, Boolean> result = (Pair) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Pair<FoodState, Boolean>>() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Pair<FoodState, Boolean> doInDatabase(SQLiteDatabase db) {
                return FoodSaveStateHelper.this.getDatabase().getStateTable().loadState(db, checkHash);
            }
        });
        return result;
    }

    public Map<String, PurchaseManager.PurchaseState> loadAllProcessedPurchases() {
        this.handler.removeCallbacks(this.dbCloser);
        return (Map) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Map<String, PurchaseManager.PurchaseState>>() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.7
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Map<String, PurchaseManager.PurchaseState> doInDatabase(SQLiteDatabase db) {
                Map<String, PurchaseManager.PurchaseState> result = FoodSaveStateHelper.this.getDatabase().getProcessedPurchaseTable().loadAll(db);
                FoodSaveStateHelper.this.handler.postDelayed(FoodSaveStateHelper.this.dbCloser, 60000L);
                return result;
            }
        });
    }

    public void postSendChanges() {
        this.handler.removeCallbacks(this.dbCloser);
        if (this.sender != null) {
            this.handler.removeCallbacks(this.sender);
        }
        this.sender = new Runnable() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    FoodSaveStateHelper.this.sendChanges();
                } catch (FoodSendException e) {
                }
                FoodSaveStateHelper.this.handler.postDelayed(FoodSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(this.sender);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendChanges() throws FoodSendException {
        return ((Boolean) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Boolean>() { // from class: com.outfit7.talkingtom.food.db.FoodSaveStateHelper.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Boolean doInDatabase(SQLiteDatabase db) {
                List<VcaTransaction> transactions = FoodSaveStateHelper.this.getDatabase().getTransactionTable().loadAll(db);
                List<VcaReceipt> receipts = FoodSaveStateHelper.this.getDatabase().getReceiptTable().loadAll(db);
                if (transactions != null || receipts != null) {
                    Logger.debug(FoodSaveStateHelper.TAG, "Sending new transactions and receipts to backend...");
                    Logger.debug(FoodSaveStateHelper.TAG, "* Got " + (transactions != null ? transactions.size() : 0) + " new transactions");
                    Logger.debug(FoodSaveStateHelper.TAG, "* Got " + (receipts != null ? receipts.size() : 0) + " new receipts");
                    if (TalkingFriendsApplication.isInDebugMode()) {
                        if (transactions != null) {
                            for (VcaTransaction transaction : transactions) {
                                Logger.debug(FoodSaveStateHelper.TAG, "* " + transaction.toString());
                            }
                        }
                        if (receipts != null) {
                            for (VcaReceipt receipt : receipts) {
                                Logger.debug(FoodSaveStateHelper.TAG, "* " + receipt.toString());
                            }
                        }
                    }
                    if (transactions != null) {
                        FoodSaveStateHelper.this.getDatabase().getTransactionTable().deleteAll(db);
                        Logger.debug(FoodSaveStateHelper.TAG, "* New transactions deleted");
                    }
                    List<String> receiptDatas = null;
                    if (receipts != null) {
                        receiptDatas = new ArrayList<>(receipts.size());
                        for (VcaReceipt receipt2 : receipts) {
                            receiptDatas.add(receipt2.getReceiptData());
                        }
                        FoodSaveStateHelper.this.getDatabase().getReceiptTable().deleteAll(db);
                        Logger.debug(FoodSaveStateHelper.TAG, "* New receipts deleted");
                    }
                    try {
                        FoodSaveStateHelper.this.sendToGae(FoodSaveStateHelper.this.context, transactions, receiptDatas);
                        Logger.debug(FoodSaveStateHelper.TAG, "New transactions and receipts sent successfully");
                        return true;
                    } catch (Exception e) {
                        Logger.error(FoodSaveStateHelper.TAG, "Cannot send new transactions and receipts to backend", (Throwable) e);
                        throw new FoodSendException(e);
                    }
                }
                Logger.debug(FoodSaveStateHelper.TAG, "No new transactions or receipts");
                return false;
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendToGae(Context context, Collection<VcaTransaction> transactions, Collection<String> receipts) {
    }

    public FoodDatabase getDatabase() {
        return this.database;
    }
}
