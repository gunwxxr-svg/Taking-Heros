package com.soomla.traceback.i;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f828;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f829;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f830;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f831;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static byte[] f832;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f833;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String f837 = "";

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f836 = m674(0, -1719746019, 1119764023, (byte) 0, -68).intern();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f838 = true;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f834 = true;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String f835 = null;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aj;-><clinit>()V");
            safedk_aj_clinit_cc73572e1876dbaddc4c26f88bfe4790();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aj;-><clinit>()V");
        }
    }

    static void safedk_aj_clinit_cc73572e1876dbaddc4c26f88bfe4790() {
        f830 = 0;
        f831 = 1;
        f828 = -1119764023;
        f829 = 75;
        f832 = new byte[]{15, -14, -12, 11, 5, 1, 0};
        f833 = 1719746097;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final String m681() {
        String str;
        int i = f831 + 19;
        f830 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                str = this.f837;
                int i2 = 57 / 0;
                break;
            default:
                str = this.f837;
                break;
        }
        int i3 = f830 + 49;
        f831 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m679(String str) {
        int i = f831 + 13;
        f830 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                this.f837 = str;
                int i2 = 5 / 0;
                break;
            default:
                this.f837 = str;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final boolean m680() {
        int i;
        int i2 = f831 + 75;
        f830 = i2 % 128;
        if (i2 % 2 == 0) {
            switch (!TextUtils.isEmpty(this.f837) ? '7' : 'F') {
                case '7':
                    return true;
                default:
                    i = f830 + 7;
                    f831 = i % 128;
                    if (i % 2 == 0) {
                    }
                    return false;
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f837);
        Object[] objArr = null;
        int length = objArr.length;
        switch (!zIsEmpty ? (char) 11 : 'J') {
            case 11:
                return true;
            default:
                i = f830 + 7;
                f831 = i % 128;
                if (i % 2 == 0) {
                }
                return false;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final synchronized String m683() {
        String str;
        int i = f831 + 81;
        f830 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                str = this.f836;
                Object obj = null;
                super.hashCode();
                break;
            default:
                str = this.f836;
                break;
        }
        int i2 = f830 + 75;
        f831 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final synchronized void m682(String str) {
        int i = f830 + 5;
        f831 = i % 128;
        if (i % 2 == 0) {
        }
        this.f836 = str;
        int i2 = f831 + 9;
        f830 = i2 % 128;
        switch (i2 % 2 != 0 ? 'X' : '\f') {
            case 'X':
                Object obj = null;
                super.hashCode();
            default:
                break;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final boolean m685() {
        int i = f831 + 125;
        f830 = i % 128;
        switch (i % 2 != 0 ? '(' : (char) 7) {
            case '(':
                int i2 = 45 / 0;
                break;
        }
        return this.f838;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m677(boolean z) {
        int i = f831 + 27;
        f830 = i % 128;
        if (i % 2 != 0) {
        }
        this.f838 = z;
        int i2 = f830 + 41;
        f831 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final boolean m678() {
        int i = f830 + 89;
        f831 = i % 128;
        switch (i % 2 == 0 ? '\r' : '@') {
            case '@':
                return this.f834;
            default:
                boolean z = this.f834;
                Object[] objArr = null;
                int length = objArr.length;
                return z;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final void m676() {
        int i = f830 + 119;
        f831 = i % 128;
        if (i % 2 == 0) {
        }
        this.f834 = false;
        int i2 = f831 + 87;
        f830 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final String m675() {
        int i = f830 + 119;
        f831 = i % 128;
        if (i % 2 == 0) {
        }
        String str = this.f835;
        int i2 = f831 + 59;
        f830 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m684(String str) {
        int i = f830 + 9;
        f831 = i % 128;
        if (i % 2 == 0) {
        }
        this.f835 = str;
        int i2 = f831 + 115;
        f830 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 86 / 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043 A[PHI: r0
      0x0043: PHI (r0v37 int) = (r0v22 int), (r0v40 int) binds: [B:44:0x00ba, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd A[PHI: r0
      0x00bd: PHI (r0v23 int) = (r0v22 int), (r0v40 int) binds: [B:44:0x00ba, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0032. Please report as an issue. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m674(short s, int i, int i2, byte b, int i3) {
        boolean z;
        int i4;
        int i5;
        int i6;
        short[] sArr = null;
        StringBuilder sb = new StringBuilder();
        int i7 = i3 + f829;
        if (i7 == -1) {
            int i8 = f831 + 33;
            f830 = i8 % 128;
            z = i8 % 2 == 0;
        } else {
            z = false;
        }
        switch (z ? (char) 0 : (char) 1) {
            case 0:
                i4 = f832 == null ? (short) (sArr[f828 + i2] + f829) : (byte) (f832[f828 + i2] + f829);
                break;
            default:
                i4 = i7;
                break;
        }
        if (i4 > 0) {
            int i9 = f830 + 99;
            f831 = i9 % 128;
            switch (i9 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    i5 = ((i2 + i4) - 2) + f828;
                    switch (z ? 'G' : (char) 5) {
                        case 'G':
                            i6 = 1;
                            break;
                        default:
                            i6 = 0;
                            break;
                    }
                    break;
                default:
                    i5 = ((i2 + i4) * 2) / f828;
                    switch (z ? 'S' : (char) 20) {
                        case 20:
                            i6 = 0;
                            break;
                        default:
                            i6 = 1;
                            break;
                    }
                    break;
            }
            int i10 = i5 + i6;
            char c = (char) (f833 + i);
            sb.append(c);
            int i11 = i10;
            int i12 = 1;
            while (i12 < i4) {
                int i13 = f830 + 67;
                f831 = i13 % 128;
                if (i13 % 2 == 0) {
                }
                if (f832 != null) {
                    int i14 = f831 + 89;
                    f830 = i14 % 128;
                    if (i14 % 2 != 0) {
                        i11 += 56;
                        c = (char) (c - (((byte) (f832[i11] - s)) ^ b));
                    } else {
                        i11--;
                        c = (char) (c + (((byte) (f832[i11] + s)) ^ b));
                    }
                } else {
                    i11--;
                    c = (char) (c + (((short) (sArr[i11] + s)) ^ b));
                }
                sb.append(c);
                i12++;
                int i15 = f830 + 113;
                f831 = i15 % 128;
                switch (i15 % 2 == 0 ? (char) 0 : (char) 1) {
                }
            }
        }
        String string = sb.toString();
        int i16 = f830 + 87;
        f831 = i16 % 128;
        if (i16 % 2 == 0) {
        }
        return string;
    }
}
