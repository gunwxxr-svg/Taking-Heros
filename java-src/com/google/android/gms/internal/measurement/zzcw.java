package com.google.android.gms.internal.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.stats.WakeLock;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcw {
    static Object lock = new Object();
    static WakeLock zzabx;
    private static Boolean zzre;

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static boolean zza(Context context) {
        Preconditions.checkNotNull(context);
        if (zzre != null) {
            return zzre.booleanValue();
        }
        boolean zZza = zzdg.zza(context, "com.google.android.gms.analytics.AnalyticsReceiver", false);
        zzre = Boolean.valueOf(zZza);
        return zZza;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public static void onReceive(Context context, Intent intent) {
        zzcp zzcpVarZzby = zzaw.zzc(context).zzby();
        if (intent == null) {
            zzcpVarZzby.zzt("AnalyticsReceiver called with null intent");
            return;
        }
        String action = intent.getAction();
        zzcpVarZzby.zza("Local AnalyticsReceiver got", action);
        if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(action)) {
            boolean zZze = zzcx.zze(context);
            Intent intent2 = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
            intent2.setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"));
            intent2.setAction("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
            synchronized (lock) {
                safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent2);
                if (zZze) {
                    try {
                        if (zzabx == null) {
                            WakeLock wakeLock = new WakeLock(context, 1, "Analytics WakeLock");
                            zzabx = wakeLock;
                            wakeLock.setReferenceCounted(false);
                        }
                        zzabx.acquire(1000L);
                    } catch (SecurityException e) {
                        zzcpVarZzby.zzt("Analytics service at risk of not starting. For more reliable analytics, add the WAKE_LOCK permission to your manifest. See http://goo.gl/8Rd3yj for instructions.");
                    }
                }
            }
        }
    }
}
