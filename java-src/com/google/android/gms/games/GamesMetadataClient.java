package com.google.android.gms.games;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class GamesMetadataClient extends com.google.android.gms.internal.games.zzu {
    private static final PendingResultUtil.ResultConverter<GamesMetadata.LoadGamesResult, Game> zzbf = null;
    private static final com.google.android.gms.games.internal.zzq<GamesMetadata.LoadGamesResult> zzbg = null;

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/GamesMetadataClient;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/GamesMetadataClient;-><clinit>()V");
        safedk_GamesMetadataClient_clinit_0faf90936df0c9d3b0e3d1bd8a245a55();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/GamesMetadataClient;-><clinit>()V");
    }

    GamesMetadataClient(@NonNull Activity activity, @NonNull Games.GamesOptions gamesOptions) {
        super(activity, gamesOptions);
    }

    GamesMetadataClient(@NonNull Context context, @NonNull Games.GamesOptions gamesOptions) {
        super(context, gamesOptions);
    }

    static void safedk_GamesMetadataClient_clinit_0faf90936df0c9d3b0e3d1bd8a245a55() {
        zzbf = new zzv();
        zzbg = new zzw();
    }

    public Task<Game> getCurrentGame() {
        return doRead(new zzu(this));
    }

    public Task<AnnotatedData<Game>> loadGame() {
        return com.google.android.gms.games.internal.zzi.zza(Games.GamesMetadata.loadGame(asGoogleApiClient()), zzbf, zzbg);
    }
}
