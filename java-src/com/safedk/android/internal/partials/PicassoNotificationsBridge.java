package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: PicassoSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class PicassoNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, int id, Notification notification) {
        Logger.d("PicassoNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/PicassoNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.squareup.picasso")) {
            targetInstance.notify(id, notification);
        }
    }
}
