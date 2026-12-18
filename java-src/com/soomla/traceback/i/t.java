package com.soomla.traceback.i;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaPackagemanagerBridge;
import com.safedk.android.internal.partials.SoomlaThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LocalEventManager;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static char[] f1575;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1576;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1577;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static final long f1578 = 0;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f1579;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static long f1580;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private long f1581;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private bj f1582;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Context f1583;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/t;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/t;-><clinit>()V");
            safedk_t_clinit_4c92322b64fc4a13444bbf76b8601f45();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/t;-><clinit>()V");
        }
    }

    t(Context context, bj bjVar) {
        this.f1583 = context.getApplicationContext();
        this.f1582 = bjVar;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final List<ApplicationInfo> m1236() {
        int i = f1577 + 103;
        f1576 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            List<ApplicationInfo> listPackageManagerGetInstalledApplications = SoomlaPackagemanagerBridge.packageManagerGetInstalledApplications(this.f1583.getPackageManager(), 0);
            int i2 = f1576 + 97;
            f1577 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                case 1:
                    int i3 = 69 / 0;
                    return listPackageManagerGetInstalledApplications;
                default:
                    return listPackageManagerGetInstalledApplications;
            }
        } catch (Exception e) {
            LogUtils.LogError(m1232(0, (char) 25125, 21).intern(), new StringBuilder().append(m1232(21, (char) 0, 34).intern()).append(e.getLocalizedMessage()).toString());
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final synchronized void m1242() {
        if (System.currentTimeMillis() - this.f1581 > f1579) {
            this.f1581 = System.currentTimeMillis();
            SoomlaThreadBridge.threadStart(new Thread(new SafeRunnable() { // from class: com.soomla.traceback.i.t.5
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    t.m1234(t.this, t.this.m1236());
                }
            }));
            int i = f1576 + 113;
            f1577 = i % 128;
            switch (i % 2 != 0 ? '[' : '=') {
            }
            throw th;
        }
        int i2 = f1577 + 53;
        f1576 = i2 % 128;
        switch (i2 % 2 == 0 ? '\f' : 'V') {
            case '\f':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                break;
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final boolean m1239(String str) {
        int i;
        int i2;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i3 = f1577 + 63;
        f1576 = i3 % 128;
        if (i3 % 2 != 0) {
            switch (m1233(str) != null ? '%' : (char) 2) {
                case 2:
                    i = f1577 + 53;
                    f1576 = i % 128;
                    if (i % 2 == 0) {
                        return false;
                    }
                    int length = objArr.length;
                    return false;
                default:
                    i2 = f1576 + 57;
                    f1577 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            return true;
                        default:
                            return true;
                    }
            }
        }
        ApplicationInfo applicationInfoM1233 = m1233(str);
        int length2 = (objArr2 == true ? 1 : 0).length;
        switch (applicationInfoM1233 != null ? (char) 0 : (char) 1) {
            case 1:
                i = f1577 + 53;
                f1576 = i % 128;
                if (i % 2 == 0) {
                    return false;
                }
                int length3 = objArr.length;
                return false;
            default:
                i2 = f1576 + 57;
                f1577 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        return true;
                    default:
                        return true;
                }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ApplicationInfo m1233(String str) {
        int i;
        int i2 = f1577 + 101;
        f1576 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        try {
            return this.f1583.getPackageManager().getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            i = f1576 + 63;
            f1577 = i % 128;
            if (i % 2 != 0) {
            }
            return null;
        } catch (Exception e2) {
            LogUtils.LogError(m1232(0, (char) 25125, 21).intern(), new StringBuilder().append(m1232(21, (char) 0, 34).intern()).append(e2.getLocalizedMessage()).toString());
            i = f1576 + 63;
            f1577 = i % 128;
            if (i % 2 != 0) {
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final long m1241(String str) {
        int i = f1577 + 57;
        f1576 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            long j = this.f1583.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
            int i2 = f1577 + 83;
            f1576 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return j;
        } catch (Throwable th) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final long m1240(String str) {
        int i = f1576 + 49;
        f1577 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            long j = this.f1583.getPackageManager().getPackageInfo(str, 0).lastUpdateTime;
            int i2 = f1577 + 21;
            f1576 = i2 % 128;
            switch (i2 % 2 == 0 ? 'I' : ']') {
                case 'I':
                    Object obj = null;
                    super.hashCode();
                    return j;
                default:
                    return j;
            }
        } catch (Throwable th) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1237(String str, JSONObject jSONObject) {
        this.f1582.m950(new StringBuilder().append(m1232(212, (char) 0, 19).intern()).append(str).toString(), jSONObject.toString());
        int i = f1576 + 67;
        f1577 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1235(Map<String, String> map) {
        int i = f1576 + 25;
        f1577 = i % 128;
        if (i % 2 != 0) {
        }
        for (String str : map.keySet()) {
            try {
                switch (System.currentTimeMillis() > new JSONObject(map.get(str)).optLong(m1232(70, (char) 34792, 9).intern()) ? (char) 0 : (char) 1) {
                    case 1:
                        continue;
                    default:
                        int i2 = f1576 + 113;
                        f1577 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        this.f1582.m943(str);
                        int i3 = f1576 + 3;
                        f1577 = i3 % 128;
                        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                            case 0:
                            default:
                                continue;
                        }
                        break;
                }
            } catch (JSONException e) {
                LogUtils.LogError(m1232(0, (char) 25125, 21).intern(), new StringBuilder().append(m1232(143, (char) 60886, 50).intern()).append(e.getLocalizedMessage()).toString());
            }
            LogUtils.LogError(m1232(0, (char) 25125, 21).intern(), new StringBuilder().append(m1232(143, (char) 60886, 50).intern()).append(e.getLocalizedMessage()).toString());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final int m1238() {
        int i = f1576 + 125;
        f1577 = i % 128;
        if (i % 2 != 0) {
        }
        ApplicationInfo applicationInfoM1233 = m1233(m1232(193, (char) 0, 19).intern());
        switch (applicationInfoM1233 != null ? 'B' : (char) 19) {
            case 'B':
                int i2 = f1576 + 67;
                f1577 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                int i3 = applicationInfoM1233.uid;
                int i4 = f1577 + 9;
                f1576 = i4 % 128;
                switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        return i3;
                    default:
                        int i5 = 80 / 0;
                        return i3;
                }
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1234(t tVar, List list) {
        HashMap<String, String> mapM945 = tVar.f1582.m945(new StringBuilder().append(m1232(212, (char) 0, 19).intern()).append(m1232(55, (char) 31554, 1).intern()).toString());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationInfo applicationInfo = (ApplicationInfo) it.next();
            if (mapM945.containsKey(new StringBuilder().append(m1232(212, (char) 0, 19).intern()).append(((PackageItemInfo) applicationInfo).packageName).toString())) {
                String str = mapM945.get(new StringBuilder().append(m1232(212, (char) 0, 19).intern()).append(((PackageItemInfo) applicationInfo).packageName).toString());
                tVar.f1582.m943(new StringBuilder().append(m1232(212, (char) 0, 19).intern()).append(((PackageItemInfo) applicationInfo).packageName).toString());
                long jM1241 = tVar.m1241(((PackageItemInfo) applicationInfo).packageName);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    switch (jM1241 > 0 ? (char) 18 : '\\') {
                        case 18:
                            int i = f1576 + 69;
                            f1577 = i % 128;
                            if (i % 2 != 0) {
                            }
                            jSONObject.put(m1232(56, (char) 27766, 14).intern(), jM1241 - (jSONObject.getLong(m1232(70, (char) 34792, 9).intern()) - f1578));
                            break;
                        default:
                            jSONObject.put(m1232(79, (char) 0, 15).intern(), System.currentTimeMillis() - (jSONObject.getLong(m1232(70, (char) 34792, 9).intern()) - f1578));
                            int i2 = f1576 + 55;
                            f1577 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            break;
                    }
                    LocalEventManager.post(tVar.f1583, bb.f1165, jSONObject, new Object[0]);
                } catch (JSONException e) {
                    LogUtils.LogError(m1232(0, (char) 25125, 21).intern(), new StringBuilder().append(m1232(94, (char) 0, 49).intern()).append(e.getLocalizedMessage()).toString());
                }
            }
        }
        tVar.m1235(mapM945);
    }

    static void safedk_t_clinit_4c92322b64fc4a13444bbf76b8601f45() {
        f1577 = 0;
        f1576 = 1;
        f1580 = -2606672943518478184L;
        f1575 = new char[]{25206, 62194, 17242, 54176, 8201, 45212, 405, 38493, 59012, 30494, 51134, 21708, 42338, 13816, 35384, 6828, 27595, 63580, 18674, 55560, 10679, 'E', 37098, 8514, 45479, 16914, 53976, 25591, 62541, 33972, 5420, 42393, 14054, 51015, 22424, 59449, 30854, 2547, 39532, 10961, 47908, 19340, 56349, 28020, 64904, 36400, 7865, 44819, 16483, 53441, 24927, 61877, 33307, 4922, 41912, 31592, 27650, 64647, 19755, 56795, 11863, 48872, 3986, 38971, 59588, 31085, 51690, 23191, 43829, 15269, 34701, 5896, 42664, 13897, 50682, 21877, 58379, 29569, 860, 't', 37105, 8541, 45485, 16929, 53918, 25572, 62541, 33970, 5403, 42396, 14049, 51011, 22483, 59438, 'E', 37098, 8514, 45479, 16914, 53976, 25587, 62554, 33957, 5433, 42372, 14049, 51022, 22495, 59504, 30850, 2547, 39543, 10974, 47976, 19343, 56346, 28026, 64973, 36387, 7852, 44880, 16494, 53458, 24919, 61885, 33352, 4981, 41963, 13397, 50362, 21801, 58774, 30454, 1863, 38880, 10283, 47236, 18938, 55881, 27350, 64311, 35794, 7328, 60819, 32060, 52372, 23665, 44996, 16142, 36389, 6540, 26995, 63727, 18514, 56119, 10904, 47625, 1446, 38228, 58405, 30625, 50952, 22206, 42585, 12748, 32940, 4123, 25589, 62330, 17030, 44472, 15620, 35969, 7275, 28574, 65187, 20029, 55683, 10604, 47359, 2112, 39712, 60049, 31286, 50685, 21842, 42028, 14239, 34560, 5857, 26189, 61804, 16622, 'c', 37111, 8541, 45542, 16897, 53910, 25588, 62554, 33967, 5425, 42388, 13990, 51030, 22493, 59454, 30860, 2537, 39542, 10967, 'a', 37116, 8478, 45483, 16908, 53905, 25587, 62531, 33957, 5436, 42462, 14072, 51009, 22491, 59451, 30857, 2535, 39549, 10910};
        f1578 = TimeUnit.DAYS.toMillis(7L);
        f1579 = TimeUnit.SECONDS.toMillis(10L);
        int i = f1577 + 99;
        f1576 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1232(int i, char c, int i2) {
        char[] cArr = new char[i2];
        int i3 = f1576 + 45;
        f1577 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? 'R' : '5') {
                case '5':
                    break;
                default:
                    cArr[i4] = (char) ((((long) f1575[i + i4]) ^ (((long) i4) * f1580)) ^ ((long) c));
                    int i5 = i4 + 1;
                    int i6 = f1576 + 117;
                    f1577 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    i4 = i5;
                    break;
            }
            return new String(cArr);
        }
    }
}
