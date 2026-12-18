package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zza implements Comparator {
    static final Comparator zzq = null;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/zza;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/zza;-><clinit>()V");
        safedk_zza_clinit_b57d05830b507247154c6f15e864e72a();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/zza;-><clinit>()V");
    }

    private zza() {
    }

    static void safedk_zza_clinit_b57d05830b507247154c6f15e864e72a() {
        zzq = new zza();
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Scope) obj).getScopeUri().compareTo(((Scope) obj2).getScopeUri());
    }
}
