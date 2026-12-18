package com.soomla.traceback.integrations.applovin;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class d extends SoomlaConnector {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static long f1968;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1969;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char[] f1970;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1971;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private List<f> f1972;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/d;-><clinit>()V");
            safedk_d_clinit_cefb2055c546371b2090d275fb1385da();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_cefb2055c546371b2090d275fb1385da() {
        f1971 = 0;
        f1969 = 1;
        f1968 = 3969933266539479166L;
        f1970 = new char[]{6215, 39039, 6388, 39279, 6591, 39543, 6886, 39782, 7154, 39977, 7416, 40297, 7652, 40481, 7925, 40800, 8181, 36938, 4306, 37202, 4561, 37393, 6075, 38796, 5908, 38593, 5645, 38274, 5403, 38089, 5144, 37760, 4871, 37505, 4636, 37263, 4363, 37020, 4127, 40933, 7973, 40632, 7779, 40345, 7485, 40104, 7208, 39856, 6965, 39600, 6704, 39350, 6430, 39081, 6187, 34793, 1864, 34519, 1610, 34243, 1295, 34015, 1102, 33735, 836, 33496, 604, 33235, 287, 48545, 15870, 48435, 15604, 48231, 16361, 49015, 16114, 48745, 14824, 47469, 14501, 47220, 15341, 47968, 15021, 47721, 13790, 46406, 13531, 46163};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(Context context, IAgent iAgent) {
        a cVar;
        boolean z;
        super(context, iAgent);
        boolean z2 = true;
        byte b = 0;
        this.f1972 = new ArrayList();
        if (getAgent().isProde()) {
            cVar = new C0225d(b);
        } else {
            cVar = new c(b);
        }
        if (a.m1582(cVar)) {
            this.f1972.add(new i(context, iAgent));
            z = true;
        } else {
            z = false;
        }
        if (a.m1581(cVar)) {
            j jVar = new j(context, iAgent);
            String sdkVersion = jVar.getSdkVersion();
            if (!(!TextUtils.isEmpty(sdkVersion) && getAgent().versionCompare(sdkVersion, jVar.getMinSdkVersion()) >= 0 && getAgent().versionCompare(sdkVersion, jVar.getMaxSdkVersion()) <= 0)) {
                throw new RuntimeException(new StringBuilder().append(jVar.getConnectorDisplayName()).append(m1577(0, 22, (char) 6247).intern()).append(jVar.getSdkVersion()).append(m1577(22, 47, (char) 6043).intern()).append(jVar.getConnectorVersion()).toString());
            }
            this.f1972.add(jVar);
        } else {
            z2 = z;
        }
        if (!z2) {
            throw new RuntimeException(m1577(69, 21, (char) 48623).intern());
        }
    }

    /* JADX WARN: Switch 'out' block B:6:0x001e for B:9:0x0025 already processed. Defaulting to fallback option. */
    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        int i = f1971 + 101;
        f1969 = i % 128;
        if (i % 2 == 0) {
        }
        Iterator<f> it = this.f1972.iterator();
        int i2 = f1969 + 23;
        f1971 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        while (true) {
            switch (it.hasNext() ? (char) 0 : (char) 1) {
                case 0:
                    int i3 = f1969 + 23;
                    f1971 = i3 % 128;
                    switch (i3 % 2 != 0 ? 'K' : '#') {
                        case 'K':
                            it.next().initialize();
                            int i4 = 78 / 0;
                            break;
                        default:
                            it.next().initialize();
                            break;
                    }
                    break;
            }
            return;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        int i = f1971 + 95;
        f1969 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
        }
        return this.f1972.get(0).getConnectorName();
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        String connectorDisplayName;
        int i = f1971 + 119;
        f1969 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                connectorDisplayName = this.f1972.get(0).getConnectorDisplayName();
                break;
            default:
                connectorDisplayName = this.f1972.get(0).getConnectorDisplayName();
                break;
        }
        int i2 = f1969 + 111;
        f1971 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return connectorDisplayName;
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        int i = f1971 + 39;
        f1969 = i % 128;
        switch (i % 2 == 0 ? 'P' : (char) 11) {
            case 'P':
                return this.f1972.get(1).getConnectorVersion();
            default:
                return this.f1972.get(0).getConnectorVersion();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        int i = f1971 + 107;
        f1969 = i % 128;
        if (i % 2 == 0) {
        }
        String sdkVersion = this.f1972.get(0).getSdkVersion();
        int i2 = f1971 + 25;
        f1969 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 29 : 'A') {
            default:
                int i3 = 1 / 0;
            case 'A':
                return sdkVersion;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        String minAgentVersion;
        int i = f1969 + 33;
        f1971 = i % 128;
        switch (i % 2 != 0 ? (char) 11 : 'E') {
            case 'E':
                minAgentVersion = this.f1972.get(0).getMinAgentVersion();
                break;
            default:
                minAgentVersion = this.f1972.get(1).getMinAgentVersion();
                break;
        }
        int i2 = f1971 + 43;
        f1969 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                int i3 = 43 / 0;
            default:
                return minAgentVersion;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        String minSdkVersion;
        int i = f1969 + 1;
        f1971 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                minSdkVersion = this.f1972.get(0).getMinSdkVersion();
                break;
            default:
                minSdkVersion = this.f1972.get(0).getMinSdkVersion();
                break;
        }
        int i2 = f1971 + 65;
        f1969 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return minSdkVersion;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        int i = f1971 + 93;
        f1969 = i % 128;
        if (i % 2 == 0) {
        }
        String maxSdkVersion = this.f1972.get(0).getMaxSdkVersion();
        int i2 = f1971 + 35;
        f1969 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return maxSdkVersion;
    }

    /* JADX WARN: Switch 'out' block B:6:0x001e for B:9:0x0026 already processed. Defaulting to fallback option. */
    @Override // com.soomla.traceback.i.p, com.soomla.traceback.IConnector
    public void shutdown() {
        int i = f1971 + 61;
        f1969 = i % 128;
        if (i % 2 == 0) {
        }
        Iterator<f> it = this.f1972.iterator();
        int i2 = f1969 + 1;
        f1971 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        while (true) {
            switch (it.hasNext() ? (char) 14 : '\n') {
                case '\n':
                    break;
                default:
                    int i3 = f1969 + 5;
                    f1971 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    it.next().shutdown();
                    break;
            }
            return;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static abstract class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static long f1973;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f1974;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static char[] f1975;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f1976;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/d$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/d$a;-><clinit>()V");
                safedk_d$a_clinit_b4ea434d6ae8e40dcf477ff472b8af7d();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/d$a;-><clinit>()V");
            }
        }

        static void safedk_d$a_clinit_b4ea434d6ae8e40dcf477ff472b8af7d() {
            f1976 = 0;
            f1974 = 1;
            f1973 = -97720058591008911L;
            f1975 = new char[]{33164, 9953, 53106, 30657, 7255, 50347, 27993, 5513, 47655, 25430, 3065, 45163, 22757, 267, 43423, 19971, 63136, 40752, 17475, 60633, 38248, 15854, 57862, 35466, 13066, 56247, 32971, 10581, 53732, 30327, 7827, 'A', 42753, 20114, 63007, 40363, 17731, 60623, 38009, 15272, 57994, 35342, 12720, 55660, 32985, 10315, 53227, 30581, 7906, 50566, 27910, 5296, 19099, 60893, 1100, 48367, 55137, 3997, 42525, 57086, 28928, 43072, 49363, 31582, 37866, 51714, 25230, 34104, 15865, 21563, 36703, 10177, 24125, 63202, 10512, 16794, 63601, 4257, 19397, 57923, 6908, 48488, 54678, 3076, 42117, 57149, 'A', 42753, 20114, 63007, 40363, 17731, 60623, 38009, 15272, 58015, 35333, 12713, 55660, 33019, 10331, 53228, 30581, 7841, 50561, 27911, 5311, 48229, 25554, 2882, 45804, 23148, 281, 43167, 20537, 63401, 'A', 42753, 20114, 63007, 40363, 17731, 60623, 38009, 15272, 58015, 35333, 12713, 55660, 33019, 10331, 53228, 30581, 7841, 50561, 27911, 5311, 48229, 25560, 2888, 45804, 23081, 283, 43165, 20541, 63396, 40786, 18126, 60994, 38397, 15719};
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        abstract Class mo1583() throws ClassNotFoundException;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        abstract Class mo1584() throws ClassNotFoundException;

        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        static /* synthetic */ boolean m1581(a aVar) {
            boolean zM1580;
            int i = f1974 + 53;
            f1976 = i % 128;
            switch (i % 2 != 0 ? '\'' : 'B') {
                case 'B':
                    zM1580 = aVar.m1580();
                    break;
                default:
                    zM1580 = aVar.m1580();
                    Object obj = null;
                    super.hashCode();
                    break;
            }
            int i2 = f1974 + 53;
            f1976 = i2 % 128;
            switch (i2 % 2 != 0 ? '_' : '\'') {
                default:
                    int i3 = 23 / 0;
                case '\'':
                    return zM1580;
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        static /* synthetic */ boolean m1582(a aVar) {
            int i = f1976 + 65;
            f1974 = i % 128;
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i2 = 47 / 0;
                    break;
            }
            return aVar.m1579();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private boolean m1579() {
            boolean z = false;
            int i = f1976 + 51;
            f1974 = i % 128;
            if (i % 2 == 0) {
            }
            try {
                mo1583();
                LogUtils.LogDebug(m1578(0, 31, (char) 33247).intern(), m1578(31, 21, (char) 0).intern());
                z = true;
                int i2 = f1976 + 105;
                f1974 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 14 : '\"') {
                    default:
                        Object obj = null;
                        super.hashCode();
                    case '\"':
                        return z;
                }
            } catch (Throwable th) {
                LogUtils.LogDebug(m1578(0, 31, (char) 33247).intern(), m1578(52, 34, (char) 19145).intern());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private boolean m1580() {
            boolean z;
            char c = 0;
            c = 0;
            int i = f1976 + 63;
            f1974 = i % 128;
            try {
                switch (i % 2 == 0 ? '*' : 'I') {
                    case 'I':
                        mo1584();
                        LogUtils.LogDebug(m1578(0, 31, (char) 33247).intern(), m1578(86, 30, (char) 0).intern());
                        c = 1;
                        break;
                    default:
                        mo1584();
                        LogUtils.LogDebug(m1578(0, 50, (char) 33247).intern(), m1578(57, 122, (char) 0).intern());
                        break;
                }
                int i2 = f1976 + 109;
                f1974 = i2 % 128;
                z = c;
                if (i2 % 2 == 0) {
                }
            } catch (Throwable th) {
                LogUtils.LogDebug(m1578(c, 31, (char) 33247).intern(), m1578(116, 35, c).intern());
                z = c;
            }
            return z;
        }

        /* JADX WARN: Switch 'out' block B:7:0x0015 for B:9:0x0019 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static String m1578(int i, int i2, char c) {
            char[] cArr;
            int i3 = 0;
            int i4 = f1974 + 77;
            f1976 = i4 % 128;
            switch (i4 % 2 != 0 ? (char) 17 : '*') {
                case '*':
                    cArr = new char[i2];
                    break;
                default:
                    cArr = new char[i2];
                    break;
            }
            while (true) {
                switch (i3 < i2 ? 'I' : '#') {
                    case 'I':
                        int i5 = f1976 + 87;
                        f1974 = i5 % 128;
                        if (i5 % 2 == 0) {
                        }
                        cArr[i3] = (char) ((((long) f1975[i + i3]) ^ (((long) i3) * f1973)) ^ ((long) c));
                        i3++;
                        break;
                }
                return new String(cArr);
            }
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.applovin.d$d, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    static class C0225d extends a {
        private C0225d() {
            super((byte) 0);
        }

        /* synthetic */ C0225d(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.applovin.d.a
        /* JADX INFO: renamed from: ˋ */
        public final Class mo1583() {
            return AppLovinAd.class;
        }

        @Override // com.soomla.traceback.integrations.applovin.d.a
        /* JADX INFO: renamed from: ˎ */
        public final Class mo1584() {
            return com.upsight.mediation.al.sdk.AppLovinAd.class;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class c extends a {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static long f1977;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f1978;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f1979;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/d$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/d$c;-><clinit>()V");
                safedk_d$c_clinit_71e2b794bb62d50513d02ffaa9d3a59f();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/d$c;-><clinit>()V");
            }
        }

        static void safedk_d$c_clinit_71e2b794bb62d50513d02ffaa9d3a59f() {
            f1979 = 0;
            f1978 = 1;
            f1977 = -3212027292781262556L;
        }

        private c() {
            super((byte) 0);
        }

        /* synthetic */ c(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.applovin.d.a
        /* JADX INFO: renamed from: ˋ */
        public final Class mo1583() throws ClassNotFoundException {
            int i = f1979 + 81;
            f1978 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    return Class.forName(m1585("雁徆\ue4c9ഊ鈎㢀䇒혓罀薂⫘댆\ud846滇\uf7d9ᰏꕟ쯛僷龜เ钽㷝䈅\ueb55熓蛿⼛").intern());
                default:
                    Class<?> cls = Class.forName(m1585("雁徆\ue4c9ഊ鈎㢀䇒혓罀薂⫘댆\ud846滇\uf7d9ᰏꕟ쯛僷龜เ钽㷝䈅\ueb55熓蛿⼛").intern());
                    Object obj = null;
                    super.hashCode();
                    return cls;
            }
        }

        @Override // com.soomla.traceback.integrations.applovin.d.a
        /* JADX INFO: renamed from: ˎ */
        public final Class mo1584() throws ClassNotFoundException {
            int i = f1978 + 113;
            f1979 = i % 128;
            switch (i % 2 != 0 ? 'Z' : 'W') {
                case 'W':
                    return Class.forName(m1585("煑렖⯩骺\u0c4eￄ溲큠䏅㊚ꑦᜫ蛆ࡔאָ櫿\udc5d伤㻢ꁎጟ苯痼\ue702囐\ud9e3䭭㫋궓ἧ踛熛\ue374则얉띁☩\ua9ff᭣託").intern());
                default:
                    Class<?> cls = Class.forName(m1585("煑렖⯩骺\u0c4eￄ溲큠䏅㊚ꑦᜫ蛆ࡔאָ櫿\udc5d伤㻢ꁎጟ苯痼\ue702囐\ud9e3䭭㫋궓ἧ踛熛\ue374则얉띁☩\ua9ff᭣託").intern());
                    Object obj = null;
                    super.hashCode();
                    return cls;
            }
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0017  */
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static String m1585(String str) {
            Object charArray;
            int i = f1978 + 91;
            f1979 = i % 128;
            switch (i % 2 != 0 ? (char) 7 : '\f') {
                case 7:
                    int i2 = 80 / 0;
                    if (str == null) {
                        charArray = str;
                    } else {
                        charArray = str.toCharArray();
                    }
                    break;
                default:
                    switch (str != null ? '[' : 'a') {
                        case 'a':
                            charArray = str;
                            break;
                        default:
                            charArray = str.toCharArray();
                            break;
                    }
                    break;
            }
            char[] cArr = (char[]) charArray;
            char c = cArr[0];
            char[] cArr2 = new char[cArr.length - 1];
            for (int i3 = 1; i3 < cArr.length; i3++) {
                int i4 = f1978 + 85;
                f1979 = i4 % 128;
                if (i4 % 2 != 0) {
                }
                cArr2[i3 - 1] = (char) (((long) (cArr[i3] ^ (i3 * c))) ^ f1977);
            }
            String str2 = new String(cArr2);
            int i5 = f1978 + 1;
            f1979 = i5 % 128;
            if (i5 % 2 != 0) {
            }
            return str2;
        }
    }

    /* JADX WARN: Switch 'out' block B:6:0x0013 for B:8:0x0017 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1577(int i, int i2, char c2) {
        int i3 = 0;
        char[] cArr = new char[i2];
        int i4 = f1969 + 83;
        f1971 = i4 % 128;
        switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
        }
        while (true) {
            switch (i3 < i2 ? 'S' : (char) 25) {
                case 25:
                    break;
                default:
                    int i5 = f1969 + 125;
                    f1971 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                    cArr[i3] = (char) ((((long) f1970[i + i3]) ^ (((long) i3) * f1968)) ^ ((long) c2));
                    i3++;
                    break;
            }
            return new String(cArr);
        }
    }
}
