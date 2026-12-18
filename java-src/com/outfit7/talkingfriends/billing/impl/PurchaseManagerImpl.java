package com.outfit7.talkingfriends.billing.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.RemoteException;
import android.util.Pair;
import android.widget.Toast;
import com.android.vending.billing.IabException;
import com.android.vending.billing.IabHelper;
import com.android.vending.billing.IabResult;
import com.android.vending.billing.Inventory;
import com.android.vending.billing.Purchase;
import com.android.vending.billing.SkuDetails;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.outfit7.funnetworks.Analytics;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.signature.Signature;
import com.outfit7.funnetworks.signature.SignatureType;
import com.outfit7.repackaged.com.google.gson.JsonObject;
import com.outfit7.talkingfriends.billing.BillingConfigurator;
import com.outfit7.talkingfriends.billing.PurchaseDatabase;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.billing.Response;
import com.outfit7.talkingfriends.event.ActivityResult;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.event.UnSubscribeResponse;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class PurchaseManagerImpl implements PurchaseManager, EventListener {
    private static final String ANALYTICS_BILLING_PARAM_KEY = "google";
    private static final String TAG = PurchaseManagerImpl.class.getName();
    private final Activity activity;
    private final Set<String> boughtIapIds;
    private String currentIapId;
    private final EventBus eventBus;
    private IabHelper mHelper;
    private BillingPreferences preferences;
    private boolean billingAvailable = false;
    private boolean init = false;
    private Map<String, String> prices = new HashMap();
    private Map<String, Pair<Float, String>> pricePairs = new HashMap();
    private boolean iabSetupFinished = false;
    private boolean shouldRetryInventory = false;
    private Map<String, String> tokens = new HashMap();
    IabHelper.QueryInventoryFinishedListener mGotInventoryListener = new IabHelper.QueryInventoryFinishedListener() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.2
        public static void safedk_IabHelper_consumeAsync_0ddeed00b63a9afced88e32ce768c9ed(IabHelper p0, List p1, IabHelper.OnConsumeMultiFinishedListener p2) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->consumeAsync(Ljava/util/List;Lcom/android/vending/billing/IabHelper$OnConsumeMultiFinishedListener;)V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->consumeAsync(Ljava/util/List;Lcom/android/vending/billing/IabHelper$OnConsumeMultiFinishedListener;)V");
                p0.consumeAsync((List<Purchase>) p1, p2);
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->consumeAsync(Ljava/util/List;Lcom/android/vending/billing/IabHelper$OnConsumeMultiFinishedListener;)V");
            }
        }

        public static void safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(IabHelper p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
                p0.flagEndAsync();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            }
        }

        public static boolean safedk_IabResult_isFailure_07ed8257daa45adfb23bc2f24096b66c(IabResult p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabResult;->isFailure()Z");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabResult;->isFailure()Z");
            boolean zIsFailure = p0.isFailure();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabResult;->isFailure()Z");
            return zIsFailure;
        }

        public static List safedk_Inventory_getAllOwnedSkus_f4ae29dbb51186176c51a37d85b2e646(Inventory p0, String p1) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Inventory;->getAllOwnedSkus(Ljava/lang/String;)Ljava/util/List;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Inventory;->getAllOwnedSkus(Ljava/lang/String;)Ljava/util/List;");
            List<String> allOwnedSkus = p0.getAllOwnedSkus(p1);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Inventory;->getAllOwnedSkus(Ljava/lang/String;)Ljava/util/List;");
            return allOwnedSkus;
        }

        public static List safedk_Inventory_getAllPurchases_9650715affed31e3e42004f271970df7(Inventory p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Inventory;->getAllPurchases()Ljava/util/List;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Inventory;->getAllPurchases()Ljava/util/List;");
            List<Purchase> allPurchases = p0.getAllPurchases();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Inventory;->getAllPurchases()Ljava/util/List;");
            return allPurchases;
        }

        public static SkuDetails safedk_Inventory_getSkuDetails_d2ec760c20336520fbeed6ca06019510(Inventory p0, String p1) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Inventory;->getSkuDetails(Ljava/lang/String;)Lcom/android/vending/billing/SkuDetails;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Inventory;->getSkuDetails(Ljava/lang/String;)Lcom/android/vending/billing/SkuDetails;");
            SkuDetails skuDetails = p0.getSkuDetails(p1);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Inventory;->getSkuDetails(Ljava/lang/String;)Lcom/android/vending/billing/SkuDetails;");
            return skuDetails;
        }

        public static String safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(Purchase p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            String sku = p0.getSku();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            return sku;
        }

        public static int safedk_SkuDetails_getPriceAmount_dab0f2b21a2c5fb971cf8b485d01b908(SkuDetails p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/SkuDetails;->getPriceAmount()I");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/SkuDetails;->getPriceAmount()I");
            int priceAmount = p0.getPriceAmount();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/SkuDetails;->getPriceAmount()I");
            return priceAmount;
        }

        public static String safedk_SkuDetails_getPriceCurrency_dbaf63241cd8e479439fde59c4b9d2f0(SkuDetails p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/SkuDetails;->getPriceCurrency()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/SkuDetails;->getPriceCurrency()Ljava/lang/String;");
            String priceCurrency = p0.getPriceCurrency();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/SkuDetails;->getPriceCurrency()Ljava/lang/String;");
            return priceCurrency;
        }

        public static String safedk_SkuDetails_getPrice_414583fe8adebca8aac94262cfe84403(SkuDetails p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/SkuDetails;->getPrice()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/SkuDetails;->getPrice()Ljava/lang/String;");
            String price = p0.getPrice();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/SkuDetails;->getPrice()Ljava/lang/String;");
            return price;
        }

        @Override // com.android.vending.billing.IabHelper.QueryInventoryFinishedListener
        public void onQueryInventoryFinished(IabResult result, Inventory inventory) {
            com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Query inventory finished");
            if (PurchaseManagerImpl.this.mHelper != null) {
                safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(PurchaseManagerImpl.this.mHelper);
                if (safedk_IabResult_isFailure_07ed8257daa45adfb23bc2f24096b66c(result)) {
                    PurchaseManagerImpl.this.shouldRetryInventory = true;
                    return;
                }
                com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Query inventory was successful");
                for (String sku : PurchaseManagerImpl.this.prices.keySet()) {
                    SkuDetails details = safedk_Inventory_getSkuDetails_d2ec760c20336520fbeed6ca06019510(inventory, sku);
                    if (details != null) {
                        PurchaseManagerImpl.this.prices.put(sku, safedk_SkuDetails_getPrice_414583fe8adebca8aac94262cfe84403(details));
                        PurchaseManagerImpl.this.pricePairs.put(sku, new Pair(Float.valueOf(safedk_SkuDetails_getPriceAmount_dab0f2b21a2c5fb971cf8b485d01b908(details) / 1000000.0f), safedk_SkuDetails_getPriceCurrency_dbaf63241cd8e479439fde59c4b9d2f0(details)));
                    }
                }
                PurchaseManagerImpl.this.billingAvailable = true;
                PurchaseManagerImpl.this.fireEvent(-200, safedk_Inventory_getAllOwnedSkus_f4ae29dbb51186176c51a37d85b2e646(inventory, IabHelper.ITEM_TYPE_SUBS));
                List<Purchase> purchases = new ArrayList<>();
                for (final Purchase purchase : safedk_Inventory_getAllPurchases_9650715affed31e3e42004f271970df7(inventory)) {
                    if (!PurchaseManagerImpl.this.preferences.autoConsume || !PurchaseManager.Util.isConsumable(safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase))) {
                        PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.2.1
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.PURCHASED, purchase, true);
                            }
                        });
                    } else {
                        purchases.add(purchase);
                    }
                }
                if (purchases.size() > 0) {
                    safedk_IabHelper_consumeAsync_0ddeed00b63a9afced88e32ce768c9ed(PurchaseManagerImpl.this.mHelper, purchases, PurchaseManagerImpl.this.mConsumeMultiFinishedListener);
                }
            }
        }
    };
    IabHelper.OnIabPurchaseFinishedListener mPurchaseFinishedListener = new IabHelper.OnIabPurchaseFinishedListener() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.5
        public static void safedk_IabHelper_consumeAsync_e619984f324cb94f44219163d8cfd6a5(IabHelper p0, Purchase p1, IabHelper.OnConsumeFinishedListener p2) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->consumeAsync(Lcom/android/vending/billing/Purchase;Lcom/android/vending/billing/IabHelper$OnConsumeFinishedListener;)V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->consumeAsync(Lcom/android/vending/billing/Purchase;Lcom/android/vending/billing/IabHelper$OnConsumeFinishedListener;)V");
                p0.consumeAsync(p1, p2);
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->consumeAsync(Lcom/android/vending/billing/Purchase;Lcom/android/vending/billing/IabHelper$OnConsumeFinishedListener;)V");
            }
        }

        public static void safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(IabHelper p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
                p0.flagEndAsync();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            }
        }

        public static int safedk_IabResult_getResponse_381ec4d36098bee240d5cacc1d40b936(IabResult p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabResult;->getResponse()I");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabResult;->getResponse()I");
            int response = p0.getResponse();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabResult;->getResponse()I");
            return response;
        }

        public static boolean safedk_IabResult_isFailure_07ed8257daa45adfb23bc2f24096b66c(IabResult p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabResult;->isFailure()Z");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabResult;->isFailure()Z");
            boolean zIsFailure = p0.isFailure();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabResult;->isFailure()Z");
            return zIsFailure;
        }

        public static String safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(Purchase p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            String sku = p0.getSku();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            return sku;
        }

        @Override // com.android.vending.billing.IabHelper.OnIabPurchaseFinishedListener
        public void onIabPurchaseFinished(IabResult result, final Purchase purchase) {
            com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Purchase finished: %s, purchase: %s", result, purchase);
            if (PurchaseManagerImpl.this.mHelper != null) {
                safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(PurchaseManagerImpl.this.mHelper);
                if (!safedk_IabResult_isFailure_07ed8257daa45adfb23bc2f24096b66c(result)) {
                    com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Purchase successful");
                    if (!PurchaseManagerImpl.this.preferences.autoConsume || !PurchaseManager.Util.isConsumable(safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase))) {
                        PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.5.5
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.PURCHASED, purchase, false, false, true);
                            }
                        });
                        return;
                    } else {
                        safedk_IabHelper_consumeAsync_e619984f324cb94f44219163d8cfd6a5(PurchaseManagerImpl.this.mHelper, purchase, PurchaseManagerImpl.this.mConsumeFinishedListener);
                        return;
                    }
                }
                if (safedk_IabResult_getResponse_381ec4d36098bee240d5cacc1d40b936(result) == 6 || safedk_IabResult_getResponse_381ec4d36098bee240d5cacc1d40b936(result) == -1002) {
                    PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.5.1
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.ERROR, purchase, false);
                        }
                    });
                    return;
                }
                if (safedk_IabResult_getResponse_381ec4d36098bee240d5cacc1d40b936(result) == -1005) {
                    PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.5.2
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.CANCELED, purchase, false);
                        }
                    });
                } else if (safedk_IabResult_getResponse_381ec4d36098bee240d5cacc1d40b936(result) == 7) {
                    if (!PurchaseManager.Util.isConsumable(purchase != null ? safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase) : PurchaseManagerImpl.this.currentIapId)) {
                        PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.5.3
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.PURCHASED, purchase, true, false, true);
                            }
                        });
                    } else {
                        PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.5.4
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.ERROR, purchase, false);
                            }
                        });
                    }
                }
            }
        }
    };
    IabHelper.OnConsumeFinishedListener mConsumeFinishedListener = new IabHelper.OnConsumeFinishedListener() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.6
        public static void safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(IabHelper p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
                p0.flagEndAsync();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            }
        }

        public static boolean safedk_IabResult_isSuccess_6a8ac22d6dbc992628ca858a57b707a8(IabResult p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabResult;->isSuccess()Z");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabResult;->isSuccess()Z");
            boolean zIsSuccess = p0.isSuccess();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabResult;->isSuccess()Z");
            return zIsSuccess;
        }

        public static String safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(Purchase p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            String sku = p0.getSku();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            return sku;
        }

        @Override // com.android.vending.billing.IabHelper.OnConsumeFinishedListener
        public void onConsumeFinished(final Purchase purchase, IabResult result) {
            com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Consumption finished. Purchase: %s, result: %s", purchase, result);
            if (PurchaseManagerImpl.this.mHelper != null) {
                safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(PurchaseManagerImpl.this.mHelper);
                if (safedk_IabResult_isSuccess_6a8ac22d6dbc992628ca858a57b707a8(result) && !PurchaseManager.Util.isConsumable(safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase))) {
                    PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.6.1
                        public static String safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(Purchase p0) {
                            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
                            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
                            String sku = p0.getSku();
                            startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
                            return sku;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(PurchaseManagerImpl.this.activity, "Removed " + safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase), 1).show();
                        }
                    });
                } else if (safedk_IabResult_isSuccess_6a8ac22d6dbc992628ca858a57b707a8(result)) {
                    PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.6.2
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.PURCHASED, purchase, false);
                        }
                    });
                }
            }
        }
    };
    IabHelper.OnConsumeMultiFinishedListener mConsumeMultiFinishedListener = new IabHelper.OnConsumeMultiFinishedListener() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.7
        public static void safedk_IabHelper$OnConsumeFinishedListener_onConsumeFinished_ae106dc7519601748acf6cd424cccff1(IabHelper.OnConsumeFinishedListener p0, Purchase p1, IabResult p2) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper$OnConsumeFinishedListener;->onConsumeFinished(Lcom/android/vending/billing/Purchase;Lcom/android/vending/billing/IabResult;)V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper$OnConsumeFinishedListener;->onConsumeFinished(Lcom/android/vending/billing/Purchase;Lcom/android/vending/billing/IabResult;)V");
                p0.onConsumeFinished(p1, p2);
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper$OnConsumeFinishedListener;->onConsumeFinished(Lcom/android/vending/billing/Purchase;Lcom/android/vending/billing/IabResult;)V");
            }
        }

        @Override // com.android.vending.billing.IabHelper.OnConsumeMultiFinishedListener
        public void onConsumeMultiFinished(List<Purchase> purchases, List<IabResult> results) {
            for (int i = 0; i < purchases.size(); i++) {
                safedk_IabHelper$OnConsumeFinishedListener_onConsumeFinished_ae106dc7519601748acf6cd424cccff1(PurchaseManagerImpl.this.mConsumeFinishedListener, purchases.get(i), results.get(i));
            }
        }
    };
    IabHelper.QueryInventoryFinishedListener mGotInventoryListenerDebug = new IabHelper.QueryInventoryFinishedListener() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.10
        public static void safedk_IabHelper_consumeAsync_0ddeed00b63a9afced88e32ce768c9ed(IabHelper p0, List p1, IabHelper.OnConsumeMultiFinishedListener p2) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->consumeAsync(Ljava/util/List;Lcom/android/vending/billing/IabHelper$OnConsumeMultiFinishedListener;)V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->consumeAsync(Ljava/util/List;Lcom/android/vending/billing/IabHelper$OnConsumeMultiFinishedListener;)V");
                p0.consumeAsync((List<Purchase>) p1, p2);
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->consumeAsync(Ljava/util/List;Lcom/android/vending/billing/IabHelper$OnConsumeMultiFinishedListener;)V");
            }
        }

        public static void safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(IabHelper p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
                p0.flagEndAsync();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            }
        }

        public static boolean safedk_IabResult_isFailure_07ed8257daa45adfb23bc2f24096b66c(IabResult p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabResult;->isFailure()Z");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabResult;->isFailure()Z");
            boolean zIsFailure = p0.isFailure();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabResult;->isFailure()Z");
            return zIsFailure;
        }

        public static List safedk_Inventory_getAllPurchases_9650715affed31e3e42004f271970df7(Inventory p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Inventory;->getAllPurchases()Ljava/util/List;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Inventory;->getAllPurchases()Ljava/util/List;");
            List<Purchase> allPurchases = p0.getAllPurchases();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Inventory;->getAllPurchases()Ljava/util/List;");
            return allPurchases;
        }

        public static String safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(Purchase p0) {
            Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            String sku = p0.getSku();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
            return sku;
        }

        @Override // com.android.vending.billing.IabHelper.QueryInventoryFinishedListener
        public void onQueryInventoryFinished(IabResult result, Inventory inventory) {
            com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Query inventory finished");
            if (PurchaseManagerImpl.this.mHelper != null) {
                safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(PurchaseManagerImpl.this.mHelper);
                if (!safedk_IabResult_isFailure_07ed8257daa45adfb23bc2f24096b66c(result)) {
                    com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Query inventory was successful");
                    List<Purchase> purchases = new ArrayList<>();
                    for (Purchase purchase : safedk_Inventory_getAllPurchases_9650715affed31e3e42004f271970df7(inventory)) {
                        if (!PurchaseManager.Util.isConsumable(safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase)) && !PurchaseManager.Util.isSubscription(safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase))) {
                            purchases.add(purchase);
                        }
                    }
                    if (purchases.size() > 0) {
                        safedk_IabHelper_consumeAsync_0ddeed00b63a9afced88e32ce768c9ed(PurchaseManagerImpl.this.mHelper, purchases, PurchaseManagerImpl.this.mConsumeMultiFinishedListener);
                        synchronized (PurchaseDatabase.class) {
                            PurchaseDatabase db = new PurchaseDatabase(PurchaseManagerImpl.this.activity);
                            Iterator<Purchase> it = purchases.iterator();
                            while (it.hasNext()) {
                                String sku = safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(it.next());
                                db.updatePurchasedItem(sku, 0);
                                PurchaseManagerImpl.this.boughtIapIds.remove(sku);
                            }
                            db.close();
                        }
                        return;
                    }
                    PurchaseManagerImpl.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(PurchaseManagerImpl.this.activity, "Nothing to remove", 1).show();
                        }
                    });
                }
            }
        }
    };

    public static void safedk_IabHelper_dispose_49748564252f566e9ee9b1e3d9477178(IabHelper p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->dispose()V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->dispose()V");
            p0.dispose();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->dispose()V");
        }
    }

    public static void safedk_IabHelper_enableDebugLogging_e335ec8dc3e00494cc349e020d78db7e(IabHelper p0, boolean p1) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->enableDebugLogging(Z)V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->enableDebugLogging(Z)V");
            p0.enableDebugLogging(p1);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->enableDebugLogging(Z)V");
        }
    }

    public static void safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(IabHelper p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
            p0.flagEndAsync();
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->flagEndAsync()V");
        }
    }

    public static boolean safedk_IabHelper_handleActivityResult_03b2cbffda3ef8caa0eed969cc222a06(IabHelper p0, int p1, int p2, Intent p3) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->handleActivityResult(IILandroid/content/Intent;)Z");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->handleActivityResult(IILandroid/content/Intent;)Z");
        boolean zHandleActivityResult = p0.handleActivityResult(p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->handleActivityResult(IILandroid/content/Intent;)Z");
        return zHandleActivityResult;
    }

    public static IabHelper safedk_IabHelper_init_34ab5e4c2772fa7b48e25fd2c553b806(Context p0, String p1) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        IabHelper iabHelper = new IabHelper(p0, p1);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return iabHelper;
    }

    public static void safedk_IabHelper_launchPurchaseFlow_2f4ac8dee78e5cb342014395cb3d2e5b(IabHelper p0, Activity p1, String p2, String p3, int p4, IabHelper.OnIabPurchaseFinishedListener p5, String p6) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->launchPurchaseFlow(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ILcom/android/vending/billing/IabHelper$OnIabPurchaseFinishedListener;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->launchPurchaseFlow(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ILcom/android/vending/billing/IabHelper$OnIabPurchaseFinishedListener;Ljava/lang/String;)V");
            p0.launchPurchaseFlow(p1, p2, p3, p4, p5, p6);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->launchPurchaseFlow(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ILcom/android/vending/billing/IabHelper$OnIabPurchaseFinishedListener;Ljava/lang/String;)V");
        }
    }

    public static void safedk_IabHelper_queryInventoryAsync_2ed30861985df239a68ab422d94b85aa(IabHelper p0, boolean p1, List p2, List p3, IabHelper.QueryInventoryFinishedListener p4) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(ZLjava/util/List;Ljava/util/List;Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(ZLjava/util/List;Ljava/util/List;Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
            p0.queryInventoryAsync(p1, p2, p3, p4);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(ZLjava/util/List;Ljava/util/List;Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
        }
    }

    public static void safedk_IabHelper_queryInventoryAsync_a7ed911786ba16e913900b32e00b9786(IabHelper p0, IabHelper.QueryInventoryFinishedListener p1) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
            p0.queryInventoryAsync(p1);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
        }
    }

    public static void safedk_IabHelper_startSetup_1cdbe77605df13ca0fd80567d00d7416(IabHelper p0, IabHelper.OnIabSetupFinishedListener p1) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->startSetup(Lcom/android/vending/billing/IabHelper$OnIabSetupFinishedListener;)V");
        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->startSetup(Lcom/android/vending/billing/IabHelper$OnIabSetupFinishedListener;)V");
            p0.startSetup(p1);
            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->startSetup(Lcom/android/vending/billing/IabHelper$OnIabSetupFinishedListener;)V");
        }
    }

    public static String safedk_Purchase_getDeveloperPayload_6bd34a079e59b697d568d9383ad78881(Purchase p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getDeveloperPayload()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getDeveloperPayload()Ljava/lang/String;");
        String developerPayload = p0.getDeveloperPayload();
        startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getDeveloperPayload()Ljava/lang/String;");
        return developerPayload;
    }

    public static String safedk_Purchase_getOrderId_d296421b17a7de130563167c18589afa(Purchase p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getOrderId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getOrderId()Ljava/lang/String;");
        String orderId = p0.getOrderId();
        startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getOrderId()Ljava/lang/String;");
        return orderId;
    }

    public static long safedk_Purchase_getPurchaseTime_c32da1c8ac6c3d39a57ea5d1c9ad035f(Purchase p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getPurchaseTime()J");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getPurchaseTime()J");
        long purchaseTime = p0.getPurchaseTime();
        startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getPurchaseTime()J");
        return purchaseTime;
    }

    public static String safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(Purchase p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
        String sku = p0.getSku();
        startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getSku()Ljava/lang/String;");
        return sku;
    }

    public static String safedk_Purchase_getToken_49a6d3299f4d4ef269a3785a601c27c8(Purchase p0) {
        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;->getToken()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;->getToken()Ljava/lang/String;");
        String token = p0.getToken();
        startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;->getToken()Ljava/lang/String;");
        return token;
    }

    public PurchaseManagerImpl(Activity activity, EventBus eventBus) {
        this.activity = activity;
        this.eventBus = eventBus;
        this.preferences = (BillingPreferences) BillingConfigurator.setUpBillingPreferences(activity, BillingPreferences.class);
        this.mHelper = safedk_IabHelper_init_34ab5e4c2772fa7b48e25fd2c553b806(activity, this.preferences.publicKey);
        safedk_IabHelper_enableDebugLogging_e335ec8dc3e00494cc349e020d78db7e(this.mHelper, true);
        this.boughtIapIds = readPurchasedItems();
        checkAndRemoveExpiredSubscriptions(this.boughtIapIds);
        eventBus.addListener(-6, this);
        eventBus.addListener(-9, this);
        eventBus.addListener(-202, this);
        eventBus.addListener(-200, this);
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public void checkBillingSupported(final List<String> skus) {
        if (this.mHelper != null) {
            final List<String> iaps = new ArrayList<>();
            final List<String> subs = new ArrayList<>();
            if (skus != null) {
                for (String sku : skus) {
                    if (!PurchaseManager.Util.isSubscription(sku)) {
                        iaps.add(sku);
                    } else {
                        subs.add(sku);
                    }
                }
            }
            if (this.init) {
                if (this.shouldRetryInventory) {
                    this.shouldRetryInventory = false;
                    safedk_IabHelper_queryInventoryAsync_2ed30861985df239a68ab422d94b85aa(this.mHelper, true, iaps, subs, this.mGotInventoryListener);
                    return;
                }
                return;
            }
            safedk_IabHelper_startSetup_1cdbe77605df13ca0fd80567d00d7416(this.mHelper, new IabHelper.OnIabSetupFinishedListener() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.1
                public static void safedk_IabHelper_queryInventoryAsync_2ed30861985df239a68ab422d94b85aa(IabHelper p0, boolean p1, List p2, List p3, IabHelper.QueryInventoryFinishedListener p4) {
                    Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(ZLjava/util/List;Ljava/util/List;Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
                    if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(ZLjava/util/List;Ljava/util/List;Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
                        p0.queryInventoryAsync(p1, p2, p3, p4);
                        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->queryInventoryAsync(ZLjava/util/List;Ljava/util/List;Lcom/android/vending/billing/IabHelper$QueryInventoryFinishedListener;)V");
                    }
                }

                public static boolean safedk_IabResult_isSuccess_6a8ac22d6dbc992628ca858a57b707a8(IabResult p0) {
                    Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabResult;->isSuccess()Z");
                    if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabResult;->isSuccess()Z");
                    boolean zIsSuccess = p0.isSuccess();
                    startTimeStats.stopMeasure("Lcom/android/vending/billing/IabResult;->isSuccess()Z");
                    return zIsSuccess;
                }

                @Override // com.android.vending.billing.IabHelper.OnIabSetupFinishedListener
                public void onIabSetupFinished(IabResult result) {
                    if (!PurchaseManagerImpl.this.iabSetupFinished) {
                        PurchaseManagerImpl.this.iabSetupFinished = true;
                        com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Setup finished");
                        if (safedk_IabResult_isSuccess_6a8ac22d6dbc992628ca858a57b707a8(result) && PurchaseManagerImpl.this.mHelper != null) {
                            com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Setup successful. Querying inventory");
                            if (skus != null) {
                                for (String sku2 : skus) {
                                    PurchaseManagerImpl.this.prices.put(sku2, null);
                                    PurchaseManagerImpl.this.pricePairs.put(sku2, null);
                                }
                            }
                            safedk_IabHelper_queryInventoryAsync_2ed30861985df239a68ab422d94b85aa(PurchaseManagerImpl.this.mHelper, true, iaps, subs, PurchaseManagerImpl.this.mGotInventoryListener);
                        }
                    }
                }
            });
            this.init = true;
        }
    }

    /* JADX WARN: Type inference failed for: r7v14, types: [com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl$3] */
    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -202:
                final PurchaseStateChangeData data = (PurchaseStateChangeData) eventData;
                final String itemid = data.getItemId();
                switch (data.getPurchaseState()) {
                    case PURCHASED:
                        if (!data.getJustRestore()) {
                            Analytics.logEvent(AppleConstantsExtended.kFlurryEventInAppPurchaseBought, "google", itemid);
                            JsonObject receiptData = new JsonObject();
                            receiptData.addProperty("orderId", data.getOrderId());
                            receiptData.addProperty("packageName", this.activity.getPackageName());
                            receiptData.addProperty("productId", itemid);
                            if (data.getPurchaseToken() != null) {
                                receiptData.addProperty(SchemaSymbols.ATTVAL_TOKEN, data.getPurchaseToken());
                            }
                            fireEvent(CommonEvents.BILLING_RECEIPT_DATA, new Pair(itemid, receiptData.toString()));
                            new Thread() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.3
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    PurchaseManager.Util.verifyIap(PurchaseManagerImpl.this.activity, PurchaseManagerImpl.this.eventBus, itemid, data.getPurchaseToken(), PurchaseManagerImpl.this.getPricePair(itemid), Signature.getSignatureMagic(SignatureType.IAP, PurchaseManagerImpl.this.activity.getApplicationContext()));
                                }
                            }.start();
                            return;
                        }
                        return;
                    case CANCELED:
                        Analytics.logEvent("InAppPurchaseCanceled", "google", itemid);
                        return;
                    default:
                        return;
                }
            case -200:
                SharedPreferences settings = this.activity.getSharedPreferences("prefs", 0);
                if (!settings.getBoolean("iape", false)) {
                    SharedPreferences.Editor editor = settings.edit();
                    editor.putBoolean("iape", true);
                    editor.apply();
                    return;
                }
                return;
            case -9:
                ActivityResult result = (ActivityResult) eventData;
                if (this.mHelper != null) {
                    try {
                        if (safedk_IabHelper_handleActivityResult_03b2cbffda3ef8caa0eed969cc222a06(this.mHelper, result.getRequestCode(), result.getResultCode(), result.getData())) {
                            safedk_IabHelper_flagEndAsync_d1b34b06946c47be4749dcacc36208c5(this.mHelper);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case -6:
                if (this.mHelper != null) {
                    try {
                        safedk_IabHelper_dispose_49748564252f566e9ee9b1e3d9477178(this.mHelper);
                        break;
                    } catch (Exception e2) {
                    }
                    this.mHelper = null;
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unknown eventId=" + eventId);
        }
    }

    private Set<String> readPurchasedItems() {
        Set<String> boughtItems;
        synchronized (PurchaseDatabase.class) {
            PurchaseDatabase purchaseDatabase = new PurchaseDatabase(this.activity);
            try {
                Cursor cursor = purchaseDatabase.queryAllPurchasedItems();
                boughtItems = new HashSet<>();
                if (cursor != null) {
                    try {
                        int productIdCol = cursor.getColumnIndexOrThrow("_id");
                        while (cursor.moveToNext()) {
                            String productId = cursor.getString(productIdCol);
                            boughtItems.add(productId);
                        }
                        cursor.close();
                        purchaseDatabase.close();
                    } catch (Throwable th) {
                        cursor.close();
                        throw th;
                    }
                } else {
                    purchaseDatabase.close();
                }
            } catch (Throwable th2) {
                purchaseDatabase.close();
                throw th2;
            }
        }
        return boughtItems;
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public List<PurchaseStateChangeData> readAllOrders() {
        List<PurchaseStateChangeData> items;
        synchronized (PurchaseDatabase.class) {
            PurchaseDatabase purchaseDatabase = new PurchaseDatabase(this.activity);
            try {
                Cursor cursor = purchaseDatabase.queryAllHistoryItems();
                items = new LinkedList<>();
                if (cursor != null) {
                    try {
                        int orderIdCol = cursor.getColumnIndexOrThrow("_id");
                        int productIdCol = cursor.getColumnIndexOrThrow("productId");
                        int stateCol = cursor.getColumnIndexOrThrow("state");
                        int purchaseTimeCol = cursor.getColumnIndexOrThrow(PurchaseDatabase.HISTORY_PURCHASE_TIME_COL);
                        int developeyPayloadCol = cursor.getColumnIndexOrThrow(PurchaseDatabase.HISTORY_DEVELOPER_PAYLOAD_COL);
                        while (cursor.moveToNext()) {
                            String orderId = cursor.getString(orderIdCol);
                            String productId = cursor.getString(productIdCol);
                            PurchaseManager.PurchaseState state = PurchaseManager.PurchaseState.valueOf(cursor.getInt(stateCol));
                            long purchaseTime = cursor.getLong(purchaseTimeCol);
                            String developerPayload = cursor.getString(developeyPayloadCol);
                            PurchaseStateChangeData data = new PurchaseStateChangeData(orderId, state, productId, developeyPayloadCol, purchaseTime, developerPayload, false);
                            items.add(data);
                        }
                        cursor.close();
                        purchaseDatabase.close();
                    } catch (Throwable th) {
                        cursor.close();
                        throw th;
                    }
                } else {
                    purchaseDatabase.close();
                }
            } catch (Throwable th2) {
                purchaseDatabase.close();
                throw th2;
            }
        }
        return items;
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public boolean buy(String iapId) {
        return buy(iapId, null);
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public boolean buy(String iapId, String developerPayload) {
        try {
            this.currentIapId = iapId;
            safedk_IabHelper_launchPurchaseFlow_2f4ac8dee78e5cb342014395cb3d2e5b(this.mHelper, this.activity, iapId, !PurchaseManager.Util.isSubscription(iapId) ? IabHelper.ITEM_TYPE_INAPP : IabHelper.ITEM_TYPE_SUBS, GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED, this.mPurchaseFinishedListener, developerPayload);
            Analytics.logEvent(AppleConstantsExtended.kFlurryEventInAppPurchaseBuy, "google", iapId);
            return true;
        } catch (Exception e) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.4
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    PurchaseManagerImpl.this.purchaseStateChange(PurchaseManager.PurchaseState.ERROR, null, false);
                }
            });
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void purchaseStateChange(PurchaseManager.PurchaseState state, Purchase purchase, boolean justRestore) throws Throwable {
        purchaseStateChange(state, purchase, justRestore, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void purchaseStateChange(PurchaseManager.PurchaseState state, Purchase purchase, boolean justRestore, boolean verified, boolean force) throws Throwable {
        String sku = purchase != null ? safedk_Purchase_getSku_31daeaf017364e37d77cb004d71f9bfb(purchase) : this.currentIapId;
        long purchaseTime = purchase != null ? safedk_Purchase_getPurchaseTime_c32da1c8ac6c3d39a57ea5d1c9ad035f(purchase) : System.currentTimeMillis();
        String orderID = (purchase == null || safedk_Purchase_getOrderId_d296421b17a7de130563167c18589afa(purchase) == null || safedk_Purchase_getOrderId_d296421b17a7de130563167c18589afa(purchase).equals("")) ? sku + "_" + purchaseTime : safedk_Purchase_getOrderId_d296421b17a7de130563167c18589afa(purchase);
        String developerPayload = purchase != null ? safedk_Purchase_getDeveloperPayload_6bd34a079e59b697d568d9383ad78881(purchase) : null;
        int quantity = 0;
        if (state == PurchaseManager.PurchaseState.PURCHASED) {
            if (purchase != null) {
                this.tokens.put(sku, safedk_Purchase_getToken_49a6d3299f4d4ef269a3785a601c27c8(purchase));
            }
            if (PurchaseManager.Util.isSubscription(sku)) {
                if ((!this.preferences.mustVerify || verified) && !justRestore) {
                    synchronized (PurchaseDatabase.class) {
                        PurchaseDatabase db = new PurchaseDatabase(this.activity);
                        db.deleteCanceledSubscription(sku);
                        db.close();
                    }
                }
                long expirationTime = queryDataBaseExpirationTime(sku);
                if (isExpired(expirationTime)) {
                    deleteSubscription(sku);
                    return;
                }
            }
            synchronized (PurchaseDatabase.class) {
                PurchaseDatabase db2 = new PurchaseDatabase(this.activity);
                quantity = db2.updatePurchase(orderID, sku, state, purchaseTime, developerPayload);
                this.boughtIapIds.add(sku);
                db2.close();
            }
        }
        PurchaseStateChangeData data = new PurchaseStateChangeData(orderID, state, sku, quantity, purchaseTime, developerPayload, justRestore, purchase != null ? safedk_Purchase_getToken_49a6d3299f4d4ef269a3785a601c27c8(purchase) : null);
        fireEvent(-202, data);
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public boolean isBillingAvailable() {
        return this.billingAvailable;
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public Set<String> getBoughtIapIds() {
        return this.boughtIapIds;
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public void consumeDebug() {
        consume(null);
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public void consume(final String iapId) {
        if (iapId != null) {
            if (PurchaseManager.Util.isConsumable(iapId)) {
                new Thread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.8
                    public static void safedk_IabHelper_consume_e29cf92b8da8cb1b77135e690166c003(IabHelper p0, Purchase p1) throws IabException {
                        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->consume(Lcom/android/vending/billing/Purchase;)V");
                        if (DexBridge.isSDKEnabled("com.android.vending.billing")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->consume(Lcom/android/vending/billing/Purchase;)V");
                            p0.consume(p1);
                            startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->consume(Lcom/android/vending/billing/Purchase;)V");
                        }
                    }

                    public static Purchase safedk_Purchase_init_0e11866584d42967feb045e7990d85f6(String p0, String p1, String p2) {
                        Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
                        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
                        Purchase purchase = new Purchase(p0, p1, p2);
                        startTimeStats.stopMeasure("Lcom/android/vending/billing/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
                        return purchase;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONObject json = new JSONObject();
                            json.put("productId", iapId);
                            json.put("purchaseToken", PurchaseManagerImpl.this.tokens.get(iapId));
                            safedk_IabHelper_consume_e29cf92b8da8cb1b77135e690166c003(PurchaseManagerImpl.this.mHelper, safedk_Purchase_init_0e11866584d42967feb045e7990d85f6(IabHelper.ITEM_TYPE_INAPP, json.toString(), null));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            }
        } else {
            this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.9
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(PurchaseManagerImpl.this.activity, "Please wait...", 0).show();
                }
            });
            safedk_IabHelper_queryInventoryAsync_a7ed911786ba16e913900b32e00b9786(this.mHelper, this.mGotInventoryListenerDebug);
        }
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public boolean quitWithCustomAd() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public String getPrice(String iapId) {
        return this.prices.get(iapId);
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public Pair<Float, String> getPricePair(String iapId) {
        return this.pricePairs.get(iapId);
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public void updatePrices(final List<String> skus) {
        new Thread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.11
            public static int safedk_IabHelper_querySkuDetails_cf5181e50c8d13e98a9d44e2376e8116(IabHelper p0, String p1, Inventory p2, List p3) throws JSONException, RemoteException {
                Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/IabHelper;->querySkuDetails(Ljava/lang/String;Lcom/android/vending/billing/Inventory;Ljava/util/List;)I");
                if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                    return 0;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabHelper;->querySkuDetails(Ljava/lang/String;Lcom/android/vending/billing/Inventory;Ljava/util/List;)I");
                int iQuerySkuDetails = p0.querySkuDetails(p1, p2, p3);
                startTimeStats.stopMeasure("Lcom/android/vending/billing/IabHelper;->querySkuDetails(Ljava/lang/String;Lcom/android/vending/billing/Inventory;Ljava/util/List;)I");
                return iQuerySkuDetails;
            }

            public static SkuDetails safedk_Inventory_getSkuDetails_d2ec760c20336520fbeed6ca06019510(Inventory p0, String p1) {
                Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Inventory;->getSkuDetails(Ljava/lang/String;)Lcom/android/vending/billing/SkuDetails;");
                if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Inventory;->getSkuDetails(Ljava/lang/String;)Lcom/android/vending/billing/SkuDetails;");
                SkuDetails skuDetails = p0.getSkuDetails(p1);
                startTimeStats.stopMeasure("Lcom/android/vending/billing/Inventory;->getSkuDetails(Ljava/lang/String;)Lcom/android/vending/billing/SkuDetails;");
                return skuDetails;
            }

            public static Inventory safedk_Inventory_init_bbb45413762140a4fdb6df6ad6d44acf() {
                Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/Inventory;-><init>()V");
                if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/Inventory;-><init>()V");
                Inventory inventory = new Inventory();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/Inventory;-><init>()V");
                return inventory;
            }

            public static int safedk_SkuDetails_getPriceAmount_dab0f2b21a2c5fb971cf8b485d01b908(SkuDetails p0) {
                Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/SkuDetails;->getPriceAmount()I");
                if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                    return 0;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/SkuDetails;->getPriceAmount()I");
                int priceAmount = p0.getPriceAmount();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/SkuDetails;->getPriceAmount()I");
                return priceAmount;
            }

            public static String safedk_SkuDetails_getPriceCurrency_dbaf63241cd8e479439fde59c4b9d2f0(SkuDetails p0) {
                Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/SkuDetails;->getPriceCurrency()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/SkuDetails;->getPriceCurrency()Ljava/lang/String;");
                String priceCurrency = p0.getPriceCurrency();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/SkuDetails;->getPriceCurrency()Ljava/lang/String;");
                return priceCurrency;
            }

            public static String safedk_SkuDetails_getPrice_414583fe8adebca8aac94262cfe84403(SkuDetails p0) {
                Logger.d("GoogleInAppBilling|SafeDK: Call> Lcom/android/vending/billing/SkuDetails;->getPrice()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/SkuDetails;->getPrice()Ljava/lang/String;");
                String price = p0.getPrice();
                startTimeStats.stopMeasure("Lcom/android/vending/billing/SkuDetails;->getPrice()Ljava/lang/String;");
                return price;
            }

            @Override // java.lang.Runnable
            public void run() {
                Inventory inventory = safedk_Inventory_init_bbb45413762140a4fdb6df6ad6d44acf();
                try {
                    int r = safedk_IabHelper_querySkuDetails_cf5181e50c8d13e98a9d44e2376e8116(PurchaseManagerImpl.this.mHelper, IabHelper.ITEM_TYPE_INAPP, inventory, skus);
                    if (r != 0) {
                        throw new IabException(r, "Error querying prices of items.");
                    }
                    for (String sku : skus) {
                        SkuDetails details = safedk_Inventory_getSkuDetails_d2ec760c20336520fbeed6ca06019510(inventory, sku);
                        if (details != null) {
                            PurchaseManagerImpl.this.prices.put(sku, safedk_SkuDetails_getPrice_414583fe8adebca8aac94262cfe84403(details));
                            PurchaseManagerImpl.this.pricePairs.put(sku, new Pair(Float.valueOf(safedk_SkuDetails_getPriceAmount_dab0f2b21a2c5fb971cf8b485d01b908(details) / 1000000.0f), safedk_SkuDetails_getPriceCurrency_dbaf63241cd8e479439fde59c4b9d2f0(details)));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public String getStoreName() {
        return "google";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireEvent(final int eventId, final Object eventData) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.12
            @Override // java.lang.Runnable
            public void run() {
                PurchaseManagerImpl.this.eventBus.fireEvent(eventId, eventData);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.billing.PurchaseManager
    public void cancelSubscriptions(List<String> subscriptionIapIdsList) {
        if (subscriptionIapIdsList == null || subscriptionIapIdsList.isEmpty()) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unsubscribe - Cancel subscription on null or empty list");
            fireEvent(CommonEvents.BILLING_UNSUBSCRIBE_FROM_IAP, UnSubscribeResponse.NOTHING);
            return;
        }
        for (String subscriptionId : subscriptionIapIdsList) {
            String token = this.tokens.get(subscriptionId);
            if (token != null) {
                cancelSubscription(subscriptionId, token);
            } else {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unsubscribe - Token is null");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl$13] */
    private void cancelSubscription(final String subscriptionId, final String token) {
        if (subscriptionId == null || subscriptionId.equals("")) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unsubscribe - Cancel null or empty subscription");
            fireEvent(CommonEvents.BILLING_UNSUBSCRIBE_FROM_IAP, UnSubscribeResponse.NOTHING);
        } else if (!PurchaseManager.Util.isSubscription(subscriptionId)) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unsubscribe - ID: '%s' is not a subscription", (Object) subscriptionId);
            fireEvent(CommonEvents.BILLING_UNSUBSCRIBE_FROM_IAP, UnSubscribeResponse.NOT_SUBSCRIPTION);
        } else if (token == null || token.equals("")) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Unsubscribe - Null or empty token");
            fireEvent(CommonEvents.BILLING_UNSUBSCRIBE_FROM_IAP, UnSubscribeResponse.NO_TOKEN);
        } else {
            new Thread() { // from class: com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl.13
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Response response = PurchaseManager.Util.cancelSubscription(PurchaseManagerImpl.this.activity.getBaseContext(), subscriptionId, token, PurchaseManagerImpl.this.getPricePair(subscriptionId), Signature.getSignatureMagic(SignatureType.IAP, PurchaseManagerImpl.this.activity.getApplicationContext()));
                    com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Unsubscribe - Received response: '%s'", (Object) Integer.valueOf(response.getCode()));
                    if (response.getCode() == 200) {
                        com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Unsubscribe - Subscription '%s successfully canceled", (Object) subscriptionId);
                        PurchaseManagerImpl.this.fireEvent(CommonEvents.BILLING_UNSUBSCRIBE_FROM_IAP, UnSubscribeResponse.SUCCESS);
                        Response responseInfo = PurchaseManager.Util.getSubscriptionInfo(PurchaseManagerImpl.this.activity.getBaseContext(), subscriptionId, token, PurchaseManagerImpl.this.getPricePair(subscriptionId), Signature.getSignatureMagic(SignatureType.IAP, PurchaseManagerImpl.this.activity.getApplicationContext()));
                        if (responseInfo.getCode() == 200) {
                            long expirationTime = PurchaseManagerImpl.this.getExpiryTimeFromResponse(responseInfo.getBody());
                            if (expirationTime != -1) {
                                synchronized (PurchaseDatabase.class) {
                                    PurchaseDatabase purchaseDatabase = new PurchaseDatabase(PurchaseManagerImpl.this.activity);
                                    purchaseDatabase.addCanceledSubscription(subscriptionId, expirationTime);
                                    purchaseDatabase.close();
                                }
                                com.outfit7.funnetworks.util.Logger.debug(PurchaseManagerImpl.TAG, "Unsubscribe - Subscription info - Received response: '%s'", (Object) response);
                                if (PurchaseManagerImpl.this.isExpired(expirationTime)) {
                                    PurchaseManagerImpl.this.deleteSubscription(subscriptionId);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        com.outfit7.funnetworks.util.Logger.warning(PurchaseManagerImpl.TAG, "Unsubscribe - Unable to get subscription status");
                        return;
                    }
                    com.outfit7.funnetworks.util.Logger.error(PurchaseManagerImpl.TAG, "Unsubscribe - Failed responseCode: %s", (Object) Integer.valueOf(response.getCode()));
                    PurchaseManagerImpl.this.fireEvent(CommonEvents.BILLING_UNSUBSCRIBE_FROM_IAP, UnSubscribeResponse.fail(response.getCode()));
                }
            }.start();
        }
    }

    private long queryDataBaseExpirationTime(String subscriptionId) throws Throwable {
        long expirationTime = -1;
        synchronized (PurchaseDatabase.class) {
            try {
                PurchaseDatabase purchaseDatabase = new PurchaseDatabase(this.activity);
                try {
                    Cursor cursor = purchaseDatabase.queryAllCanceledSubscriptions();
                    if (cursor == null) {
                        purchaseDatabase.close();
                        return -1L;
                    }
                    try {
                        int productIdCol = cursor.getColumnIndexOrThrow("_id");
                        int expirationCol = cursor.getColumnIndexOrThrow(PurchaseDatabase.SUBSCRIPTION_EXPIRATION);
                        while (true) {
                            try {
                                long expirationTime2 = expirationTime;
                                if (cursor.moveToNext()) {
                                    String productId = cursor.getString(productIdCol);
                                    expirationTime = productId.equals(subscriptionId) ? Math.max(expirationTime2, cursor.getLong(expirationCol)) : expirationTime2;
                                } else {
                                    try {
                                        cursor.close();
                                        try {
                                            purchaseDatabase.close();
                                            return expirationTime2;
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cursor.close();
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                purchaseDatabase.close();
                throw th;
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getExpiryTimeFromResponse(JSONObject subscriptionInfoResponse) {
        if (subscriptionInfoResponse == null) {
            return -1L;
        }
        try {
            if (subscriptionInfoResponse.has("sI")) {
                subscriptionInfoResponse = subscriptionInfoResponse.getJSONObject("sI");
            }
            if (!subscriptionInfoResponse.has("cancelReason")) {
                return -1L;
            }
            if ((subscriptionInfoResponse.getInt("cancelReason") == 0 || subscriptionInfoResponse.getInt("cancelReason") == 3) && subscriptionInfoResponse.has("autoRenewing") && !subscriptionInfoResponse.getBoolean("autoRenewing") && subscriptionInfoResponse.has("expiryTimeMillis")) {
                return subscriptionInfoResponse.getLong("expiryTimeMillis");
            }
            return -1L;
        } catch (JSONException e) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unsubscribe - Unable to extract expiration timestamp. Json: %s", subscriptionInfoResponse, e);
            return -1L;
        }
    }

    private void checkAndRemoveExpiredSubscriptions(Set<String> boughtIapIds) {
        synchronized (PurchaseDatabase.class) {
            PurchaseDatabase purchaseDatabase = new PurchaseDatabase(this.activity);
            try {
                Cursor cursor = purchaseDatabase.queryAllCanceledSubscriptions();
                if (cursor != null) {
                    try {
                        int productIdCol = cursor.getColumnIndexOrThrow("_id");
                        int expirationCol = cursor.getColumnIndexOrThrow(PurchaseDatabase.SUBSCRIPTION_EXPIRATION);
                        while (cursor.moveToNext()) {
                            String productId = cursor.getString(productIdCol);
                            long expirationTime = cursor.getLong(expirationCol);
                            if (isExpired(expirationTime)) {
                                purchaseDatabase.deletePurchasedItem(productId);
                                boughtIapIds.remove(productId);
                            }
                        }
                        cursor.close();
                        purchaseDatabase.close();
                        return;
                    } catch (Throwable th) {
                        cursor.close();
                        throw th;
                    }
                }
                purchaseDatabase.close();
            } catch (Throwable th2) {
                purchaseDatabase.close();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isExpired(long expirationTime) {
        if (expirationTime == -1) {
            return false;
        }
        Long gridTime = GridManager.getGts(this.activity.getBaseContext());
        long currentTime = Math.max(System.currentTimeMillis(), gridTime == null ? 0L : gridTime.longValue());
        return expirationTime <= currentTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteSubscription(String subscriptionId) {
        synchronized (PurchaseDatabase.class) {
            PurchaseDatabase purchaseDatabase = new PurchaseDatabase(this.activity);
            purchaseDatabase.deletePurchasedItem(subscriptionId);
            purchaseDatabase.close();
            this.boughtIapIds.remove(subscriptionId);
            this.prices.remove(subscriptionId);
            this.pricePairs.remove(subscriptionId);
            this.tokens.remove(subscriptionId);
        }
        PurchaseStateChangeData data = new PurchaseStateChangeData(null, PurchaseManager.PurchaseState.CANCELED, subscriptionId, 0, -1L, null, true);
        fireEvent(-202, data);
    }
}
