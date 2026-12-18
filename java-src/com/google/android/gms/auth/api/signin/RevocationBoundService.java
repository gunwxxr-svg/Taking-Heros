package com.google.android.gms.auth.api.signin;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.zzw;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class RevocationBoundService extends Service {
    /* JADX WARN: Illegal instructions before constructor call */
    public RevocationBoundService() {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/RevocationBoundService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/RevocationBoundService;-><init>()V");
    }

    private RevocationBoundService(StartTimeStats p1) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/RevocationBoundService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/api/signin/RevocationBoundService;-><init>()V")) {
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/RevocationBoundService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.auth")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/RevocationBoundService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_RevocationBoundService_onBind_ceea3788e76cc60f3af42bae7667a828 = safedk_RevocationBoundService_onBind_ceea3788e76cc60f3af42bae7667a828(intent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/RevocationBoundService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_RevocationBoundService_onBind_ceea3788e76cc60f3af42bae7667a828;
    }

    public IBinder safedk_RevocationBoundService_onBind_ceea3788e76cc60f3af42bae7667a828(Intent p0) {
        if (!"com.google.android.gms.auth.api.signin.RevocationBoundService.disconnect".equals(p0.getAction()) && !"com.google.android.gms.auth.api.signin.RevocationBoundService.clearClientState".equals(p0.getAction())) {
            String strValueOf = String.valueOf(p0.getAction());
            Log.w("RevocationService", strValueOf.length() != 0 ? "Unknown action sent to RevocationBoundService: ".concat(strValueOf) : new String("Unknown action sent to RevocationBoundService: "));
            return null;
        }
        if (Log.isLoggable("RevocationService", 2)) {
            String strValueOf2 = String.valueOf(p0.getAction());
            Log.v("RevocationService", strValueOf2.length() != 0 ? "RevocationBoundService handling ".concat(strValueOf2) : new String("RevocationBoundService handling "));
        }
        return new zzw(this);
    }
}
