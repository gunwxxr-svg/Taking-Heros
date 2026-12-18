package com.soomla.traceback.integrations.admob;

import com.google.android.gms.ads.formats.UnifiedNativeAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;

/* JADX INFO: loaded from: classes5.dex */
abstract class d {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1796;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1797;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1798;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/d;-><clinit>()V");
            safedk_d_clinit_eb6f0acd42f850204738a9b40bc8e7ca();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_eb6f0acd42f850204738a9b40bc8e7ca() {
        f1796 = 0;
        f1797 = 1;
        f1798 = 183;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    abstract Class mo1472() throws ClassNotFoundException;

    d() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r5 == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        return new com.soomla.traceback.integrations.admob.d.c(r1);
     */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.soomla.traceback.integrations.admob.d m1470(boolean r5) {
        /*
            r2 = 1
            r1 = 0
            int r0 = com.soomla.traceback.integrations.admob.d.f1796
            int r0 = r0 + 63
            int r3 = r0 % 128
            com.soomla.traceback.integrations.admob.d.f1797 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L3a
            r0 = 33
        L10:
            switch(r0) {
                case 60: goto L1e;
                default: goto L13;
            }
        L13:
            r0 = 5
            int r0 = r0 / 0
            if (r5 == 0) goto L20
        L18:
            com.soomla.traceback.integrations.admob.d$c r0 = new com.soomla.traceback.integrations.admob.d$c
            r0.<init>(r1)
        L1d:
            return r0
        L1e:
            if (r5 != 0) goto L18
        L20:
            com.soomla.traceback.integrations.admob.d$a r0 = new com.soomla.traceback.integrations.admob.d$a
            r0.<init>(r1)
            int r3 = com.soomla.traceback.integrations.admob.d.f1797
            int r3 = r3 + 123
            int r4 = r3 % 128
            com.soomla.traceback.integrations.admob.d.f1796 = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L3d
        L31:
            switch(r1) {
                case 1: goto L38;
                default: goto L35;
            }
        L35:
            int r1 = r2 / 0
            goto L1d
        L38:
            goto L1d
        L3a:
            r0 = 60
            goto L10
        L3d:
            r1 = r2
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.d.m1470(boolean):com.soomla.traceback.integrations.admob.d");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final boolean m1473() {
        boolean z = true;
        boolean z2 = 0;
        int i = f1796 + 39;
        f1797 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    mo1472();
                    LogUtils.LogDebug(m1471("\u0007\ufff0\u0012\u0005￬\u0011\u0017\b\n\u0015\u0004\u0017\f\u0012\u0011\ufff0\u0004\u0011\u0004\n\b\u0015\ufff6\ufff2\ufff2\ufff0\uffef￤ￃ￤", true, 99, 21555, 87).intern(), m1471("\u0003\uffc1\ufff6\u000f\n\u0007\n\u0006\u0005\uffef\u0002\u0015\n\u0017\u0006￢\u0005\ufff7\n\u0006\u0018\uffc1\u0005\u0006\u0015\u0006\u0004\u0015\u0006\u0005ￏ￢\u0005\u000e\u0010", true, 27, 8386, 75).intern());
                    z = false;
                    break;
                default:
                    mo1472();
                    LogUtils.LogDebug(m1471("\u0007\ufff0\u0012\u0005￬\u0011\u0017\b\n\u0015\u0004\u0017\f\u0012\u0011\ufff0\u0004\u0011\u0004\n\b\u0015\ufff6\ufff2\ufff2\ufff0\uffef￤ￃ￤", false, 22, 276, 30).intern(), m1471("\u0003\uffc1\ufff6\u000f\n\u0007\n\u0006\u0005\uffef\u0002\u0015\n\u0017\u0006￢\u0005\ufff7\n\u0006\u0018\uffc1\u0005\u0006\u0015\u0006\u0004\u0015\u0006\u0005ￏ￢\u0005\u000e\u0010", false, 31, 278, 35).intern());
                    break;
            }
            int i2 = f1797 + 105;
            f1796 = i2 % 128;
            z2 = i2 % 2;
            if (z2 != 0) {
            }
            return z;
        } catch (Throwable th) {
            LogUtils.LogDebug(m1471("\u0007\ufff0\u0012\u0005￬\u0011\u0017\b\n\u0015\u0004\u0017\f\u0012\u0011\ufff0\u0004\u0011\u0004\n\b\u0015\ufff6\ufff2\ufff2\ufff0\uffef￤ￃ￤", z2, 22, 276, 30).intern(), m1471("\u0004\u0011\u000f\u0006￣\uffd0\u0007\u000e\u0004\u0003\u000e\u000b\u0003\u0018\u0003ￂ\u0016\u0011\u0010ￂ\u0019\u0007\u000b\ufff8\u0006￣\u0007\u0018\u000b\u0016\u0003\ufff0\u0006\u0007\u000b\b\u000b\u0010\ufff7ￂ", z, 5, 277, 40).intern());
            return z2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class c extends d {
        private c() {
        }

        /* synthetic */ c(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.admob.d
        /* JADX INFO: renamed from: ˋ */
        final Class mo1472() {
            return UnifiedNativeAdView.class;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class a extends d {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f1799;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f1800;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f1801;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/d$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/d$a;-><clinit>()V");
                safedk_d$a_clinit_4b816dede3d2bc804417333ede94f01d();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/d$a;-><clinit>()V");
            }
        }

        static void safedk_d$a_clinit_4b816dede3d2bc804417333ede94f01d() {
            f1799 = 0;
            f1801 = 1;
            f1800 = 84;
        }

        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.admob.d
        /* JADX INFO: renamed from: ˋ */
        final Class mo1472() throws ClassNotFoundException {
            Class<?> cls;
            int i = f1801 + 31;
            f1799 = i % 128;
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    cls = Class.forName(m1474("\b\u0005\b\r\ufff4ￍ\u0012\u0013\u0000\f\u0011\u000e\u0005ￍ\u0012\u0003\u0000ￍ\u0012\f\u0006ￍ\u0003\b\u000e\u0011\u0003\r\u0000ￍ\u0004\u000b\u0006\u000e\u000e\u0006ￍ\f\u000e\u0002\u0016\u0004\b\ufff5\u0003￠\u0004\u0015\b\u0013\u0000￭\u0003\u0004", true, 40, 181, 54).intern());
                    break;
                default:
                    cls = Class.forName(m1474("\b\u0005\b\r\ufff4ￍ\u0012\u0013\u0000\f\u0011\u000e\u0005ￍ\u0012\u0003\u0000ￍ\u0012\f\u0006ￍ\u0003\b\u000e\u0011\u0003\r\u0000ￍ\u0004\u000b\u0006\u000e\u000e\u0006ￍ\f\u000e\u0002\u0016\u0004\b\ufff5\u0003￠\u0004\u0015\b\u0013\u0000￭\u0003\u0004", true, 112, 20525, 59).intern());
                    break;
            }
            int i2 = f1799 + 109;
            f1801 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                default:
                    Object obj = null;
                    super.hashCode();
                case 0:
                    return cls;
            }
        }

        /* JADX WARN: Switch 'out' block B:6:0x000d for B:8:0x0011 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static String m1474(String str, boolean z, int i, int i2, int i3) {
            char[] cArr;
            int i4;
            int i5;
            int i6 = 0;
            char[] charArray = str != null ? str.toCharArray() : str;
            char[] cArr2 = new char[i3];
            int i7 = 0;
            while (true) {
                switch (i7 < i3 ? (char) 31 : (char) 23) {
                    case 31:
                        int i8 = f1799 + 3;
                        f1801 = i8 % 128;
                        switch (i8 % 2 == 0 ? (char) 0 : (char) 1) {
                            case 0:
                                cArr2[i7] = (char) (charArray[i7] * i2);
                                cArr2[i7] = (char) (cArr2[i7] * f1800);
                                i5 = i7 + 123;
                                break;
                            default:
                                cArr2[i7] = (char) (charArray[i7] + i2);
                                cArr2[i7] = (char) (cArr2[i7] - f1800);
                                i5 = i7 + 1;
                                break;
                        }
                        i7 = i5;
                        break;
                }
                switch (i <= 0 ? (char) 0 : (char) 1) {
                    case 1:
                        char[] cArr3 = new char[i3];
                        System.arraycopy(cArr2, 0, cArr3, 0, i3);
                        System.arraycopy(cArr3, 0, cArr2, i3 - i, i);
                        System.arraycopy(cArr3, i, cArr2, 0, i3 - i);
                        break;
                }
                switch (z ? '4' : 'J') {
                    case '4':
                        cArr = new char[i3];
                        while (true) {
                            switch (i6 < i3 ? '#' : ',') {
                                case ',':
                                    break;
                                default:
                                    int i9 = f1799 + 41;
                                    f1801 = i9 % 128;
                                    if (i9 % 2 == 0) {
                                        cArr[i6] = cArr2[(i3 % i6) >> 1];
                                        i4 = i6 + 126;
                                    } else {
                                        cArr[i6] = cArr2[(i3 - i6) - 1];
                                        i4 = i6 + 1;
                                    }
                                    i6 = i4;
                                    break;
                            }
                        }
                        break;
                    default:
                        cArr = cArr2;
                        break;
                }
                return new String(cArr);
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1471(String str, boolean z, int i, int i2, int i3) {
        char[] charArray;
        char[] cArr;
        if (str != null) {
            int i4 = f1796 + 45;
            f1797 = i4 % 128;
            switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    charArray = str.toCharArray();
                    break;
                default:
                    charArray = str.toCharArray();
                    Object obj = null;
                    super.hashCode();
                    break;
            }
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        char[] cArr3 = new char[i3];
        int i5 = 0;
        while (true) {
            switch (i5 < i3 ? (char) 1 : (char) 0) {
                case 1:
                    cArr3[i5] = (char) (cArr2[i5] + i2);
                    cArr3[i5] = (char) (cArr3[i5] - f1798);
                    i5++;
                    break;
                default:
                    switch (i > 0 ? (char) 0 : (char) 1) {
                        case 0:
                            int i6 = f1797 + 79;
                            f1796 = i6 % 128;
                            if (i6 % 2 != 0) {
                                char[] cArr4 = new char[i3];
                                System.arraycopy(cArr3, 0, cArr4, 0, i3);
                                System.arraycopy(cArr4, 1, cArr3, i3 / i, i);
                                System.arraycopy(cArr4, i, cArr3, 1, i3 << i);
                            } else {
                                char[] cArr5 = new char[i3];
                                System.arraycopy(cArr3, 0, cArr5, 0, i3);
                                System.arraycopy(cArr5, 0, cArr3, i3 - i, i);
                                System.arraycopy(cArr5, i, cArr3, 0, i3 - i);
                            }
                            break;
                    }
                    switch (z ? '+' : (char) 14) {
                        case 14:
                            cArr = cArr3;
                            break;
                        default:
                            cArr = new char[i3];
                            for (int i7 = 0; i7 < i3; i7++) {
                                int i8 = f1796 + 79;
                                f1797 = i8 % 128;
                                if (i8 % 2 == 0) {
                                }
                                cArr[i7] = cArr3[(i3 - i7) - 1];
                            }
                            break;
                    }
                    return new String(cArr);
            }
        }
    }
}
