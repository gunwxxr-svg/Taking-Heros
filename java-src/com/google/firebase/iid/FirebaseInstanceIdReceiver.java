package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseInstanceIdReceiver extends WakefulBroadcastReceiver {
    private static boolean zzbf = false;

    @GuardedBy("FirebaseInstanceIdReceiver.class")
    private static zzh zzbg;

    @GuardedBy("FirebaseInstanceIdReceiver.class")
    private static zzh zzbh;

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Parcelable safedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
        return p0 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p0.getParcelableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_bba28ad09a246b614504e98ddd36ce12(Intent p0, String p1, byte[] p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void safedk_Intent_removeCategory_e4136361abc57d98ca0d6bb0b452e634(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->removeCategory(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.removeCategory(p1);
    }

    public static void safedk_Intent_removeExtra_1ef9d44df15f1199abdfa1a2c7c32805(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.removeExtra(p1);
    }

    public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Parcelable parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a = safedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a(intent, "wrapped_intent");
        Intent intent2 = parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a instanceof Intent ? (Intent) parcelableSafedk_Intent_getParcelableExtra_a5986cd1be8a2479c8a12a1389f6767a : null;
        if (intent2 != null) {
            zza(context, intent2, safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent));
        } else {
            zza(context, intent, safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent));
        }
    }

    private final void zza(Context context, Intent intent, String str) {
        String str2;
        safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intent, null);
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, context.getPackageName());
        if (Build.VERSION.SDK_INT <= 18) {
            safedk_Intent_removeCategory_e4136361abc57d98ca0d6bb0b452e634(intent, context.getPackageName());
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "gcm.rawData64");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null) {
            safedk_Intent_putExtra_bba28ad09a246b614504e98ddd36ce12(intent, "rawData", Base64.decode(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412, 0));
            safedk_Intent_removeExtra_1ef9d44df15f1199abdfa1a2c7c32805(intent, "gcm.rawData64");
        }
        if ("google.com/iid".equals(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "from")) || "com.google.firebase.INSTANCE_ID_EVENT".equals(str)) {
            str2 = "com.google.firebase.INSTANCE_ID_EVENT";
        } else if ("com.google.android.c2dm.intent.RECEIVE".equals(str) || "com.google.firebase.MESSAGING_EVENT".equals(str)) {
            str2 = "com.google.firebase.MESSAGING_EVENT";
        } else {
            Log.d("FirebaseInstanceId", "Unexpected intent");
            str2 = null;
        }
        int iZza = -1;
        if (str2 != null) {
            iZza = zza(this, context, str2, intent);
        }
        if (isOrderedBroadcast()) {
            setResultCode(iZza);
        }
    }

    public static int zza(BroadcastReceiver broadcastReceiver, Context context, String str, Intent intent) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Starting service: ".concat(strValueOf) : new String("Starting service: "));
        }
        if (PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26) {
            if (broadcastReceiver.isOrderedBroadcast()) {
                broadcastReceiver.setResultCode(-1);
            }
            zza(context, str).zza(intent, broadcastReceiver.goAsync());
            return -1;
        }
        return zzav.zzai().zzb(context, str, intent);
    }

    private static synchronized zzh zza(Context context, String str) {
        zzh zzhVar;
        if ("com.google.firebase.MESSAGING_EVENT".equals(str)) {
            if (zzbh == null) {
                zzbh = new zzh(context, str);
            }
            zzhVar = zzbh;
        } else {
            if (zzbg == null) {
                zzbg = new zzh(context, str);
            }
            zzhVar = zzbg;
        }
        return zzhVar;
    }
}
