package com.outfit7.talkingfriends.billing;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.Pair;
import android.widget.ProgressBar;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.ui.dialog.ImmersiveDialog;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.offers.Offers;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface PurchaseManager {
    boolean buy(String str);

    boolean buy(String str, String str2);

    void cancelSubscriptions(List<String> list);

    void checkBillingSupported(List<String> list);

    void consume(String str);

    void consumeDebug();

    Set<String> getBoughtIapIds();

    String getPrice(String str);

    Pair<Float, String> getPricePair(String str);

    String getStoreName();

    boolean isBillingAvailable();

    boolean quitWithCustomAd();

    List<PurchaseStateChangeData> readAllOrders();

    void updatePrices(List<String> list);

    /* JADX INFO: loaded from: classes4.dex */
    public static class Util {
        private static final String CANCEL_SUBSCRIPTION_URL = "http://apps.outfit7.com/rest/receipts/v2/users/subscriptions/cancel";
        private static final String SUBSCRIPTION_INFO_URL = "http://apps.outfit7.com/rest/receipts/v2/users/subscriptions/status";
        private static final String VERIFY_IAP_URL = "https://apps.outfit7.com/rest/receipts/v2/users";
        private static Dialog progress;
        private static final String TAG = PurchaseManager.class.getSimpleName();
        private static boolean disableVerifyIap = false;

        public static boolean isConsumable(String sku) {
            if (isSubscription(sku) || sku.contains("infinite") || sku.contains(Offers.OFFER_ACTION_UNLOCK) || sku.contains("upgrade") || sku.contains("character") || sku.contains(SchemaSymbols.ATTVAL_DOUBLE) || sku.contains("puzzles")) {
                return false;
            }
            return ((sku.contains("unlimited") && !sku.contains("_")) || sku.contains("build") || sku.contains("removeads")) ? false : true;
        }

        public static boolean isSubscription(String sku) {
            return sku.contains("subscription");
        }

        private static Response postIapAction(Context context, String actionUrl, String itemId, String purchaseToken, Pair<Float, String> pricePair, String signatureMagic) {
            int responseCode;
            JSONObject response;
            int retries;
            String appId = context.getPackageName();
            long timestamp = System.currentTimeMillis();
            if (FunNetworks.useDevelBeConfiguration()) {
                actionUrl = FunNetworks.devMarkerReplaceUrl(actionUrl);
            }
            String actionUrl2 = FunNetworks.replaceApps2Maybe(actionUrl + RESTClient.getCommonQueryParams(context, signatureMagic, appId) + (FunNetworks.getAccountId() != null ? "&acId=" + FunNetworks.getAccountId() : ""), context);
            Logger.debug(TAG, "postIapActionResponse url changed: " + actionUrl2);
            Map<String, String> headers = new TreeMap<>();
            headers.put("Content-Type", "application/json");
            JSONObject jsonObject = new JSONObject();
            try {
                jsonObject.put("id", purchaseToken);
                jsonObject.put("appId", appId);
                jsonObject.put("productId", itemId);
                jsonObject.put("timestamp", timestamp);
                if (pricePair != null) {
                    jsonObject.put("currency", pricePair.second);
                    jsonObject.put("price", ((Float) pricePair.first).toString());
                }
                while (true) {
                    if ((responseCode != -1 && responseCode != 503) || retries >= 3) {
                        break;
                    }
                    retries++;
                    Logger.debug(TAG, "postIapActionResponse try #" + retries);
                    try {
                        response = RESTClient.getJSONObject(actionUrl2, jsonObject.toString(), RESTClient.RequestType.POST, FunNetworks.getUserAgent(), new StringBuilder(), false, headers);
                        responseCode = response.getInt("responseCode");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            Logger.debug(TAG, "postIapActionResponse url: " + actionUrl2 + " - body: " + jsonObject.toString());
            responseCode = -1;
            response = null;
            retries = 0;
            Logger.debug(TAG, "postIapActionResponse response: " + response);
            return new Response(response, responseCode);
        }

        public static Response verifyIap(Context context, final EventBus eventBus, final String itemId, String purchaseToken, Pair<Float, String> pricePair, String signatureMagic) {
            if (disableVerifyIap) {
                return Response.empty(200);
            }
            Response response = postIapAction(context, VERIFY_IAP_URL, itemId, purchaseToken, pricePair, signatureMagic);
            if (response.getCode() == 200 || response.getCode() == 400) {
                final int responseCode2 = response.getCode();
                final VerificationData verificationData = VerificationData.parseVerificationResponse(response.getBody());
                com.outfit7.funnetworks.util.Util.postOnMainThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.PurchaseManager.Util.1
                    @Override // java.lang.Runnable
                    public void run() {
                        eventBus.fireEvent(CommonEvents.BILLING_VERIFY_IAP_RESULT, Boolean.valueOf(responseCode2 == 200));
                        if (responseCode2 == 200) {
                            eventBus.fireEvent(CommonEvents.BILLING_VERIFY_IAP_RESULT_LOG_EVENT, itemId);
                        }
                        if (verificationData != null) {
                            eventBus.fireEvent(CommonEvents.BILLING_VERIFY_IAP_RESPONSE, verificationData);
                        }
                    }
                });
                return response;
            }
            Logger.warning(TAG, String.format("Error code %s. Check signature magic (file 'assets/signature.json')", Integer.valueOf(response.getCode())));
            return response;
        }

        public static Response cancelSubscription(Context context, String itemId, String purchaseToken, Pair<Float, String> pricePair, String signatureMagic) {
            return postIapAction(context, CANCEL_SUBSCRIPTION_URL, itemId, purchaseToken, pricePair, signatureMagic);
        }

        public static Response getSubscriptionInfo(Context context, String itemId, String purchaseToken, Pair<Float, String> pricePair, String signatureMagic) {
            return postIapAction(context, SUBSCRIPTION_INFO_URL, itemId, purchaseToken, pricePair, signatureMagic);
        }

        public static void disableVerifyIap() {
            disableVerifyIap = true;
        }

        public static void showProgressBar(final Activity activity) {
            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.PurchaseManager.Util.2
                @Override // java.lang.Runnable
                public void run() {
                    if (Util.progress != null) {
                        Util.progress.dismiss();
                    }
                    Dialog unused = Util.progress = new ImmersiveDialog(activity);
                    Util.progress.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                    ProgressBar progressBar = new ProgressBar(activity, null, android.R.attr.progressBarStyleLarge);
                    Util.progress.requestWindowFeature(1);
                    Util.progress.setContentView(progressBar);
                    Util.progress.setOwnerActivity(activity);
                    try {
                        Util.progress.show();
                    } catch (Exception e) {
                    }
                }
            });
        }

        public static void hideProgressBar(Activity activity) {
            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.billing.PurchaseManager.Util.3
                @Override // java.lang.Runnable
                public void run() {
                    if (Util.progress != null) {
                        try {
                            Util.progress.dismiss();
                        } catch (Exception e) {
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum PurchaseState {
        PURCHASED,
        CANCELED,
        ERROR;

        public static PurchaseState valueOf(int index) {
            PurchaseState[] values = values();
            return (index < 0 || index >= values.length) ? CANCELED : values[index];
        }
    }
}
