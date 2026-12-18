package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class HashAccumulator {

    @VisibleForTesting
    private static int zzad;
    private int zzae = 1;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/internal/HashAccumulator;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/internal/HashAccumulator;-><clinit>()V");
        safedk_HashAccumulator_clinit_4b8a988615f395a1a6117c93c61fb5dd();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/internal/HashAccumulator;-><clinit>()V");
    }

    static void safedk_HashAccumulator_clinit_4b8a988615f395a1a6117c93c61fb5dd() {
        zzad = 31;
    }

    public HashAccumulator addBoolean(boolean z) {
        this.zzae = (z ? 1 : 0) + (this.zzae * zzad);
        return this;
    }

    public HashAccumulator addObject(Object obj) {
        this.zzae = (obj == null ? 0 : obj.hashCode()) + (this.zzae * zzad);
        return this;
    }

    public int hash() {
        return this.zzae;
    }
}
