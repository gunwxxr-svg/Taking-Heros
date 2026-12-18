package com.moat.analytics.mobile.sup;

import android.os.Build;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f504;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f505;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f506;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f507;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f508;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f509;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f510;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f511;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/f;-><clinit>()V");
            safedk_f_clinit_25b6c3470793c444b9e2bbe513f518db();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_25b6c3470793c444b9e2bbe513f518db() {
        f506 = 0;
        f505 = 1;
        f504 = 163;
    }

    f(String str) {
        int i;
        this.f507 = false;
        this.f511 = false;
        this.f510 = false;
        this.f508 = 200;
        this.f509 = 10;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString(m435(269, 2, "\ufff7\t", true, 2).intern());
                boolean zEquals = string.equals(m435(237, 4, "￮\u001a￬￨\u001c￪\u001c￮\u001a￭\u001a\u0018￨\u0017\u001c\u0018￮￨\u0018\u001c\u001c\uffe7￫\uffef\uffe7\u0019￪￦\u0019\uffef￭￪\uffe7￮\u001c\u001a\u0019￭\u001b\uffe7", true, 40).intern());
                boolean zEquals2 = string.equals(m435(229, 13, "￮$\ufff3\uffef\ufff1#\ufff0\ufff4\uffef\ufff7\ufff2\ufff6\ufff7\ufff6$\uffef\"￮\ufff6\u001f\ufff0\"\ufff4\ufff2\ufff7\ufff4\uffef\ufff7\uffef\u001f\ufff3# \u001f#\ufff6$￮\ufff3\ufff7", false, 40).intern());
                if ((string.equals(m435(273, 1, "\u0001\u0000", true, 2).intern()) || zEquals || zEquals2) && !m434(jSONObject) && !m436(jSONObject)) {
                    this.f507 = true;
                    this.f511 = zEquals;
                    this.f510 = zEquals2;
                    if (this.f510) {
                        this.f511 = true;
                    }
                }
                if (jSONObject.has(m435(270, 1, "\ufffe\u0003", true, 2).intern()) && (i = jSONObject.getInt(m435(270, 1, "\ufffe\u0003", true, 2).intern())) >= 100 && i <= 1000) {
                    this.f508 = i;
                }
                if (jSONObject.has(m435(271, 2, "\u0007\ufff9", true, 2).intern())) {
                    this.f509 = jSONObject.getInt(m435(271, 2, "\u0007\ufff9", true, 2).intern());
                }
                if (m433(jSONObject)) {
                    ((i) MoatAnalytics.getInstance()).f552 = true;
                }
            } catch (Exception e) {
                this.f507 = false;
                this.f511 = false;
                this.f508 = 200;
                l.m495(e);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m434(JSONObject jSONObject) {
        try {
            switch (16 > Build.VERSION.SDK_INT ? (char) 1 : (char) 0) {
                case 1:
                    int i = f506 + 97;
                    f505 = i % 128;
                    if (i % 2 == 0) {
                    }
                    return true;
                default:
                    switch (jSONObject.has(m435(267, 1, "\ufffa\u0007", false, 2).intern()) ? (char) 0 : (char) 1) {
                        default:
                            int i2 = f506 + 83;
                            f505 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            JSONArray jSONArray = jSONObject.getJSONArray(m435(267, 1, "\ufffa\u0007", false, 2).intern());
                            int length = jSONArray.length();
                            int i3 = 0;
                            while (true) {
                                switch (i3 < length ? (char) 0 : (char) 1) {
                                    case 1:
                                        break;
                                    default:
                                        if (jSONArray.getInt(i3) == Build.VERSION.SDK_INT) {
                                            return true;
                                        }
                                        i3++;
                                        break;
                                }
                            }
                        case 1:
                            return false;
                    }
                    break;
            }
        } catch (Exception e) {
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean m436(JSONObject jSONObject) {
        int i = f506 + 83;
        f505 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            if (jSONObject.has(m435(267, 2, "\ufff9\b", false, 2).intern())) {
                String strM556 = s.m552().m556();
                JSONArray jSONArray = jSONObject.getJSONArray(m435(267, 2, "\ufff9\b", false, 2).intern());
                int length = jSONArray.length();
                int i2 = 0;
                while (true) {
                    switch (i2 < length ? 'B' : ':') {
                        case 'B':
                            if (!jSONArray.getString(i2).contentEquals(strM556)) {
                                i2++;
                                break;
                            } else {
                                int i3 = f506 + 117;
                                f505 = i3 % 128;
                                switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                                    case 1:
                                        return true;
                                    default:
                                        Object[] objArr = null;
                                        int length2 = objArr.length;
                                        return true;
                                }
                            }
                            break;
                        default:
                            break;
                    }
                    l.m495(e);
                }
            }
        } catch (Exception e) {
            l.m495(e);
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m433(JSONObject jSONObject) {
        try {
            switch (jSONObject.has(m435(265, 2, "\ufffb\u0006", false, 2).intern()) ? 'Q' : '8') {
                case '8':
                    return false;
                default:
                    String strM556 = s.m552().m556();
                    JSONArray jSONArray = jSONObject.getJSONArray(m435(265, 2, "\ufffb\u0006", false, 2).intern());
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        int i2 = f505 + 121;
                        f506 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        switch (jSONArray.getString(i).contentEquals(strM556) ? 'S' : (char) 5) {
                            case 5:
                                break;
                            default:
                                int i3 = f505 + 119;
                                f506 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                return true;
                        }
                    }
                    return false;
            }
        } catch (Exception e) {
            l.m495(e);
            return false;
        }
        l.m495(e);
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final boolean m439() {
        int i = f505 + 109;
        f506 = i % 128;
        if (i % 2 != 0) {
        }
        boolean z = this.f511;
        int i2 = f506 + 19;
        f505 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final boolean m441() {
        boolean z;
        int i = f506 + 95;
        f505 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                z = this.f510;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                z = this.f510;
                break;
        }
        int i2 = f506 + 47;
        f505 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final int m440() {
        int i = f505 + 61;
        f506 = i % 128;
        switch (i % 2 != 0 ? '\b' : 'H') {
            case '\b':
                int i2 = this.f508;
                Object obj = null;
                super.hashCode();
                return i2;
            default:
                return this.f508;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final int m437() {
        int i = f506 + 3;
        f505 = i % 128;
        if (i % 2 == 0) {
        }
        int i2 = this.f509;
        int i3 = f505 + 105;
        f506 = i3 % 128;
        switch (i3 % 2 != 0 ? 'a' : 'N') {
            case 'a':
                int i4 = 94 / 0;
            default:
                return i2;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final int m438() {
        int i;
        switch (this.f507 ? (char) 1 : (char) 0) {
            case 1:
                int i2 = f506 + 1;
                f505 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        i = p.a.f611;
                        break;
                    default:
                        i = p.a.f611;
                        int i3 = 8 / 0;
                        break;
                }
                int i4 = f505 + 75;
                f506 = i4 % 128;
                if (i4 % 2 != 0) {
                }
                return i;
            default:
                return p.a.f612;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m435(int i, int i2, String str, boolean z, int i3) {
        Object charArray;
        char[] cArr;
        int i4;
        int i5 = f505 + 107;
        f506 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
            switch (str != null ? (char) 0 : (char) 1) {
                case 0:
                    charArray = str.toCharArray();
                    break;
                default:
                    charArray = str;
                    break;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = (char[]) charArray;
        char[] cArr3 = new char[i3];
        int i7 = 0;
        while (i7 < i3) {
            int i8 = f506 + 67;
            f505 = i8 % 128;
            if (i8 % 2 == 0) {
                cArr3[i7] = (char) (i >> cArr2[i7]);
                cArr3[i7] = (char) (cArr3[i7] ^ f504);
                i7 += 94;
            } else {
                cArr3[i7] = (char) (cArr2[i7] + i);
                cArr3[i7] = (char) (cArr3[i7] - f504);
                i7++;
            }
        }
        if (i2 > 0) {
            int i9 = f506 + 83;
            f505 = i9 % 128;
            if (i9 % 2 == 0) {
                char[] cArr4 = new char[i3];
                System.arraycopy(cArr3, 1, cArr4, 1, i3);
                System.arraycopy(cArr4, 0, cArr3, i3 * i2, i2);
                System.arraycopy(cArr4, i2, cArr3, 0, i3 >> i2);
            } else {
                char[] cArr5 = new char[i3];
                System.arraycopy(cArr3, 0, cArr5, 0, i3);
                System.arraycopy(cArr5, 0, cArr3, i3 - i2, i2);
                System.arraycopy(cArr5, i2, cArr3, 0, i3 - i2);
            }
        }
        if (z) {
            int i10 = f505 + 15;
            f506 = i10 % 128;
            if (i10 % 2 != 0) {
                cArr = new char[i3];
                i4 = 1;
            } else {
                cArr = new char[i3];
                i4 = 0;
            }
            while (i4 < i3) {
                int i11 = f505 + 39;
                f506 = i11 % 128;
                if (i11 % 2 != 0) {
                    cArr[i4] = cArr3[(i3 * i4) >>> 0];
                    i4 += 41;
                } else {
                    cArr[i4] = cArr3[(i3 - i4) - 1];
                    i4++;
                }
            }
            int i12 = f505 + 17;
            f506 = i12 % 128;
            switch (i12 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    int i13 = 13 / 0;
                    break;
            }
        } else {
            cArr = cArr3;
        }
        return new String(cArr);
    }
}
