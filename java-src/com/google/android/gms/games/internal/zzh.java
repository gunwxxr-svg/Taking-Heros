package com.google.android.gms.games.internal;

import com.google.android.gms.common.config.GservicesValue;
import com.google.android.gms.common.internal.GmsLogger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh {
    private static final GmsLogger zzik = null;
    private static final GservicesValue<Boolean> zzil = null;

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/internal/zzh;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/internal/zzh;-><clinit>()V");
        safedk_zzh_clinit_74f9263133887937bb3bc02f2560fd29();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/internal/zzh;-><clinit>()V");
    }

    public static void e(String str, String str2) {
        zzik.e(str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        zzik.e(str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        zzik.i(str, str2, th);
    }

    static void safedk_zzh_clinit_74f9263133887937bb3bc02f2560fd29() {
        zzik = new GmsLogger("Games");
        zzil = GservicesValue.value("games.play_games_dogfood", false);
    }

    public static void w(String str, String str2) {
        zzik.w(str, str2);
    }

    public static void w(String str, String str2, Throwable th) {
        zzik.w(str, str2, th);
    }
}
