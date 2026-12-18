package com.soomla.traceback.integrations.applovin;

import android.content.Context;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;

/* JADX INFO: loaded from: classes3.dex */
final class i extends f {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static long f2061;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f2062;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2063;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2064;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/i;-><clinit>()V");
            safedk_i_clinit_b0e8fe10aeb70e894ea8c570a8580f68();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_b0e8fe10aeb70e894ea8c570a8580f68() {
        f2063 = 0;
        f2064 = 1;
        f2061 = 7192121570031794955L;
        f2062 = new char[]{62738, 36360, 789, 33854, 6448, 37426, 5976, 43088, 39094, 58252, 28305, 59802, 29876, 65462, 31452, 50644, 3168, 30582, 64117, 32092, 57419, 53120, 46232, 14738, 48804, 9139, 43182, 11738, '^', 31575, 63090, 29050, 60528, 26451, 57964, 23824, 55411, 21311, 52746, 18781, 10101, 23651, 53600, 22089, 52050, 60842, 38585, 7096, 40083, 384, 1246, 32707, 62145, 30185, 59646};
    }

    i(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.integrations.applovin.f, com.soomla.traceback.IConnector
    public final void initialize() {
        super.initialize();
        addAdListener(new a(this));
        int i = f2063 + 47;
        f2064 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorName() {
        int i = f2064 + 33;
        f2063 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1622(8, (char) 62835, 0).intern();
        int i2 = f2064 + 51;
        f2063 = i2 % 128;
        switch (i2 % 2 != 0 ? '9' : (char) 1) {
            case '9':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorDisplayName() {
        int i = f2064 + 9;
        f2063 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1622(8, (char) 39159, 8).intern();
        int i2 = f2063 + 125;
        f2064 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 5 : '\\') {
            case 5:
                int i3 = 15 / 0;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorVersion() {
        String strIntern;
        int i = f2063 + 41;
        f2064 = i % 128;
        switch (i % 2 == 0 ? '\r' : 'X') {
            case 'X':
                strIntern = m1622(5, (char) 3155, 16).intern();
                break;
            default:
                strIntern = m1622(2, (char) 3155, 86).intern();
                break;
        }
        int i2 = f2064 + 31;
        f2063 = i2 % 128;
        switch (i2 % 2 != 0 ? 'G' : 'c') {
            default:
                Object obj = null;
                super.hashCode();
            case 'c':
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getSdkVersion() {
        Object[] objArr = null;
        int i = f2063 + 51;
        f2064 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            String str = (String) AppLovinSdk.class.getDeclaredField(m1622(7, (char) 53206, 21).intern()).get(null);
            int i2 = f2063 + 35;
            f2064 = i2 % 128;
            switch (i2 % 2 == 0 ? 'R' : '^') {
                case '^':
                    return str;
                default:
                    int length = objArr.length;
                    return str;
            }
        } catch (Exception e) {
            try {
                return getAgent().getFirstString(AppLovinSdk.class, m1622(12, (char) 0, 28).intern());
            } catch (Exception e2) {
                return null;
            }
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinAgentVersion() {
        int i = f2064 + 27;
        f2063 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1622(5, (char) 10054, 40).intern();
        int i2 = f2063 + 43;
        f2064 = i2 % 128;
        switch (i2 % 2 == 0 ? '/' : (char) 3) {
            default:
                Object obj = null;
                super.hashCode();
            case 3:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinSdkVersion() {
        int i = f2064 + 51;
        f2063 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1622(5, (char) 60828, 45).intern();
        int i2 = f2063 + 29;
        f2064 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 20 : 'C') {
            case 20:
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMaxSdkVersion() {
        String strIntern;
        int i = f2063 + 115;
        f2064 = i % 128;
        switch (i % 2 == 0 ? 'T' : '\"') {
            case 'T':
                strIntern = m1622(3, (char) 1254, 23).intern();
                break;
            default:
                strIntern = m1622(5, (char) 1254, 50).intern();
                break;
        }
        int i2 = f2063 + 29;
        f2064 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    /* JADX WARN: Switch 'out' block B:5:0x0011 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1622(int i, char c, int i2) {
        int i3 = f2063 + 19;
        f2064 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i5 = f2064 + 37;
                    f2063 = i5 % 128;
                    switch (i5 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            cArr[i4] = (char) ((((long) f2062[i2 + i4]) ^ (((long) i4) * f2061)) ^ ((long) c));
                            i4++;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f2062[i2 >> i4]) | (((long) i4) / f2061)) & ((long) c));
                            i4 += 26;
                            break;
                    }
                    break;
            }
            String str = new String(cArr);
            int i6 = f2064 + 73;
            f2063 = i6 % 128;
            if (i6 % 2 != 0) {
            }
            return str;
        }
    }
}
