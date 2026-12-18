package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.util.UUID;

/* JADX INFO: compiled from: CommonSDCardUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    static boolean a;
    static String b;
    private static boolean c;
    private static int d;
    private static int e;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/j;-><clinit>()V");
            safedk_j_clinit_e7a2b59153212df606c6c8bd78e1dc1f();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_e7a2b59153212df606c6c8bd78e1dc1f() {
        a = false;
        b = "";
        c = false;
        d = -1;
        e = -1;
    }

    public static void a(Context context) {
        if (!c) {
            try {
                b = context.getFilesDir().getAbsolutePath() + File.separator;
                if (context.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", context.getPackageName()) == 0) {
                    a = true;
                } else {
                    a = false;
                }
                b(context);
            } catch (Exception e2) {
                try {
                    b = context.getFilesDir().getAbsolutePath() + File.separator;
                    b(context);
                } catch (Exception e3) {
                }
            }
            c = true;
        }
    }

    private static void b(Context context) {
        com.mintegral.msdk.base.common.b.e.a(new com.mintegral.msdk.base.common.b.d(c(context)));
        com.mintegral.msdk.base.common.b.e.a().b();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    private static String c(Context context) {
        File absoluteFile;
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    absoluteFile = a(externalFilesDir);
                } else {
                    absoluteFile = null;
                }
            } catch (Throwable th) {
                h.c("common-exception", "hasSDCard is failed", th);
            }
        } else {
            absoluteFile = null;
        }
        if (a) {
            if (absoluteFile == null) {
                absoluteFile = a(new File(MintegralFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()) + File.separator + Constants.JAVASCRIPT_INTERFACE_NAME + File.separator + "data" + File.separator + context.getPackageName()));
            }
            if (!(b() > 31457280)) {
                absoluteFile = null;
            }
        }
        if (absoluteFile == null || !MintegralFilesBridge.fileExists(absoluteFile)) {
            absoluteFile = context.getFilesDir().getAbsoluteFile();
        }
        return absoluteFile.getAbsolutePath();
    }

    private static File a(File file) {
        File file2 = new File(file, new StringBuilder().append(UUID.randomUUID()).toString());
        if (MintegralFilesBridge.fileExists(file2)) {
            MintegralFilesBridge.fileDelete(file2);
        }
        if (!MintegralFilesBridge.fileMkdirs(file2)) {
            return null;
        }
        MintegralFilesBridge.fileDelete(file2);
        return file.getAbsoluteFile();
    }

    private static boolean d() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            h.d("", "hasSDCard is failed");
        }
    }

    public static int a() {
        try {
            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
            long jLongValue = ((Long) s.b(contextI, "freeExternalSize", new Long(0L))).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > TapjoyConstants.SESSION_ID_INACTIVITY_TIME || e == -1) {
                e = new Long((b() / 1000) / 1000).intValue();
                s.a(contextI, "freeExternalSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            h.c("CommonSDCardUtil", th.getMessage(), th);
        }
        return e;
    }

    public static long b() {
        if (!d()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(MintegralFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static int c() {
        if (d == -1) {
            try {
                d = new Long((e() / 1000) / 1000).intValue();
            } catch (Throwable th) {
                h.c("CommonSDCardUtil", th.getMessage(), th);
            }
        }
        return d;
    }

    private static long e() {
        if (!d()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(MintegralFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }
}
