package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, int id, Notification notification) {
        Logger.d("TapJoyNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/TapJoyNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled(b.m)) {
            targetInstance.notify(id, notification);
        }
    }
}
