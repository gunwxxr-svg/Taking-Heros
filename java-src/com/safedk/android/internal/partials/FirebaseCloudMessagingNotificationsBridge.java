package com.safedk.android.internal.partials;

import android.app.Notification;
import android.app.NotificationManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FirebaseCloudMessagingSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCloudMessagingNotificationsBridge {
    public static void notificationManagerNotify(NotificationManager targetInstance, String tag, int id, Notification notification) {
        Logger.d("FirebaseCloudMessagingNotifications|SafeDK: Partial-Notifications> Lcom/safedk/android/internal/partials/FirebaseCloudMessagingNotificationsBridge;->notificationManagerNotify(Landroid/app/NotificationManager;Ljava/lang/String;ILandroid/app/Notification;)V");
        if (NotificationsBridge.isNotificationsEnabled("com.google.firebase.messaging")) {
            targetInstance.notify(tag, id, notification);
        }
    }
}
