package com.soomla.traceback.integrations.mopub;

import com.mopub.nativeads.BaseNativeAd;
import com.mopub.nativeads.ImpressionInterface;
import com.mopub.nativeads.NativeAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class o extends h {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static char[] f2381;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static long f2382;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2383;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Field f2384;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Field f2385;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Field f2386;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Field f2387;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f2388;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static Field f2389;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/o;-><clinit>()V");
            safedk_o_clinit_00dd84a74e3d25ada0a5c09122149b14();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/o;-><clinit>()V");
        }
    }

    public static void safedk_BaseNativeAd_setNativeEventListener_04ac9bbba4ffbfb5733dfeaa481ac398(BaseNativeAd p0, BaseNativeAd.NativeEventListener p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/BaseNativeAd;->setNativeEventListener(Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/BaseNativeAd;->setNativeEventListener(Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;)V");
            p0.setNativeEventListener(p1);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/BaseNativeAd;->setNativeEventListener(Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;)V");
        }
    }

    public static int safedk_ImpressionInterface_getImpressionMinTimeViewed_0a0bff93b9f49d7039ecc5fdecc63a30(ImpressionInterface p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/ImpressionInterface;->getImpressionMinTimeViewed()I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/ImpressionInterface;->getImpressionMinTimeViewed()I");
        int impressionMinTimeViewed = p0.getImpressionMinTimeViewed();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/ImpressionInterface;->getImpressionMinTimeViewed()I");
        return impressionMinTimeViewed;
    }

    public static String safedk_NativeAd_getAdUnitId_ac6eda67854728503a69c3913f58ab2b(NativeAd p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->getAdUnitId()Ljava/lang/String;");
        String adUnitId = p0.getAdUnitId();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->getAdUnitId()Ljava/lang/String;");
        return adUnitId;
    }

    public static BaseNativeAd safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(NativeAd p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->getBaseNativeAd()Lcom/mopub/nativeads/BaseNativeAd;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->getBaseNativeAd()Lcom/mopub/nativeads/BaseNativeAd;");
        BaseNativeAd baseNativeAd = p0.getBaseNativeAd();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->getBaseNativeAd()Lcom/mopub/nativeads/BaseNativeAd;");
        return baseNativeAd;
    }

    static void safedk_o_clinit_00dd84a74e3d25ada0a5c09122149b14() {
        f2388 = 0;
        f2383 = 1;
        f2382 = 1045036570989358240L;
        f2381 = new char[]{55485, 13313, 481, 7491, 27170, 18319, 21262, 41155, 48513, 35102, 59099, 62060, 53024, 56495, 10330, 1511, 4760, 28203, 31724, 22383, 42013, 45483, 36194, 39655, 63389, 49978, 53451, 11360, 14603, 5820, 'E', 60626, 55602, 50575, 45810, 40704, 35751, 30725, 25972, 20948, 15913, 10894, 6119, 1024, 61614, 56577, 51828, 46793, 41782, 36741, 31904, 26945, 21924, 26131, 35473, 48974, 41931, 54460, 'E', 60626, 55602, 50575, 45810, 40704, 35762, 30725, 25968, 20940, 15905, 10883, 6121, 1102, 61607, 56640, 51822, 46785, 41780, 36745, 31990, 26949, 21984, 16897, 12132, 7040, 2092, 62601, 57843, 52820, 47781, 42766, 37989, 32978, 'E', 60626, 55602, 50575, 45810, 40704, 35751, 30725, 25972, 20948, 15913, 10894, 6119, 1024, 61582, 56577, 51828, 46793, 41782, 36741, 31941, 26966, 21925, 16910, 12148, 7148, 2089, 62611, 57844, 52805, 47790, 42757, 38002, 32896, 27942, 22930, 18159, 13133, 8160, 3106, 63841, 58835, 53797, 48814, 44001, 38996, 33961, 28950, 24165, 19169, 14116, 'E', 60626, 55602, 50575, 45810, 40704, 35763, 30725, 25972, 20948, 15913, 10894, 6119, 1024, 61609, 56589, 51824, 46802, 41765, 36755, 31987, 26953, 21935, 16910, 12064, 7124, 2089, 62605, 57829, 52819, 47796, 42753, 37997, 32976, 24684, 36091, 47387, 42406, 53979, 65321, 60298, 6177, 1356, 12778, 24066, 19104, 30663, 25710, 37065, 48420, 43590, 55033, 49948, 61355, 7305, 2408, 13709, 'h', 60628, 55604, 50576, 45754, 40719, 35823, 30733, 25968, 20952, 15982, 10893, 6127, 1104, 61621, 56578, 51758, 46787, 41775, 36749, 'h', 60628, 55604, 50576, 45811, 40730, 35823, 30799, 25965, 20944, 15928, 10958, 6125, 1103, 61616, 56597, 51810, 46734, 41763, 36751, 31981, 'm', 60624, 55566, 50565, 45812, 40791, 35759, 30738, 25963, 'a', 60612, 55591, 50578, 45807, 40789, 35760, 30783, 25972, 20953, 15920, 10885, 'm', 60624, 55556, 50579, 45808, 40803, 35762, 30725, 25953, 20948, 15913, 10902, 6117, 1129, 61604, 42709, 19044, 32659, 25399, 5186, 14847, 11520, 57011, 50153, 63359, 39058, 'm', 60624, 55561, 50573, 45808, 40820, 35762, 30731, 25971, 443, 60716, 55500, 50289, 45836, 40702, 35417, 31227, 25738, 20522, 16343, 11120, 5657, 1534, 61783, 56560, 52120, 46897, 41630, 36472, 32012, 26801, 21587, 17342, 11920, 6719, 2506, 62839, 57352, 53179, 47902, 42751, 38298, 'E', 60626, 55602, 50575, 45810, 40704, 35751, 30725, 25972, 20948, 15913, 10894, 6119, 1024, 61609, 56589, 51824, 46802, 41765, 36755, 31987, 26953, 21935, 16910, 12064, 7125, 2098, 62604, 57760, 52820, 47794, 42753, 37987, 32971, 27941, 22930, 18163, 13056, 8102, 3090, 63855, 58829, 53856, 48782, 44001, 38996, 33961, 28950, 24165, 19072, 14113, 9092, 18498, 42214, 37147, 55511, 13432, 415, '?', 48170, 20631, 25926, 31171, 3716, 8971, 14310, 50260, 55604, 'E', 60626, 55602, 50575, 45810, 40704, 35763, 30725, 25972, 20948, 15913, 10894, 6119, 1024, 61608, 56577, 51827, 46792, 41824, 36745, 31982, 26880, 21930, 16915, 12143, 7118, 2144, 62598, 57839, 52818, 47840, 42766, 37985, 32980, 27945, 22934, 18149, 13056, 8097, 3076};
    }

    o(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.mopub.o$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass3 extends SafeRunnable {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private /* synthetic */ BaseNativeAd f2390;

        AnonymousClass3(BaseNativeAd baseNativeAd) {
            this.f2390 = baseNativeAd;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            o.this.m1859(this.f2390);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final NativeAd m1858(BaseNativeAd baseNativeAd) {
        BaseNativeAd.NativeEventListener nativeEventListener;
        try {
            BaseNativeAd.NativeEventListener nativeEventListenerM1851 = m1851(baseNativeAd);
            if (nativeEventListenerM1851 instanceof d) {
                BaseNativeAd.NativeEventListener nativeEventListenerM1861 = ((d) nativeEventListenerM1851).m1861();
                int i = f2388 + 117;
                f2383 = i % 128;
                switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        nativeEventListener = nativeEventListenerM1861;
                        break;
                    default:
                        nativeEventListener = nativeEventListenerM1861;
                        break;
                }
            } else {
                nativeEventListener = nativeEventListenerM1851;
            }
            switch (f2384 == null ? 'R' : '2') {
                case 'R':
                    int i2 = f2388 + 17;
                    f2383 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    Field firstFieldOfType = getAgent().getFirstFieldOfType(nativeEventListener, NativeAd.class);
                    f2384 = firstFieldOfType;
                    firstFieldOfType.setAccessible(true);
                    break;
            }
            return (NativeAd) f2384.get(nativeEventListener);
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 30, 23).intern(), m1854((char) 26206, 53, 5).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private BaseNativeAd.NativeEventListener m1851(BaseNativeAd baseNativeAd) {
        int i = f2388 + 53;
        f2383 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            switch (f2385 == null ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i2 = f2388 + 55;
                    f2383 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    Field firstFieldOfType = getAgent().getFirstFieldOfType(BaseNativeAd.class, BaseNativeAd.NativeEventListener.class);
                    f2385 = firstFieldOfType;
                    firstFieldOfType.setAccessible(true);
                    int i3 = f2388 + 107;
                    f2383 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    break;
            }
            return (BaseNativeAd.NativeEventListener) f2385.get(baseNativeAd);
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 92, 51).intern(), m1854((char) 26206, 53, 5).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean m1853(NativeAd nativeAd) {
        int i = f2388 + 63;
        f2383 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            switch (f2387 == null ? (char) 28 : '\'') {
                case 28:
                    int i2 = f2383 + 115;
                    f2388 = i2 % 128;
                    switch (i2 % 2 != 0 ? 'A' : 'B') {
                        case 'B':
                            Field firstFieldOfType = getAgent().getFirstFieldOfType(BaseNativeAd.class, Set.class);
                            f2387 = firstFieldOfType;
                            firstFieldOfType.setAccessible(true);
                            break;
                        default:
                            Field firstFieldOfType2 = getAgent().getFirstFieldOfType(BaseNativeAd.class, Set.class);
                            f2387 = firstFieldOfType2;
                            firstFieldOfType2.setAccessible(false);
                            break;
                    }
                    break;
            }
            if (((Set) f2387.get(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAd))).size() <= 0) {
                return false;
            }
            int i3 = f2388 + 13;
            f2383 = i3 % 128;
            if (i3 % 2 != 0) {
                return true;
            }
            Object obj = null;
            super.hashCode();
            return true;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 24617, 177, 23).intern(), m1854((char) 26206, 53, 5).intern(), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x012b A[Catch: Exception -> 0x00d1, PHI: r0
      0x012b: PHI (r0v20 java.lang.String) = (r0v17 java.lang.String), (r0v22 java.lang.String) binds: [B:29:0x0129, B:21:0x0071] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x00d1, blocks: (B:3:0x0004, B:7:0x001b, B:8:0x0024, B:11:0x002c, B:18:0x0053, B:21:0x0071, B:22:0x0074, B:30:0x012b, B:28:0x010f, B:17:0x004d, B:12:0x002f), top: B:35:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0024 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1855(NativeAd nativeAd, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Iterator<String> it;
        String next;
        try {
            Set<String> setM1849 = m1849(nativeAd, true);
            JSONArray jSONArray = new JSONArray();
            if (setM1849 != null) {
                int i = f2388 + 81;
                f2383 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 15 / 0;
                    it = setM1849.iterator();
                } else {
                    it = setM1849.iterator();
                }
                while (true) {
                    switch (it.hasNext() ? '*' : (char) 26) {
                        case '*':
                            int i3 = f2383 + 73;
                            f2388 = i3 % 128;
                            if (i3 % 2 == 0) {
                                next = it.next();
                                jSONArray.put(next);
                                switch (!next.startsWith(m1854((char) 0, 200, 20).intern()) ? 'c' : '\t') {
                                    case 'c':
                                        if (!next.startsWith(m1854((char) 0, 220, 21).intern())) {
                                        }
                                        break;
                                    default:
                                        break;
                                }
                                break;
                            } else {
                                next = it.next();
                                jSONArray.put(next);
                                if (!next.startsWith(m1854((char) 0, 23658, 61).intern())) {
                                    if (!next.startsWith(m1854((char) 0, 220, 21).intern())) {
                                    }
                                    break;
                                }
                            }
                            getAgent().copyJSONEntries(jSONObject3, m1774(next, m1848(nativeAd)));
                            jSONObject2.put(m1854((char) 0, 241, 9).intern(), getAgent().getQueryParameter(next, m1854((char) 0, 250, 12).intern()));
                            jSONObject2.put(m1854((char) 0, 262, 15).intern(), getAgent().getQueryParameter(next, m1854((char) 42678, 277, 11).intern()));
                            break;
                        default:
                            break;
                    }
                }
            }
            jSONObject.put(m1854((char) 0, 288, 9).intern(), jSONArray);
            int i4 = f2388 + 91;
            f2383 = i4 % 128;
            if (i4 % 2 == 0) {
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 510, 297, 33).intern(), m1854((char) 26206, 53, 5).intern(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052 A[SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private java.lang.String m1848(com.mopub.nativeads.NativeAd r8) {
        /*
            r7 = this;
            r2 = 0
            r6 = 55476(0xd8b4, float:7.7738E-41)
            r4 = 0
            java.util.Set r1 = r7.m1849(r8, r4)
            if (r1 == 0) goto L82
            int r0 = com.soomla.traceback.integrations.mopub.o.f2388
            int r0 = r0 + 29
            int r3 = r0 % 128
            com.soomla.traceback.integrations.mopub.o.f2383 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L87
            r0 = 44
        L19:
            switch(r0) {
                case 34: goto L53;
                default: goto L1c;
            }
        L1c:
            java.util.Iterator r0 = r1.iterator()
            super.hashCode()
            r1 = r0
        L24:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L82
            int r0 = com.soomla.traceback.integrations.mopub.o.f2383
            int r0 = r0 + 87
            int r3 = r0 % 128
            com.soomla.traceback.integrations.mopub.o.f2388 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L59
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            r3 = 6426(0x191a, float:9.005E-42)
            r5 = 2
            java.lang.String r3 = m1854(r6, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r3 = m1856(r0, r3)
            if (r3 == 0) goto L8a
            r3 = r4
        L4e:
            switch(r3) {
                case 1: goto L75;
                default: goto L52;
            }
        L51:
        L52:
            return r0
        L53:
            java.util.Iterator r0 = r1.iterator()
            r1 = r0
            goto L24
        L59:
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            r3 = 385(0x181, float:5.4E-43)
            r5 = 3
            java.lang.String r3 = m1854(r6, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r3 = m1856(r0, r3)
            if (r3 == 0) goto L84
            r3 = 66
        L72:
            switch(r3) {
                case 66: goto L51;
                default: goto L75;
            }
        L75:
            int r0 = com.soomla.traceback.integrations.mopub.o.f2388
            int r0 = r0 + 77
            int r3 = r0 % 128
            com.soomla.traceback.integrations.mopub.o.f2383 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L24
            goto L24
        L82:
            r0 = r2
            goto L52
        L84:
            r3 = 98
            goto L72
        L87:
            r0 = 34
            goto L19
        L8a:
            r3 = 1
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.o.m1848(com.mopub.nativeads.NativeAd):java.lang.String");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Set<String> m1849(NativeAd nativeAd, boolean z) {
        boolean z2;
        try {
            if (f2386 == null) {
                Field firstFieldOfType = getAgent().getFirstFieldOfType(NativeAd.class, Set.class, 0);
                f2386 = firstFieldOfType;
                firstFieldOfType.setAccessible(true);
            }
            Set<String> set = (Set) f2386.get(nativeAd);
            Iterator<String> it = set.iterator();
            while (true) {
                switch (it.hasNext() ? '7' : '#') {
                    case '7':
                        if (m1856(it.next(), m1854((char) 18475, 382, 3).intern())) {
                            int i = f2388 + 19;
                            f2383 = i % 128;
                            if (i % 2 == 0) {
                            }
                            z2 = true;
                        }
                        break;
                    default:
                        z2 = false;
                        break;
                }
            }
            switch (z2 ? (char) 1 : (char) 0) {
                case 1:
                    int i2 = f2388 + 73;
                    f2383 = i2 % 128;
                    switch (i2 % 2 == 0 ? '@' : (char) 23) {
                        case 23:
                            if (z) {
                                return set;
                            }
                            break;
                        default:
                            int i3 = 96 / 0;
                            if (z) {
                                return set;
                            }
                            break;
                    }
                    break;
                default:
                    switch (!z ? 'b' : '&') {
                        case 'b':
                            int i4 = f2383 + 9;
                            f2388 = i4 % 128;
                            if (i4 % 2 != 0) {
                            }
                            return set;
                    }
                    getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 330, 52).intern(), m1854((char) 26206, 53, 5).intern(), e);
                    return null;
            }
            if (f2389 == null) {
                int i5 = f2383 + 43;
                f2388 = i5 % 128;
                if (i5 % 2 != 0) {
                }
                Field firstFieldOfType2 = getAgent().getFirstFieldOfType(NativeAd.class, Set.class, 1);
                f2389 = firstFieldOfType2;
                firstFieldOfType2.setAccessible(true);
                int i6 = f2383 + 17;
                f2388 = i6 % 128;
                if (i6 % 2 != 0) {
                }
            }
            return (Set) f2389.get(nativeAd);
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 330, 52).intern(), m1854((char) 26206, 53, 5).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static boolean m1856(String str, String str2) {
        int i = f2388 + 79;
        f2383 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                if (!str.contains(m1854((char) 0, 388, 1).intern())) {
                    return false;
                }
                break;
            default:
                if (!str.contains(m1854((char) 0, 27960, 0).intern())) {
                    return false;
                }
                break;
        }
        switch (str.substring(str.indexOf(m1854((char) 0, 388, 1).intern()) + (-3)).startsWith(new StringBuilder().append(str2).append(m1854((char) 0, 388, 1).intern()).toString()) ? (char) 0 : (char) 17) {
            case 17:
                return false;
            default:
                int i2 = f2388 + 53;
                f2383 = i2 % 128;
                switch (i2 % 2 == 0 ? '\\' : ' ') {
                    case ' ':
                        return true;
                    default:
                        Object obj = null;
                        super.hashCode();
                        return true;
                }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1857(BaseNativeAd baseNativeAd) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(this.EVENT_KEY_AD_HASH, Integer.toHexString(baseNativeAd.hashCode()));
            jSONObject.put(m1854((char) 48199, 389, 9).intern(), baseNativeAd.getClass().getName());
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 398, 40).intern(), m1854((char) 26206, 53, 5).intern(), e);
        }
        int i = f2388 + 19;
        f2383 = i % 128;
        if (i % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: loaded from: classes3.dex */
    class d implements BaseNativeAd.NativeEventListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private WeakReference<NativeAd> f2392;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private BaseNativeAd.NativeEventListener f2393;

        public static void safedk_BaseNativeAd$NativeEventListener_onAdClicked_f4b8bb09d8f26079e060a0dca60cfb01(BaseNativeAd.NativeEventListener p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;->onAdClicked()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;->onAdClicked()V");
                p0.onAdClicked();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;->onAdClicked()V");
            }
        }

        public static void safedk_BaseNativeAd$NativeEventListener_onAdImpressed_bfff07a281fcba6483817bda57eefa50(BaseNativeAd.NativeEventListener p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;->onAdImpressed()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;->onAdImpressed()V");
                p0.onAdImpressed();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/BaseNativeAd$NativeEventListener;->onAdImpressed()V");
            }
        }

        d(BaseNativeAd.NativeEventListener nativeEventListener, NativeAd nativeAd) {
            this.f2393 = nativeEventListener;
            this.f2392 = new WeakReference<>(nativeAd);
        }

        @Override // com.mopub.nativeads.BaseNativeAd.NativeEventListener
        public final void onAdImpressed() {
            o.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.o.d.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    o.m1850(o.this, (NativeAd) d.this.f2392.get());
                }
            });
            if (this.f2393 != null) {
                safedk_BaseNativeAd$NativeEventListener_onAdImpressed_bfff07a281fcba6483817bda57eefa50(this.f2393);
            }
        }

        @Override // com.mopub.nativeads.BaseNativeAd.NativeEventListener
        public final void onAdClicked() {
            o.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.o.d.1
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    o.m1852(o.this, (NativeAd) d.this.f2392.get());
                }
            });
            if (this.f2393 != null) {
                safedk_BaseNativeAd$NativeEventListener_onAdClicked_f4b8bb09d8f26079e060a0dca60cfb01(this.f2393);
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final BaseNativeAd.NativeEventListener m1861() {
            return this.f2393;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023 A[Catch: Exception -> 0x0043, PHI: r2 r3
      0x0023: PHI (r2v11 com.mopub.nativeads.BaseNativeAd$NativeEventListener) = 
      (r2v7 com.mopub.nativeads.BaseNativeAd$NativeEventListener)
      (r2v13 com.mopub.nativeads.BaseNativeAd$NativeEventListener)
     binds: [B:20:0x0084, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r3v6 com.mopub.nativeads.NativeAd) = (r3v4 com.mopub.nativeads.NativeAd), (r3v7 com.mopub.nativeads.NativeAd) binds: [B:20:0x0084, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x0043, blocks: (B:7:0x0017, B:9:0x0023, B:19:0x0078), top: B:24:0x0010 }] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m1859(BaseNativeAd baseNativeAd) {
        NativeAd nativeAdM1858;
        BaseNativeAd.NativeEventListener nativeEventListenerM1851;
        int i;
        Object obj = null;
        int i2 = f2388 + 13;
        f2383 = i2 % 128;
        try {
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    nativeAdM1858 = m1858(baseNativeAd);
                    nativeEventListenerM1851 = m1851(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAdM1858));
                    boolean z = nativeEventListenerM1851 instanceof d;
                    Object[] objArr = null;
                    int length = objArr.length;
                    if (!z) {
                        safedk_BaseNativeAd_setNativeEventListener_04ac9bbba4ffbfb5733dfeaa481ac398(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAdM1858), new d(nativeEventListenerM1851, nativeAdM1858));
                    }
                    i = f2388 + 45;
                    f2383 = i % 128;
                    switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            super.hashCode();
                            break;
                    }
                    break;
                default:
                    nativeAdM1858 = m1858(baseNativeAd);
                    nativeEventListenerM1851 = m1851(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAdM1858));
                    if (!(nativeEventListenerM1851 instanceof d)) {
                        safedk_BaseNativeAd_setNativeEventListener_04ac9bbba4ffbfb5733dfeaa481ac398(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAdM1858), new d(nativeEventListenerM1851, nativeAdM1858));
                    }
                    i = f2388 + 45;
                    f2383 = i % 128;
                    switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            super.hashCode();
                            break;
                    }
                    break;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 58, 34).intern(), m1854((char) 26206, 53, 5).intern(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[Catch: JSONException -> 0x009c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x009c, blocks: (B:25:0x0054, B:30:0x00ba), top: B:44:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ba A[Catch: JSONException -> 0x009c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x009c, blocks: (B:25:0x0054, B:30:0x00ba), top: B:44:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1850(o oVar, NativeAd nativeAd) {
        Object objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i;
        char c;
        switch (nativeAd != null ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f2388 + 107;
                f2383 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                switch (oVar.m1853(nativeAd) ? 'Z' : '.') {
                    case '.':
                        break;
                    default:
                        int i3 = f2388 + 11;
                        f2383 = i3 % 128;
                        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                            case 0:
                                JSONObject jSONObjectM1857 = oVar.m1857(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAd));
                                objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794 = safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAd);
                                int i4 = 55 / 0;
                                switch (objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794 instanceof ImpressionInterface ? (char) 1 : (char) 0) {
                                    case 1:
                                        jSONObject = jSONObjectM1857;
                                        jSONObject2 = jSONObjectM1857;
                                        i = f2383 + 97;
                                        f2388 = i % 128;
                                        if (i % 2 != 0) {
                                            c = 0;
                                        } else {
                                            c = 1;
                                        }
                                        try {
                                            switch (c) {
                                                case 0:
                                                    jSONObject.put(oVar.EVENT_KEY_TIMESTAMP, oVar.getAgent().currentTimeInMilis() ^ ((long) safedk_ImpressionInterface_getImpressionMinTimeViewed_0a0bff93b9f49d7039ecc5fdecc63a30((ImpressionInterface) objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794)));
                                                    break;
                                                default:
                                                    jSONObject.put(oVar.EVENT_KEY_TIMESTAMP, oVar.getAgent().currentTimeInMilis() - ((long) safedk_ImpressionInterface_getImpressionMinTimeViewed_0a0bff93b9f49d7039ecc5fdecc63a30((ImpressionInterface) objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794)));
                                                    break;
                                            }
                                        } catch (JSONException e) {
                                            LogUtils.LogError(m1854((char) 55534, 0, 30).intern(), m1854((char) 0, 143, 34).intern(), e);
                                        }
                                        break;
                                    default:
                                        jSONObject2 = jSONObjectM1857;
                                        break;
                                }
                                break;
                            default:
                                JSONObject jSONObjectM1858 = oVar.m1857(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAd));
                                objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794 = safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAd);
                                if (objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794 instanceof ImpressionInterface) {
                                    jSONObject = jSONObjectM1858;
                                    jSONObject2 = jSONObjectM1858;
                                    i = f2383 + 97;
                                    f2388 = i % 128;
                                    if (i % 2 != 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    switch (c) {
                                        case 0:
                                            jSONObject.put(oVar.EVENT_KEY_TIMESTAMP, oVar.getAgent().currentTimeInMilis() ^ ((long) safedk_ImpressionInterface_getImpressionMinTimeViewed_0a0bff93b9f49d7039ecc5fdecc63a30((ImpressionInterface) objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794)));
                                            break;
                                        default:
                                            jSONObject.put(oVar.EVENT_KEY_TIMESTAMP, oVar.getAgent().currentTimeInMilis() - ((long) safedk_ImpressionInterface_getImpressionMinTimeViewed_0a0bff93b9f49d7039ecc5fdecc63a30((ImpressionInterface) objSafedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794)));
                                            break;
                                    }
                                } else {
                                    jSONObject2 = jSONObjectM1858;
                                }
                                break;
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = new JSONObject();
                        oVar.m1855(nativeAd, jSONObject3, jSONObject4, jSONObject5);
                        oVar.getAgent().copyJSONEntries(jSONObject2, jSONObject3);
                        oVar.getAgent().copyJSONEntries(jSONObject2, jSONObject5);
                        oVar.sendEvent(oVar.EVENT_AD_DISPLAYED, oVar.m1775(jSONObject2, Advertising.AdType.NATIVE, safedk_NativeAd_getAdUnitId_ac6eda67854728503a69c3913f58ab2b(nativeAd), jSONObject4));
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0063. Please report as an issue. */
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
    static /* synthetic */ void m1852(com.soomla.traceback.integrations.mopub.o r7, com.mopub.nativeads.NativeAd r8) {
        /*
            r1 = 1
            r2 = 0
            int r0 = com.soomla.traceback.integrations.mopub.o.f2388
            int r0 = r0 + 23
            int r3 = r0 % 128
            com.soomla.traceback.integrations.mopub.o.f2383 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto Le
        Le:
            if (r8 == 0) goto L69
            r0 = r1
        L11:
            switch(r0) {
                case 1: goto L15;
                default: goto L14;
            }
        L14:
            return
        L15:
            int r0 = com.soomla.traceback.integrations.mopub.o.f2388
            int r0 = r0 + 27
            int r3 = r0 % 128
            com.soomla.traceback.integrations.mopub.o.f2383 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L21
        L21:
            boolean r0 = r7.m1853(r8)
            if (r0 == 0) goto L14
            com.mopub.nativeads.BaseNativeAd r0 = safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(r8)
            org.json.JSONObject r0 = r7.m1857(r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            r7.m1855(r8, r3, r4, r5)
            com.soomla.traceback.IAgent r3 = r7.getAgent()
            r3.copyJSONEntries(r0, r5)
            java.lang.String r3 = r7.EVENT_AD_CLICKED
            com.soomla.traceback.Advertising$AdType r5 = com.soomla.traceback.Advertising.AdType.NATIVE
            java.lang.String r6 = safedk_NativeAd_getAdUnitId_ac6eda67854728503a69c3913f58ab2b(r8)
            org.json.JSONObject r0 = r7.m1775(r0, r5, r6, r4)
            r7.sendEvent(r3, r0)
            int r0 = com.soomla.traceback.integrations.mopub.o.f2388
            int r0 = r0 + 71
            int r3 = r0 % 128
            com.soomla.traceback.integrations.mopub.o.f2383 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L67
        L63:
            switch(r1) {
                case 1: goto L14;
                default: goto L66;
            }
        L66:
            goto L14
        L67:
            r1 = r2
            goto L63
        L69:
            r0 = r2
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.o.m1852(com.soomla.traceback.integrations.mopub.o, com.mopub.nativeads.NativeAd):void");
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m1854(char c, int i, int i2) {
        int i3 = f2383 + 113;
        f2388 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? '_' : 'B') {
                case '_':
                    cArr[i4] = (char) ((((long) f2381[i + i4]) ^ (((long) i4) * f2382)) ^ ((long) c));
                    i4++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f2388 + 107;
                    f2383 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    return str;
            }
        }
    }
}
