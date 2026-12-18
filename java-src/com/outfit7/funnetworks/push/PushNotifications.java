package com.outfit7.funnetworks.push;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.ui.YesNoDialogCallback;
import com.outfit7.funnetworks.ui.dialog.O7AlertDialogView;
import com.outfit7.funnetworks.ui.dialog.O7PushDialog;
import com.outfit7.funnetworks.ui.dialog.O7PushDialogView;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public class PushNotifications {
    private static final int ASK_AGAIN_AFTER_N_STARTS = 3;
    private static final long GCM_REREGISTER_INTERVAL_MILLIS = 604800000;
    private static boolean askingAgain = false;
    private final Activity activity;
    private int rewardIconRID = -1;
    private int rewardAmount = 0;

    public PushNotifications(Activity activity) {
        this.activity = activity;
    }

    private boolean willAskForPushNotificationSubscription(boolean askAgain) {
        SharedPreferences settings = this.activity.getSharedPreferences(this.activity.getPackageName() + "_preferences", 0);
        boolean askedNotifications = this.activity.getSharedPreferences("prefs", 0).contains("askedNotifications");
        if (askAgain && askedNotifications) {
            SharedPreferences settings2 = this.activity.getSharedPreferences("prefs", 0);
            int askNotificationsAgain = settings2.getInt("askNotificationsAgain", 0);
            SharedPreferences.Editor editor2 = settings2.edit();
            if (askNotificationsAgain == 2) {
                askedNotifications = false;
                editor2.putBoolean("askedNotifications", false);
            }
            editor2.putInt("askNotificationsAgain", askNotificationsAgain + 1);
            editor2.apply();
        }
        if (Build.VERSION.SDK_INT >= 8) {
            return !(settings.contains("notifications") && (settings.getBoolean("notifications", false) || askedNotifications)) && this.activity.getSharedPreferences("prefs", 0).contains("pnp");
        }
        return false;
    }

    public void reRegister() {
        reRegister(this.activity, false);
    }

    public static void reRegister(Activity activity, boolean force) {
        SharedPreferences settings = activity.getSharedPreferences(activity.getPackageName() + "_preferences", 0);
        if (Build.VERSION.SDK_INT >= 8 && settings.getBoolean("notifications", false) && activity.getSharedPreferences("prefs", 0).contains("pnp")) {
            long now = System.currentTimeMillis();
            long notificationsRegistrationTs = activity.getSharedPreferences("prefs", 0).getLong("notificationsRegistrationTs", 0L);
            if (notificationsRegistrationTs <= 0) {
                updateNotificationRegistrationTs(activity);
            } else if (now - notificationsRegistrationTs < GCM_REREGISTER_INTERVAL_MILLIS && !force) {
                Logger.debug("PUSH", "7 days haven't passed YET");
            } else {
                updateNotificationRegistrationTs(activity);
                Logger.debug("PUSH", "7 days HAVE passed (or an app update occured) - re-registering GCM");
            }
        }
    }

    public void updateNotificationRegistrationTs() {
        updateNotificationRegistrationTs(this.activity);
    }

    public static void updateNotificationRegistrationTs(Activity activity) {
        if (!TextUtils.isEmpty(Util.getUID())) {
            PushHandler.register(activity);
            activity.getSharedPreferences("prefs", 0).edit().putLong("notificationsRegistrationTs", System.currentTimeMillis()).apply();
        } else {
            Logger.warning("PushHandler", "UID is null, not sending push subscribe request at the moment");
        }
    }

    public Dialog checkSubscribeToPushNotifications(YesNoDialogCallback callback) {
        return checkSubscribeToPushNotifications(callback, true);
    }

    public Dialog checkSubscribeToPushNotifications(boolean resume, YesNoDialogCallback callback) {
        return checkSubscribeToPushNotifications(resume, callback, true);
    }

    public Dialog checkSubscribeToPushNotifications(YesNoDialogCallback callback, boolean check) {
        return checkSubscribeToPushNotifications(true, callback, check);
    }

    public Dialog checkSubscribeToPushNotifications(boolean resume, YesNoDialogCallback callback, boolean check) {
        return checkSubscribeToPushNotifications(resume, callback, check, true);
    }

    public Dialog checkSubscribeToPushNotifications(boolean resume, YesNoDialogCallback callback, boolean check, boolean o7style) {
        SharedPreferences settings2 = this.activity.getSharedPreferences("prefs", 0);
        if (check) {
            if (!willAskForPushNotificationSubscription(resume ? false : true)) {
                return null;
            }
            if (settings2.contains("askNotificationsAgain")) {
                askingAgain = true;
            }
        }
        if (o7style) {
            return createO7Dialog(callback);
        }
        return createDialog(callback);
    }

    public static boolean isAskingAgain() {
        boolean askingAgain2 = askingAgain;
        askingAgain = false;
        return askingAgain2;
    }

    private Dialog createO7Dialog(final YesNoDialogCallback callback) {
        final SharedPreferences settings = this.activity.getSharedPreferences(this.activity.getPackageName() + "_preferences", 0);
        final SharedPreferences settings2 = this.activity.getSharedPreferences("prefs", 0);
        O7PushDialog pushDialog = new O7PushDialog(this.activity);
        O7PushDialogView pushDialogView = pushDialog.getPushDialogView();
        pushDialogView.setTitle(R.string.dialog_push_subscribe_title);
        pushDialogView.setMessage(R.string.dialog_push_subscribe_text);
        if (this.rewardAmount > 1 && this.rewardIconRID != -1) {
            pushDialogView.setPushRewardAmountAndIcon(this.rewardAmount, this.rewardIconRID);
        }
        pushDialogView.setOnNeutralButtonListener(new O7AlertDialogView.OnNeutralButtonListener() { // from class: com.outfit7.funnetworks.push.PushNotifications.1
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnNeutralButtonListener
            public void onNeutralButton(Dialog dialog) {
                PushHandler.register(PushNotifications.this.activity);
                settings.edit().putBoolean("notifications", true).apply();
                settings2.edit().putBoolean("askedNotifications", true).apply();
                if (callback != null) {
                    callback.onYes();
                }
                dialog.dismiss();
            }
        });
        pushDialogView.setOnCloseButtonListener(new O7AlertDialogView.OnCloseButtonListener() { // from class: com.outfit7.funnetworks.push.PushNotifications.2
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnCloseButtonListener
            public void onCloseButton(Dialog dialog) {
                PushHandler.unregister(PushNotifications.this.activity);
                settings.edit().putBoolean("notifications", false).apply();
                settings2.edit().putBoolean("askedNotifications", true).apply();
                if (callback != null) {
                    callback.onNo();
                }
                dialog.dismiss();
            }
        });
        pushDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.funnetworks.push.PushNotifications.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                PushHandler.unregister(PushNotifications.this.activity);
                settings.edit().putBoolean("notifications", false).apply();
                settings2.edit().putBoolean("askedNotifications", true).apply();
                if (callback != null) {
                    callback.onCancel();
                }
            }
        });
        pushDialog.init();
        return pushDialog;
    }

    private Dialog createDialog(final YesNoDialogCallback callback) {
        final SharedPreferences settings = this.activity.getSharedPreferences(this.activity.getPackageName() + "_preferences", 0);
        final SharedPreferences settings2 = this.activity.getSharedPreferences("prefs", 0);
        AlertDialog.Builder pushDialog = new AlertDialog.Builder(this.activity);
        pushDialog.setTitle(R.string.dialog_push_subscribe_title);
        pushDialog.setMessage(R.string.dialog_push_subscribe_text);
        pushDialog.setPositiveButton(this.activity.getString(R.string.ok), new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.push.PushNotifications.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                PushHandler.register(PushNotifications.this.activity);
                settings.edit().putBoolean("notifications", true).apply();
                settings2.edit().putBoolean("askedNotifications", true).apply();
                if (callback != null) {
                    callback.onYes();
                }
            }
        });
        pushDialog.setNegativeButton(this.activity.getString(R.string.dont_allow), new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.push.PushNotifications.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                PushHandler.unregister(PushNotifications.this.activity);
                settings.edit().putBoolean("notifications", false).apply();
                settings2.edit().putBoolean("askedNotifications", true).apply();
                if (callback != null) {
                    callback.onNo();
                }
            }
        });
        pushDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.funnetworks.push.PushNotifications.6
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                PushHandler.unregister(PushNotifications.this.activity);
                settings.edit().putBoolean("notifications", false).apply();
                settings2.edit().putBoolean("askedNotifications", true).apply();
                if (callback != null) {
                    callback.onCancel();
                }
            }
        });
        return pushDialog.create();
    }

    public int getRewardIconRID() {
        return this.rewardIconRID;
    }

    public void setRewardIconRID(int rewardIconRID) {
        this.rewardIconRID = rewardIconRID;
    }

    public int getRewardAmount() {
        return this.rewardAmount;
    }

    public void setRewardAmount(int rewardAmount) {
        this.rewardAmount = rewardAmount;
    }

    public void countAppStarts() {
        SharedPreferences prefs = this.activity.getSharedPreferences("PushNotifications", 0);
        int showPushOnNextAppStart = prefs.getInt("numStarts", 0);
        if (showPushOnNextAppStart < 4) {
            prefs.edit().putInt("numStarts", showPushOnNextAppStart + 1).apply();
        }
    }

    public boolean isSecondAppStart() {
        return this.activity.getSharedPreferences("PushNotifications", 0).getInt("numStarts", 0) >= 3;
    }

    public boolean isFourthAppStart() {
        return this.activity.getSharedPreferences("PushNotifications", 0).getInt("numStarts", 0) >= 4;
    }
}
