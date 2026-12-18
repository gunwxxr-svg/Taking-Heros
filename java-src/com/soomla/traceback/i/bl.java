package com.soomla.traceback.i;

import com.google.android.gms.drive.MetadataChangeSet;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class bl implements Comparable<bl> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1310;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1311;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char[] f1312;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f1313;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject f1314;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f1315;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bl;-><clinit>()V");
            safedk_bl_clinit_208593f49016f58c16dcbf3d2d4227f4();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bl;-><clinit>()V");
        }
    }

    static void safedk_bl_clinit_208593f49016f58c16dcbf3d2d4227f4() {
        f1311 = 0;
        f1310 = 1;
        f1313 = 7319608102474971522L;
        f1312 = new char[]{'p', 31213, 62327, 27890, 58956, 24555, 55672, 21231, 't', 31217, 'e', 31212, 'u', 31223, 62317, 27874, 60631, 38217, 8130, 'e', 31220, 62305, 27880, 59004, 24512, 55647, 21185, 52318, 17842, 49015, 14583, 45686, 11197, 42344, 7870, 38978, 4551, 35588, 1224, 32349, 63430, 28992, 60047, 'p', 31213, 62327, 27890, 58956, 24555, 55672, 21231, 52272, 17889, 49020, 14585, 45677, 11254, 42360, 7870, 38978, 4551, 35588, 1223, 32264, 63456, 29055, 60129, 25726, 56829, 22358, 53468, 19037, 50137, 15688, 46751, 42705, 57180, 21974, 51804, 29992, 3237, 34351, 6565, 37742, 10943, 44066, 10151, 47395, 12472, 51766, 19952, 51004, 24249, 53370, 27577, 60742, 25783, 65046, 29074, 2823, 33410, 1037, 40905, 57365, 39312, 4933, 35988, 1537, 49028, 14616, 45699, 11285, 42451, 24343, 55442, 21081, 52107, 17679, 65178, 30770, 61862, 27435, 58547, 40552, 62981, 36743, 1309, 39570, 4184, 43401, 12052, 42129, 14869, 45966, 18688, 52934, 17418, 56719, 21324, 59535, 28272, 59265, 32032, 62116, 34865, 436, 34619, 7423};
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(bl blVar) {
        bl blVar2 = blVar;
        long jM958 = m958();
        long jM959 = blVar2.m958();
        if (jM958 < jM959) {
            return -1;
        }
        switch (jM958 == jM959 ? 'c' : 'B') {
            case 'B':
                return 1;
            default:
                long jM957 = m957();
                long jM9510 = blVar2.m957();
                switch (jM957 < jM9510 ? '+' : (char) 2) {
                    case '+':
                        int i = f1311 + 105;
                        f1310 = i % 128;
                        if (i % 2 != 0) {
                            return -1;
                        }
                        Object[] objArr = null;
                        int length = objArr.length;
                        return -1;
                    default:
                        switch (jM957 == jM9510 ? (char) 0 : (char) 1) {
                            case 1:
                                return 1;
                            default:
                                int i2 = f1311 + 23;
                                f1310 = i2 % 128;
                                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                                    case 1:
                                        return 0;
                                    default:
                                        return 0;
                                }
                        }
                }
        }
    }

    public bl(JSONObject jSONObject, boolean z) throws JSONException {
        if (jSONObject == null) {
            throw new NullPointerException(m959(19, 24, (char) 0).intern());
        }
        if (jSONObject.getJSONObject(m959(0, 8, (char) 0).intern()) == null) {
            throw new JSONException(m959(43, 32, (char) 0).intern());
        }
        if (jSONObject.getJSONObject(m959(0, 8, (char) 0).intern()).getString(m959(75, 4, (char) 42687).intern()) == null) {
            throw new JSONException(m959(79, 24, (char) 30022).intern());
        }
        if (jSONObject.getJSONObject(m959(0, 8, (char) 0).intern()).getLong(m959(8, 2, (char) 0).intern()) == 0) {
            throw new JSONException(m959(103, 21, (char) 57441).intern());
        }
        if (jSONObject.getString(m959(12, 4, (char) 0).intern()) != null) {
            this.f1314 = jSONObject;
            this.f1315 = z;
            return;
        }
        throw new JSONException(m959(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 24, (char) 63088).intern());
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final synchronized JSONObject m963() {
        JSONObject jSONObject;
        int i = f1310 + 3;
        f1311 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                jSONObject = this.f1314;
                int i2 = 81 / 0;
                break;
            default:
                jSONObject = this.f1314;
                break;
        }
        int i3 = f1311 + 71;
        f1310 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a A[Catch: all -> 0x0048, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000f, B:7:0x0012, B:10:0x0017, B:11:0x001a, B:12:0x001f, B:14:0x002c, B:18:0x0032), top: B:29:0x0001 }] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final synchronized void m965(int i) {
        int i2 = f1311 + 17;
        f1310 = i2 % 128;
        switch (i2 % 2 == 0 ? 'N' : '6') {
            case 'N':
                JSONObject jSONObject = this.f1314;
                Object obj = null;
                super.hashCode();
                switch (jSONObject != null ? '\r' : '`') {
                    case '`':
                        break;
                    default:
                        br.m1012(this.f1314, i);
                        break;
                }
                break;
            default:
                switch (this.f1314 != null ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        br.m1012(this.f1314, i);
                        break;
                }
                break;
        }
        int i3 = f1311 + 29;
        f1310 = i3 % 128;
        if (i3 % 2 == 0) {
            Object[] objArr = null;
            int length = objArr.length;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final JSONObject m964() {
        int i = f1310 + 39;
        f1311 = i % 128;
        if (i % 2 != 0) {
        }
        JSONObject jSONObjectOptJSONObject = m963().optJSONObject(m959(0, 8, (char) 0).intern());
        int i2 = f1310 + 85;
        f1311 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                int i3 = 82 / 0;
            case 0:
                return jSONObjectOptJSONObject;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private long m958() {
        int i = f1311 + 105;
        f1310 = i % 128;
        if (i % 2 == 0) {
        }
        long jOptLong = m963().optJSONObject(m959(0, 8, (char) 0).intern()).optLong(m959(8, 2, (char) 0).intern());
        int i2 = f1311 + 11;
        f1310 = i2 % 128;
        switch (i2 % 2 == 0 ? 'L' : '.') {
            case 'L':
                int i3 = 99 / 0;
            default:
                return jOptLong;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long m957() {
        long jOptInt;
        int i = f1310 + 105;
        f1311 = i % 128;
        switch (i % 2 != 0 ? ']' : '\b') {
            case ']':
                jOptInt = m963().optJSONObject(m959(1, 95, (char) 0).intern()).optInt(m959(8, 2, (char) 0).intern());
                break;
            default:
                jOptInt = m963().optJSONObject(m959(0, 8, (char) 0).intern()).optInt(m959(10, 2, (char) 0).intern());
                break;
        }
        int i2 = f1311 + 67;
        f1310 = i2 % 128;
        switch (i2 % 2 == 0 ? '?' : 'A') {
            case '?':
                Object obj = null;
                super.hashCode();
            default:
                return jOptInt;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final String m960() {
        int i = f1311 + 5;
        f1310 = i % 128;
        switch (i % 2 == 0 ? '3' : (char) 16) {
            case '3':
                return m963().optString(m959(109, 5, (char) 0).intern());
            default:
                return m963().optString(m959(12, 4, (char) 0).intern());
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final String m962() {
        int i = f1310 + 21;
        f1311 = i % 128;
        if (i % 2 != 0) {
        }
        String strOptString = m963().optJSONObject(m959(0, 8, (char) 0).intern()).optString(m959(16, 3, (char) 60578).intern(), null);
        int i2 = f1311 + 113;
        f1310 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strOptString;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m961(String str) {
        int i = f1311 + 99;
        f1310 = i % 128;
        try {
            switch (i % 2 == 0 ? '8' : 'a') {
                case 'a':
                    m963().optJSONObject(m959(0, 8, (char) 0).intern()).put(m959(16, 3, (char) 60578).intern(), str);
                    break;
                default:
                    m963().optJSONObject(m959(1, 22, (char) 0).intern()).put(m959(17, 5, (char) 60578).intern(), str);
                    break;
            }
        } catch (JSONException e) {
        }
    }

    public final String toString() {
        String string;
        int i = f1311 + 17;
        f1310 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                string = m963().toString();
                break;
            default:
                string = m963().toString();
                int i2 = 76 / 0;
                break;
        }
        int i3 = f1311 + 43;
        f1310 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return string;
    }

    public final boolean equals(Object obj) {
        switch (this == obj ? (char) 1 : (char) 0) {
            case 0:
                switch (obj != null ? 'E' : '(') {
                    case 'E':
                        int i = f1311 + 65;
                        f1310 = i % 128;
                        if (i % 2 == 0) {
                        }
                        if (getClass() == obj.getClass()) {
                            return m963().optString(m959(12, 4, (char) 0).intern()).equals(((bl) obj).m963().optString(m959(12, 4, (char) 0).intern()));
                        }
                        break;
                }
                return false;
            default:
                int i2 = f1310 + 17;
                f1311 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                return true;
        }
    }

    public final int hashCode() {
        int i = f1311 + 125;
        f1310 = i % 128;
        if (i % 2 == 0) {
        }
        switch (m963() != null ? (char) 0 : (char) 1) {
            case 1:
                return 0;
            default:
                int i2 = f1310 + 63;
                f1311 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 30 : 'b') {
                    case 'b':
                        return m963().hashCode();
                    default:
                        int iHashCode = m963().hashCode();
                        Object obj = null;
                        super.hashCode();
                        return iHashCode;
                }
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0004 for B:5:0x0008 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m959(int i, int i2, char c) {
        char[] cArr = new char[i2];
        int i3 = 0;
        while (true) {
            switch (i3 < i2 ? '$' : (char) 26) {
                case 26:
                    break;
                default:
                    int i4 = f1311 + 123;
                    f1310 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    cArr[i3] = (char) ((((long) f1312[i + i3]) ^ (((long) i3) * f1313)) ^ ((long) c));
                    i3++;
                    break;
            }
            String str = new String(cArr);
            int i5 = f1311 + 87;
            f1310 = i5 % 128;
            switch (i5 % 2 == 0 ? '[' : 'J') {
                default:
                    int i6 = 31 / 0;
                case 'J':
                    return str;
            }
        }
    }
}
