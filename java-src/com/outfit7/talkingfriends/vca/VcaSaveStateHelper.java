package com.outfit7.talkingfriends.vca;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.db.DatabaseExecuteCallback;
import com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.outfit7.talkingfriends.vca.db.VcaDatabase;
import com.outfit7.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class VcaSaveStateHelper {
    private static final long DATABASE_CLOSE_AFTER_MS = 60000;
    private static final String HANDLER_NAME = "VcaSaveStateHelper";
    private static final int SEND_TIMEOUT_MS = 30000;
    private static final String SIGNATURE_MAGIC = "O7Outfit7O7";
    private static final String TAG = VcaSaveStateHelper.class.getName();
    private static final String VCA_STATE_URL = "https://apps.outfit7.com/rest/talkingFriends/v1/vca/save-state-v2/";
    private final Context context;
    private final VcaDatabase database;
    private final Runnable dbCloser;
    private final Handler handler;
    private Runnable sender;

    public VcaSaveStateHelper(Context context) {
        this.context = context;
        Preconditions.checkNotNull(context, "context must not be null");
        HandlerThread handlerThread = new HandlerThread(HANDLER_NAME, 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        this.handler = new Handler(looper);
        this.database = new VcaDatabase(context, Util.getUDID(context, false));
        this.dbCloser = new Runnable() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.1
            @Override // java.lang.Runnable
            public void run() {
                VcaSaveStateHelper.this.getDatabase().close();
            }
        };
    }

    public void postSaveState(VcaAccount account, AddOnStock stock) {
        postSaveStateChange(account, stock, (Collection<VcaTransaction>) null, (VcaReceipt) null, (PurchaseStateChangeData) null);
    }

    public void postSaveStateChange(VcaAccount account, AddOnStock stock, VcaTransaction newTransaction, VcaReceipt newReceipt, PurchaseStateChangeData purchaseData) {
        Preconditions.checkNotNull(newTransaction, "newTransaction must not be null");
        postSaveStateChange(account, stock, Collections.singletonList(newTransaction), newReceipt, purchaseData);
    }

    public void postSaveStateChange(VcaAccount account, AddOnStock stock, final Collection<VcaTransaction> newTransactions, final VcaReceipt newReceipt, final PurchaseStateChangeData purchaseData) {
        this.handler.removeCallbacks(this.dbCloser);
        final VcaAccount accountCopy = new VcaAccount(account);
        final AddOnStock stockCopy = new AddOnStock(stock);
        Runnable saver = new Runnable() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.2
            @Override // java.lang.Runnable
            public void run() {
                VcaSaveStateHelper.this.saveStateChange(accountCopy, stockCopy, newTransactions, newReceipt, purchaseData);
                VcaSaveStateHelper.this.handler.postDelayed(VcaSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(saver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveStateChange(final VcaAccount account, final AddOnStock stock, final Collection<VcaTransaction> newTransactions, final VcaReceipt newReceipt, final PurchaseStateChangeData purchaseData) {
        getDatabase().executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.3
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                VcaSaveStateHelper.this.getDatabase().getStateTable().putAccount(db, account);
                VcaSaveStateHelper.this.getDatabase().getStateTable().putStock(db, stock);
                if (newTransactions != null) {
                    for (VcaTransaction t : newTransactions) {
                        VcaSaveStateHelper.this.getDatabase().getTransactionTable().add(db, t);
                    }
                }
                if (newReceipt != null) {
                    VcaSaveStateHelper.this.getDatabase().getReceiptTable().add(db, newReceipt);
                }
                if (purchaseData != null) {
                    VcaSaveStateHelper.this.getDatabase().getProcessedPurchaseTable().addOrUpdate(db, purchaseData.getOrderId(), purchaseData.getPurchaseState());
                    return null;
                }
                return null;
            }
        });
    }

    public void postSaveReceipt(final VcaReceipt newReceipt) {
        this.handler.removeCallbacks(this.dbCloser);
        Runnable saver = new Runnable() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.4
            @Override // java.lang.Runnable
            public void run() {
                VcaSaveStateHelper.this.saveReceipt(newReceipt);
                VcaSaveStateHelper.this.handler.postDelayed(VcaSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(saver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveReceipt(final VcaReceipt newReceipt) {
        getDatabase().executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.5
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                VcaSaveStateHelper.this.getDatabase().getReceiptTable().add(db, newReceipt);
                return null;
            }
        });
    }

    public Pair<VcaAccount, Boolean> loadAccount(final boolean checkHash) {
        Pair<VcaAccount, Boolean> result = (Pair) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Pair<VcaAccount, Boolean>>() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Pair<VcaAccount, Boolean> doInDatabase(SQLiteDatabase db) {
                return VcaSaveStateHelper.this.getDatabase().getStateTable().loadAccount(db, checkHash);
            }
        });
        return result;
    }

    public Pair<AddOnStock, Boolean> loadAddOnStock(final boolean checkHash) {
        Pair<AddOnStock, Boolean> result = (Pair) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Pair<AddOnStock, Boolean>>() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Pair<AddOnStock, Boolean> doInDatabase(SQLiteDatabase db) {
                return VcaSaveStateHelper.this.getDatabase().getStateTable().loadStock(db, checkHash);
            }
        });
        return result;
    }

    public Map<String, PurchaseManager.PurchaseState> loadAllProcessedPurchases() {
        return (Map) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Map<String, PurchaseManager.PurchaseState>>() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.8
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Map<String, PurchaseManager.PurchaseState> doInDatabase(SQLiteDatabase db) {
                return VcaSaveStateHelper.this.getDatabase().getProcessedPurchaseTable().loadAll(db);
            }
        });
    }

    public void postSendAdjustedState(TaskFeedback<Void> feedback) {
        final TaskFeedback<Void> handlerFeedback = new HandlerTaskFeedbackWrapper<>(feedback);
        this.handler.removeCallbacks(this.dbCloser);
        Runnable adjuster = new Runnable() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.9
            @Override // java.lang.Runnable
            public void run() {
                handlerFeedback.onStart();
                try {
                    boolean sent = VcaSaveStateHelper.this.sendState(false, VcaSaveStateData.SaveMode.ADJUSTED);
                    if (sent) {
                        handlerFeedback.onFinish(null);
                    } else {
                        handlerFeedback.onCancel();
                    }
                } catch (VcaSaveStateSendException e) {
                    handlerFeedback.onError(e);
                }
                VcaSaveStateHelper.this.handler.postDelayed(VcaSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(adjuster);
    }

    public void postSendUpdateState() {
        this.handler.removeCallbacks(this.dbCloser);
        if (this.sender != null) {
            this.handler.removeCallbacks(this.sender);
        }
        this.sender = new Runnable() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    VcaSaveStateHelper.this.sendState(true, VcaSaveStateData.SaveMode.UPDATE);
                } catch (VcaSaveStateSendException e) {
                }
                VcaSaveStateHelper.this.handler.postDelayed(VcaSaveStateHelper.this.dbCloser, 60000L);
            }
        };
        this.handler.post(this.sender);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendState(final boolean onlyIfChanged, final VcaSaveStateData.SaveMode saveMode) throws VcaSaveStateSendException {
        return ((Boolean) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Boolean>() { // from class: com.outfit7.talkingfriends.vca.VcaSaveStateHelper.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Boolean doInDatabase(SQLiteDatabase db) {
                Pair<VcaAccount, Boolean> accountPair = VcaSaveStateHelper.this.getDatabase().getStateTable().loadAccount(db, false);
                if (accountPair == null) {
                    return false;
                }
                VcaAccount account = (VcaAccount) accountPair.first;
                Pair<AddOnStock, Boolean> stockPair = VcaSaveStateHelper.this.getDatabase().getStateTable().loadStock(db, false);
                AddOnStock stock = stockPair != null ? (AddOnStock) stockPair.first : null;
                List<VcaTransaction> transactions = VcaSaveStateHelper.this.getDatabase().getTransactionTable().loadAll(db);
                List<VcaReceipt> receipts = VcaSaveStateHelper.this.getDatabase().getReceiptTable().loadAll(db);
                int balance = account.getBalance();
                int totalPurchased = account.getTotalPurchased();
                boolean facebookLikeRewarded = account.isFacebookLikeRewarded();
                boolean newsletterRewarded = account.isNewsletterRewarded();
                boolean pushRewarded = account.isPushRewarded();
                boolean twitterFollowRewarded = account.isTwitterFollowRewarded();
                boolean youtubeSubscribeRewarded = account.isYouTubeSubscribeRewarded();
                Logger.debug(VcaSaveStateHelper.TAG, "Sending VCA state to backend...");
                Logger.debug(VcaSaveStateHelper.TAG, "* Got " + (transactions != null ? transactions.size() : 0) + " new transactions");
                Logger.debug(VcaSaveStateHelper.TAG, "* Got " + (receipts != null ? receipts.size() : 0) + " new receipts");
                if (TalkingFriendsApplication.isInDebugMode()) {
                    if (transactions != null) {
                        for (VcaTransaction transaction : transactions) {
                            Logger.debug(VcaSaveStateHelper.TAG, "* " + transaction.toString());
                        }
                    }
                    if (receipts != null) {
                        for (VcaReceipt receipt : receipts) {
                            Logger.debug(VcaSaveStateHelper.TAG, "* " + receipt.toString());
                        }
                    }
                    Logger.debug(VcaSaveStateHelper.TAG, "* Got " + (stock != null ? stock.size() : 0) + " bought add-ons");
                    if (stock != null) {
                        Logger.debug(VcaSaveStateHelper.TAG, "* " + stock.toString());
                    }
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA balance:                " + balance);
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA total purchased:        " + totalPurchased);
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA Facebook like rewarded: " + facebookLikeRewarded);
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA newsletter rewarded:    " + newsletterRewarded);
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA push rewarded:          " + pushRewarded);
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA Twitter follow rewarded:" + twitterFollowRewarded);
                    Logger.debug(VcaSaveStateHelper.TAG, "* VCA YouTube subscribe rewa.:" + youtubeSubscribeRewarded);
                }
                if (onlyIfChanged && transactions == null && receipts == null) {
                    Logger.debug(VcaSaveStateHelper.TAG, "Not sending VCA state; no new transactions or receipts");
                    return false;
                }
                if (transactions != null) {
                    VcaSaveStateHelper.this.getDatabase().getTransactionTable().deleteAll(db);
                    Logger.debug(VcaSaveStateHelper.TAG, "* New transactions deleted");
                }
                List<String> receiptDatas = null;
                if (receipts != null) {
                    receiptDatas = new ArrayList<>(receipts.size());
                    for (VcaReceipt receipt2 : receipts) {
                        receiptDatas.add(receipt2.getReceiptData());
                    }
                    VcaSaveStateHelper.this.getDatabase().getReceiptTable().deleteAll(db);
                    Logger.debug(VcaSaveStateHelper.TAG, "* New receipts deleted");
                }
                try {
                    VcaSaveStateHelper.this.sendToGae(VcaSaveStateHelper.this.context, balance, totalPurchased, pushRewarded, newsletterRewarded, facebookLikeRewarded, twitterFollowRewarded, youtubeSubscribeRewarded, transactions, stock, receiptDatas, saveMode);
                    Logger.debug(VcaSaveStateHelper.TAG, "VCA state sent successfully");
                    return true;
                } catch (Exception e) {
                    Logger.error(VcaSaveStateHelper.TAG, "Cannot send VCA state to backend", (Throwable) e);
                    throw new VcaSaveStateSendException(e);
                }
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendToGae(Context context, int vcaBalance, int vcaTotalPurchased, boolean pushRewarded, boolean newsletterRewarded, boolean fbLikeRewarded, boolean twitterFollowRewarded, boolean youtubeSubscribeRewarded, Collection<VcaTransaction> transactions, Collection<String> boughtAddOnIds, Collection<String> receipts, VcaSaveStateData.SaveMode saveMode) throws Exception {
        String platform = FunNetworks.getPlatformUrlPath();
        String appId = context.getPackageName();
        String udid = Util.getUDID(context);
        long timestamp = System.currentTimeMillis();
        VcaSaveStateData saveStateData = new VcaSaveStateData(boughtAddOnIds, null, null);
        String jsonBody = new Gson().toJson(saveStateData);
        String valueToSign = platform + appId + udid + timestamp + vcaBalance + vcaTotalPurchased + pushRewarded + newsletterRewarded + twitterFollowRewarded + youtubeSubscribeRewarded + saveMode + jsonBody + SIGNATURE_MAGIC;
        String signature = com.outfit7.funnetworks.util.Util.SHA1(valueToSign);
        String url = FunNetworks.replaceApps2Maybe(VCA_STATE_URL, FunNetworks.getBaseUrl(context), context) + platform + "/" + appId + "/?uid=" + udid + "&timestamp=" + timestamp + "&gcBalance=" + vcaBalance + "&gcTotalPurchased=" + vcaTotalPurchased + "&pushRewarded=" + pushRewarded + "&newsletterRewarded=" + newsletterRewarded + "&fbLikeRewarded=" + fbLikeRewarded + "&twitterFollowRewarded=" + twitterFollowRewarded + "&youtubeSubscribeRewarded=" + youtubeSubscribeRewarded + "&saveMode=" + saveMode.name() + "&sig=" + signature;
        if (TalkingFriendsApplication.isInDebugMode()) {
            Logger.debug(TAG, "REST post " + url + " with body " + jsonBody);
        }
        MyHttpResponse response = RESTClient.getResponse(url, jsonBody, RESTClient.RequestType.POST, FunNetworks.getUserAgent(), new StringBuilder(), 30000, null);
        int responseCode = response.getResponseCode();
        response.closeConnection();
        if (TalkingFriendsApplication.isInDebugMode()) {
            Logger.debug(TAG, "REST response code " + responseCode + " with reason " + response.getResponseMessage());
        }
        if (responseCode != 200) {
            throw new Exception("Error in response: code=" + responseCode + ", msg=" + response.getResponseMessage());
        }
    }

    public VcaDatabase getDatabase() {
        return this.database;
    }
}
