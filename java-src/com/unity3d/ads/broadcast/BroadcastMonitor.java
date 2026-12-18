package com.unity3d.ads.broadcast;

import android.content.IntentFilter;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.properties.ClientProperties;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastMonitor {
    private static Map<String, BroadcastEventReceiver> _eventReceivers;

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static void safedk_IntentFilter_addDataScheme_523d517a6a6f6172388e6155cfb3239c(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addDataScheme(p1);
    }

    public static void addBroadcastListener(String name, String dataScheme, String[] actions) {
        removeBroadcastListener(name);
        IntentFilter filter = new IntentFilter();
        for (String action : actions) {
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, action);
        }
        if (dataScheme != null) {
            safedk_IntentFilter_addDataScheme_523d517a6a6f6172388e6155cfb3239c(filter, dataScheme);
        }
        if (_eventReceivers == null) {
            _eventReceivers = new HashMap();
        }
        BroadcastEventReceiver eventReceiver = new BroadcastEventReceiver(name);
        _eventReceivers.put(name, eventReceiver);
        ClientProperties.getApplicationContext().registerReceiver(eventReceiver, filter);
    }

    public static void removeBroadcastListener(String name) {
        if (_eventReceivers != null && _eventReceivers.containsKey(name)) {
            ClientProperties.getApplicationContext().unregisterReceiver(_eventReceivers.get(name));
            _eventReceivers.remove(name);
        }
    }

    public static void removeAllBroadcastListeners() {
        if (_eventReceivers != null) {
            for (String key : _eventReceivers.keySet()) {
                ClientProperties.getApplicationContext().unregisterReceiver(_eventReceivers.get(key));
            }
            _eventReceivers = null;
        }
    }
}
