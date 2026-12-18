package com.mintegral.msdk.base.utils;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CommonMVEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i {
    private static Map<Character, Character> a;
    private static final char[] b = null;
    private static char[] c;
    private static final byte[] d = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/i;-><clinit>()V");
            safedk_i_clinit_3e85721c02ad42135dfe7db58f3111d2();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_3e85721c02ad42135dfe7db58f3111d2() {
        b = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        HashMap map = new HashMap();
        a = map;
        map.put('A', 'v');
        a.put('B', 'S');
        a.put('C', 'o');
        a.put('D', 'a');
        a.put('E', 'j');
        a.put('F', 'c');
        a.put('G', '7');
        a.put('H', 'd');
        a.put('I', 'R');
        a.put('J', 'z');
        a.put('K', 'p');
        a.put('L', 'W');
        a.put('M', 'i');
        a.put('N', 'f');
        a.put('O', 'G');
        a.put('P', 'y');
        a.put('Q', 'N');
        a.put('R', 'x');
        a.put('S', 'Z');
        a.put('T', 'n');
        a.put('U', 'V');
        a.put('V', '5');
        a.put('W', 'k');
        a.put('X', '+');
        a.put('Y', 'D');
        a.put('Z', 'H');
        a.put('a', 'L');
        a.put('b', 'Y');
        a.put('c', 'h');
        a.put('d', 'J');
        a.put('e', '4');
        a.put('f', '6');
        a.put('g', 'l');
        a.put('h', 't');
        a.put('i', '0');
        a.put('j', 'U');
        a.put('k', '3');
        a.put('l', 'Q');
        a.put('m', 'r');
        a.put('n', 'g');
        a.put('o', 'E');
        a.put('p', 'u');
        a.put('q', 'q');
        a.put('r', '8');
        a.put('s', 's');
        a.put('t', 'w');
        a.put('u', '/');
        a.put('v', 'X');
        a.put('w', 'M');
        a.put('x', 'e');
        a.put('y', 'B');
        a.put('z', 'A');
        a.put('0', 'T');
        a.put('1', '2');
        a.put('2', 'F');
        a.put('3', 'b');
        a.put('4', '9');
        a.put('5', 'P');
        a.put('6', '1');
        a.put('7', 'O');
        a.put('8', 'I');
        a.put('9', 'K');
        a.put('+', 'm');
        a.put('/', 'C');
        c = new char[b.length];
        for (int i = 0; i < b.length; i++) {
            c[i] = a.get(Character.valueOf(b[i])).charValue();
        }
        d = new byte[128];
        for (int i2 = 0; i2 < d.length; i2++) {
            d[i2] = 127;
        }
        for (int i3 = 0; i3 < c.length; i3++) {
            d[c[i3]] = (byte) i3;
        }
    }

    private static int a(char[] cArr, byte[] bArr, int i) {
        int i2 = 1;
        try {
            char c2 = cArr[3] == '=' ? (char) 2 : (char) 3;
            if (cArr[2] == '=') {
                c2 = 1;
            }
            byte b2 = d[cArr[0]];
            byte b3 = d[cArr[1]];
            byte b4 = d[cArr[2]];
            byte b5 = d[cArr[3]];
            switch (c2) {
                case 2:
                    bArr[i] = (byte) (((b2 << 2) & 252) | ((b3 >> 4) & 3));
                    bArr[i + 1] = (byte) (((b3 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b4 >> 2) & 15));
                    i2 = 2;
                    break;
                case 3:
                    int i3 = i + 1;
                    bArr[i] = (byte) (((b2 << 2) & 252) | ((b3 >> 4) & 3));
                    bArr[i3] = (byte) (((b3 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b4 >> 2) & 15));
                    bArr[i3 + 1] = (byte) (((b4 << 6) & PsExtractor.AUDIO_STREAM) | (b5 & 63));
                    i2 = 3;
                    break;
                default:
                    bArr[i] = (byte) (((b2 << 2) & 252) | ((b3 >> 4) & 3));
                    break;
            }
            return i2;
        } catch (Exception e) {
            return 0;
        }
    }

    public static String a(String str) {
        byte[] bArrC = c(str);
        if (bArrC == null || bArrC.length <= 0) {
            return null;
        }
        return new String(bArrC);
    }

    private static byte[] c(String str) {
        int i;
        try {
            int length = str.length();
            char[] cArr = new char[length < 259 ? length : 259];
            byte[] bArr = new byte[((length >> 2) * 3) + 3];
            int i2 = 0;
            int iA = 0;
            int i3 = 0;
            while (i2 < length) {
                if (i2 + 256 <= length) {
                    str.getChars(i2, i2 + 256, cArr, i3);
                    i = i3 + 256;
                } else {
                    str.getChars(i2, length, cArr, i3);
                    i = (length - i2) + i3;
                }
                int i4 = i3;
                for (int i5 = i3; i5 < i; i5++) {
                    char c2 = cArr[i5];
                    if (c2 == '=' || (c2 < d.length && d[c2] != 127)) {
                        int i6 = i4 + 1;
                        cArr[i4] = c2;
                        if (i6 == 4) {
                            iA += a(cArr, bArr, iA);
                            i4 = 0;
                        } else {
                            i4 = i6;
                        }
                    }
                }
                i2 += 256;
                i3 = i4;
            }
            if (iA == bArr.length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iA];
            System.arraycopy(bArr, 0, bArr2, 0, iA);
            return bArr2;
        } catch (Exception e) {
            return null;
        }
    }

    public static String b(String str) {
        byte[] bytes = str.getBytes();
        return a(bytes, bytes.length);
    }

    private static String a(byte[] bArr, int i) {
        int i2;
        if (i <= 0) {
            return "";
        }
        try {
            char[] cArr = new char[((i / 3) << 2) + 4];
            int i3 = 0;
            int i4 = 0;
            while (i >= 3) {
                int i5 = ((bArr[i4] & 255) << 16) + ((bArr[i4 + 1] & 255) << 8) + (bArr[i4 + 2] & 255);
                int i6 = i3 + 1;
                cArr[i3] = c[i5 >> 18];
                int i7 = i6 + 1;
                cArr[i6] = c[(i5 >> 12) & 63];
                int i8 = i7 + 1;
                cArr[i7] = c[(i5 >> 6) & 63];
                i3 = i8 + 1;
                cArr[i8] = c[i5 & 63];
                i -= 3;
                i4 += 3;
            }
            if (i == 1) {
                int i9 = bArr[i4] & 255;
                int i10 = i3 + 1;
                cArr[i3] = c[i9 >> 2];
                int i11 = i10 + 1;
                cArr[i10] = c[(i9 << 4) & 63];
                int i12 = i11 + 1;
                cArr[i11] = '=';
                cArr[i12] = '=';
                i2 = i12 + 1;
            } else {
                if (i == 2) {
                    int i13 = ((bArr[i4] & 255) << 8) + (bArr[i4 + 1] & 255);
                    int i14 = i3 + 1;
                    cArr[i3] = c[i13 >> 10];
                    int i15 = i14 + 1;
                    cArr[i14] = c[(i13 >> 4) & 63];
                    int i16 = i15 + 1;
                    cArr[i15] = c[(i13 << 2) & 63];
                    i3 = i16 + 1;
                    cArr[i16] = '=';
                }
                i2 = i3;
            }
            return new String(cArr, 0, i2);
        } catch (Exception e) {
            return null;
        }
    }
}
