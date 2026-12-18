package com.unity3d.ads.api;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.purchasing.IPurchasing;
import com.unity3d.ads.purchasing.PurchasingError;
import com.unity3d.ads.webview.bridge.WebViewCallback;
import com.unity3d.ads.webview.bridge.WebViewExposed;

/* JADX INFO: loaded from: classes.dex */
public class Purchasing {
    public static IPurchasing purchaseInterface;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/Purchasing;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/Purchasing;-><clinit>()V");
            safedk_Purchasing_clinit_e8ffea6de74544cb029764bd0d5c5a42();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/Purchasing;-><clinit>()V");
        }
    }

    static void safedk_Purchasing_clinit_e8ffea6de74544cb029764bd0d5c5a42() {
        purchaseInterface = null;
    }

    public static void setPurchasingInterface(IPurchasing purchasing) {
        purchaseInterface = purchasing;
    }

    @WebViewExposed
    public static void initiatePurchasingCommand(final String eventString, WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.Purchasing.1
            @Override // java.lang.Runnable
            public void run() {
                if (Purchasing.purchaseInterface != null) {
                    Purchasing.purchaseInterface.onPurchasingCommand(eventString);
                }
            }
        });
        if (purchaseInterface != null) {
            callback.invoke(new Object[0]);
        } else {
            callback.error(PurchasingError.PURCHASE_INTERFACE_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getPromoVersion(WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.Purchasing.2
            @Override // java.lang.Runnable
            public void run() {
                if (Purchasing.purchaseInterface != null) {
                    Purchasing.purchaseInterface.onGetPurchasingVersion();
                }
            }
        });
        if (purchaseInterface != null) {
            callback.invoke(new Object[0]);
        } else {
            callback.error(PurchasingError.PURCHASE_INTERFACE_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getPromoCatalog(WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.Purchasing.3
            @Override // java.lang.Runnable
            public void run() {
                if (Purchasing.purchaseInterface != null) {
                    Purchasing.purchaseInterface.onGetProductCatalog();
                }
            }
        });
        if (purchaseInterface != null) {
            callback.invoke(new Object[0]);
        } else {
            callback.error(PurchasingError.PURCHASE_INTERFACE_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void initializePurchasing(WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.Purchasing.4
            @Override // java.lang.Runnable
            public void run() {
                if (Purchasing.purchaseInterface != null) {
                    Purchasing.purchaseInterface.onInitializePurchasing();
                }
            }
        });
        if (purchaseInterface != null) {
            callback.invoke(new Object[0]);
        } else {
            callback.error(PurchasingError.PURCHASE_INTERFACE_NULL, new Object[0]);
        }
    }
}
