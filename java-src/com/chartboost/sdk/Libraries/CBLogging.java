package com.chartboost.sdk.Libraries;

import android.util.Log;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class CBLogging {
    public static Level a;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Libraries/CBLogging;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Libraries/CBLogging;-><clinit>()V");
            safedk_CBLogging_clinit_8bb0d05c4536ba3353adb86916395962();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Libraries/CBLogging;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Level {
        public static final Level ALL = null;
        public static final Level INTEGRATION = null;
        public static final Level NONE = null;
        private static final /* synthetic */ Level[] a = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Libraries/CBLogging$Level;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Libraries/CBLogging$Level;-><clinit>()V");
            safedk_CBLogging$Level_clinit_dd15957d6ec10f5b1c4c007943c30b55();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Libraries/CBLogging$Level;-><clinit>()V");
        }

        private Level(String str, int i) {
            super(str, i);
        }

        public static Level valueOf(String name) {
            return (Level) Enum.valueOf(Level.class, name);
        }

        public static Level[] values() {
            return (Level[]) a.clone();
        }

        static void safedk_CBLogging$Level_clinit_dd15957d6ec10f5b1c4c007943c30b55() {
            NONE = new Level(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            INTEGRATION = new Level("INTEGRATION", 1);
            ALL = new Level(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 2);
            a = new Level[]{NONE, INTEGRATION, ALL};
        }
    }

    static void safedk_CBLogging_clinit_8bb0d05c4536ba3353adb86916395962() {
        a = Level.INTEGRATION;
    }

    public static void a(String str, String str2) {
        if (a == Level.ALL) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (a == Level.ALL) {
            Log.e(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (a == Level.ALL) {
            Log.e(str, str2, th);
        }
    }

    public static void c(String str, String str2) {
        if (a == Level.ALL) {
            Log.v(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (a == Level.ALL) {
            Log.v(str, str2, th);
        }
    }

    public static void d(String str, String str2) {
        if (a == Level.ALL) {
            Log.w(str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (a == Level.ALL) {
            Log.w(str, str2, th);
        }
    }

    public static void e(String str, String str2) {
        if (a == Level.ALL) {
            Log.i(str, str2);
        }
    }
}
