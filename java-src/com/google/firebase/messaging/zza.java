package com.google.firebase.messaging;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.KeyguardManager;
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
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.iid.zzav;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FirebaseCloudMessagingNotificationsBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
final class zza {
    private static final AtomicInteger zzdn = null;
    private Bundle zzdo;
    private final Context zzx;

    static {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/zza;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/google/firebase/messaging/zza;-><clinit>()V");
            safedk_zza_clinit_67289ba628bcc0c66488f4171db20186();
            startTimeStats.stopMeasure("Lcom/google/firebase/messaging/zza;-><clinit>()V");
        }
    }

    public zza(Context context) {
        this.zzx = context.getApplicationContext();
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(Intent p0, Bundle p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
    }

    public static void safedk_Intent_removeExtra_1ef9d44df15f1199abdfa1a2c7c32805(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.removeExtra(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    static boolean zzf(Bundle bundle) {
        return "1".equals(zza(bundle, "gcm.n.e")) || zza(bundle, "gcm.n.icon") != null;
    }

    static String zza(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return bundle.getString(str.replace("gcm.n.", "gcm.notification."));
        }
        return string;
    }

    static String zzb(Bundle bundle, String str) {
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("_loc_key");
        return zza(bundle, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Object[] zzc(Bundle bundle, String str) {
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("_loc_args");
        String strZza = zza(bundle, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        if (TextUtils.isEmpty(strZza)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(strZza);
            String[] strArr = new String[jSONArray.length()];
            for (int i = 0; i < strArr.length; i++) {
                strArr[i] = jSONArray.opt(i);
            }
            return strArr;
        } catch (JSONException e) {
            String strValueOf3 = String.valueOf(str);
            String strValueOf4 = String.valueOf("_loc_args");
            String strSubstring = (strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)).substring(6);
            Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strSubstring).length() + 41 + String.valueOf(strZza).length()).append("Malformed ").append(strSubstring).append(": ").append(strZza).append("  Default value will be used.").toString());
            return null;
        }
    }

    @Nullable
    static Uri zzg(@NonNull Bundle bundle) {
        String strZza = zza(bundle, "gcm.n.link_android");
        if (TextUtils.isEmpty(strZza)) {
            strZza = zza(bundle, "gcm.n.link");
        }
        if (TextUtils.isEmpty(strZza)) {
            return null;
        }
        return Uri.parse(strZza);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0378  */
    /* JADX WARN: Code duplicated, block: B:125:0x037e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0381  */
    /* JADX WARN: Code duplicated, block: B:129:0x0390  */
    /* JADX WARN: Code duplicated, block: B:131:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060 A[EDGE_INSN: B:24:0x0060->B:21:0x005a BREAK  A[LOOP:0: B:14:0x0043->B:136:?]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0221  */
    /* JADX WARN: Code duplicated, block: B:90:0x0231  */
    final boolean zzh(Bundle bundle) {
        boolean z;
        int i;
        int i2;
        Uri defaultUri;
        Intent intent;
        PendingIntent activity;
        boolean zEquals;
        PendingIntent pendingIntentZza;
        String str;
        String string;
        if ("1".equals(zza(bundle, "gcm.n.noui"))) {
            return true;
        }
        if (!((KeyguardManager) this.zzx.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (!PlatformVersion.isAtLeastLollipop()) {
                SystemClock.sleep(10L);
            }
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.zzx.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == iMyPid) {
                            if (next.importance != 100) {
                                z = false;
                                break;
                            }
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            return false;
        }
        String strZzd = zzd(bundle, "gcm.n.title");
        CharSequence charSequenceLoadLabel = TextUtils.isEmpty(strZzd) ? this.zzx.getApplicationInfo().loadLabel(this.zzx.getPackageManager()) : strZzd;
        String strZzd2 = zzd(bundle, "gcm.n.body");
        String strZza = zza(bundle, "gcm.n.icon");
        if (!TextUtils.isEmpty(strZza)) {
            Resources resources = this.zzx.getResources();
            int identifier = resources.getIdentifier(strZza, "drawable", this.zzx.getPackageName());
            if (identifier == 0 || !zzb(identifier)) {
                int identifier2 = resources.getIdentifier(strZza, "mipmap", this.zzx.getPackageName());
                if (identifier2 == 0 || !zzb(identifier2)) {
                    Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strZza).length() + 61).append("Icon resource ").append(strZza).append(" not found. Notification will use default icon.").toString());
                    i = zzas().getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i != 0) {
                        i = this.zzx.getApplicationInfo().icon;
                    } else {
                        i = this.zzx.getApplicationInfo().icon;
                    }
                    if (i != 0) {
                        i = android.R.drawable.sym_def_app_icon;
                    } else {
                        i = android.R.drawable.sym_def_app_icon;
                    }
                    i2 = i;
                } else {
                    i2 = identifier2;
                }
            } else {
                i2 = identifier;
            }
        } else {
            i = zzas().getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i != 0 || !zzb(i)) {
                i = this.zzx.getApplicationInfo().icon;
            }
            if (i != 0 || !zzb(i)) {
                i = android.R.drawable.sym_def_app_icon;
            }
            i2 = i;
        }
        Integer numZzl = zzl(zza(bundle, "gcm.n.color"));
        String strZzi = zzi(bundle);
        if (TextUtils.isEmpty(strZzi)) {
            defaultUri = null;
        } else if (!"default".equals(strZzi) && this.zzx.getResources().getIdentifier(strZzi, "raw", this.zzx.getPackageName()) != 0) {
            String packageName = this.zzx.getPackageName();
            defaultUri = Uri.parse(new StringBuilder(String.valueOf(packageName).length() + 24 + String.valueOf(strZzi).length()).append("android.resource://").append(packageName).append("/raw/").append(strZzi).toString());
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
        }
        String strZza2 = zza(bundle, "gcm.n.click_action");
        if (!TextUtils.isEmpty(strZza2)) {
            Intent intent2 = new Intent(strZza2);
            safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent2, this.zzx.getPackageName());
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent2, 268435456);
            intent = intent2;
        } else {
            Uri uriZzg = zzg(bundle);
            if (uriZzg != null) {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent3, this.zzx.getPackageName());
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, uriZzg);
                intent = intent3;
            } else {
                Intent launchIntentForPackage = this.zzx.getPackageManager().getLaunchIntentForPackage(this.zzx.getPackageName());
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
                intent = launchIntentForPackage;
            }
        }
        if (intent == null) {
            activity = null;
        } else {
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 67108864);
            Bundle bundle2 = new Bundle(bundle);
            FirebaseMessagingService.zzj(bundle2);
            safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(intent, bundle2);
            for (String str2 : bundle2.keySet()) {
                if (str2.startsWith("gcm.n.") || str2.startsWith("gcm.notification.")) {
                    safedk_Intent_removeExtra_1ef9d44df15f1199abdfa1a2c7c32805(intent, str2);
                }
            }
            activity = PendingIntent.getActivity(this.zzx, zzdn.incrementAndGet(), intent, 1073741824);
        }
        if (bundle == null) {
            zEquals = false;
        } else {
            zEquals = "1".equals(bundle.getString("google.c.a.e"));
        }
        if (!zEquals) {
            pendingIntentZza = null;
        } else {
            Intent intent4 = new Intent("com.google.firebase.messaging.NOTIFICATION_OPEN");
            zza(intent4, bundle);
            safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent4, "pending_intent", activity);
            activity = zzav.zza(this.zzx, zzdn.incrementAndGet(), intent4, 1073741824);
            Intent intent5 = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS");
            zza(intent5, bundle);
            pendingIntentZza = zzav.zza(this.zzx, zzdn.incrementAndGet(), intent5, 1073741824);
        }
        String strZza3 = zza(bundle, "gcm.n.android_channel_id");
        if (!PlatformVersion.isAtLeastO() || this.zzx.getApplicationInfo().targetSdkVersion < 26) {
            str = null;
        } else {
            NotificationManager notificationManager = (NotificationManager) this.zzx.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(strZza3)) {
                if (notificationManager.getNotificationChannel(strZza3) != null) {
                    str = strZza3;
                } else {
                    Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strZza3).length() + 122).append("Notification Channel requested (").append(strZza3).append(") has not been created by the app. Manifest configuration, or default, value will be used.").toString());
                    string = zzas().getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(string)) {
                        if (notificationManager.getNotificationChannel(string) != null) {
                            str = string;
                        } else {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                        }
                    } else {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    }
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", this.zzx.getString(R.string.fcm_fallback_notification_channel_label), 3));
                    }
                    str = "fcm_fallback_notification_channel";
                }
            } else {
                string = zzas().getString("com.google.firebase.messaging.default_notification_channel_id");
                if (!TextUtils.isEmpty(string)) {
                    if (notificationManager.getNotificationChannel(string) != null) {
                        str = string;
                    } else {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                } else {
                    Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                }
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", this.zzx.getString(R.string.fcm_fallback_notification_channel_label), 3));
                }
                str = "fcm_fallback_notification_channel";
            }
        }
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.zzx).setAutoCancel(true).setSmallIcon(i2);
        if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
            smallIcon.setContentTitle(charSequenceLoadLabel);
        }
        if (!TextUtils.isEmpty(strZzd2)) {
            smallIcon.setContentText(strZzd2);
            smallIcon.setStyle(new NotificationCompat.BigTextStyle().bigText(strZzd2));
        }
        if (numZzl != null) {
            smallIcon.setColor(numZzl.intValue());
        }
        if (defaultUri != null) {
            smallIcon.setSound(defaultUri);
        }
        if (activity != null) {
            smallIcon.setContentIntent(activity);
        }
        if (pendingIntentZza != null) {
            smallIcon.setDeleteIntent(pendingIntentZza);
        }
        if (str != null) {
            smallIcon.setChannelId(str);
        }
        Notification notificationBuild = smallIcon.build();
        String strZza4 = zza(bundle, "gcm.n.tag");
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        NotificationManager notificationManager2 = (NotificationManager) this.zzx.getSystemService("notification");
        if (TextUtils.isEmpty(strZza4)) {
            strZza4 = new StringBuilder(37).append("FCM-Notification:").append(SystemClock.uptimeMillis()).toString();
        }
        FirebaseCloudMessagingNotificationsBridge.notificationManagerNotify(notificationManager2, strZza4, 0, notificationBuild);
        return true;
    }

    private final String zzd(Bundle bundle, String str) {
        String strZza = zza(bundle, str);
        if (TextUtils.isEmpty(strZza)) {
            String strZzb = zzb(bundle, str);
            if (TextUtils.isEmpty(strZzb)) {
                return null;
            }
            Resources resources = this.zzx.getResources();
            int identifier = resources.getIdentifier(strZzb, SchemaSymbols.ATTVAL_STRING, this.zzx.getPackageName());
            if (identifier == 0) {
                String strValueOf = String.valueOf(str);
                String strValueOf2 = String.valueOf("_loc_key");
                String strSubstring = (strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)).substring(6);
                Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strSubstring).length() + 49 + String.valueOf(strZzb).length()).append(strSubstring).append(" resource not found: ").append(strZzb).append(" Default value will be used.").toString());
                return null;
            }
            Object[] objArrZzc = zzc(bundle, str);
            if (objArrZzc == null) {
                return resources.getString(identifier);
            }
            try {
                return resources.getString(identifier, objArrZzc);
            } catch (MissingFormatArgumentException e) {
                String string = Arrays.toString(objArrZzc);
                Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strZzb).length() + 58 + String.valueOf(string).length()).append("Missing format argument for ").append(strZzb).append(": ").append(string).append(" Default value will be used.").toString(), e);
                return null;
            }
        }
        return strZza;
    }

    @TargetApi(26)
    private final boolean zzb(int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(this.zzx.getResources().getDrawable(i, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", new StringBuilder(77).append("Adaptive icons cannot be used in notifications. Ignoring icon id: ").append(i).toString());
            return false;
        } catch (Resources.NotFoundException e) {
            return false;
        }
    }

    private final Integer zzl(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException e) {
                Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(str).length() + 54).append("Color ").append(str).append(" not valid. Notification will use default color.").toString());
            }
        }
        int i = zzas().getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i == 0) {
            return null;
        }
        try {
            return Integer.valueOf(ContextCompat.getColor(this.zzx, i));
        } catch (Resources.NotFoundException e2) {
            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    static String zzi(Bundle bundle) {
        String strZza = zza(bundle, "gcm.n.sound2");
        if (TextUtils.isEmpty(strZza)) {
            return zza(bundle, "gcm.n.sound");
        }
        return strZza;
    }

    private static void zza(Intent intent, Bundle bundle) {
        for (String str : bundle.keySet()) {
            if (str.startsWith("google.c.a.") || str.equals("from")) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, str, bundle.getString(str));
            }
        }
    }

    private final Bundle zzas() {
        if (this.zzdo != null) {
            return this.zzdo;
        }
        ApplicationInfo applicationInfo = null;
        try {
            applicationInfo = this.zzx.getPackageManager().getApplicationInfo(this.zzx.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
        }
        if (applicationInfo != null && applicationInfo.metaData != null) {
            this.zzdo = applicationInfo.metaData;
            return this.zzdo;
        }
        return Bundle.EMPTY;
    }

    static void safedk_zza_clinit_67289ba628bcc0c66488f4171db20186() {
        zzdn = new AtomicInteger((int) SystemClock.elapsedRealtime());
    }
}
