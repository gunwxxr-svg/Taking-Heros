package com.google.android.gms.gcm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GcmReceiver extends WakefulBroadcastReceiver {
    private static boolean zzq;
    private static com.google.android.gms.iid.zzk zzr;
    private static com.google.android.gms.iid.zzk zzs;

    static {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmReceiver;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmReceiver;-><clinit>()V");
        safedk_GcmReceiver_clinit_91dd9c7f9fcc72e9f0a454b51374d2ee();
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmReceiver;-><clinit>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GcmReceiver() {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmReceiver;-><init>()V");
    }

    private GcmReceiver(StartTimeStats p1) {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.gcm|Lcom/google/android/gms/gcm/GcmReceiver;-><init>()V")) {
        }
    }

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    static void safedk_GcmReceiver_clinit_91dd9c7f9fcc72e9f0a454b51374d2ee() {
        zzq = false;
    }

    private final synchronized com.google.android.gms.iid.zzk zzd(Context context, String str) {
        com.google.android.gms.iid.zzk zzkVar;
        if ("com.google.android.c2dm.intent.RECEIVE".equals(str)) {
            if (zzs == null) {
                zzs = new com.google.android.gms.iid.zzk(context, str);
            }
            zzkVar = zzs;
        } else {
            if (zzr == null) {
                zzr = new com.google.android.gms.iid.zzk(context, str);
            }
            zzkVar = zzr;
        }
        return zzkVar;
    }

    private final void zzd(Context context, Intent intent) {
        ComponentName componentNameSafedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902;
        if (isOrderedBroadcast()) {
            setResultCode(500);
        }
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
        if (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) {
            Log.e("GcmReceiver", "Failed to resolve target intent service, skipping classname enforcement");
        } else {
            ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
            if (!context.getPackageName().equals(serviceInfo.packageName) || serviceInfo.name == null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                Log.e("GcmReceiver", new StringBuilder(String.valueOf(str).length() + 94 + String.valueOf(str2).length()).append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ").append(str).append("/").append(str2).toString());
            } else {
                String strConcat = serviceInfo.name;
                if (strConcat.startsWith(".")) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    String strValueOf2 = String.valueOf(strConcat);
                    strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                }
                if (Log.isLoggable("GcmReceiver", 3)) {
                    String strValueOf3 = String.valueOf(strConcat);
                    Log.d("GcmReceiver", strValueOf3.length() != 0 ? "Restricting intent to a specific service: ".concat(strValueOf3) : new String("Restricting intent to a specific service: "));
                }
                intent.setClassName(context.getPackageName(), strConcat);
            }
        }
        try {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                componentNameSafedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902 = startWakefulService(context, intent);
            } else {
                componentNameSafedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902 = safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent);
                Log.d("GcmReceiver", "Missing wake lock permission, service start may be delayed");
            }
            if (componentNameSafedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902 != null) {
                if (isOrderedBroadcast()) {
                    setResultCode(-1);
                }
            } else {
                Log.e("GcmReceiver", "Error while delivering the message: ServiceIntent not found.");
                if (isOrderedBroadcast()) {
                    setResultCode(404);
                }
            }
        } catch (SecurityException e) {
            Log.e("GcmReceiver", "Error while delivering the message to the serviceIntent", e);
            if (isOrderedBroadcast()) {
                setResultCode(401);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.gcm")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/GcmReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_GcmReceiver_onReceive_915d6fac425b58103d782d4e3ee35040(context, intent);
            startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    public void safedk_GcmReceiver_onReceive_915d6fac425b58103d782d4e3ee35040(Context p0, Intent p1) {
        boolean z = false;
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "received new intent");
        }
        p1.setComponent(null);
        p1.setPackage(p0.getPackageName());
        if (Build.VERSION.SDK_INT <= 18) {
            p1.removeCategory(p0.getPackageName());
        }
        if ("google.com/iid".equals(p1.getStringExtra("from"))) {
            p1.setAction("com.google.android.gms.iid.InstanceID");
        }
        String stringExtra = p1.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            p1.putExtra("rawData", Base64.decode(stringExtra, 0));
            p1.removeExtra("gcm.rawData64");
        }
        if (PlatformVersion.isAtLeastO() && p0.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        }
        if (z) {
            if (isOrderedBroadcast()) {
                setResultCode(-1);
            }
            zzd(p0, p1.getAction()).zzd(p1, goAsync());
            return;
        }
        if ("com.google.android.c2dm.intent.RECEIVE".equals(p1.getAction())) {
            zzd(p0, p1);
        } else {
            zzd(p0, p1);
        }
        if (isOrderedBroadcast() && getResultCode() == 0) {
            setResultCode(-1);
        }
    }
}
