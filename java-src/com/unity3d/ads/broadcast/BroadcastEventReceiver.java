package com.unity3d.ads.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BroadcastEventReceiver extends BroadcastReceiver {
    private String _name;

    /* JADX WARN: Illegal instructions before constructor call */
    public BroadcastEventReceiver(String name) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(name, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;-><init>(Ljava/lang/String;)V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static String safedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getDataString()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getDataString();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_BroadcastEventReceiver_onReceive_d52e02ec5119ac68b3bea85bf9b4dc82(context, intent);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private BroadcastEventReceiver(String p1, StartTimeStats p2) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/broadcast/BroadcastEventReceiver;-><init>(Ljava/lang/String;)V")) {
            this._name = p1;
        }
    }

    public void safedk_BroadcastEventReceiver_onReceive_d52e02ec5119ac68b3bea85bf9b4dc82(Context p0, Intent p1) {
        String action = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
        if (action != null) {
            String data = "";
            if (safedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d(p1) != null) {
                data = safedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d(p1);
            }
            JSONObject extras = new JSONObject();
            try {
                if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1) != null) {
                    Bundle bundle = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1);
                    for (String key : bundle.keySet()) {
                        extras.put(key, bundle.get(key));
                    }
                }
            } catch (JSONException e) {
                DeviceLog.debug("JSONException when composing extras for broadcast action " + action + ": " + e.getMessage());
            }
            WebViewApp webViewApp = WebViewApp.getCurrentApp();
            if (webViewApp != null && webViewApp.isWebAppLoaded()) {
                webViewApp.sendEvent(WebViewEventCategory.BROADCAST, BroadcastEvent.ACTION, this._name, action, data, extras);
            }
        }
    }
}
