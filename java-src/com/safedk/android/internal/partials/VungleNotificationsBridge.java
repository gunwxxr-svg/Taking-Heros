package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: VungleSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class VungleNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, int id, Notification notification) {
        Logger.d("VungleNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/VungleNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled(b.b)) {
            targetInstance.notify(id, notification);
        }
    }

    public static void notificationManagerCancel(NotificationManager targetInstance, int id) {
        Logger.d("VungleNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/VungleNotificationsBridge;->notificationManagerCancel(Landroid/app/NotificationManager;I)V");
        if (NotificationsBridge.isNotificationsEnabled(b.b)) {
            targetInstance.cancel(id);
        }
    }
}
