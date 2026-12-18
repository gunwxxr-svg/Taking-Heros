package com.unity3d.ads.connectivity;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.properties.ClientProperties;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectivityMonitor {
    private static int _connected;
    private static HashSet<IConnectivityListener> _listeners;
    private static boolean _listening;
    private static int _networkType;
    private static boolean _webappMonitoring;
    private static boolean _wifi;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityMonitor;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/connectivity/ConnectivityMonitor;-><clinit>()V");
            safedk_ConnectivityMonitor_clinit_251b360916ff23a479c3b1fa30f89cd0();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/connectivity/ConnectivityMonitor;-><clinit>()V");
        }
    }

    static void safedk_ConnectivityMonitor_clinit_251b360916ff23a479c3b1fa30f89cd0() {
        _connected = -1;
        _listening = false;
        _webappMonitoring = false;
        _wifi = false;
        _networkType = -1;
        _listeners = null;
    }

    public static void setConnectionMonitoring(boolean monitoring) {
        _webappMonitoring = monitoring;
        updateListeningStatus();
    }

    public static void addListener(IConnectivityListener listener) {
        if (_listeners == null) {
            _listeners = new HashSet<>();
        }
        _listeners.add(listener);
        updateListeningStatus();
    }

    public static void removeListener(IConnectivityListener listener) {
        if (_listeners != null) {
            _listeners.remove(listener);
            updateListeningStatus();
        }
    }

    public static void stopAll() {
        _listeners = null;
        _webappMonitoring = false;
        updateListeningStatus();
    }

    private static void updateListeningStatus() {
        if (_webappMonitoring || (_listeners != null && !_listeners.isEmpty())) {
            startListening();
        } else {
            stopListening();
        }
    }

    private static void startListening() {
        if (!_listening) {
            _listening = true;
            initConnectionStatus();
            if (Build.VERSION.SDK_INT < 21) {
                ConnectivityChangeReceiver.register();
            } else {
                ConnectivityNetworkCallback.register();
            }
        }
    }

    private static void stopListening() {
        if (_listening) {
            _listening = false;
            if (Build.VERSION.SDK_INT < 21) {
                ConnectivityChangeReceiver.unregister();
            } else {
                ConnectivityNetworkCallback.unregister();
            }
        }
    }

    private static void initConnectionStatus() {
        ConnectivityManager cm = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity");
        if (cm != null) {
            NetworkInfo ni = UnityAdsNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
            if (ni != null && UnityAdsNetworkBridge.networkInfoIsConnected(ni)) {
                _connected = 1;
                _wifi = ni.getType() == 1;
                if (!_wifi) {
                    TelephonyManager tm = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
                    _networkType = tm.getNetworkType();
                    return;
                }
                return;
            }
            _connected = 0;
        }
    }

    public static void connected() {
        if (_connected != 1) {
            DeviceLog.debug("Unity Ads connectivity change: connected");
            initConnectionStatus();
            if (_listeners != null) {
                for (IConnectivityListener listener : _listeners) {
                    listener.onConnected();
                }
            }
            sendToWebview(ConnectivityEvent.CONNECTED, _wifi, _networkType);
        }
    }

    public static void disconnected() {
        if (_connected != 0) {
            _connected = 0;
            DeviceLog.debug("Unity Ads connectivity change: disconnected");
            if (_listeners != null) {
                for (IConnectivityListener listener : _listeners) {
                    listener.onDisconnected();
                }
            }
            sendToWebview(ConnectivityEvent.DISCONNECTED, false, 0);
        }
    }

    public static void connectionStatusChanged() {
        if (_connected == 1) {
            ConnectivityManager cm = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity");
            NetworkInfo ni = UnityAdsNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
            if (ni != null && UnityAdsNetworkBridge.networkInfoIsConnected(ni)) {
                boolean wifiStatus = ni.getType() == 1;
                TelephonyManager tm = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
                int mobileNetworkType = tm.getNetworkType();
                if (wifiStatus != _wifi || (mobileNetworkType != _networkType && !_wifi)) {
                    _wifi = wifiStatus;
                    _networkType = mobileNetworkType;
                    DeviceLog.debug("Unity Ads connectivity change: network change");
                    sendToWebview(ConnectivityEvent.NETWORK_CHANGE, wifiStatus, mobileNetworkType);
                }
            }
        }
    }

    private static void sendToWebview(ConnectivityEvent eventType, boolean wifi, int networkType) {
        WebViewApp webViewApp;
        if (_webappMonitoring && (webViewApp = WebViewApp.getCurrentApp()) != null && webViewApp.isWebAppLoaded()) {
            switch (AnonymousClass1.$SwitchMap$com$unity3d$ads$connectivity$ConnectivityEvent[eventType.ordinal()]) {
                case 1:
                    if (wifi) {
                        webViewApp.sendEvent(WebViewEventCategory.CONNECTIVITY, ConnectivityEvent.CONNECTED, Boolean.valueOf(wifi), 0);
                    } else {
                        webViewApp.sendEvent(WebViewEventCategory.CONNECTIVITY, ConnectivityEvent.CONNECTED, Boolean.valueOf(wifi), Integer.valueOf(networkType));
                    }
                    break;
                case 2:
                    webViewApp.sendEvent(WebViewEventCategory.CONNECTIVITY, ConnectivityEvent.DISCONNECTED, new Object[0]);
                    break;
                case 3:
                    if (wifi) {
                        webViewApp.sendEvent(WebViewEventCategory.CONNECTIVITY, ConnectivityEvent.NETWORK_CHANGE, Boolean.valueOf(wifi), 0);
                    } else {
                        webViewApp.sendEvent(WebViewEventCategory.CONNECTIVITY, ConnectivityEvent.NETWORK_CHANGE, Boolean.valueOf(wifi), Integer.valueOf(networkType));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.connectivity.ConnectivityMonitor$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$ads$connectivity$ConnectivityEvent = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityMonitor$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/connectivity/ConnectivityMonitor$1;-><clinit>()V");
                safedk_ConnectivityMonitor$1_clinit_7c1fef8aedb6c9dff06c5cd229e8ddf3();
                startTimeStats.stopMeasure("Lcom/unity3d/ads/connectivity/ConnectivityMonitor$1;-><clinit>()V");
            }
        }

        static void safedk_ConnectivityMonitor$1_clinit_7c1fef8aedb6c9dff06c5cd229e8ddf3() {
            $SwitchMap$com$unity3d$ads$connectivity$ConnectivityEvent = new int[ConnectivityEvent.values().length];
            try {
                $SwitchMap$com$unity3d$ads$connectivity$ConnectivityEvent[ConnectivityEvent.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$unity3d$ads$connectivity$ConnectivityEvent[ConnectivityEvent.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$unity3d$ads$connectivity$ConnectivityEvent[ConnectivityEvent.NETWORK_CHANGE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }
}
