package com.unity3d.ads.device;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.unity3d.ads.properties.ClientProperties;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class VolumeChange {
    private static ContentObserver _contentObserver;
    private static ArrayList<IVolumeChangeListener> _listeners;

    public static void startObserving() {
        ContentResolver contentResolver;
        if (_contentObserver == null) {
            _contentObserver = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.unity3d.ads.device.VolumeChange.1
                @Override // android.database.ContentObserver
                public boolean deliverSelfNotifications() {
                    return false;
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange, Uri uri) {
                    VolumeChange.triggerListeners();
                }
            };
            Context context = ClientProperties.getApplicationContext();
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                contentResolver.registerContentObserver(Settings.System.CONTENT_URI, true, _contentObserver);
            }
        }
    }

    public static void stopObservering() {
        ContentResolver contentResolver;
        if (_contentObserver != null) {
            Context context = ClientProperties.getApplicationContext();
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                contentResolver.unregisterContentObserver(_contentObserver);
            }
            _contentObserver = null;
        }
    }

    public static void registerListener(IVolumeChangeListener listener) {
        if (_listeners == null) {
            _listeners = new ArrayList<>();
        }
        if (!_listeners.contains(listener)) {
            startObserving();
            _listeners.add(listener);
        }
    }

    public static void unregisterListener(IVolumeChangeListener listener) {
        if (_listeners.contains(listener)) {
            _listeners.remove(listener);
        }
        if (_listeners == null || _listeners.size() == 0) {
            stopObservering();
        }
    }

    public static void clearAllListeners() {
        if (_listeners != null) {
            _listeners.clear();
        }
        stopObservering();
        _listeners = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void triggerListeners() {
        if (_listeners != null) {
            for (IVolumeChangeListener listener : _listeners) {
                int currentVolume = Device.getStreamVolume(listener.getStreamType());
                listener.onVolumeChanged(currentVolume);
            }
        }
    }
}
