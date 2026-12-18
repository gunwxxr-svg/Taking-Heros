package com.soomla.traceback.integrations.smaato;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;

/* JADX INFO: loaded from: classes2.dex */
public class f extends SoomlaConnector {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2433;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2434;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2435;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/f;-><clinit>()V");
            safedk_f_clinit_1979c45909a1f2ea9bdbd48cbfc43d9e();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_1979c45909a1f2ea9bdbd48cbfc43d9e() {
        f2434 = 0;
        f2433 = 1;
        f2435 = -1597644436;
    }

    public f(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        addAdListener(new b(this));
        addAdListener(new g(this));
        addAdListener(new i(this));
        int i = f2434 + 5;
        f2433 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        int i = f2434 + 91;
        f2433 = i % 128;
        switch (i % 2 == 0 ? 'K' : '0') {
            case '0':
                break;
        }
        return m1890("桲︙㵷뒻赊䏙", "Ⲡ턙\udf4eᬸ", "\u0000\u0000\u0000\u0000", 0, (char) 14559).intern();
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        int i = f2434 + 35;
        f2433 = i % 128;
        switch (i % 2 == 0 ? '+' : '*') {
            case '+':
                return m1890("桲︙㵷뒻赊䏙", "Ⲡ턙\udf4eᬸ", "\u0000\u0000\u0000\u0000", 1, (char) 14559).intern();
            default:
                return m1890("桲︙㵷뒻赊䏙", "Ⲡ턙\udf4eᬸ", "\u0000\u0000\u0000\u0000", 0, (char) 14559).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        int i = f2433 + 23;
        f2434 = i % 128;
        switch (i % 2 != 0 ? '1' : (char) 7) {
            case '1':
                String strIntern = m1890("榺ힱ鐶\u2fdaኲ", "꽁跉⟴䋱", "\u0000\u0000\u0000\u0000", -192034385, (char) 61735).intern();
                Object[] objArr = null;
                int length = objArr.length;
                return strIntern;
            default:
                return m1890("榺ힱ鐶\u2fdaኲ", "꽁跉⟴䋱", "\u0000\u0000\u0000\u0000", -192034385, (char) 61735).intern();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[PHI: r0
      0x001e: PHI (r0v10 java.lang.String) = (r0v5 java.lang.String), (r0v12 java.lang.String) binds: [B:15:0x0055, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        String smaatoSdkVersion;
        Object[] objArr = null;
        int i = f2433 + 77;
        f2434 = i % 128;
        switch (i % 2 != 0 ? '0' : 'J') {
            case 'J':
                smaatoSdkVersion = getSmaatoSdkVersion();
                switch (smaatoSdkVersion != null ? (char) 0 : (char) 1) {
                    case 0:
                        return smaatoSdkVersion.replace(m1890("掱", "뀖қ㲅댛", "\u0000\u0000\u0000\u0000", -2063295568, (char) 6972).intern(), m1890("\u1a9d", "쏤䲜裐࣋", "\u0000\u0000\u0000\u0000", -800285501, (char) 52104).intern());
                }
            default:
                smaatoSdkVersion = getSmaatoSdkVersion();
                int length = objArr.length;
                switch (smaatoSdkVersion != null ? (char) 26 : (char) 30) {
                    case 30:
                        break;
                    default:
                        return smaatoSdkVersion.replace(m1890("掱", "뀖қ㲅댛", "\u0000\u0000\u0000\u0000", -2063295568, (char) 6972).intern(), m1890("\u1a9d", "쏤䲜裐࣋", "\u0000\u0000\u0000\u0000", -800285501, (char) 52104).intern());
                }
                break;
        }
        int i2 = f2434 + 93;
        f2433 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return null;
    }

    public String getSmaatoSdkVersion() {
        int i = f2434 + 111;
        f2433 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            String firstString = getAgent().getFirstString(Values.class, m1890("\uddc2ౣ揺攚\uea44\u2db7뽮纡풒▄騋ꞍꞨ", "뉚駝\uddd4孽", "\u0000\u0000\u0000\u0000", -728113742, (char) 32221).intern());
            int i2 = f2434 + 103;
            f2433 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return firstString;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        int i = f2434 + 113;
        f2433 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1890("ⶒ欟လꀸ\uf1ad", "䴖뛑ꑍ젡", "\u0000\u0000\u0000\u0000", 1303826765, (char) 8612).intern();
        int i2 = f2434 + 79;
        f2433 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        int i = f2433 + 23;
        f2434 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1890("渢\u70c34뻷㵉", "힢㬡ꬦ佼", "\u0000\u0000\u0000\u0000", 641409495, (char) 31915).intern();
        int i2 = f2434 + 33;
        f2433 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        int i = f2434 + 91;
        f2433 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1890("➂ꑨ\uf1c8襦\ue987", "ꖪ똂텝\uedbd", "\u0000\u0000\u0000\u0000", 1572209317, (char) 48593).intern();
        int i2 = f2433 + 47;
        f2434 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Switch 'out' block B:18:0x0056 for B:20:0x0059 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1890(String str, String str2, String str3, int i, char c) {
        String charArray;
        char[] charArray2;
        int i2 = f2433 + 51;
        f2434 = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = null;
            int length = objArr.length;
            switch (str3 != null ? (char) 1 : (char) 0) {
                case 1:
                    charArray = str3.toCharArray();
                    break;
                default:
                    charArray = str3;
                    break;
            }
        } else if (str3 != null) {
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = (char[]) charArray;
        if (str2 != null) {
            int i3 = f2433 + 113;
            f2434 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        char[] cArr3 = (char[]) cArr2.clone();
        char[] cArr4 = (char[]) cArr.clone();
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length2 = charArray3.length;
        char[] cArr5 = new char[length2];
        int i4 = 0;
        while (true) {
            switch (i4 < length2 ? (char) 1 : (char) 0) {
                case 1:
                    e.m1889(cArr3, cArr4, i4);
                    cArr5[i4] = (char) (((long) (charArray3[i4] ^ cArr3[(i4 + 3) % 4])) ^ ((long) f2435));
                    i4++;
                    int i5 = f2434 + 35;
                    f2433 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    break;
            }
            return new String(cArr5);
        }
    }
}
