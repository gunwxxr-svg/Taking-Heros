package com.inmobi.commons.core.utilities;

import android.util.Log;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.games.GamesStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes4.dex */
public final class Logger {
    private static InternalLogLevel a;

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/Logger;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/Logger;-><clinit>()V");
            safedk_Logger_clinit_03f64acb9d387258136196627f952371();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/Logger;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class InternalLogLevel {
        private static final /* synthetic */ InternalLogLevel[] $VALUES = null;
        public static final InternalLogLevel DEBUG = null;
        public static final InternalLogLevel ERROR = null;
        public static final InternalLogLevel INTERNAL = null;
        public static final InternalLogLevel NONE = null;

        static {
            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;-><clinit>()V");
            safedk_Logger$InternalLogLevel_clinit_ce3be061a5d21967e7564e74637a8522();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;-><clinit>()V");
        }

        private InternalLogLevel(String str, int i) {
            super(str, i);
        }

        public static InternalLogLevel valueOf(String str) {
            return (InternalLogLevel) Enum.valueOf(InternalLogLevel.class, str);
        }

        public static InternalLogLevel[] values() {
            return (InternalLogLevel[]) $VALUES.clone();
        }

        static void safedk_Logger$InternalLogLevel_clinit_ce3be061a5d21967e7564e74637a8522() {
            NONE = new InternalLogLevel(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            ERROR = new InternalLogLevel("ERROR", 1);
            DEBUG = new InternalLogLevel("DEBUG", 2);
            INTERNAL = new InternalLogLevel("INTERNAL", 3);
            $VALUES = new InternalLogLevel[]{NONE, ERROR, DEBUG, INTERNAL};
        }
    }

    /* JADX INFO: renamed from: com.inmobi.commons.core.utilities.Logger$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/Logger$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/Logger$1;-><clinit>()V");
                safedk_Logger$1_clinit_dd67bfff44895925f5707b974d359a9c();
                startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/Logger$1;-><clinit>()V");
            }
        }

        static void safedk_Logger$1_clinit_dd67bfff44895925f5707b974d359a9c() {
            a = new int[InternalLogLevel.values().length];
            try {
                a[InternalLogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[InternalLogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[InternalLogLevel.INTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public static void a(InternalLogLevel internalLogLevel, String str, String str2) {
        if (internalLogLevel.ordinal() <= a.ordinal()) {
            switch (AnonymousClass1.a[internalLogLevel.ordinal()]) {
                case 1:
                    Log.e("[InMobi]", str2);
                    break;
                case 2:
                    Log.d("[InMobi]", str2);
                    break;
                case 3:
                    if (str2.length() <= 4000) {
                        Log.d(str, str2);
                    } else {
                        while (str2.length() > 4000) {
                            Log.d(str, str2.substring(0, GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND));
                            str2 = str2.substring(GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
                        }
                        Log.d(str, str2);
                    }
                    break;
            }
        }
    }

    public static void a(InternalLogLevel internalLogLevel, String str, String str2, Throwable th) {
        if (internalLogLevel.ordinal() <= a.ordinal()) {
            switch (AnonymousClass1.a[internalLogLevel.ordinal()]) {
                case 1:
                    Log.e("[InMobi]", str2, th);
                    break;
                case 2:
                    Log.d("[InMobi]", str2, th);
                    break;
                case 3:
                    Log.d(str, str2, th);
                    break;
            }
        }
    }

    public static void a(InternalLogLevel internalLogLevel) {
        a = internalLogLevel;
    }

    static void safedk_Logger_clinit_03f64acb9d387258136196627f952371() {
        a = "row".contains("staging") ? InternalLogLevel.INTERNAL : InternalLogLevel.NONE;
    }
}
