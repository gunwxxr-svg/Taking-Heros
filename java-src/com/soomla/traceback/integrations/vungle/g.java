package com.soomla.traceback.integrations.vungle;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.vungle.publisher.VunglePub;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends d {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2645;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2646;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2647;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/g;-><clinit>()V");
            safedk_g_clinit_bfc72ec00f74f9b0348dd96fdeca2756();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_bfc72ec00f74f9b0348dd96fdeca2756() {
        f2645 = 0;
        f2646 = 1;
        f2647 = 159;
    }

    public g(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.integrations.vungle.d, com.soomla.traceback.IConnector
    public final void initialize() {
        super.initialize();
        addAdListener(new f(this));
        int i = f2645 + 15;
        f2646 = i % 128;
        switch (i % 2 == 0 ? '.' : (char) 6) {
            case 6:
                break;
            default:
                int i2 = 53 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorName() {
        String strIntern;
        int i = f2645 + 107;
        f2646 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                strIntern = m1994(3, false, "\uffff\ufff8\t\b\u0001\ufffa", 81, 4503).intern();
                break;
            default:
                strIntern = m1994(2, false, "\uffff\ufff8\t\b\u0001\ufffa", 6, 268).intern();
                break;
        }
        int i2 = f2646 + 17;
        f2645 = i2 % 128;
        switch (i2 % 2 != 0 ? 'G' : (char) 21) {
            case 'G':
                Object obj = null;
                super.hashCode();
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorDisplayName() {
        String strIntern;
        int i = f2646 + 43;
        f2645 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                strIntern = m1994(6, false, "￮\r\u0006\uffff\u0004�", 6, 263).intern();
                break;
            default:
                strIntern = m1994(92, true, "￮\r\u0006\uffff\u0004�", 32, 24786).intern();
                break;
        }
        int i2 = f2645 + 69;
        f2646 = i2 % 128;
        switch (i2 % 2 == 0 ? '\b' : 'B') {
            case '\b':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorVersion() {
        int i = f2645 + 13;
        f2646 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1994(3, false, "\uffff�\u0005\u0003�", 5, 208).intern();
        int i2 = f2646 + 7;
        f2645 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getSdkVersion() {
        int i = f2645 + 125;
        f2646 = i % 128;
        if (i % 2 == 0) {
        }
        String strMo1981 = mo1981();
        switch (strMo1981 != null ? (char) 1 : (char) 0) {
            case 0:
                int i2 = f2645 + 11;
                f2646 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        int i3 = 37 / 0;
                        return null;
                    default:
                        return null;
                }
            default:
                return strMo1981.split(m1994(1, false, "\u0000", 1, 206).intern())[1];
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.d
    /* JADX INFO: renamed from: ˎ */
    public final String mo1981() {
        int i = f2646 + 65;
        f2645 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            String str = (String) getAgent().getFirstFieldOfType(VunglePub.class, String.class).get(null);
            int i2 = f2645 + 1;
            f2646 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return str;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinAgentVersion() {
        String strIntern;
        int i = f2646 + 7;
        f2645 = i % 128;
        switch (i % 2 != 0 ? '\t' : (char) 0) {
            case '\t':
                strIntern = m1994(5, false, "\uffff\u0001\uffff\u0001\u0004", 4, 21353).intern();
                break;
            default:
                strIntern = m1994(4, false, "\uffff\u0001\uffff\u0001\u0004", 5, 206).intern();
                break;
        }
        int i2 = f2646 + 71;
        f2645 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinSdkVersion() {
        int i = f2646 + 41;
        f2645 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1994(4, false, "\ufffe\u0000\ufffe\u0000\u0004", 5, 207).intern();
        int i2 = f2646 + 9;
        f2645 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMaxSdkVersion() {
        int i = f2646 + 11;
        f2645 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                return m1994(2, true, "\uffff￼\u0001￼\u0004\u0005", 23, 3059).intern();
            default:
                return m1994(5, true, "\uffff￼\u0001￼\u0004\u0005", 6, 209).intern();
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x0018 for B:9:0x001c already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1994(int i, boolean z, String str, int i2, int i3) {
        char[] cArr;
        int i4 = f2646 + 45;
        f2645 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        char[] cArr2 = new char[i2];
        int i5 = 0;
        while (true) {
            switch (i5 < i2 ? '2' : ']') {
                case '2':
                    cArr2[i5] = (char) (charArray[i5] + i3);
                    cArr2[i5] = (char) (cArr2[i5] - f2647);
                    int i6 = i5 + 1;
                    int i7 = f2646 + 101;
                    f2645 = i7 % 128;
                    if (i7 % 2 != 0) {
                    }
                    i5 = i6;
                    break;
            }
            if (i > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                System.arraycopy(cArr3, 0, cArr2, i2 - i, i);
                System.arraycopy(cArr3, i, cArr2, 0, i2 - i);
            }
            if (z) {
                cArr = new char[i2];
                int i8 = 0;
                while (true) {
                    switch (i8 < i2 ? (char) 0 : (char) 1) {
                        case 0:
                            cArr[i8] = cArr2[(i2 - i8) - 1];
                            int i9 = i8 + 1;
                            int i10 = f2646 + 83;
                            f2645 = i10 % 128;
                            if (i10 % 2 != 0) {
                            }
                            i8 = i9;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                cArr = cArr2;
            }
            return new String(cArr);
        }
    }
}
