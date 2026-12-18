package com.soomla.traceback.integrations.applovin;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.upsight.mediation.al.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes3.dex */
final class j extends f {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2065;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char[] f2066;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2067;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/j;-><clinit>()V");
            safedk_j_clinit_27141658f95cf2d9209fa8a47c138312();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_27141658f95cf2d9209fa8a47c138312() {
        f2067 = 0;
        f2065 = 1;
        f2066 = new char[]{'`', 198, 201, 196, 197, 199, 191, 190, ' ', 'W', 'k', 'o', 'r', ']', '^', 'p', 26, '1', '/', '/', '0', '+', 'M', 'K', 'R', 'N', 'L', 'N', '!', 'C', 'C', 'D', 'I', 27, '2', '0', '0', '/', 25, '0', '1', '1', '2'};
    }

    j(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.integrations.applovin.f, com.soomla.traceback.IConnector
    public final void initialize() {
        super.initialize();
        addAdListener(new g(this));
        int i = f2065 + 23;
        f2067 = i % 128;
        if (i % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorName() {
        int i = f2065 + 119;
        f2067 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return m1623(new int[]{0, 8, 87, 7}, "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001", true).intern();
            default:
                return m1623(new int[]{0, 8, 87, 7}, "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001", false).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorDisplayName() {
        String strIntern;
        int i = f2067 + 83;
        f2065 = i % 128;
        switch (i % 2 == 0 ? '$' : '=') {
            case '$':
                strIntern = m1623(new int[]{8, 8, 0, 1}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", true).intern();
                break;
            default:
                strIntern = m1623(new int[]{8, 8, 0, 1}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", true).intern();
                break;
        }
        int i2 = f2067 + 19;
        f2065 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 49 / 0;
            case 0:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorVersion() {
        int i = f2065 + 77;
        f2067 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1623(new int[]{16, 5, 0, 5}, "\u0000\u0000\u0000\u0000\u0001", true).intern();
        int i2 = f2065 + 3;
        f2067 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getSdkVersion() {
        int i = f2065 + 21;
        f2067 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            String str = (String) AppLovinSdk.class.getDeclaredField(m1623(new int[]{21, 7, 0, 0}, "\u0000\u0001\u0001\u0001\u0000\u0000\u0001", false).intern()).get(null);
            int i2 = f2067 + 59;
            f2065 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return str;
        } catch (Exception e) {
            return null;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinAgentVersion() {
        int i = f2067 + 37;
        f2065 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1623(new int[]{28, 5, 20, 4}, "\u0000\u0000\u0000\u0001\u0001", true).intern();
        int i2 = f2065 + 93;
        f2067 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 19 : 'U') {
            default:
                int i3 = 16 / 0;
            case 'U':
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinSdkVersion() {
        int i = f2067 + 3;
        f2065 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1623(new int[]{33, 5, 0, 5}, "\u0000\u0000\u0000\u0000\u0000", false).intern();
        int i2 = f2067 + 15;
        f2065 = i2 % 128;
        switch (i2 % 2 == 0 ? '4' : ';') {
            case '4':
                Object obj = null;
                super.hashCode();
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMaxSdkVersion() {
        int i = f2065 + 11;
        f2067 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1623(new int[]{38, 5, 0, 0}, "\u0000\u0000\u0000\u0000\u0000", true).intern();
        int i2 = f2067 + 75;
        f2065 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1623(int[] iArr, String str, boolean z) {
        char[] cArr;
        char[] cArr2;
        int i = 1;
        byte[] bytes = str != null ? str.getBytes("ISO-8859-1") : str;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr3 = new char[i3];
        System.arraycopy(f2066, i2, cArr3, 0, i3);
        switch (bytes != null ? 'Q' : '?') {
            case 'Q':
                cArr = new char[i3];
                char c = 0;
                for (int i6 = 0; i6 < i3; i6++) {
                    if (bytes[i6] == 1) {
                        cArr[i6] = (char) (((cArr3[i6] << 1) + 1) - c);
                        int i7 = f2067 + 17;
                        f2065 = i7 % 128;
                        if (i7 % 2 == 0) {
                        }
                    } else {
                        cArr[i6] = (char) ((cArr3[i6] << 1) - c);
                    }
                    c = cArr[i6];
                }
                break;
            default:
                cArr = cArr3;
                break;
        }
        switch (i5 > 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i8 = f2067 + 39;
                f2065 = i8 % 128;
                if (i8 % 2 == 0) {
                    char[] cArr4 = new char[i3];
                    System.arraycopy(cArr, 1, cArr4, 1, i3);
                    System.arraycopy(cArr4, 0, cArr, i3 << i5, i5);
                    System.arraycopy(cArr4, i5, cArr, 0, i3 % i5);
                } else {
                    char[] cArr5 = new char[i3];
                    System.arraycopy(cArr, 0, cArr5, 0, i3);
                    System.arraycopy(cArr5, 0, cArr, i3 - i5, i5);
                    System.arraycopy(cArr5, i5, cArr, 0, i3 - i5);
                }
                break;
        }
        if (z) {
            int i9 = f2067 + 93;
            f2065 = i9 % 128;
            switch (i9 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    cArr2 = new char[i3];
                    i = 0;
                    break;
                default:
                    cArr2 = new char[i3];
                    break;
            }
            while (i < i3) {
                int i10 = f2067 + 49;
                f2065 = i10 % 128;
                if (i10 % 2 == 0) {
                }
                cArr2[i] = cArr[(i3 - i) - 1];
                i++;
            }
        } else {
            cArr2 = cArr;
        }
        if (i4 > 0) {
            for (int i11 = 0; i11 < i3; i11++) {
                cArr2[i11] = (char) (cArr2[i11] - iArr[2]);
            }
        }
        return new String(cArr2);
    }
}
