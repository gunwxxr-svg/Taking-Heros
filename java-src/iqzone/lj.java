package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: Base64Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
public class lj {
    private static final String a = null;
    private static final char[] b = null;
    private static final byte[] c = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/lj;-><clinit>()V");
            safedk_lj_clinit_ff9e0d7a0853bc0fcca6e7042ff79484();
            startTimeStats.stopMeasure("Liqzone/lj;-><clinit>()V");
        }
    }

    static void safedk_lj_clinit_ff9e0d7a0853bc0fcca6e7042ff79484() {
        int i;
        a = System.getProperty("line.separator");
        b = new char[64];
        int i2 = 0;
        char c2 = 'A';
        while (true) {
            i = i2;
            if (c2 > 'Z') {
                break;
            }
            i2 = i + 1;
            b[i] = c2;
            c2 = (char) (c2 + 1);
        }
        char c3 = 'a';
        while (c3 <= 'z') {
            b[i] = c3;
            c3 = (char) (c3 + 1);
            i++;
        }
        char c4 = '0';
        while (c4 <= '9') {
            b[i] = c4;
            c4 = (char) (c4 + 1);
            i++;
        }
        int i3 = i + 1;
        b[i] = '+';
        int i4 = i3 + 1;
        b[i3] = '/';
        c = new byte[128];
        for (int i5 = 0; i5 < c.length; i5++) {
            c[i5] = -1;
        }
        for (int i6 = 0; i6 < 64; i6++) {
            c[b[i6]] = (byte) i6;
        }
    }

    public static String a(String s) {
        return new String(a(s.getBytes()));
    }

    public static char[] a(byte[] in) {
        return a(in, 0, in.length);
    }

    public static char[] a(byte[] in, int iOff, int iLen) {
        int i1;
        int ip;
        int i2;
        int ip2;
        int oDataLen = ((iLen * 4) + 2) / 3;
        int oLen = ((iLen + 2) / 3) * 4;
        char[] out = new char[oLen];
        int iEnd = iOff + iLen;
        int op = 0;
        int ip3 = iOff;
        while (ip3 < iEnd) {
            int ip4 = ip3 + 1;
            int i0 = in[ip3] & 255;
            if (ip4 < iEnd) {
                ip = ip4 + 1;
                i1 = in[ip4] & 255;
            } else {
                i1 = 0;
                ip = ip4;
            }
            if (ip < iEnd) {
                ip2 = ip + 1;
                i2 = in[ip] & 255;
            } else {
                i2 = 0;
                ip2 = ip;
            }
            int o0 = i0 >>> 2;
            int o1 = ((i0 & 3) << 4) | (i1 >>> 4);
            int o2 = ((i1 & 15) << 2) | (i2 >>> 6);
            int o3 = i2 & 63;
            int op2 = op + 1;
            out[op] = b[o0];
            int op3 = op2 + 1;
            out[op2] = b[o1];
            out[op3] = op3 < oDataLen ? b[o2] : '=';
            int op4 = op3 + 1;
            out[op4] = op4 < oDataLen ? b[o3] : '=';
            op = op4 + 1;
            ip3 = ip2;
        }
        return out;
    }

    public static String b(String s) {
        return new String(c(s));
    }

    public static byte[] c(String s) {
        return a(s.toCharArray());
    }

    public static byte[] a(char[] in) {
        return a(in, 0, in.length);
    }

    public static byte[] a(char[] in, int iOff, int iLen) {
        char c2;
        char c3;
        int ip;
        int op;
        int op2;
        if (iLen % 4 != 0) {
            throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
        }
        while (iLen > 0 && in[(iOff + iLen) - 1] == '=') {
            iLen--;
        }
        int oLen = (iLen * 3) / 4;
        byte[] out = new byte[oLen];
        int iEnd = iOff + iLen;
        int op3 = 0;
        for (int ip2 = iOff; ip2 < iEnd; ip2 = ip) {
            int ip3 = ip2 + 1;
            char c4 = in[ip2];
            int ip4 = ip3 + 1;
            char c5 = in[ip3];
            if (ip4 < iEnd) {
                c2 = in[ip4];
                ip4++;
            } else {
                c2 = 'A';
            }
            if (ip4 < iEnd) {
                ip = ip4 + 1;
                c3 = in[ip4];
            } else {
                c3 = 'A';
                ip = ip4;
            }
            if (c4 > 127 || c5 > 127 || c2 > 127 || c3 > 127) {
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
            int b0 = c[c4];
            int b1 = c[c5];
            int b2 = c[c2];
            int b3 = c[c3];
            if (b0 < 0 || b1 < 0 || b2 < 0 || b3 < 0) {
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
            int o0 = (b0 << 2) | (b1 >>> 4);
            int o1 = ((b1 & 15) << 4) | (b2 >>> 2);
            int o2 = ((b2 & 3) << 6) | b3;
            int op4 = op3 + 1;
            out[op3] = (byte) o0;
            if (op4 < oLen) {
                op = op4 + 1;
                out[op4] = (byte) o1;
            } else {
                op = op4;
            }
            if (op < oLen) {
                op2 = op + 1;
                out[op] = (byte) o2;
            } else {
                op2 = op;
            }
            op3 = op2;
        }
        return out;
    }
}
