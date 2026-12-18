package com.soomla.traceback.integrations.vungle;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.vungle.warren.network.VungleApiClient;
import java.lang.reflect.Field;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends d {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char[] f2662;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2663;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2664;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/i;-><clinit>()V");
            safedk_i_clinit_82b9a789b4b9ae05309c5d57e7e38636();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_82b9a789b4b9ae05309c5d57e7e38636() {
        f2663 = 0;
        f2664 = 1;
        f2662 = new char[]{'6', 'i', 'j', 'q', 'u', 'm', '5', 'n', 'o', 'p', 'w', 'k', 23, '/', '/', '2', '5', 23, 'z', 259, 271, 264, 263, 262, 241, 245, 261, 267, 274, 268, '+', 'e', 'q', 'j', 'i', 'h', 'T', '[', 'p', 'l', 'f', 24, '/', '/', '/', '0', 23, '1', '2', '/', '/', 24, '/', '0', '0', '2', '6'};
    }

    public i(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.integrations.vungle.d, com.soomla.traceback.IConnector
    public final void initialize() {
        super.initialize();
        addAdListener(new j(this));
        int i = f2663 + 53;
        f2664 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorName() {
        int i = f2664 + 93;
        f2663 = i % 128;
        switch (i % 2 != 0 ? (char) 2 : (char) 24) {
            case 24:
                break;
        }
        return m2004(new int[]{0, 6, 0, 5}, true, "\u0000\u0001\u0001\u0001\u0001\u0001").intern();
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorDisplayName() {
        int i = f2663 + 89;
        f2664 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m2004(new int[]{6, 6, 6, 0}, true, "\u0001\u0001\u0001\u0001\u0001\u0001").intern();
        int i2 = f2664 + 121;
        f2663 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorVersion() {
        int i = f2664 + 75;
        f2663 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m2004(new int[]{12, 5, 0, 4}, false, "\u0000\u0000\u0000\u0000\u0000").intern();
        int i2 = f2663 + 35;
        f2664 = i2 % 128;
        switch (i2 % 2 == 0 ? '!' : (char) 30) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 30:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getSdkVersion() {
        int i = f2663 + 105;
        f2664 = i % 128;
        if (i % 2 == 0) {
        }
        String strMo1981 = mo1981();
        switch (strMo1981 != null ? '!' : '+') {
            case '!':
                int i2 = f2664 + 19;
                f2663 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        return strMo1981.split(m2004(new int[]{17, 1, 0, 1}, false, "\u0001").intern())[1];
                    default:
                        return strMo1981.split(m2004(new int[]{17, 1, 0, 1}, true, "\u0001").intern())[1];
                }
            default:
                int i3 = f2663 + 109;
                f2664 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                return null;
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.d
    /* JADX INFO: renamed from: ˎ */
    public final String mo1981() {
        int i = f2664 + 119;
        f2663 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            Iterator<Field> it = getAgent().getFields(VungleApiClient.class, getAgent().createFieldDefBuilder().setTypeToFind(String.class).addModifiersToInclude(8).addModifiersToExclude(16).build()).iterator();
            while (true) {
                switch (it.hasNext() ? '\f' : '!') {
                    case '!':
                        break;
                    default:
                        int i2 = f2664 + 51;
                        f2663 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        String str = (String) it.next().get(null);
                        switch (!str.startsWith(m2004(new int[]{18, 12, 158, 0}, false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001").intern()) ? (char) 1 : (char) 0) {
                            case 1:
                                switch (str.startsWith(m2004(new int[]{30, 11, 0, 0}, false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001").intern()) ? (char) 19 : (char) 31) {
                                    case 31:
                                        break;
                                    default:
                                        return str;
                                }
                                break;
                            default:
                                return str;
                        }
                        break;
                }
            }
        } catch (Exception e) {
        }
        return null;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinAgentVersion() {
        String strIntern;
        int i = f2663 + 67;
        f2664 = i % 128;
        switch (i % 2 == 0 ? (char) 31 : '%') {
            case 31:
                strIntern = m2004(new int[]{41, 5, 0, 0}, true, "\u0000\u0000\u0000\u0000\u0001").intern();
                break;
            default:
                strIntern = m2004(new int[]{41, 5, 0, 0}, true, "\u0000\u0000\u0000\u0000\u0001").intern();
                break;
        }
        int i2 = f2664 + 1;
        f2663 = i2 % 128;
        switch (i2 % 2 != 0 ? '_' : (char) 11) {
            default:
                Object obj = null;
                super.hashCode();
            case 11:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinSdkVersion() {
        int i = f2663 + 97;
        f2664 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m2004(new int[]{46, 5, 0, 2}, true, "\u0000\u0000\u0000\u0000\u0000").intern();
        int i2 = f2663 + 15;
        f2664 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 83 / 0;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMaxSdkVersion() {
        String strIntern;
        int i = f2664 + 57;
        f2663 = i % 128;
        switch (i % 2 != 0 ? '4' : 'G') {
            case 'G':
                strIntern = m2004(new int[]{51, 6, 0, 5}, true, "\u0001\u0001\u0001\u0001\u0000\u0001").intern();
                break;
            default:
                strIntern = m2004(new int[]{51, 6, 0, 5}, false, "\u0001\u0001\u0001\u0001\u0000\u0001").intern();
                break;
        }
        int i2 = f2663 + 67;
        f2664 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m2004(int[] iArr, boolean z, String str) {
        char[] cArr;
        char[] cArr2;
        int i;
        byte[] bytes = str != null ? str.getBytes("ISO-8859-1") : str;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr3 = new char[i3];
        System.arraycopy(f2662, i2, cArr3, 0, i3);
        if (bytes != null) {
            cArr = new char[i3];
            char c = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = f2664 + 47;
                f2663 = i7 % 128;
                if (i7 % 2 == 0 ? bytes[i6] == 1 : bytes[i6] == 0) {
                    cArr[i6] = (char) (((cArr3[i6] << 1) + 1) - c);
                } else {
                    cArr[i6] = (char) ((cArr3[i6] << 1) - c);
                }
                c = cArr[i6];
            }
        } else {
            cArr = cArr3;
        }
        switch (i5 > 0 ? (char) 0 : (char) 1) {
            case 0:
                char[] cArr4 = new char[i3];
                System.arraycopy(cArr, 0, cArr4, 0, i3);
                System.arraycopy(cArr4, 0, cArr, i3 - i5, i5);
                System.arraycopy(cArr4, i5, cArr, 0, i3 - i5);
                int i8 = f2663 + 65;
                f2664 = i8 % 128;
                if (i8 % 2 == 0) {
                }
                break;
        }
        if (z) {
            char[] cArr5 = new char[i3];
            int i9 = 0;
            while (i9 < i3) {
                int i10 = f2663 + 29;
                f2664 = i10 % 128;
                switch (i10 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        cArr5[i9] = cArr[(i3 + i9) << 1];
                        i = i9 + 34;
                        break;
                    default:
                        cArr5[i9] = cArr[(i3 - i9) - 1];
                        i = i9 + 1;
                        break;
                }
                i9 = i;
            }
            cArr2 = cArr5;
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
