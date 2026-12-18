package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import android.support.v4.app.NotificationManagerCompat;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ExoPlayerSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ExoPlayerNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, int id, Notification notification) {
        Logger.d("ExoPlayerNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/ExoPlayerNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.google.android.exoplayer")) {
            targetInstance.notify(id, notification);
        }
    }

    public static void notificationManagerCancel(NotificationManager targetInstance, int id) {
        Logger.d("ExoPlayerNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/ExoPlayerNotificationsBridge;->notificationManagerCancel(Landroid/app/NotificationManager;I)V");
        if (NotificationsBridge.isNotificationsEnabled("com.google.android.exoplayer")) {
            targetInstance.cancel(id);
        }
    }

    public static void notificationManagerCompatNotify(NotificationManagerCompat targetInstance, int id, Notification notification) {
        Logger.d("ExoPlayerNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/ExoPlayerNotificationsBridge;->notificationManagerCompatNotify(Landroid/support/v4/app/NotificationManagerCompat;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.google.android.exoplayer")) {
            targetInstance.notify(id, notification);
        }
    }

    public static void notificationManagerCompatCancel(NotificationManagerCompat targetInstance, int id) {
        Logger.d("ExoPlayerNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/ExoPlayerNotificationsBridge;->notificationManagerCompatCancel(Landroid/support/v4/app/NotificationManagerCompat;I)V");
        if (NotificationsBridge.isNotificationsEnabled("com.google.android.exoplayer")) {
            targetInstance.cancel(id);
        }
    }
}
