package com.unity3d.ads.webview.bridge;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.webview.WebViewApp;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class NativeCallback {
    private static AtomicInteger _callbackCount;
    private Method _callback;
    private String _id;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/bridge/NativeCallback;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/bridge/NativeCallback;-><clinit>()V");
            safedk_NativeCallback_clinit_b69126bdf08088f2546d71bbb4d4ce43();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/bridge/NativeCallback;-><clinit>()V");
        }
    }

    static void safedk_NativeCallback_clinit_b69126bdf08088f2546d71bbb4d4ce43() {
        _callbackCount = new AtomicInteger(0);
    }

    public NativeCallback(Method callback) {
        this._callback = callback;
        this._id = this._callback.getName().toUpperCase(Locale.US) + "_" + _callbackCount.getAndIncrement();
    }

    public String getId() {
        return this._id;
    }

    public void invoke(String status, Object... values) throws Exception {
        Object[] values2;
        try {
            Object cbs = CallbackStatus.valueOf(status);
            if (values == null) {
                values2 = new Object[]{cbs};
            } else {
                ArrayList<Object> tmpAr = new ArrayList<>(Arrays.asList(values));
                tmpAr.add(0, cbs);
                values2 = tmpAr.toArray();
            }
            this._callback.invoke(null, values2);
            WebViewApp.getCurrentApp().removeCallback(this);
        } catch (Exception e) {
            DeviceLog.error("Illegal status");
            WebViewApp.getCurrentApp().removeCallback(this);
            throw e;
        }
    }
}
