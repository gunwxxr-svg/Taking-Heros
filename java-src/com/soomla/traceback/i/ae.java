package com.soomla.traceback.i;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class ae {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean f741;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static char[] f742;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean f743;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static int f744;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String f745;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f746;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f747;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String f749 = m601(null, "\u008d\u0088\u008b\u008c\u0089\u0089\u0084\u008b\u0082\u008a\u0089\u0083\u0087\u0088\u0087\u0082\u0086\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f748 = m601(null, "\u008d\u0088\u008b\u008c\u0089\u0089\u0084\u008b\u0084\u0082\u0087\u0084\u0084\u008d\u0086\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f751 = m601(null, "\u008f\u0092\u008b\u0091\u0090\u008b\u0090\u008e\u008d\u008f\u0087\u008e\u008d\u008a\u0082", null, 127).intern();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String f750 = m601(null, "\u008f\u0092\u008b\u0091\u0090\u008b\u0082\u0084\u0087\u0082", null, 127).intern();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ae;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ae;-><clinit>()V");
            safedk_ae_clinit_4cb4ba38b52909d7465f235cfdfd122d();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ae;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static String m600() {
        int i = f744 + 43;
        f747 = i % 128;
        if (i % 2 != 0) {
        }
        String str = f745;
        int i2 = f744 + 85;
        f747 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final String m604(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        switch (this.f749 != null ? 'X' : 'W') {
            case 'X':
                int i = f744 + 125;
                f747 = i % 128;
                if (i % 2 != 0) {
                }
                str2 = this.f749;
                break;
            default:
                str2 = "";
                break;
        }
        StringBuilder sbAppend = sb.append(str2).append(m601(null, "\u0086", null, 127).intern());
        switch (str != null ? (char) 23 : 'c') {
            case 'c':
                str = "";
                break;
            default:
                int i2 = f747 + 25;
                f744 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                break;
        }
        return sbAppend.append(str).toString();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final String m606() {
        int i = f747 + 3;
        f744 = i % 128;
        if (i % 2 == 0) {
        }
        String str = this.f749;
        int i2 = f747 + 59;
        f744 = i2 % 128;
        switch (i2 % 2 == 0 ? '[' : 'B') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 'B':
                return str;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final String m603() {
        String str;
        int i = f747 + 35;
        f744 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                str = this.f748;
                break;
            default:
                str = this.f748;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f747 + 11;
        f744 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m602(String str) {
        int i = f747 + 45;
        f744 = i % 128;
        if (i % 2 == 0) {
        }
        this.f749 = str;
        int i2 = f747 + 37;
        f744 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m607(String str) {
        int i = f747 + 65;
        f744 = i % 128;
        switch (i % 2 == 0 ? 'S' : '#') {
            case 'S':
                this.f748 = str;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                this.f748 = str;
                break;
        }
        int i2 = f744 + 77;
        f747 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final String m605() {
        int i = f744 + 79;
        f747 = i % 128;
        if (i % 2 != 0) {
        }
        String str = this.f751;
        int i2 = f744 + 65;
        f747 = i2 % 128;
        switch (i2 % 2 != 0 ? '+' : ':') {
            case '+':
                int i3 = 71 / 0;
            default:
                return str;
        }
    }

    static void safedk_ae_clinit_4cb4ba38b52909d7465f235cfdfd122d() {
        f747 = 0;
        f744 = 1;
        f742 = new char[]{293, 305, 301, 304, 247, 236, 290, 297, 300, 303, 235, 298, 286, 288, 287, 296, 307, 289, 238, 258, 256, 308, 250, 268, 271, 244, 257, 222, 233};
        f741 = true;
        f743 = true;
        f746 = PsExtractor.PRIVATE_STREAM_1;
        f745 = m601(null, "\u009d\u009c\u009b\u009a\u0099\u0098\u0097\u0096\u0089\u0095\u0092\u008d\u0094\u0092\u0093", null, 127).intern();
        int i = f744 + 121;
        f747 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:20:0x0041 for B:22:0x0045 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m601(int[] iArr, String str, String str2, int i) {
        int length;
        char[] cArr;
        char[] charArray = str2 != null ? str2.toCharArray() : str2;
        byte[] bytes = str != null ? str.getBytes("ISO-8859-1") : str;
        char[] cArr2 = f742;
        int i2 = f746;
        switch (f741 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = f747 + 77;
                f744 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                int length2 = bytes.length;
                char[] cArr3 = new char[length2];
                for (int i4 = 0; i4 < length2; i4++) {
                    cArr3[i4] = (char) (cArr2[bytes[(length2 - 1) - i4] + i] - i2);
                }
                return new String(cArr3);
            default:
                if (f743) {
                    int i5 = f744 + 73;
                    f747 = i5 % 128;
                    if (i5 % 2 != 0) {
                        length = charArray.length;
                        cArr = new char[length];
                    } else {
                        length = charArray.length;
                        cArr = new char[length];
                    }
                    int i6 = f744 + 43;
                    f747 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    int i7 = 0;
                    while (true) {
                        switch (i7 < length ? '*' : '$') {
                            case '*':
                                int i8 = f747 + 113;
                                f744 = i8 % 128;
                                if (i8 % 2 == 0) {
                                    cArr[i7] = (char) (cArr2[charArray[(length >>> 1) + i7] % i] % i2);
                                    i7 += 50;
                                } else {
                                    cArr[i7] = (char) (cArr2[charArray[(length - 1) - i7] - i] - i2);
                                    i7++;
                                }
                                break;
                        }
                        return new String(cArr);
                    }
                }
                int length3 = iArr.length;
                char[] cArr4 = new char[length3];
                int i9 = 0;
                while (true) {
                    switch (i9 < length3 ? (char) 0 : (char) 1) {
                        case 0:
                            cArr4[i9] = (char) (cArr2[iArr[(length3 - 1) - i9] - i] - i2);
                            i9++;
                            break;
                        default:
                            return new String(cArr4);
                    }
                }
                break;
        }
    }
}
