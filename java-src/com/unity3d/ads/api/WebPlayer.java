package com.unity3d.ads.api;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adunit.AdUnitError;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.webplayer.WebPlayerError;
import com.unity3d.ads.webview.bridge.WebViewCallback;
import com.unity3d.ads.webview.bridge.WebViewExposed;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WebPlayer {
    private static JSONObject _webPlayerEventSettings;
    private static JSONObject _webPlayerSettings;
    private static JSONObject _webSettings;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/WebPlayer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/WebPlayer;-><clinit>()V");
            safedk_WebPlayer_clinit_9fd8f9a4c70dbf84bbb79bdb51929f6f();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/WebPlayer;-><clinit>()V");
        }
    }

    static void safedk_WebPlayer_clinit_9fd8f9a4c70dbf84bbb79bdb51929f6f() {
        _webSettings = null;
        _webPlayerSettings = null;
        _webPlayerEventSettings = null;
    }

    public static JSONObject getWebPlayerSettings() {
        return _webPlayerSettings;
    }

    public static JSONObject getWebSettings() {
        return _webSettings;
    }

    public static JSONObject getWebPlayerEventSettings() {
        return _webPlayerEventSettings;
    }

    @WebViewExposed
    public static void setUrl(final String url, WebViewCallback callback) {
        if (AdUnit.getAdUnitActivity() != null) {
            if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.WebPlayer.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                            UnityAdsNetworkBridge.webviewLoadUrl(AdUnit.getAdUnitActivity().getWebPlayer(), url);
                        }
                    }
                });
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setData(final String data, final String mimeType, final String encoding, WebViewCallback callback) {
        if (AdUnit.getAdUnitActivity() != null) {
            if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.WebPlayer.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                            UnityAdsNetworkBridge.webviewLoadData(AdUnit.getAdUnitActivity().getWebPlayer(), data, mimeType, encoding);
                        }
                    }
                });
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setDataWithUrl(final String baseUrl, final String data, final String mimeType, final String encoding, WebViewCallback callback) {
        if (AdUnit.getAdUnitActivity() != null) {
            if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.WebPlayer.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                            UnityAdsNetworkBridge.webviewLoadDataWithBaseURL(AdUnit.getAdUnitActivity().getWebPlayer(), baseUrl, data, mimeType, encoding, null);
                        }
                    }
                });
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setSettings(JSONObject webSettings, JSONObject webPlayerSettings, WebViewCallback callback) {
        _webSettings = webSettings;
        _webPlayerSettings = webPlayerSettings;
        callback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void setEventSettings(JSONObject settings, WebViewCallback callback) {
        _webPlayerEventSettings = settings;
        if (AdUnit.getAdUnitActivity() != null && AdUnit.getAdUnitActivity().getWebPlayer() != null) {
            AdUnit.getAdUnitActivity().getWebPlayer().setEventSettings(settings);
        }
        callback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void clearSettings(WebViewCallback callback) {
        _webSettings = null;
        _webPlayerSettings = null;
        _webPlayerEventSettings = null;
        callback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void getErroredSettings(WebViewCallback callback) {
        if (AdUnit.getAdUnitActivity() != null) {
            if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                Map<String, String> errors = AdUnit.getAdUnitActivity().getWebPlayer().getErroredSettings();
                JSONObject retObj = new JSONObject();
                try {
                    for (Map.Entry<String, String> entry : errors.entrySet()) {
                        retObj.put(entry.getKey(), entry.getValue());
                    }
                } catch (Exception e) {
                    DeviceLog.exception("Error forming JSON object", e);
                }
                callback.invoke(retObj);
                return;
            }
            callback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
            return;
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void sendEvent(JSONArray parameters, WebViewCallback callback) {
        if (AdUnit.getAdUnitActivity() != null) {
            if (AdUnit.getAdUnitActivity().getWebPlayer() != null) {
                AdUnit.getAdUnitActivity().getWebPlayer().sendEvent(parameters);
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }
}
