package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.Status;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzo implements zzr {
    static final zzr zziz = null;

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/internal/zzo;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/internal/zzo;-><clinit>()V");
        safedk_zzo_clinit_af671e25cee29ee581924fd014127140();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/internal/zzo;-><clinit>()V");
    }

    private zzo() {
    }

    static void safedk_zzo_clinit_af671e25cee29ee581924fd014127140() {
        zziz = new zzo();
    }

    @Override // com.google.android.gms.games.internal.zzr
    public final boolean zza(Status status) {
        return status.isSuccess();
    }
}
