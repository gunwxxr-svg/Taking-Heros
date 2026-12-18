package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: Bee7SourceFile */
/* JADX INFO: loaded from: classes.dex */
public class Bee7NotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, String tag, int id, Notification notification) {
        Logger.d("Bee7Notifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/Bee7NotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;Ljava/lang/String;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.bee7")) {
            targetInstance.notify(tag, id, notification);
        }
    }

    public static void notificationManagerCancel(NotificationManager targetInstance, int id) {
        Logger.d("Bee7Notifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/Bee7NotificationsBridge;->notificationManagerCancel(Landroid/app/NotificationManager;I)V");
        if (NotificationsBridge.isNotificationsEnabled("com.bee7")) {
            targetInstance.cancel(id);
        }
    }

    public static void notificationManagerCancel(NotificationManager targetInstance, String tag, int id) {
        Logger.d("Bee7Notifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/Bee7NotificationsBridge;->notificationManagerCancel(Landroid/app/NotificationManager;Ljava/lang/String;I)V");
        if (NotificationsBridge.isNotificationsEnabled("com.bee7")) {
            targetInstance.cancel(tag, id);
        }
    }
}
