package com.soomla.traceback.integrations.vungle;

import android.content.Context;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import com.vungle.publisher.VunglePub;
import com.vungle.warren.Vungle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class h extends SoomlaConnector {
    public static final String INTEGRATION_NAME = "vungle";

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f2648;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2649;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char f2650;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char f2651;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char f2652;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char f2653;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private List<d> f2654;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/h;-><clinit>()V");
            safedk_h_clinit_137e2a2faab8a5a4a9780779a702899d();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_137e2a2faab8a5a4a9780779a702899d() {
        f2648 = 0;
        f2649 = 1;
        f2651 = (char) 11778;
        f2650 = (char) 51786;
        f2652 = (char) 15172;
        f2653 = (char) 31073;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(Context context, IAgent iAgent) {
        b aVar;
        boolean z;
        super(context, iAgent);
        boolean z2 = true;
        byte b2 = 0;
        this.f2654 = new ArrayList();
        if (getAgent().isProde()) {
            aVar = new c(b2);
        } else {
            aVar = new a(b2);
        }
        if (b.m2000(aVar)) {
            this.f2654.add(new g(context, iAgent));
            z = true;
        } else {
            z = false;
        }
        if (b.m2003(aVar)) {
            i iVar = new i(context, iAgent);
            String sdkVersion = iVar.getSdkVersion();
            if (!TextUtils.isEmpty(sdkVersion) && getAgent().versionCompare(sdkVersion, iVar.getMinSdkVersion()) >= 0 && getAgent().versionCompare(sdkVersion, iVar.getMaxSdkVersion()) <= 0) {
                b2 = 1;
            }
            if (b2 == 0) {
                throw new RuntimeException(new StringBuilder().append(iVar.getConnectorName()).append(m1995("즃崯ꪙ\uf690\uf6a7ꃌ굃鍊\u0dcb\ue86e踫﮷프嗗藎\uf0ff\uef74\ufdda☊ﮮ¢僣꿈蘗弫ﮨ").intern()).append(iVar.getSdkVersion()).append(m1995("鄭澾拢康∫玐䟱鎟프嗗뭳늌ꊛ\uf592ꊰ㎈MଆЅ朠ɻᬈ偂皿閽\ueb31砥瑏閽\ueb31ꜗ\uf439콓瓚᪆⟟粇놬덂枰\udf68텉ꌤ鹪༂ᛍ").intern()).append(iVar.getConnectorVersion()).toString());
            }
            this.f2654.add(iVar);
        } else {
            z2 = z;
        }
        if (!z2) {
            throw new RuntimeException(m1995("졪◕ꛃꪁ굃鍊\u0dcb\ue86e踫﮷프嗗藎\uf0ff辛匋侫둉솳\uebe1").intern());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        Iterator<d> it;
        Object obj = null;
        Object[] objArr = 0;
        int i = f2649 + 25;
        f2648 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Iterator<d> it2 = this.f2654.iterator();
                super.hashCode();
                it = it2;
                break;
            default:
                it = this.f2654.iterator();
                break;
        }
        while (true) {
            switch (it.hasNext() ? 'N' : 'Z') {
                case 'Z':
                    int i2 = f2648 + 99;
                    f2649 = i2 % 128;
                    if (i2 % 2 == 0) {
                        int length = (objArr == true ? 1 : 0).length;
                        return;
                    }
                    return;
                default:
                    it.next().initialize();
                    break;
            }
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        int i = f2648 + 105;
        f2649 = i % 128;
        switch (i % 2 == 0 ? (char) 27 : '-') {
            case '-':
                break;
        }
        return this.f2654.get(0).getConnectorName();
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        String connectorDisplayName;
        int i = f2649 + 49;
        f2648 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                connectorDisplayName = this.f2654.get(0).getConnectorDisplayName();
                break;
            default:
                connectorDisplayName = this.f2654.get(0).getConnectorDisplayName();
                break;
        }
        int i2 = f2648 + 115;
        f2649 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return connectorDisplayName;
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        int i = f2649 + 93;
        f2648 = i % 128;
        if (i % 2 != 0) {
        }
        String connectorVersion = this.f2654.get(0).getConnectorVersion();
        int i2 = f2649 + 117;
        f2648 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return connectorVersion;
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        int i = f2648 + 35;
        f2649 = i % 128;
        if (i % 2 == 0) {
        }
        String sdkVersion = this.f2654.get(0).getSdkVersion();
        int i2 = f2649 + 73;
        f2648 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return sdkVersion;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        int i = f2649 + 15;
        f2648 = i % 128;
        if (i % 2 != 0) {
        }
        String minAgentVersion = this.f2654.get(0).getMinAgentVersion();
        int i2 = f2648 + 125;
        f2649 = i2 % 128;
        switch (i2 % 2 == 0 ? 'L' : (char) 2) {
            default:
                Object obj = null;
                super.hashCode();
            case 2:
                return minAgentVersion;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        String minSdkVersion;
        int i = f2649 + 91;
        f2648 = i % 128;
        switch (i % 2 != 0 ? '8' : '2') {
            case '8':
                minSdkVersion = this.f2654.get(1).getMinSdkVersion();
                break;
            default:
                minSdkVersion = this.f2654.get(0).getMinSdkVersion();
                break;
        }
        int i2 = f2649 + 105;
        f2648 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return minSdkVersion;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        String maxSdkVersion;
        int i = f2649 + 13;
        f2648 = i % 128;
        switch (i % 2 != 0 ? '\\' : '\"') {
            case '\\':
                maxSdkVersion = this.f2654.get(1).getMaxSdkVersion();
                break;
            default:
                maxSdkVersion = this.f2654.get(0).getMaxSdkVersion();
                break;
        }
        int i2 = f2648 + 125;
        f2649 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return maxSdkVersion;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0017 for B:8:0x001f already processed. Defaulting to fallback option. */
    @Override // com.soomla.traceback.i.p, com.soomla.traceback.IConnector
    public void shutdown() {
        Iterator<d> it;
        Object obj = null;
        int i = f2648 + 77;
        f2649 = i % 128;
        if (i % 2 == 0) {
            Iterator<d> it2 = this.f2654.iterator();
            super.hashCode();
            it = it2;
        } else {
            it = this.f2654.iterator();
        }
        while (true) {
            switch (it.hasNext() ? '.' : '\\') {
                case '\\':
                    break;
                default:
                    int i2 = f2649 + 67;
                    f2648 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 28 : (char) 5) {
                        case 28:
                            it.next().shutdown();
                            super.hashCode();
                            break;
                        default:
                            it.next().shutdown();
                            break;
                    }
                    break;
            }
            int i3 = f2649 + 39;
            f2648 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            return;
        }
    }

    static abstract class b {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f2658;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static char[] f2659;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f2660;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static long f2661;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/h$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/h$b;-><clinit>()V");
                safedk_h$b_clinit_4a8eb35e9718492d8e200040f1b1ed4b();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/h$b;-><clinit>()V");
            }
        }

        static void safedk_h$b_clinit_4a8eb35e9718492d8e200040f1b1ed4b() {
            f2658 = 0;
            f2660 = 1;
            f2661 = 6825989630752449800L;
            f2659 = new char[]{9007, 50747, 59683, 35881, 46864, 23061, 32108, 24592, 2894, 11861, 53583, 62529, 40830, 33397, 42351, 18543, 29629, 5794, 14745, 56458, 51131, 60088, 36265, 45197, 23506, 32448, 25033, 1219, 12270, 54005, 62968, 39149, 33299, 42266, 18465, 29445, 5682, 14645, 56363, 50977, 59982, 22384, 45659, 40280, 63577, 50026, 11883, 2358, 5192, 32595, 23118, 42245, 32794, 60205, 63086, 53554, 15419, 2002, 25291, 19925, 43210, 46051, 40682, 36156, 26647, 18196, 8725, 6438, 62503, 54138, 52740, 42271, 32770, 32585, 23126, 12641, 11298, 2932, 59005, 56734, 47298, 38811, 29316, 27051, 17579, 9142, 7859, 62920, 53454, 53215, 'V', 58749, 51838, 44927, 37964, 31053, 24080, 17262, 10358, 3432, 61987, 55100, 48139, 41288, 34324, 27421, 20724, 13805, 6899, 65516, 58565, 51660, 'V', 58749, 51838, 44927, 37964, 31053, 24080, 17262, 10358, 3432, 61987, 55100, 48139, 41288, 34334, 27415, 20724, 13736, 6897, 65518, 58561, 51649, 44764, 37849, 30882, 23972, 17077};
        }

        /* JADX INFO: renamed from: ˊ */
        abstract Class mo1997() throws ClassNotFoundException;

        /* JADX INFO: renamed from: ˎ */
        abstract Class mo1998() throws ClassNotFoundException;

        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        static /* synthetic */ boolean m2000(b bVar) {
            int i = f2660 + 81;
            f2658 = i % 128;
            if (i % 2 != 0) {
            }
            boolean zM2002 = bVar.m2002();
            int i2 = f2660 + 111;
            f2658 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                default:
                    Object obj = null;
                    super.hashCode();
                case 1:
                    return zM2002;
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        static /* synthetic */ boolean m2003(b bVar) {
            boolean zM2001;
            int i = f2658 + 119;
            f2660 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    zM2001 = bVar.m2001();
                    int i2 = 25 / 0;
                    break;
                default:
                    zM2001 = bVar.m2001();
                    break;
            }
            int i3 = f2660 + 123;
            f2658 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            return zM2001;
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private boolean m2002() {
            int i = f2658 + 67;
            f2660 = i % 128;
            try {
                switch (i % 2 == 0 ? '\t' : (char) 30) {
                    case 30:
                        mo1998();
                        LogUtils.LogDebug(m1999((char) 9084, 41, 0).intern(), m1999((char) 22310, 22, 41).intern());
                        break;
                    default:
                        mo1998();
                        LogUtils.LogDebug(m1999((char) 9084, 72, 1).intern(), m1999((char) 22310, 69, 41).intern());
                        break;
                }
                return true;
            } catch (Throwable th) {
                LogUtils.LogDebug(m1999((char) 9084, 41, 0).intern(), m1999((char) 36202, 27, 63).intern());
                return false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private boolean m2001() {
            boolean z = true;
            char c = 0;
            int i = f2658 + 73;
            f2660 = i % 128;
            try {
                switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                    case 0:
                        mo1997();
                        LogUtils.LogDebug(m1999((char) 9084, 102, 0).intern(), m1999((char) 0, 102, 69).intern());
                        z = false;
                        break;
                    default:
                        mo1997();
                        LogUtils.LogDebug(m1999((char) 9084, 41, 0).intern(), m1999((char) 0, 22, 90).intern());
                        break;
                }
                int i2 = f2660 + 83;
                f2658 = i2 % 128;
                c = i2 % 2;
                if (c != 0) {
                }
                return z;
            } catch (Throwable th) {
                LogUtils.LogDebug(m1999((char) 9084, 41, c).intern(), m1999(c, 27, 112).intern());
                return c;
            }
        }

        /* JADX WARN: Switch 'out' block B:8:0x0015 for B:10:0x0019 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static String m1999(char c, int i, int i2) {
            char[] cArr;
            int i3 = f2658 + 83;
            f2660 = i3 % 128;
            switch (i3 % 2 == 0 ? '6' : '2') {
                case '6':
                    cArr = new char[i];
                    break;
                default:
                    cArr = new char[i];
                    break;
            }
            int i4 = 0;
            while (true) {
                switch (i4 < i ? 'T' : '(') {
                    case '(':
                        break;
                    default:
                        int i5 = f2660 + 117;
                        f2658 = i5 % 128;
                        if (i5 % 2 != 0) {
                        }
                        cArr[i4] = (char) ((((long) f2659[i2 + i4]) ^ (((long) i4) * f2661)) ^ ((long) c));
                        i4++;
                        break;
                }
                return new String(cArr);
            }
        }
    }

    static class c extends b {
        private c() {
            super((byte) 0);
        }

        /* synthetic */ c(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.vungle.h.b
        /* JADX INFO: renamed from: ˎ */
        final Class mo1998() throws ClassNotFoundException {
            return VunglePub.class;
        }

        @Override // com.soomla.traceback.integrations.vungle.h.b
        /* JADX INFO: renamed from: ˊ */
        final Class mo1997() throws ClassNotFoundException {
            return Vungle.class;
        }
    }

    static class a extends b {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static long f2655;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f2656;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f2657;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/h$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/h$a;-><clinit>()V");
                safedk_h$a_clinit_c3de5a6cdf598c77a4ad9acabac87031();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/h$a;-><clinit>()V");
            }
        }

        static void safedk_h$a_clinit_c3de5a6cdf598c77a4ad9acabac87031() {
            f2656 = 0;
            f2657 = 1;
            f2655 = 1676570193544447047L;
        }

        private a() {
            super((byte) 0);
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.vungle.h.b
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final Class mo1998() throws ClassNotFoundException {
            int i = f2656 + 113;
            f2657 = i % 128;
            if (i % 2 == 0) {
            }
            Class<?> cls = Class.forName(m1996("뇱㗕\ue7ca釹䎭ﶄ꾔妾ந앒睈Ⅎ퍻贏㼋\ue934鬾唵\u06dd냁拡Წ캧碕⪱\ue4a9陑䁉\uf24b걿帛").intern());
            int i2 = f2656 + 61;
            f2657 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return cls;
        }

        @Override // com.soomla.traceback.integrations.vungle.h.b
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final Class mo1997() throws ClassNotFoundException {
            int i = f2656 + 7;
            f2657 = i % 128;
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    int i2 = 91 / 0;
                    break;
            }
            return Class.forName(m1996("粁\uf8a5紪\uf1a9癭\ueab4漴\ue3ae怨\ue4a2夨\udde2刼횫䬻쾺䰲삸䕻릂㸦늼㜶ꮼ⠺").intern());
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m1996(String str) {
            Object charArray;
            int i = 1;
            switch (str != null ? (char) 31 : ';') {
                case 31:
                    int i2 = f2656 + 29;
                    f2657 = i2 % 128;
                    if (i2 % 2 != 0) {
                        charArray = str.toCharArray();
                    } else {
                        charArray = str.toCharArray();
                        Object[] objArr = null;
                        int length = objArr.length;
                    }
                    break;
                default:
                    charArray = str;
                    break;
            }
            char[] cArr = (char[]) charArray;
            char c = cArr[0];
            char[] cArr2 = new char[cArr.length - 1];
            int i3 = f2656 + 87;
            f2657 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            }
            while (true) {
                switch (i < cArr.length ? 'Z' : '7') {
                    case '7':
                        return new String(cArr2);
                    default:
                        cArr2[i - 1] = (char) (((long) (cArr[i] ^ (i * c))) ^ f2655);
                        i++;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1995(String str) {
        char[] charArray;
        if (str != null) {
            int i = f2648 + 57;
            f2649 = i % 128;
            if (i % 2 == 0) {
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        char[] cArr2 = new char[cArr.length];
        char[] cArr3 = new char[2];
        int i2 = f2648 + 19;
        f2649 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        int i3 = 0;
        while (true) {
            switch (i3 < cArr.length ? '@' : (char) 11) {
                case '@':
                    cArr3[0] = cArr[i3];
                    cArr3[1] = cArr[i3 + 1];
                    com.soomla.traceback.integrations.vungle.a.m1956(cArr3, f2650, f2651, f2652, f2653);
                    cArr2[i3] = cArr3[0];
                    cArr2[i3 + 1] = cArr3[1];
                    i3 += 2;
                    break;
                default:
                    String str2 = new String(cArr2, 1, (int) cArr2[0]);
                    int i4 = f2649 + 57;
                    f2648 = i4 % 128;
                    switch (i4 % 2 != 0 ? (char) 30 : '\n') {
                        default:
                            Object[] objArr = null;
                            int length = objArr.length;
                        case '\n':
                            return str2;
                    }
                    break;
            }
        }
    }
}
