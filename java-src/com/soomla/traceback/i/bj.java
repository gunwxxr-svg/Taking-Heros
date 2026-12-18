package com.soomla.traceback.i;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.keeva.Keeva;
import com.soomla.keeva.KeevaConfig;
import com.soomla.traceback.LogUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class bj {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1302;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1303;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f1304;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Keeva f1305;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bj;-><clinit>()V");
            safedk_bj_clinit_ad0aee9061e821b41337111fb89a3eef();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bj;-><clinit>()V");
        }
    }

    static void safedk_bj_clinit_ad0aee9061e821b41337111fb89a3eef() {
        f1303 = 0;
        f1302 = 1;
        f1304 = 7588394164042913887L;
    }

    public bj(Context context, String str, String str2) {
        KeevaConfig.logDebug |= LogUtils.logDebug;
        this.f1305 = new Keeva(context, str, str2);
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final int m949(String str) {
        int iCountForNonEncryptedQuery;
        int i = f1303 + 43;
        f1302 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                iCountForNonEncryptedQuery = this.f1305.countForNonEncryptedQuery(str);
                break;
            default:
                iCountForNonEncryptedQuery = this.f1305.countForNonEncryptedQuery(str);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1302 + 67;
        f1303 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return iCountForNonEncryptedQuery;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final HashMap<String, String> m945(String str) {
        int i = f1303 + 79;
        f1302 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                return this.f1305.getForNonEncryptedQuery(str);
            default:
                HashMap<String, String> forNonEncryptedQuery = this.f1305.getForNonEncryptedQuery(str);
                Object[] objArr = null;
                int length = objArr.length;
                return forNonEncryptedQuery;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final HashMap<String, String> m947(String str, int i) {
        int i2 = f1302 + 3;
        f1303 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        HashMap<String, String> forNonEncryptedQuery = this.f1305.getForNonEncryptedQuery(str, i);
        int i3 = f1302 + 67;
        f1303 = i3 % 128;
        switch (i3 % 2 != 0 ? ')' : 'P') {
            default:
                Object obj = null;
                super.hashCode();
            case 'P':
                return forNonEncryptedQuery;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final String m948(String str) {
        int i = f1303 + 67;
        f1302 = i % 128;
        switch (i % 2 == 0 ? 'R' : '4') {
            case 'R':
                String forNonEncryptedKey = this.f1305.getForNonEncryptedKey(str);
                Object obj = null;
                super.hashCode();
                return forNonEncryptedKey;
            default:
                return this.f1305.getForNonEncryptedKey(str);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m943(String str) {
        int i = f1303 + 101;
        f1302 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1305.removeForNonEncryptedKey(str);
        int i2 = f1302 + 61;
        f1303 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m950(String str, String str2) {
        int i = f1303 + 59;
        f1302 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1305.putForNonEncryptedKey(str, str2);
        int i2 = f1302 + 93;
        f1303 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m944(String str, String str2) {
        this.f1305.putForNonEncryptedKey(str, str2);
        this.f1305.putForNonEncryptedKey(new StringBuilder().append(str).append(m942("ꊃ竲鴵㾷删\uf4a4\u1738ꦺ찣溥脵⎛").intern()).toString(), Long.toString(bt.m1070()));
        int i = f1302 + 123;
        f1303 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if ((com.soomla.traceback.i.bt.m1070() | java.lang.Long.parseLong(r2)) >= r8) goto L12;
     */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m946(java.lang.String r7, long r8) {
        /*
            r6 = this;
            r0 = 83
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r2 = "ꊃ竲鴵㾷删\uf4a4\u1738ꦺ찣溥脵⎛"
            java.lang.String r2 = m942(r2)
            java.lang.String r2 = r2.intern()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.soomla.keeva.Keeva r2 = r6.f1305
            java.lang.String r2 = r2.getForNonEncryptedKey(r1)
            if (r2 == 0) goto L6b
            r1 = 2
        L27:
            switch(r1) {
                case 76: goto L48;
                default: goto L2a;
            }
        L2a:
            int r1 = com.soomla.traceback.i.bj.f1302
            int r1 = r1 + 61
            int r3 = r1 % 128
            com.soomla.traceback.i.bj.f1303 = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L6e
            r1 = 17
        L38:
            switch(r1) {
                case 83: goto L57;
                default: goto L3b;
            }
        L3b:
            long r0 = com.soomla.traceback.i.bt.m1070()
            long r2 = java.lang.Long.parseLong(r2)
            long r0 = r0 | r2
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 < 0) goto L69
        L48:
            r0 = 1
            int r1 = com.soomla.traceback.i.bj.f1302
            int r1 = r1 + 89
            int r2 = r1 % 128
            com.soomla.traceback.i.bj.f1303 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L55
        L55:
        L56:
            return r0
        L57:
            long r4 = com.soomla.traceback.i.bt.m1070()
            long r2 = java.lang.Long.parseLong(r2)
            long r2 = r4 - r2
            int r1 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r1 < 0) goto L70
        L65:
            switch(r0) {
                case 95: goto L69;
                default: goto L68;
            }
        L68:
            goto L48
        L69:
            r0 = 0
            goto L56
        L6b:
            r1 = 76
            goto L27
        L6e:
            r1 = r0
            goto L38
        L70:
            r0 = 95
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bj.m946(java.lang.String, long):boolean");
    }

    /* JADX WARN: Switch 'out' block B:10:0x0025 for B:13:0x002a already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m942(String str) {
        char[] charArray;
        if (str != null) {
            int i = f1302 + 57;
            f1303 = i % 128;
            switch (i % 2 != 0 ? (char) 29 : '4') {
                case '4':
                    charArray = str.toCharArray();
                    break;
                default:
                    charArray = str.toCharArray();
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        char c = cArr[0];
        char[] cArr2 = new char[cArr.length - 1];
        int i2 = 1;
        while (true) {
            switch (i2 < cArr.length ? 'H' : 'X') {
                case 'H':
                    int i3 = f1303 + 71;
                    f1302 = i3 % 128;
                    switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 0:
                            cArr2[i2 << 1] = (char) (((long) (cArr[i2] | (i2 * c))) ^ f1304);
                            i2 += 7;
                            break;
                        default:
                            cArr2[i2 - 1] = (char) (((long) (cArr[i2] ^ (i2 * c))) ^ f1304);
                            i2++;
                            break;
                    }
                    break;
            }
            return new String(cArr2);
        }
    }
}
