package com.soomla.traceback.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.tonyodev.fetch.FetchService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class bp {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char[] f1333;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static long f1334;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1335;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1336;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bp;-><clinit>()V");
            safedk_bp_clinit_c30d6fb073fcb15f5eed8c13bd7253fa();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bp;-><clinit>()V");
        }
    }

    static void safedk_bp_clinit_c30d6fb073fcb15f5eed8c13bd7253fa() {
        f1335 = 0;
        f1336 = 1;
        f1334 = -4352752715160634179L;
        f1333 = new char[]{'p', 48339, 'S', 48370, 31029, 13946, 62136, 45040, 27726, 10602, 58776, 41685, 24375, 7275, 55477, 38389, 21029, 5958, 43991, 28170, 8542, 58773, 47322, 31564, 15962, 62157, 46529, 18435, 2942, 53241, 33534, 17702, 6264, 56497, 40932, 21034, 5451, 43429, 27812, 12114, 58256, 42715, 31007, 15383, 61598, 46022, 30284, 2377, 52629, 32970, 17206, 5774, 43574, 'C', 48338, 30991, 13915, 62096, 45023, 27721, 10591, 58824, 41668, 24326, 7291, 55548, 38384, 21048, 3936, 52132, 35052, 17702, 619, 48801, 31731, 14366, 62603, 45529, 28182, 11097, 59278, 42187, 24844, 7686, 55949, 38849, 21552, 4479, 52727, 35552, 18238, 1070, 49313, 32251, 14890, 63340, 45969, 28764, 11612, 59780, 42689, 25375, 8287, 56528, 39303, 13508, 34924, 47814, 1635, 49608, 32089, 47236, 63440, 13083, 28244, 44482, 59604, 9283, 25417, 40588, 56800, 6519, 21602, 37820, 52987, 2608, 18791, 33958, 50153, 32623, 47719, 63956, 13598, 28754, 44953, 60124, 9750, 25863, 41092, 57282, 6938, 22027, ' ', 48272, 31066, 13906, 62086, 44995, 27649, 10585, 58834, 41605, 29799, 51446, 3371, 17023, 34484, 56315, 6253, 23931, 37356, 55008, 11042, 26719, 44248, 57820, 9730, 31559, 49108, 64735, 12555, 30289, 51859, 4044, 19573, 32945, 50620, 6712, 24440, 37805, 53479, 5485, 27254, 44712, 58276, 8211, 25933, 47516, 65246, 13147, 28682, 46218, 2526, 19987, 33609, 51177, 1122, 22845, 52561, 29158, 'C', 48338, 30991, 13915, 62096, 45023, 27721, 10591, 58824, 41668, 24326, 7291, 55548, 38392, 21030, 3939, 52208, 35043, 17707, 618, 48801, 31649, 14423, 62613, 45534, 28186, 11026, 59291, 42179, 24905, 7756, 55952, 38863, 21555, 4404, 52727, 35569, 18211, 1148, 49316, 32250, 14975, 63266, 'c', 48338, 30999, 13849, 62081, 45023, 27655, 10591, 58769, 41622, 24326, 7217, 55468, 38389, 21047, 3946, 52149, 35071, 17764, 594, 48810, 31720, 14410, 62594, 45544, 28185, 11091, 59286, 42185, 24859, 'u', 58198, 24551, 39458, 54572, 4530, 19691, 36660, 51827, 1713, 16881, 48249, 65374, 15259, 30413, 45312, 60483, 10375, 27609, 42524, 57689, 24031, 39125, 56162, 6076, 21155, 36115, 51304, 1205, 18420, 33328, 64882, 14722, 29927, 46857, 62028, 11911, 27075, 41989, 59224, 9109, 40696, 55560, 5187, 20719, 37671, 52863, 2730, 17897, 32811, 27077, 50434};
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static boolean m982(Context context, String str) {
        int i = f1336 + 93;
        f1335 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                switch (context.checkCallingOrSelfPermission(str) == 0 ? 'Q' : '[') {
                    case 'Q':
                        break;
                    default:
                        return false;
                }
                break;
            default:
                int iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission(str);
                Object[] objArr = null;
                int length = objArr.length;
                switch (iCheckCallingOrSelfPermission == 0 ? '?' : (char) 28) {
                    case '?':
                        break;
                    default:
                        return false;
                }
                break;
        }
        int i2 = f1336 + 31;
        f1335 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return true;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m983(Context context, JSONObject jSONObject) {
        int i = f1335 + 115;
        f1336 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m981(2, 15, (char) 0).intern();
        String packageName = context.getPackageName();
        try {
            jSONObject.put(m981(0, 2, (char) 0).intern(), packageName);
        } catch (JSONException e) {
            LogUtils.LogError(strIntern, m981(17, 34, (char) 5893).intern(), e);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject.put(m981(51, 2, (char) 5869).intern(), packageManager.getInstallerPackageName(packageName));
            int i2 = f1335 + 123;
            f1336 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        } catch (JSONException e2) {
            LogUtils.LogDebug(strIntern, new StringBuilder().append(m981(53, 52, (char) 0).intern()).append(e2.getLocalizedMessage()).toString());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject.put(m981(105, 2, (char) 13490).intern(), Integer.toString(packageInfo.versionCode));
            jSONObject.put(m981(107, 2, (char) 47792).intern(), packageInfo.versionName);
            int i3 = f1336 + 33;
            f1335 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        } catch (PackageManager.NameNotFoundException e3) {
            LogUtils.LogDebug(strIntern, new StringBuilder().append(m981(109, 33, (char) 49547).intern()).append(packageName).append(m981(142, 10, (char) 0).intern()).append(e3.getLocalizedMessage()).toString());
        } catch (JSONException e4) {
            LogUtils.LogDebug(strIntern, new StringBuilder().append(m981(152, 46, (char) 29732).intern()).append(e4.getLocalizedMessage()).toString());
        }
        try {
            jSONObject.put(m981(198, 2, (char) 52533).intern(), packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
            int i4 = f1335 + 87;
            f1336 = i4 % 128;
            if (i4 % 2 == 0) {
            }
        } catch (PackageManager.NameNotFoundException e5) {
            LogUtils.LogDebug(strIntern, new StringBuilder().append(m981(109, 33, (char) 49547).intern()).append(packageName).append(m981(142, 10, (char) 0).intern()).append(e5.getLocalizedMessage()).toString());
        } catch (JSONException e6) {
            LogUtils.LogDebug(strIntern, new StringBuilder().append(m981(200, 43, (char) 0).intern()).append(e6.getLocalizedMessage()).toString());
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static String m984() {
        int i = f1335 + 39;
        f1336 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            Class.forName(m981(243, 30, (char) 0).intern());
            String strIntern = m981(273, 1, (char) 0).intern();
            int i2 = f1335 + 81;
            f1336 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    return strIntern;
                default:
                    int i3 = 0 / 0;
                    return strIntern;
            }
        } catch (ClassNotFoundException e) {
            try {
                Class.forName(m981(274, 49, (char) 58165).intern());
                return m981(FetchService.ACTION_ON_UPDATE_INTERVAL, 1, (char) 27044).intern();
            } catch (ClassNotFoundException e2) {
                return m981(FetchService.ACTION_REMOVE_REQUEST, 1, (char) 50540).intern();
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m981(int i, int i2, char c) {
        int i3 = 0;
        char[] cArr = new char[i2];
        int i4 = f1336 + 67;
        f1335 = i4 % 128;
        switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
        }
        while (true) {
            switch (i3 < i2 ? (char) 1 : (char) 0) {
                case 1:
                    cArr[i3] = (char) ((((long) f1333[i + i3]) ^ (((long) i3) * f1334)) ^ ((long) c));
                    i3++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f1335 + 29;
                    f1336 = i5 % 128;
                    switch (i5 % 2 == 0 ? (char) 5 : '-') {
                        default:
                            Object[] objArr = null;
                            int length = objArr.length;
                        case '-':
                            return str;
                    }
                    break;
            }
        }
    }
}
