package com.safedk.android.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import com.safedk.android.SafeDK;
import java.io.File;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final int a = 620;
    private static final String b = a.class.getSimpleName();

    public static long a(Context context) {
        return Runtime.getRuntime().freeMemory();
    }

    public static boolean b(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }

    public static String a() {
        try {
            return a(a(Environment.getDataDirectory()));
        } catch (Throwable th) {
            Logger.e(b, "error in getHumanReadableFreeInternalMemory()");
            return "";
        }
    }

    public static long b() {
        return a(Environment.getDataDirectory());
    }

    private static long a(File file) {
        long blockSize;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            if (Build.VERSION.SDK_INT >= 18) {
                blockSize = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
            } else {
                blockSize = ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
            }
            return blockSize;
        } catch (Throwable th) {
            Logger.e(b, "error in getAvailableMemoryInPath");
            return 0L;
        }
    }

    public static String a(long j) {
        long j2 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        long j3 = j2 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        long j4 = j3 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        long j5 = j4 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        long j6 = j5 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (j < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return a(j) + " byte";
        }
        if (j >= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID && j < j2) {
            return a(j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) + " Kb";
        }
        if (j >= j2 && j < j3) {
            return a(j / j2) + " Mb";
        }
        if (j >= j3 && j < j4) {
            return a(j / j3) + " Gb";
        }
        if (j >= j4 && j < j5) {
            return a(j / j4) + " Tb";
        }
        if (j < j5 || j >= j6) {
            return j >= j6 ? a(j / j6) + " Eb" : "???";
        }
        return a(j / j5) + " Pb";
    }

    private static String a(double d) {
        return new DecimalFormat("#.##").format(d);
    }

    public static long c() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
    }

    public static void a(String str) {
        String strA = a(str.getBytes().length);
        String strA2 = a(c());
        Logger.d(b, "loaded from prefs: " + strA);
        Logger.d(b, "available heap size: " + strA2);
        if (b(SafeDK.getInstance().g())) {
            Logger.e(b, "android low memory!");
        }
    }

    public static void b(String str) {
        String strA = a(str.getBytes().length);
        String strA2 = a(c());
        Logger.d(b, "saved in prefs: " + strA);
        boolean zB = b(SafeDK.getInstance().g());
        Logger.d(b, "available heap size: " + strA2);
        if (zB) {
            Logger.e(b, "android low memory!");
        }
    }
}
