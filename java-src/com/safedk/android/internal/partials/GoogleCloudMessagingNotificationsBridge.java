package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: GoogleCloudMessagingSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleCloudMessagingNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, String tag, int id, Notification notification) {
        Logger.d("GoogleCloudMessagingNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/GoogleCloudMessagingNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;Ljava/lang/String;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.google.android.gms.gcm")) {
            targetInstance.notify(tag, id, notification);
        }
    }
}
