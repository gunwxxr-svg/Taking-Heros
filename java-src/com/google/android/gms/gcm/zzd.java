package com.google.android.gms.gcm;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.safedk.android.internal.partials.GoogleCloudMessagingNotificationsBridge;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
final class zzd {
    static zzd zzj;
    private final Context zzk;
    private String zzl;
    private final AtomicInteger zzm = new AtomicInteger((int) SystemClock.elapsedRealtime());

    private zzd(Context context) {
        this.zzk = context.getApplicationContext();
    }

    static synchronized zzd zzd(Context context) {
        if (zzj == null) {
            zzj = new zzd(context);
        }
        return zzj;
    }

    static String zzd(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    private final Bundle zze() {
        ApplicationInfo applicationInfo = null;
        try {
            applicationInfo = this.zzk.getPackageManager().getApplicationInfo(this.zzk.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
        }
        return (applicationInfo == null || applicationInfo.metaData == null) ? Bundle.EMPTY : applicationInfo.metaData;
    }

    private final String zze(Bundle bundle, String str) {
        String strZzd = zzd(bundle, str);
        if (!TextUtils.isEmpty(strZzd)) {
            return strZzd;
        }
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("_loc_key");
        String strZzd2 = zzd(bundle, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        if (TextUtils.isEmpty(strZzd2)) {
            return null;
        }
        Resources resources = this.zzk.getResources();
        int identifier = resources.getIdentifier(strZzd2, SchemaSymbols.ATTVAL_STRING, this.zzk.getPackageName());
        if (identifier == 0) {
            String strValueOf3 = String.valueOf(str);
            String strValueOf4 = String.valueOf("_loc_key");
            String strSubstring = (strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)).substring(6);
            Log.w("GcmNotification", new StringBuilder(String.valueOf(strSubstring).length() + 49 + String.valueOf(strZzd2).length()).append(strSubstring).append(" resource not found: ").append(strZzd2).append(" Default value will be used.").toString());
            return null;
        }
        String strValueOf5 = String.valueOf(str);
        String strValueOf6 = String.valueOf("_loc_args");
        String strZzd3 = zzd(bundle, strValueOf6.length() != 0 ? strValueOf5.concat(strValueOf6) : new String(strValueOf5));
        if (TextUtils.isEmpty(strZzd3)) {
            return resources.getString(identifier);
        }
        try {
            JSONArray jSONArray = new JSONArray(strZzd3);
            Object[] objArr = new String[jSONArray.length()];
            for (int i = 0; i < objArr.length; i++) {
                objArr[i] = jSONArray.opt(i);
            }
            return resources.getString(identifier, objArr);
        } catch (MissingFormatArgumentException e) {
            Log.w("GcmNotification", new StringBuilder(String.valueOf(strZzd2).length() + 58 + String.valueOf(strZzd3).length()).append("Missing format argument for ").append(strZzd2).append(": ").append(strZzd3).append(" Default value will be used.").toString(), e);
            return null;
        } catch (JSONException e2) {
            String strValueOf7 = String.valueOf(str);
            String strValueOf8 = String.valueOf("_loc_args");
            String strSubstring2 = (strValueOf8.length() != 0 ? strValueOf7.concat(strValueOf8) : new String(strValueOf7)).substring(6);
            Log.w("GcmNotification", new StringBuilder(String.valueOf(strSubstring2).length() + 41 + String.valueOf(strZzd3).length()).append("Malformed ").append(strSubstring2).append(": ").append(strZzd3).append("  Default value will be used.").toString());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:102:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:68:0x0201  */
    /* JADX WARN: Code duplicated, block: B:80:0x0275  */
    /* JADX WARN: Code duplicated, block: B:81:0x0279  */
    /* JADX WARN: Code duplicated, block: B:83:0x028d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0295  */
    /* JADX WARN: Code duplicated, block: B:86:0x0299  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:94:0x02df  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e8  */
    final boolean zze(Bundle bundle) {
        int i;
        int i2;
        Uri defaultUri;
        Intent intent;
        PendingIntent activity;
        NotificationCompat.Builder smallIcon;
        Notification notificationBuild;
        String strZzd;
        String str = null;
        String strZze = zze(bundle, "gcm.n.title");
        CharSequence charSequenceLoadLabel = TextUtils.isEmpty(strZze) ? this.zzk.getApplicationInfo().loadLabel(this.zzk.getPackageManager()) : strZze;
        String strZze2 = zze(bundle, "gcm.n.body");
        String strZzd2 = zzd(bundle, "gcm.n.icon");
        if (TextUtils.isEmpty(strZzd2)) {
            i = this.zzk.getApplicationInfo().icon;
            if (i == 0) {
                i = android.R.drawable.sym_def_app_icon;
            }
            i2 = i;
        } else {
            Resources resources = this.zzk.getResources();
            int identifier = resources.getIdentifier(strZzd2, "drawable", this.zzk.getPackageName());
            if (identifier != 0) {
                i2 = identifier;
            } else {
                int identifier2 = resources.getIdentifier(strZzd2, "mipmap", this.zzk.getPackageName());
                if (identifier2 != 0) {
                    i2 = identifier2;
                } else {
                    Log.w("GcmNotification", new StringBuilder(String.valueOf(strZzd2).length() + 57).append("Icon resource ").append(strZzd2).append(" not found. Notification will use app icon.").toString());
                    i = this.zzk.getApplicationInfo().icon;
                    if (i == 0) {
                        i = android.R.drawable.sym_def_app_icon;
                    }
                    i2 = i;
                }
            }
        }
        String strZzd3 = zzd(bundle, "gcm.n.color");
        String strZzd4 = zzd(bundle, "gcm.n.sound2");
        if (TextUtils.isEmpty(strZzd4)) {
            defaultUri = null;
        } else if ("default".equals(strZzd4) || this.zzk.getResources().getIdentifier(strZzd4, "raw", this.zzk.getPackageName()) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            String packageName = this.zzk.getPackageName();
            defaultUri = Uri.parse(new StringBuilder(String.valueOf(packageName).length() + 24 + String.valueOf(strZzd4).length()).append("android.resource://").append(packageName).append("/raw/").append(strZzd4).toString());
        }
        String strZzd5 = zzd(bundle, "gcm.n.click_action");
        if (TextUtils.isEmpty(strZzd5)) {
            Intent launchIntentForPackage = this.zzk.getPackageManager().getLaunchIntentForPackage(this.zzk.getPackageName());
            if (launchIntentForPackage == null) {
                Log.w("GcmNotification", "No activity found to launch app");
                activity = null;
            } else {
                intent = launchIntentForPackage;
            }
            if (PlatformVersion.isAtLeastO() || this.zzk.getApplicationInfo().targetSdkVersion < 26) {
                smallIcon = new NotificationCompat.Builder(this.zzk).setAutoCancel(true).setSmallIcon(i2);
                if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                    smallIcon.setContentTitle(charSequenceLoadLabel);
                }
                if (!TextUtils.isEmpty(strZze2)) {
                    smallIcon.setContentText(strZze2);
                }
                if (!TextUtils.isEmpty(strZzd3)) {
                    smallIcon.setColor(Color.parseColor(strZzd3));
                }
                if (defaultUri != null) {
                    smallIcon.setSound(defaultUri);
                }
                if (activity != null) {
                    smallIcon.setContentIntent(activity);
                }
                notificationBuild = smallIcon.build();
            } else {
                String strZzd6 = zzd(bundle, "gcm.n.android_channel_id");
                if (PlatformVersion.isAtLeastO()) {
                    NotificationManager notificationManager = (NotificationManager) this.zzk.getSystemService(NotificationManager.class);
                    if (TextUtils.isEmpty(strZzd6)) {
                        if (this.zzl != null) {
                            str = this.zzl;
                        } else {
                            this.zzl = zze().getString("com.google.android.gms.gcm.default_notification_channel_id");
                            if (!TextUtils.isEmpty(this.zzl)) {
                                Log.w("GcmNotification", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                            } else if (notificationManager.getNotificationChannel(this.zzl) != null) {
                                str = this.zzl;
                            } else {
                                Log.w("GcmNotification", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                            }
                            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", this.zzk.getString(R.string.gcm_fallback_notification_channel_label), 3));
                            }
                            this.zzl = "fcm_fallback_notification_channel";
                            str = this.zzl;
                        }
                    } else if (notificationManager.getNotificationChannel(strZzd6) != null) {
                        str = strZzd6;
                    } else {
                        Log.w("GcmNotification", new StringBuilder(String.valueOf(strZzd6).length() + 122).append("Notification Channel requested (").append(strZzd6).append(") has not been created by the app. Manifest configuration, or default, value will be used.").toString());
                        if (this.zzl != null) {
                            str = this.zzl;
                        } else {
                            this.zzl = zze().getString("com.google.android.gms.gcm.default_notification_channel_id");
                            if (!TextUtils.isEmpty(this.zzl)) {
                                Log.w("GcmNotification", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                            } else if (notificationManager.getNotificationChannel(this.zzl) != null) {
                                str = this.zzl;
                            } else {
                                Log.w("GcmNotification", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                            }
                            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", this.zzk.getString(R.string.gcm_fallback_notification_channel_label), 3));
                            }
                            this.zzl = "fcm_fallback_notification_channel";
                            str = this.zzl;
                        }
                    }
                }
                Notification.Builder smallIcon2 = new Notification.Builder(this.zzk).setAutoCancel(true).setSmallIcon(i2);
                if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                    smallIcon2.setContentTitle(charSequenceLoadLabel);
                }
                if (!TextUtils.isEmpty(strZze2)) {
                    smallIcon2.setContentText(strZze2);
                    smallIcon2.setStyle(new Notification.BigTextStyle().bigText(strZze2));
                }
                if (!TextUtils.isEmpty(strZzd3)) {
                    smallIcon2.setColor(Color.parseColor(strZzd3));
                }
                if (defaultUri != null) {
                    smallIcon2.setSound(defaultUri);
                }
                if (activity != null) {
                    smallIcon2.setContentIntent(activity);
                }
                if (str != null) {
                    smallIcon2.setChannelId(str);
                }
                notificationBuild = smallIcon2.build();
            }
            strZzd = zzd(bundle, "gcm.n.tag");
            if (Log.isLoggable("GcmNotification", 3)) {
                Log.d("GcmNotification", "Showing notification");
            }
            NotificationManager notificationManager2 = (NotificationManager) this.zzk.getSystemService("notification");
            if (TextUtils.isEmpty(strZzd)) {
                strZzd = new StringBuilder(37).append("GCM-Notification:").append(SystemClock.uptimeMillis()).toString();
            }
            GoogleCloudMessagingNotificationsBridge.notificationManagerNotify(notificationManager2, strZzd, 0, notificationBuild);
            return true;
        }
        Intent intent2 = new Intent(strZzd5);
        intent2.setPackage(this.zzk.getPackageName());
        intent2.setFlags(268435456);
        intent = intent2;
        Bundle bundle2 = new Bundle(bundle);
        GcmListenerService.zzd(bundle2);
        intent.putExtras(bundle2);
        for (String str2 : bundle2.keySet()) {
            if (str2.startsWith("gcm.n.") || str2.startsWith("gcm.notification.")) {
                intent.removeExtra(str2);
            }
        }
        activity = PendingIntent.getActivity(this.zzk, this.zzm.getAndIncrement(), intent, 1073741824);
        if (PlatformVersion.isAtLeastO()) {
            smallIcon = new NotificationCompat.Builder(this.zzk).setAutoCancel(true).setSmallIcon(i2);
            if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                smallIcon.setContentTitle(charSequenceLoadLabel);
            }
            if (!TextUtils.isEmpty(strZze2)) {
                smallIcon.setContentText(strZze2);
            }
            if (!TextUtils.isEmpty(strZzd3)) {
                smallIcon.setColor(Color.parseColor(strZzd3));
            }
            if (defaultUri != null) {
                smallIcon.setSound(defaultUri);
            }
            if (activity != null) {
                smallIcon.setContentIntent(activity);
            }
            notificationBuild = smallIcon.build();
        } else {
            smallIcon = new NotificationCompat.Builder(this.zzk).setAutoCancel(true).setSmallIcon(i2);
            if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                smallIcon.setContentTitle(charSequenceLoadLabel);
            }
            if (!TextUtils.isEmpty(strZze2)) {
                smallIcon.setContentText(strZze2);
            }
            if (!TextUtils.isEmpty(strZzd3)) {
                smallIcon.setColor(Color.parseColor(strZzd3));
            }
            if (defaultUri != null) {
                smallIcon.setSound(defaultUri);
            }
            if (activity != null) {
                smallIcon.setContentIntent(activity);
            }
            notificationBuild = smallIcon.build();
        }
        strZzd = zzd(bundle, "gcm.n.tag");
        if (Log.isLoggable("GcmNotification", 3)) {
            Log.d("GcmNotification", "Showing notification");
        }
        NotificationManager notificationManager3 = (NotificationManager) this.zzk.getSystemService("notification");
        if (TextUtils.isEmpty(strZzd)) {
            strZzd = new StringBuilder(37).append("GCM-Notification:").append(SystemClock.uptimeMillis()).toString();
        }
        GoogleCloudMessagingNotificationsBridge.notificationManagerNotify(notificationManager3, strZzd, 0, notificationBuild);
        return true;
    }
}
