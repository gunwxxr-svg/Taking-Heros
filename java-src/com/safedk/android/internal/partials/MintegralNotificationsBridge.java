package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MintegralSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MintegralNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, int id, Notification notification) {
        Logger.d("MintegralNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/MintegralNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.mintegral.msdk")) {
            targetInstance.notify(id, notification);
        }
    }

    public static void notificationManagerCancel(NotificationManager targetInstance, int id) {
        Logger.d("MintegralNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/MintegralNotificationsBridge;->notificationManagerCancel(Landroid/app/NotificationManager;I)V");
        if (NotificationsBridge.isNotificationsEnabled("com.mintegral.msdk")) {
            targetInstance.cancel(id);
        }
    }
}
