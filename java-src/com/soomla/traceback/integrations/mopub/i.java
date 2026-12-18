package com.soomla.traceback.integrations.mopub;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mopub.mobileads.HtmlBannerWebView;
import com.mopub.mobileads.MoPubInterstitial;
import com.mopub.mobileads.MoPubRewardedVideos;
import com.mopub.nativeads.MediaLayout;
import com.mopub.nativeads.NativeAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;

/* JADX INFO: loaded from: classes2.dex */
abstract class i {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char[] f2297;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2298;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f2299;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2300;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/i;-><clinit>()V");
            safedk_i_clinit_3899df95874572860b653b7b70ede76b();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_3899df95874572860b653b7b70ede76b() {
        f2298 = 0;
        f2300 = 1;
        f2299 = 3597660298533226961L;
        f2297 = new char[]{44419, 58446, 15933, 28910, 35544, 56452, 5910, 43306, 58167, 13785, 20367, 34377, 55381, 4643, 42186, 65162, 12455, 19267, 40195, 55079, 27117, 41882, 64072, 3162, 17961, 39127, 53899, 25788, 49001, 61711, 35409, 50082, 6638, 22298, 44346, 64297, 12467, 36549, 50400, 4640, 26692, 41364, 65444, 13800, 33542, 55626, 5997, 27793, 47758, 61691, 20013, 33869, 56719, 11192, 25072, 48912, 62786, 17209, 1106, 19873, 38893, 55577, 9017, 29994, 48816, 198, 19171, 39971, 58951, 12183, 29095, 48107, 3333, 22345, 39278, 58002, 13453, 32498, 49188, 2638, 21449, 42425, 61425, 12567, 31564, 52600, 5794, 22736, 41485, 62517, 15889, 'M', 18878, 37874, 56582, 10022, 28981, 47796, 1234, 20223, 38968, 57944, 11167, 30121, 49145, 2382, 21353, 40313, 59013, 12503, 31468, 50292, 3649, 22419, 41395, 60413, 13578, 32590, 51566, 4792, 23683, 33034, 51449, 4789, 23617, 42593, 61554, 15347, 34197, 53176, 6527, 25375, 43736, 62702, 16062, 34825, 53806, 7230, 26562, 45456, 64427, 17715, 36620, 55006, 8436, 27391, 46159, 65035, 18477, 37874, 56710, 10072, 29034, 47883, 723, 19627, 'M', 18878, 37874, 56582, 10022, 28981, 47780, 1238, 20198, 38967, 57935, 11145, 30188, 49145, 2315, 21323, 40309, 59010, 12486, 31462, 50224, 3595, 'M', 18878, 37874, 56582, 10022, 28981, 47780, 1238, 20198, 38967, 57935, 11145, 30188, 49139, 2305, 21323, 40240, 59008, 12484, 31458, 50237, 3657, 22423, 41381, 60404, 13580, 32532, 'M', 18878, 37874, 56582, 10022, 28981, 47784, 1238, 20220, 38960, 57948, 11166, 30188, 49145, 2315, 21323, 40309, 59010, 12486, 31462, 50224, 3595, 173, 18782, 37650, 56806, 10182, 29141, 47688, 1078, 19996, 39120, 58044, 11134, 29964, 48915, 2529, 21419, 40400, 58976, 12324, 31234, 50397, 3753, 22391, 41285, 60180, 13804, 32756, 9791, 28620, 46464, 64372, 340, 22343, 40153, 8864, 26782, 48706, 50233, 3525, 21471, 39318, 12147, 30008, 47894, 49331, 5795, 23709, 57927, 10276, 29175, 34709, 52620, 4980, 22845, 61207, 13514, 31473, 56777, 37946, 20086, 130, 64162, 44209, 26415, 55638, 37736, 17844, 16335, 63027, 43049, 25184, 54405, 36558, 16608, 15173, 60757, 42859, 6577, 54226, 35329, 31843, 13938, 59522, 41674, 5295, 53054, 33094, 31631, 11685, 59328, 24155};
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    abstract Class mo1785() throws ClassNotFoundException;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    abstract Class mo1786() throws ClassNotFoundException;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    abstract Class mo1787() throws ClassNotFoundException;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    abstract Class mo1793() throws ClassNotFoundException;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    abstract Class mo1794() throws ClassNotFoundException;

    i() {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static i m1784(boolean z) {
        byte b2 = 0;
        int i = f2298 + 63;
        f2300 = i % 128;
        if (i % 2 == 0) {
        }
        if (z) {
            return new d(b2);
        }
        b bVar = new b(b2);
        int i2 = f2298 + 41;
        f2300 = i2 % 128;
        switch (i2 % 2 != 0 ? (byte) 1 : (byte) 0) {
            case 1:
                return bVar;
            default:
                int i3 = 59 / 0;
                return bVar;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final boolean m1791() {
        boolean z = true;
        int i = f2298 + 9;
        f2300 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 14 : '=') {
                case '=':
                    mo1793();
                    LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 35356, 30, 28).intern());
                    break;
                default:
                    mo1793();
                    LogUtils.LogDebug(m1783((char) 44496, 1, 9).intern(), m1783((char) 35356, 110, 46).intern());
                    z = false;
                    break;
            }
            return z;
        } catch (Throwable th) {
            LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 1055, 58, 33).intern());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final boolean m1792() {
        boolean z;
        int i = 0;
        i = 0;
        int i2 = f2300 + 29;
        f2298 = i2 % 128;
        try {
            switch (i2 % 2 != 0 ? '$' : '\r') {
                case '\r':
                    mo1785();
                    LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 0, 91, 30).intern());
                    i = 1;
                    break;
                default:
                    mo1785();
                    LogUtils.LogDebug(m1783((char) 44496, 0, 72).intern(), m1783((char) 0, 82, 87).intern());
                    break;
            }
            int i3 = f2298 + 3;
            f2300 = i3 % 128;
            z = i;
            if (i3 % 2 == 0) {
            }
        } catch (Throwable th) {
            LogUtils.LogDebug(m1783((char) 44496, i, 30).intern(), m1783((char) 33095, 121, 35).intern());
            z = i;
        }
        return z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final boolean m1789() {
        int i = f2300 + 75;
        f2298 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            mo1787();
            LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 0, 156, 22).intern());
            int i2 = f2300 + 125;
            f2298 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    return true;
                default:
                    int i3 = 44 / 0;
                    return true;
            }
        } catch (Throwable th) {
            LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 0, 178, 27).intern());
            return false;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final boolean m1790() {
        boolean z = false;
        int i = f2300 + 27;
        f2298 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            mo1794();
            LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 0, 205, 22).intern());
            z = true;
            int i2 = f2300 + 99;
            f2298 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        } catch (Throwable th) {
            LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 224, IronSourceConstants.INTERSTITIAL_AD_LOAD_FAILED, 27).intern());
        }
        return z;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m1788() {
        boolean z;
        int i = f2298 + 119;
        f2300 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    mo1786();
                    LogUtils.LogDebug(m1783((char) 44496, 1, 63).intern(), m1783((char) 9842, 18237, 22).intern());
                    z = false;
                    break;
                default:
                    mo1786();
                    LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 9842, 254, 30).intern());
                    z = true;
                    break;
            }
            int i2 = f2300 + 59;
            f2298 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    int i3 = 45 / 0;
                    return z;
                default:
                    return z;
            }
        } catch (Throwable th) {
            LogUtils.LogDebug(m1783((char) 44496, 0, 30).intern(), m1783((char) 56708, 284, 34).intern());
            return false;
        }
    }

    static class d extends i {
        private d() {
        }

        /* synthetic */ d(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ॱॱ */
        protected final Class mo1793() {
            return MoPubInterstitial.class;
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ʻ */
        protected final Class mo1785() {
            return MoPubRewardedVideos.class;
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ʽ */
        protected final Class mo1787() {
            return HtmlBannerWebView.class;
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ᐝ */
        protected final Class mo1794() {
            return NativeAd.class;
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ʼ */
        protected final Class mo1786() {
            return MediaLayout.class;
        }
    }

    static class b extends i {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f2301;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f2302;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static long f2303;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/i$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/i$b;-><clinit>()V");
                safedk_i$b_clinit_ce4812094ee901cd97a00b56e570cda5();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/i$b;-><clinit>()V");
            }
        }

        static void safedk_i$b_clinit_ce4812094ee901cd97a00b56e570cda5() {
            f2301 = 0;
            f2302 = 1;
            f2303 = 760362543391092750L;
        }

        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ॱॱ */
        protected final Class mo1793() throws ClassNotFoundException {
            int i = f2301 + 79;
            f2302 = i % 128;
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    Class<?> cls = Class.forName(m1795("퓶풕\ue987妹姦㧈\ue747ᓀ馮禝❔咇\uf743\ud9d7류架鑟ᥘ螺ꟴ퐔复㤶\ue667ᗀ风磝♴喧\ud890뢻晍镸ᡣ\uf86eꚅ피堽㠌\ue6c8ᔁ").intern());
                    Object[] objArr = null;
                    int length = objArr.length;
                    return cls;
                default:
                    return Class.forName(m1795("퓶풕\ue987妹姦㧈\ue747ᓀ馮禝❔咇\uf743\ud9d7류架鑟ᥘ螺ꟴ퐔复㤶\ue667ᗀ风磝♴喧\ud890뢻晍镸ᡣ\uf86eꚅ피堽㠌\ue6c8ᔁ").intern());
            }
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ʻ */
        protected final Class mo1785() throws ClassNotFoundException {
            int i = f2301 + 15;
            f2302 = i % 128;
            if (i % 2 == 0) {
            }
            Class<?> cls = Class.forName(m1795("竤窇ꅉᛤᄨ皕\ue849뫒텠㛀⡚歹\uf84d鄙\uf605梸㩍冖뙌꣺稆ᇃ癫\ue969믒퀀㞀⥺﮵遅\uf7ed楀㭮傭뜤ꦚ笣ბ睑\ue9c3묚팠㒃").intern());
            int i2 = f2302 + 9;
            f2301 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return cls;
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ʽ */
        protected final Class mo1787() throws ClassNotFoundException {
            int i = f2301 + 115;
            f2302 = i % 128;
            if (i % 2 == 0) {
            }
            Class<?> cls = Class.forName(m1795("ꏛꎸ䭁턪ﬠ녛ӭ揭㭨\uf10e쓾⎪ᓩ笑㇋萜\ue372뮞熂䑞ꌹ\ufbcb놥\u05cd拨㨓\uf073엇⊪穾〨藽\ue255몥烙䔾ꈚ龎낟զ户").intern());
            int i2 = f2301 + 83;
            f2302 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    int i3 = 54 / 0;
                default:
                    return cls;
            }
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ᐝ */
        protected final Class mo1794() throws ClassNotFoundException {
            int i = f2301 + 105;
            f2302 = i % 128;
            if (i % 2 == 0) {
            }
            Class<?> cls = Class.forName(m1795("鎤鏇묄\uea8e\u0b65諿裯厒쬭쪪䣼Ꮥ飫譔੬ࠐ팛䯛䨼졜鍆எ訁觏劑쩃쯎䧀ዡ訿ண৵").intern());
            int i2 = f2301 + 123;
            f2302 = i2 % 128;
            switch (i2 % 2 == 0 ? '+' : (char) 2) {
                default:
                    Object obj = null;
                    super.hashCode();
                case 2:
                    return cls;
            }
        }

        @Override // com.soomla.traceback.integrations.mopub.i
        /* JADX INFO: renamed from: ʼ */
        protected final Class mo1786() throws ClassNotFoundException {
            Class<?> cls;
            int i = f2301 + 89;
            f2302 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    cls = Class.forName(m1795("ൌയꛛ炑ᚺრ뱸쵺훲債籫贽걼隋遳㲇䷳嘄퀣ﳋථᙑသ뵘챺힘凁絗谞韉醜㵿䳈圸텁").intern());
                    break;
                default:
                    cls = Class.forName(m1795("ൌയꛛ炑ᚺრ뱸쵺훲債籫贽걼隋遳㲇䷳嘄퀣ﳋථᙑသ뵘챺힘凁絗谞韉醜㵿䳈圸텁").intern());
                    int i2 = 45 / 0;
                    break;
            }
            int i3 = f2302 + 117;
            f2301 = i3 % 128;
            switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    int i4 = 84 / 0;
                default:
                    return cls;
            }
        }

        /* JADX WARN: Switch 'out' block B:9:0x001f for B:12:0x0023 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static String m1795(String str) {
            Object charArray;
            int i = f2302 + 83;
            f2301 = i % 128;
            if (i % 2 != 0) {
            }
            switch (str != null ? (char) 0 : (char) 1) {
                case 0:
                    charArray = str.toCharArray();
                    break;
                default:
                    charArray = str;
                    break;
            }
            char[] cArrM1753 = com.soomla.traceback.integrations.mopub.d.m1753(f2303, (char[]) charArray);
            int i2 = 4;
            while (true) {
                switch (i2 < cArrM1753.length ? (char) 1 : (char) 0) {
                    case 1:
                        int i3 = f2301 + 55;
                        f2302 = i3 % 128;
                        if (i3 % 2 == 0) {
                        }
                        cArrM1753[i2] = (char) (((long) (cArrM1753[i2] ^ cArrM1753[i2 % 4])) ^ (((long) (i2 - 4)) * f2303));
                        i2++;
                        break;
                }
                return new String(cArrM1753, 4, cArrM1753.length - 4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static java.lang.String m1783(char r8, int r9, int r10) {
        /*
            int r0 = com.soomla.traceback.integrations.mopub.i.f2298
            int r0 = r0 + 17
            int r1 = r0 % 128
            com.soomla.traceback.integrations.mopub.i.f2300 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L5c
            r0 = 54
        Le:
            switch(r0) {
                case 54: goto L4f;
                default: goto L11;
            }
        L11:
            char[] r1 = new char[r10]
            r0 = 0
        L14:
            if (r0 >= r10) goto L37
            char[] r2 = com.soomla.traceback.integrations.mopub.i.f2297
            int r3 = r9 + r0
            char r2 = r2[r3]
            long r2 = (long) r2
            long r4 = (long) r0
            long r6 = com.soomla.traceback.integrations.mopub.i.f2299
            long r4 = r4 * r6
            long r2 = r2 ^ r4
            long r4 = (long) r8
            long r2 = r2 ^ r4
            int r2 = (int) r2
            char r2 = (char) r2
            r1[r0] = r2
            int r0 = r0 + 1
            int r2 = com.soomla.traceback.integrations.mopub.i.f2298
            int r2 = r2 + 63
            int r3 = r2 % 128
            com.soomla.traceback.integrations.mopub.i.f2300 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L14
            goto L14
        L37:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            int r1 = com.soomla.traceback.integrations.mopub.i.f2300
            int r1 = r1 + 41
            int r2 = r1 % 128
            com.soomla.traceback.integrations.mopub.i.f2298 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L59
            r1 = 68
        L4a:
            switch(r1) {
                case 68: goto L53;
                default: goto L4e;
            }
        L4e:
            return r0
        L4f:
            char[] r1 = new char[r10]
            r0 = 1
            goto L14
        L53:
            r1 = 0
            super.hashCode()
            goto L4e
        L59:
            r1 = 52
            goto L4a
        L5c:
            r0 = 64
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.i.m1783(char, int, int):java.lang.String");
    }
}
