package com.mintegral.msdk.base.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: compiled from: CommonBatteryStatusUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private static int a;
    private static int b;
    private static int c;
    private static boolean d;
    private static int e;
    private static boolean f;
    private static boolean g;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/b;-><clinit>()V");
            safedk_b_clinit_d95a02efaf082c5c7758baae69d714cc();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/b;-><clinit>()V");
        }
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    static void safedk_b_clinit_d95a02efaf082c5c7758baae69d714cc() {
        a = -1;
        b = -1;
        c = -1;
        d = false;
        e = 0;
        f = false;
        g = false;
    }

    public static int a() {
        int i = 50;
        try {
            Intent intentRegisterReceiver = com.mintegral.msdk.base.controller.a.d().i().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int[] iArr = new int[2];
            if (intentRegisterReceiver != null) {
                iArr[0] = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "level", 50);
                iArr[1] = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "plugged", 0);
                a(iArr[1] != 0);
                iArr[0] = a(iArr[0], iArr[1]);
                a(iArr[0]);
            } else {
                iArr[0] = 50;
                iArr[1] = 0;
            }
            i = iArr[0];
            return i;
        } catch (Exception e2) {
            if (a != -1) {
                return a;
            }
            return i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    private static int a(int i, int i2) {
        int i3 = 0;
        String str = Build.MODEL;
        if (str.equalsIgnoreCase("SCH-i909") || str.equalsIgnoreCase("SCH-I535") || str.equalsIgnoreCase("SCH-W899")) {
            if (i > 100) {
                i /= 10;
            }
            i3 = i;
        } else if (str.trim().toUpperCase().contains("XT702") || str.trim().toUpperCase().contains("XT907") || str.trim().toUpperCase().contains("XT1058") || str.trim().toUpperCase().contains("XT1080") || !Build.MANUFACTURER.equalsIgnoreCase("motorola")) {
            i3 = i;
        } else {
            File file = new File("/sys/class/power_supply/battery/charge_counter");
            if (MintegralFilesBridge.fileExists(file)) {
                i3 = Integer.parseInt(a(file));
            }
            if (i3 <= 0) {
                File file2 = new File("/sys/class/power_supply/battery/capacity");
                if (MintegralFilesBridge.fileExists(file2)) {
                    Integer.parseInt(a(file2));
                }
            }
            if (i3 > 100 || i3 <= 0 || i % 10 != 0) {
                i3 = i;
            }
        }
        if (i3 > 100) {
            if (i2 != 0 && i3 < 110) {
                return 100;
            }
            do {
                i3 /= 10;
            } while (i3 > 100);
            return i3;
        }
        return i3;
    }

    public static int b() {
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36;
        try {
            iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(com.mintegral.msdk.base.controller.a.d().i().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")), "status", 1);
        } catch (Throwable th) {
            h.c("BatteryStatusUtil", th.getMessage(), th);
            iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = 0;
        }
        return (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 2 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 5) ? 1 : 0;
    }

    private static String a(File file) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStreamFileInputStreamCtor;
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[1024];
        try {
            fileInputStreamFileInputStreamCtor = MintegralFilesBridge.fileInputStreamCtor(file);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStreamFileInputStreamCtor);
                while (true) {
                    int i = inputStreamReader.read(cArr);
                    if (i >= 0) {
                        a(i, cArr, sb);
                    } else {
                        try {
                            break;
                        } catch (IOException e2) {
                        }
                    }
                }
                fileInputStreamFileInputStreamCtor.close();
            } catch (IOException e3) {
                if (fileInputStreamFileInputStreamCtor != null) {
                    try {
                        fileInputStreamFileInputStreamCtor.close();
                    } catch (IOException e4) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStreamFileInputStreamCtor;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (IOException e5) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            fileInputStreamFileInputStreamCtor = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return "0";
        }
        return string;
    }

    private static void a(int i, char[] cArr, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            if (cArr[i2] != '\n' && cArr[i2] != '\r') {
                sb.append(cArr[i2]);
            }
        }
    }

    private static synchronized void a(int i) {
        e = i;
    }

    private static synchronized void a(boolean z) {
        f = z;
    }
}
