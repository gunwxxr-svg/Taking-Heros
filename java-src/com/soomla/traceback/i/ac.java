package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.kochava.base.AttributionListener;
import com.kochava.base.AttributionUpdateListener;
import com.kochava.base.Tracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ac implements ad {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f705;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f706;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean f707;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f708;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f709;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static boolean f710;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f711 = true;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private int f712 = 0;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ac;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ac;-><clinit>()V");
            safedk_ac_clinit_cfa9d324f96323b2c68ef9b97b5f2ab5();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ac;-><clinit>()V");
        }
    }

    static void safedk_ac_clinit_cfa9d324f96323b2c68ef9b97b5f2ab5() {
        f705 = 0;
        f706 = 1;
        f708 = new char[]{248, 244, 242, 241, 230, 197, 240, 276, 264, 269, 262, 283, 232, 275, 266, 281, 279, 234, 268, 270, 265, 238, 272, 274, 211, 263, 280};
        f710 = true;
        f707 = true;
        f709 = 165;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected abstract Class mo595() throws ClassNotFoundException;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected abstract Class mo596() throws ClassNotFoundException;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m589(v vVar) {
        int i = f706 + 5;
        f705 = i % 128;
        if (i % 2 != 0) {
        }
        m593(vVar);
        int i2 = f705 + 39;
        f706 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (com.soomla.traceback.i.Prode.m574() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (com.soomla.traceback.i.Prode.m574() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        return new com.soomla.traceback.i.ac.a(r2);
     */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.soomla.traceback.i.ac m590() {
        /*
            r2 = 0
            int r0 = com.soomla.traceback.i.ac.f706
            int r0 = r0 + 91
            int r1 = r0 % 128
            com.soomla.traceback.i.ac.f705 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L3c
            r0 = 45
        Lf:
            switch(r0) {
                case 45: goto L31;
                default: goto L12;
            }
        L12:
            boolean r0 = com.soomla.traceback.i.Prode.m574()
            if (r0 == 0) goto L1e
        L18:
            com.soomla.traceback.i.ac$a r0 = new com.soomla.traceback.i.ac$a
            r0.<init>(r2)
        L1d:
            return r0
        L1e:
            com.soomla.traceback.i.ac$c r0 = new com.soomla.traceback.i.ac$c
            r0.<init>(r2)
            int r1 = com.soomla.traceback.i.ac.f706
            int r1 = r1 + 93
            int r2 = r1 % 128
            com.soomla.traceback.i.ac.f705 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L2f
        L2f:
        L30:
            goto L1d
        L31:
            boolean r0 = com.soomla.traceback.i.Prode.m574()
            r1 = 85
            int r1 = r1 / 0
            if (r0 == 0) goto L1e
            goto L18
        L3c:
            r0 = 69
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ac.m590():com.soomla.traceback.i.ac");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m587() {
        String deviceId;
        int i = f706 + 51;
        f705 = i % 128;
        try {
            switch (i % 2 != 0 ? '9' : ':') {
                case '9':
                    deviceId = Tracker.getDeviceId();
                    Object obj = null;
                    super.hashCode();
                    break;
                default:
                    deviceId = Tracker.getDeviceId();
                    break;
            }
            return deviceId;
        } catch (Throwable th) {
            LogUtils.LogError(m591(null, "\u0091\u0088\u0090\u0089\u008f\u008e\u008e\u0088\u008d\u008b\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m591(null, "\u0095\u0096\u0086\u008f\u0089\u0094\u008c\u008f\u0095\u0086\u008b\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0093\u008e\u0094\u0090\u0090\u008f\u0093\u0086\u0091\u0088\u0091\u0091\u0092", null, 127).intern(), th);
            return null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0047. Please report as an issue. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static void m593(v vVar) {
        int i = f706 + 123;
        f705 = i % 128;
        if (i % 2 != 0) {
        }
        String attribution = Tracker.getAttribution();
        if (attribution != null) {
            HashMap map = new HashMap();
            map.put(m591(null, "\u008b\u0090\u008b\u0095", null, 127).intern(), attribution);
            vVar.m1357(m591(null, "\u008c\u0097", null, 127).intern(), map, m587());
            int i2 = f705 + 35;
            f706 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean m594() {
        int i = f706 + 31;
        f705 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            mo595();
            int i2 = f705 + 23;
            f706 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return true;
        } catch (ClassNotFoundException e2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m586() {
        int i = f706 + 47;
        f705 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            mo596();
            int i2 = f705 + 71;
            f706 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return true;
        } catch (ClassNotFoundException e2) {
            return false;
        }
    }

    static class a extends c {
        private a() {
            super((byte) 0);
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.soomla.traceback.i.ac.c, com.soomla.traceback.i.ac
        /* JADX INFO: renamed from: ˋ */
        protected final Class mo595() throws ClassNotFoundException {
            return AttributionListener.class;
        }

        @Override // com.soomla.traceback.i.ac.c, com.soomla.traceback.i.ac
        /* JADX INFO: renamed from: ˏ */
        protected final Class mo596() throws ClassNotFoundException {
            return AttributionUpdateListener.class;
        }
    }

    static class c extends ac {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f729;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f730;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static char f731;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ac$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ac$c;-><clinit>()V");
                safedk_ac$c_clinit_3f3f91a38070666301fe6b1f53b555c3();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ac$c;-><clinit>()V");
            }
        }

        static void safedk_ac$c_clinit_3f3f91a38070666301fe6b1f53b555c3() {
            f730 = 0;
            f729 = 1;
            f731 = (char) 5570;
        }

        private c() {
        }

        /* synthetic */ c(byte b) {
            this();
        }

        @Override // com.soomla.traceback.i.ac
        /* JADX INFO: renamed from: ˋ */
        protected Class mo595() throws ClassNotFoundException {
            int i = f730 + 21;
            f729 = i % 128;
            if (i % 2 == 0) {
            }
            Class<?> cls = Class.forName(m598((char) 0, "\u0000\u0000\u0000\u0000", "\ue66d걊䜙\uf06dꘉ滛榓砒蚈䁞Ꮩ峸豗ᵂ\u1cc9\ua87d亂涤嬕ꝿ뚖퐑㱜軾\uf613⚚챖藎\uf20c\uded8㬱벵撖恧⋺ꆗ", 0, "ࠁፎ䯼\ueb5c").intern());
            int i2 = f729 + 87;
            f730 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                default:
                    Object obj = null;
                    super.hashCode();
                case 1:
                    return cls;
            }
        }

        @Override // com.soomla.traceback.i.ac
        /* JADX INFO: renamed from: ˏ */
        protected Class mo596() throws ClassNotFoundException {
            int i = f730 + 91;
            f729 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    return Class.forName(m598((char) 51157, "\u0000\u0000\u0000\u0000", "磱皟\u09b5Ю⧞툫ퟞ쥒懮៏볞燌昨\ue1e0녈\ue81d挴웤翼䈴ன롚桶\uf683᳃꾧綱＝扯\uf688滝ᓌ郾츣뿴涋鬷幤⛷펻蝨井", 0, "⚍槇햾껇").intern());
                default:
                    return Class.forName(m598((char) 51157, "\u0000\u0000\u0000\u0000", "磱皟\u09b5Ю⧞툫ퟞ쥒懮៏볞燌昨\ue1e0녈\ue81d挴웤翼䈴ன롚桶\uf683᳃꾧綱＝扯\uf688滝ᓌ郾츣뿴涋鬷幤⛷펻蝨井", 1, "⚍槇햾껇").intern());
            }
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0091. Please report as an issue. */
        /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
            java.lang.UnsupportedOperationException
            	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
            	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
            */
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static java.lang.String m598(char r10, java.lang.String r11, java.lang.String r12, int r13, java.lang.String r14) {
            /*
                if (r14 == 0) goto L7d
                int r0 = com.soomla.traceback.i.ac.c.f729
                int r0 = r0 + 115
                int r1 = r0 % 128
                com.soomla.traceback.i.ac.c.f730 = r1
                int r0 = r0 % 2
                if (r0 == 0) goto Le
            Le:
                char[] r0 = r14.toCharArray()
            L12:
                char[] r0 = (char[]) r0
                if (r12 == 0) goto L9c
                r1 = 60
            L18:
                switch(r1) {
                    case 60: goto L7f;
                    default: goto L1b;
                }
            L1b:
                r1 = r12
            L1c:
                char[] r1 = (char[]) r1
                if (r11 == 0) goto La3
                r2 = 28
            L22:
                switch(r2) {
                    case 26: goto La7;
                    default: goto L25;
                }
            L25:
                int r2 = com.soomla.traceback.i.ac.c.f729
                int r2 = r2 + 1
                int r3 = r2 % 128
                com.soomla.traceback.i.ac.c.f730 = r3
                int r2 = r2 % 2
                if (r2 == 0) goto L31
            L31:
                char[] r2 = r11.toCharArray()
            L35:
                char[] r2 = (char[]) r2
                java.lang.Object r0 = r0.clone()
                r3 = r0
                char[] r3 = (char[]) r3
                java.lang.Object r0 = r2.clone()
                char[] r0 = (char[]) r0
                r2 = 0
                char r4 = r3[r2]
                r4 = r4 ^ r10
                char r4 = (char) r4
                r3[r2] = r4
                r2 = 2
                char r4 = r0[r2]
                char r5 = (char) r13
                int r4 = r4 + r5
                char r4 = (char) r4
                r0[r2] = r4
                int r4 = r1.length
                char[] r5 = new char[r4]
                r2 = 0
            L57:
                if (r2 >= r4) goto L95
                int r6 = com.soomla.traceback.i.ac.c.f730
                int r6 = r6 + 35
                int r7 = r6 % 128
                com.soomla.traceback.i.ac.c.f729 = r7
                int r6 = r6 % 2
                if (r6 != 0) goto L65
            L65:
                com.soomla.traceback.i.a.m575(r3, r0, r2)
                char r6 = r1[r2]
                int r7 = r2 + 3
                int r7 = r7 % 4
                char r7 = r3[r7]
                r6 = r6 ^ r7
                long r6 = (long) r6
                char r8 = com.soomla.traceback.i.ac.c.f731
                long r8 = (long) r8
                long r6 = r6 ^ r8
                int r6 = (int) r6
                char r6 = (char) r6
                r5[r2] = r6
                int r2 = r2 + 1
                goto L57
            L7d:
                r0 = r14
                goto L12
            L7f:
                char[] r1 = r12.toCharArray()
                int r2 = com.soomla.traceback.i.ac.c.f730
                int r2 = r2 + 31
                int r3 = r2 % 128
                com.soomla.traceback.i.ac.c.f729 = r3
                int r2 = r2 % 2
                if (r2 != 0) goto La0
                r2 = 86
            L91:
                switch(r2) {
                    case 44: goto L1c;
                    default: goto L94;
                }
            L94:
                goto L1c
            L95:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r5)
                return r0
            L9c:
                r1 = 57
                goto L18
            La0:
                r2 = 44
                goto L91
            La3:
                r2 = 26
                goto L22
            La7:
                r2 = r11
                goto L35
            */
            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ac.c.m598(char, java.lang.String, java.lang.String, int, java.lang.String):java.lang.String");
        }
    }

    class b implements AttributionListener {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static int f722;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static char[] f723;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static long f724;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        private static int f725;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private AttributionListener f726;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private v f727;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ac$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ac$b;-><clinit>()V");
                safedk_ac$b_clinit_931c86b87fe90f95ea9f839ce2e6b8b2();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ac$b;-><clinit>()V");
            }
        }

        static void safedk_ac$b_clinit_931c86b87fe90f95ea9f839ce2e6b8b2() {
            f725 = 0;
            f722 = 1;
            f724 = 8091993443187000142L;
            f723 = new char[]{'S', 33537, 1747, 35239, 3444, 37063, 5108, 38761, 6687, 40413, 8548, 42043, 10206, 43671, 11783, 45565, 13454, 47168, 15129, 48809, 17004, 50441, 18630, 55560, 23153, 57251, 20680, 54279, 18923, 51952, 19969, 49949, 17564, 63535, 32086, 65169, 29647, 63355, 26806, 60879, 24854, 57925, 26606, 39738, 7237, 37291, 5418, 38526, 2998, 36040, 1, 34208, 1791};
        }

        b(AttributionListener attributionListener, v vVar) {
            this.f726 = attributionListener;
            this.f727 = vVar;
        }

        public final void onAttributionReceived(String str) {
            try {
                ac.m589(this.f727);
            } catch (Throwable th) {
                bo.m976(m597(0, 23, (char) 0).intern(), m597(23, 30, (char) 55629).intern(), th, false);
            }
            switch (this.f726 != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i = f722 + 31;
                    f725 = i % 128;
                    switch (i % 2 != 0 ? ']' : '*') {
                        case ']':
                            this.f726.onAttributionReceived(str);
                            int i2 = 91 / 0;
                            break;
                        default:
                            this.f726.onAttributionReceived(str);
                            break;
                    }
                    break;
            }
            int i3 = f725 + 63;
            f722 = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                super.hashCode();
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static String m597(int i, int i2, char c) {
            char[] cArr;
            int i3 = f725 + 41;
            f722 = i3 % 128;
            switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    cArr = new char[i2];
                    break;
                default:
                    cArr = new char[i2];
                    break;
            }
            for (int i4 = 0; i4 < i2; i4++) {
                cArr[i4] = (char) ((((long) f723[i + i4]) ^ (((long) i4) * f724)) ^ ((long) c));
            }
            String str = new String(cArr);
            int i5 = f725 + 103;
            f722 = i5 % 128;
            switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    Object[] objArr = null;
                    int length = objArr.length;
                default:
                    return str;
            }
        }
    }

    class e implements AttributionUpdateListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static boolean f732;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static int f733;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static char[] f734;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f735;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static boolean f736;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        private static int f737;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private v f739;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private AttributionUpdateListener f740;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ac$e;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ac$e;-><clinit>()V");
                safedk_ac$e_clinit_fdb5597e2feae8cd2f33aee1f02e8c06();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ac$e;-><clinit>()V");
            }
        }

        static void safedk_ac$e_clinit_fdb5597e2feae8cd2f33aee1f02e8c06() {
            f733 = 0;
            f737 = 1;
            f734 = new char[]{263, 259, 257, 256, 245, 212, 255, 291, 279, 284, 277, 298, 247, 290, 281, 296, 294, 249, 285, 278, 297, 265, 292, 280};
            f732 = true;
            f736 = true;
            f735 = 180;
        }

        e(AttributionUpdateListener attributionUpdateListener, v vVar) {
            this.f740 = attributionUpdateListener;
            this.f739 = vVar;
        }

        public final void onAttributionUpdated(String str) {
            int i = f733 + 97;
            f737 = i % 128;
            if (i % 2 == 0) {
            }
            try {
                ac.m589(this.f739);
            } catch (Throwable th) {
                bo.m976(m599(null, "\u0091\u0088\u0090\u0089\u008f\u008e\u008e\u0088\u008d\u008b\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m599(null, "\u0098\u008f\u0090\u008b\u0098\u0097\u0096\u008e\u0088\u0093\u0090\u0095\u0094\u0093\u0091\u0090\u0090\u0085\u008e\u0088\u0086\u008e\u0093\u0086\u0091\u0088\u0091\u0091\u0092", null, 127).intern(), th, false);
            }
            switch (this.f740 != null ? (char) 0 : (char) 1) {
                case 0:
                    int i2 = f733 + 79;
                    f737 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    this.f740.onAttributionUpdated(str);
                    break;
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static String m599(int[] iArr, String str, String str2, int i) throws UnsupportedEncodingException {
            Object bytes;
            int length;
            char[] cArr;
            int i2 = 0;
            int i3 = f733 + 7;
            f737 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            char[] charArray = str2 != null ? str2.toCharArray() : str2;
            switch (str != null ? (char) 0 : (char) 1) {
                case 0:
                    bytes = str.getBytes("ISO-8859-1");
                    break;
                default:
                    bytes = str;
                    break;
            }
            byte[] bArr = (byte[]) bytes;
            char[] cArr2 = f734;
            int i4 = f735;
            if (f732) {
                int length2 = bArr.length;
                char[] cArr3 = new char[length2];
                while (i2 < length2) {
                    int i5 = f733 + 45;
                    f737 = i5 % 128;
                    if (i5 % 2 == 0) {
                        cArr3[i2] = (char) (cArr2[bArr[(length2 >>> 1) / i2] >>> i] * i4);
                        i2 += 87;
                    } else {
                        cArr3[i2] = (char) (cArr2[bArr[(length2 - 1) - i2] + i] - i4);
                        i2++;
                    }
                }
                return new String(cArr3);
            }
            if (!f736) {
                int length3 = iArr.length;
                char[] cArr4 = new char[length3];
                while (i2 < length3) {
                    cArr4[i2] = (char) (cArr2[iArr[(length3 - 1) - i2] - i] - i4);
                    i2++;
                }
                return new String(cArr4);
            }
            int i6 = f737 + 49;
            f733 = i6 % 128;
            if (i6 % 2 != 0) {
                length = charArray.length;
                cArr = new char[length];
            } else {
                length = charArray.length;
                cArr = new char[length];
            }
            while (true) {
                switch (i2 < length ? (char) 23 : '\n') {
                    case '\n':
                        return new String(cArr);
                    default:
                        cArr[i2] = (char) (cArr2[charArray[(length - 1) - i2] - i] - i4);
                        i2++;
                        break;
                }
            }
        }
    }

    @Override // com.soomla.traceback.i.ad
    /* JADX INFO: renamed from: ˏ */
    public final void mo583(Context context, final v vVar) {
        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.ac.2
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                ac.m592(ac.this, vVar);
            }
        });
        int i = f705 + 3;
        f706 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m592(ac acVar, final v vVar) {
        try {
            new Handler().post(new SafeRunnable() { // from class: com.soomla.traceback.i.ac.5
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    ac.m588(ac.this, vVar);
                }
            });
            m593(vVar);
            synchronized (ac.class) {
                acVar.f712++;
                if (acVar.f711 && acVar.f712 < 5) {
                    new Handler(Looper.getMainLooper()).postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.i.ac.3
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            ac.m592(ac.this, vVar);
                        }
                    }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        } catch (Throwable th) {
            synchronized (ac.class) {
                acVar.f711 = false;
            }
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m588(com.soomla.traceback.i.ac r11, com.soomla.traceback.i.v r12) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ac.m588(com.soomla.traceback.i.ac, com.soomla.traceback.i.v):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m591(int[] iArr, String str, String str2, int i) throws UnsupportedEncodingException {
        Object charArray;
        byte[] bytes;
        int length;
        int i2;
        char[] cArr;
        int i3 = 0;
        switch (str2 != null ? (char) 0 : (char) 1) {
            case 0:
                int i4 = f706 + 41;
                f705 = i4 % 128;
                switch (i4 % 2 != 0 ? '/' : (char) 23) {
                    case '/':
                        charArray = str2.toCharArray();
                        int i5 = 99 / 0;
                        break;
                    default:
                        charArray = str2.toCharArray();
                        break;
                }
                int i6 = f705 + 123;
                f706 = i6 % 128;
                if (i6 % 2 == 0) {
                }
                break;
            default:
                charArray = str2;
                break;
        }
        char[] cArr2 = (char[]) charArray;
        if (str != null) {
            int i7 = f706 + 103;
            f705 = i7 % 128;
            if (i7 % 2 != 0) {
                bytes = str.getBytes("ISO-8859-1");
                int i8 = 46 / 0;
            } else {
                bytes = str.getBytes("ISO-8859-1");
            }
        } else {
            bytes = str;
        }
        byte[] bArr = bytes;
        char[] cArr3 = f708;
        int i9 = f709;
        if (f710) {
            int length2 = bArr.length;
            char[] cArr4 = new char[length2];
            while (i3 < length2) {
                int i10 = f705 + 99;
                f706 = i10 % 128;
                if (i10 % 2 == 0) {
                    cArr4[i3] = (char) (cArr3[bArr[(length2 + 0) * i3] * i] - i9);
                    i3 += 46;
                } else {
                    cArr4[i3] = (char) (cArr3[bArr[(length2 - 1) - i3] + i] - i9);
                    i3++;
                }
            }
            String str3 = new String(cArr4);
            int i11 = f705 + 11;
            f706 = i11 % 128;
            if (i11 % 2 == 0) {
            }
            return str3;
        }
        switch (f707 ? 'C' : (char) 18) {
            case 'C':
                int i12 = f705 + 11;
                f706 = i12 % 128;
                if (i12 % 2 == 0) {
                    length = cArr2.length;
                    i2 = 1;
                    cArr = new char[length];
                } else {
                    length = cArr2.length;
                    i2 = 0;
                    cArr = new char[length];
                }
                while (i2 < length) {
                    cArr[i2] = (char) (cArr3[cArr2[(length - 1) - i2] - i] - i9);
                    i2++;
                }
                return new String(cArr);
            default:
                int length3 = iArr.length;
                char[] cArr5 = new char[length3];
                while (i3 < length3) {
                    int i13 = f705 + 93;
                    f706 = i13 % 128;
                    if (i13 % 2 == 0) {
                    }
                    cArr5[i3] = (char) (cArr3[iArr[(length3 - 1) - i3] - i] - i9);
                    i3++;
                }
                return new String(cArr5);
        }
    }
}
