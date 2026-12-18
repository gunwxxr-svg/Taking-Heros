package com.soomla.traceback.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.SafeRunnable;
import com.tenjin.android.Callback;
import com.tenjin.android.TenjinSDK;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ag implements ad {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f785;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f786;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f787;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f788;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Runnable f792;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f791 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f790 = true;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Handler f789 = new Handler(Looper.getMainLooper());

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ag;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ag;-><clinit>()V");
            safedk_ag_clinit_141cf9f03ec5a724492af2fc442d8e1e();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ag;-><clinit>()V");
        }
    }

    static void safedk_ag_clinit_141cf9f03ec5a724492af2fc442d8e1e() {
        f786 = 0;
        f788 = 1;
        f785 = 1760852026624784110L;
        f787 = new char[]{57792, 55090, 35840, 17684, 14951, 62324, 43047, 24901, 22150, 4003, 50357, 48576, 29397, 11206, 57592, 54799, 36637, 17464, 15692, 62029, 43876, 24679, 3246, 14961, 24904, 43098, 55083, 7730, 17742, 35867, 48101, 58058, 10712, 20645, 40881, 50840, 3483, 15212, 25146, 43289, 53350, 7991, 17927, 36104, 46330, 58353, 10948, 20899, 39158, 51073, 3718, 13432, 25452, 43585, 53592, 6177, 18194, 36377, 46573, 64754, 'E', 13980, 28078, 42149, 56266, 4742, 18931, 32999, 46852, 60970, 9509, 23636, 37711, 51766, 327, 14227, 28300, 42402, 56542, 5067, 19195, 33261, 47188, 61188, 9785, 23899, 37952, 52094, 53805, 58610, 49099, 30425, 2472, 49329, 25654, 21193, 2530, 49346, 49028, 30356, 11706, 35805, 48486, 58908, 12043, 20534, 44859, '=', 64626, 51842, 'E', 13980, 28078, 42149, 56266, 4742, 18931, 32999, 46852, 60970, 9509, 23636, 37711, 51766, 368, 14231, 28302, 42404, 56533, 5060, 19147, 33218, 47167, 61250, 9785, 23888, 37983, 52078, 617, 14488, 28551, 42679, 51401, 65076, 42261, 27656, 4960, 55885, 33117, 18522, 32664, 9879, 60805, 38118, 23528, 723, 51654, 65333, 'a', 13962, 28035, 42148, 56285, 4818, 18915, 33005, 46850, 60981, 40916, 43277, 62015, 15156, 17499, 36119, 54892, 8061, 10433, 29096, 47800, 50143, 3316, 21990, 40677, 43045, 61726, 14893, 17273, 35906, 54649, 7794, 'c', 13954, 28085, 42153, 56275, 4803, 18928, 32989, 46852, 60987, 9506, 23632, 37697, 51832, 347, 14238, 28297, 42400, 56535, 'o', 13980, 28091, 42155, 56278, 4815, 18935, 32296, 18647, 5102, 56060, 42381, 27796, 14234, 65211, 51530, 36967, 23394, 8707, 60698, 46121, 32573, 18919, 4312, 5469, 9122, 30875, 45449, 52984, 2017, 23796, 38341, 41514, 64259, 12292, 18815, 34413, 57199, 5215, 8894, 31663, 45186, 51687, 1766, 24543, 38092, 44344, 64056, 32358, 18564, 5047, 55969, 42456, 27840, 14309, 44029, 40255, 50700, 3866, 28771, 47483, 57950, 11036, 7356, 17797, 36483, 63473, 14579, 25051, 43726, 39977, 50490, 65257, 51248, 37634, 23049, 9574, 60458, 46943, 32331, 18856, 4230, 56201, 41720, 28131, 13466, 65513, 51501, 36917, 23308, 8819, 60754, 46165, 32601, 18099, 4590, 55450, 41979, 27365, 13786, 64704};
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ Handler m650(ag agVar) {
        int i = f786 + 21;
        f788 = i % 128;
        if (i % 2 == 0) {
        }
        Handler handler = agVar.f789;
        int i2 = f786 + 109;
        f788 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return handler;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m656(TenjinSDK tenjinSDK) {
        int i = f786 + 31;
        f788 = i % 128;
        if (i % 2 == 0) {
        }
        boolean zM647 = m647(tenjinSDK);
        int i2 = f788 + 9;
        f786 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return zM647;
    }

    @Override // com.soomla.traceback.i.ad
    /* JADX INFO: renamed from: ˏ */
    public final void mo583(final Context context, final v vVar) {
        this.f792 = new SafeRunnable() { // from class: com.soomla.traceback.i.ag.4
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                ag.m659(ag.this, context, vVar);
            }
        };
        this.f789.post(this.f792);
        int i = f788 + 71;
        f786 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 64 / 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040 A[FALL_THROUGH, PHI: r0
      0x0040: PHI (r0v1 boolean) = (r0v0 boolean), (r0v0 boolean), (r0v2 boolean), (r0v2 boolean) binds: [B:14:0x0042, B:7:0x002a, B:11:0x003c, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m647(TenjinSDK tenjinSDK) {
        Object obj = null;
        boolean z = false;
        int i = f788 + 59;
        f786 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            switch (bt.m1063(TenjinSDK.class, bt.m1079().setTypeToFind(Callback.class).build()).get(tenjinSDK) != null ? '^' : 'G') {
                default:
                    z = true;
                    int i2 = f788 + 93;
                    f786 = i2 % 128;
                    switch (i2 % 2 != 0 ? 'Z' : ']') {
                        case 'Z':
                            super.hashCode();
                        default:
                            return z;
                    }
                case 'G':
                    return z;
            }
        } catch (Exception e) {
            bo.m980(m651(0, 22, (char) 57747).intern(), m651(60, 28, (char) 0).intern(), m651(88, 6, (char) 53881).intern(), e, null);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private TenjinSDK m658() {
        TenjinSDK tenjinSDK;
        int i = f786 + 101;
        f788 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 1:
                    tenjinSDK = (TenjinSDK) bt.m1063(TenjinSDK.class, bt.m1079().setTypeToFind(TenjinSDK.class).build()).get(null);
                    Object obj = null;
                    super.hashCode();
                    break;
                default:
                    tenjinSDK = (TenjinSDK) bt.m1063(TenjinSDK.class, bt.m1079().setTypeToFind(TenjinSDK.class).build()).get(null);
                    break;
            }
            return tenjinSDK;
        } catch (Exception e) {
            bo.m980(m651(0, 22, (char) 57747).intern(), m651(110, 32, (char) 0).intern(), m651(88, 6, (char) 53881).intern(), e, null);
            this.f790 = false;
            this.f789 = null;
            this.f792 = null;
            return null;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static AsyncTask m649(TenjinSDK tenjinSDK) {
        int i = f788 + 95;
        f786 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            AsyncTask asyncTask = (AsyncTask) bt.m1063(TenjinSDK.class, bt.m1079().setTypeToFind(AsyncTask.class).build()).get(tenjinSDK);
            int i2 = f788 + 41;
            f786 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return asyncTask;
        } catch (Exception e) {
            bo.m980(m651(0, 22, (char) 57747).intern(), m651(281, 29, (char) 65196).intern(), m651(88, 6, (char) 53881).intern(), e, null);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f A[Catch: Exception -> 0x009e, TRY_ENTER, TryCatch #0 {Exception -> 0x009e, blocks: (B:4:0x0012, B:7:0x0036, B:10:0x003d, B:14:0x0043, B:19:0x005f, B:21:0x006c, B:22:0x0070, B:28:0x0086, B:29:0x008d, B:38:0x00d7), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x006c A[Catch: Exception -> 0x009e, PHI: r0
      0x006c: PHI (r0v37 java.lang.reflect.Type[]) = (r0v35 java.lang.reflect.Type[]), (r0v41 java.lang.reflect.Type[]) binds: [B:30:0x0098, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x009e, blocks: (B:4:0x0012, B:7:0x0036, B:10:0x003d, B:14:0x0043, B:19:0x005f, B:21:0x006c, B:22:0x0070, B:28:0x0086, B:29:0x008d, B:38:0x00d7), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:4:0x0012, B:7:0x0036, B:10:0x003d, B:14:0x0043, B:19:0x005f, B:21:0x006c, B:22:0x0070, B:28:0x0086, B:29:0x008d, B:38:0x00d7), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:7:0x0036->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static <T> Map<String, T> m653(TenjinSDK tenjinSDK, Type type) {
        Field next;
        Field field;
        Field field2;
        Type type2;
        char c;
        int i;
        int i2;
        Type[] actualTypeArguments;
        int i3 = f786 + 109;
        f788 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        try {
            Iterator<Field> it = bt.m1086(TenjinSDK.class, bt.m1079().setTypeToFind(Map.class).build()).iterator();
            int i4 = f786 + 35;
            f788 = i4 % 128;
            if (i4 % 2 == 0) {
            }
            while (true) {
                switch (it.hasNext() ? (char) 6 : (char) 22) {
                    case 6:
                        int i5 = f788 + 87;
                        f786 = i5 % 128;
                        if (i5 % 2 == 0) {
                            next = it.next();
                            if (next.getGenericType() instanceof ParameterizedType) {
                                field = next;
                                field2 = next;
                                i2 = f788 + 7;
                                f786 = i2 % 128;
                                if (i2 % 2 == 0) {
                                    actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
                                    if (actualTypeArguments.length <= 0) {
                                        type2 = actualTypeArguments[1];
                                    } else {
                                        next = field2;
                                    }
                                } else {
                                    actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
                                    if (actualTypeArguments.length > 1) {
                                        next = field2;
                                    } else {
                                        type2 = actualTypeArguments[1];
                                    }
                                }
                            }
                            if (type2.equals(type)) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 1:
                                    break;
                                default:
                                    i = f788 + 101;
                                    f786 = i % 128;
                                    if (i % 2 != 0) {
                                    }
                                    return (Map) field2.get(tenjinSDK);
                            }
                            bo.m980(m651(0, 22, (char) 57747).intern(), m651(168, 22, (char) 40849).intern(), m651(88, 6, (char) 53881).intern(), e, null);
                        } else {
                            next = it.next();
                            int i6 = 44 / 0;
                            switch (next.getGenericType() instanceof ParameterizedType ? (char) 24 : 'L') {
                                case 'L':
                                    break;
                                default:
                                    field = next;
                                    field2 = next;
                                    i2 = f788 + 7;
                                    f786 = i2 % 128;
                                    if (i2 % 2 == 0) {
                                        actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
                                        if (actualTypeArguments.length > 1) {
                                            type2 = actualTypeArguments[1];
                                        } else {
                                            next = field2;
                                        }
                                    } else {
                                        actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
                                        if (actualTypeArguments.length <= 0) {
                                            next = field2;
                                        } else {
                                            type2 = actualTypeArguments[1];
                                        }
                                    }
                                    break;
                            }
                            if (type2.equals(type)) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 1:
                                    break;
                                default:
                                    i = f788 + 101;
                                    f786 = i % 128;
                                    if (i % 2 != 0) {
                                    }
                                    return (Map) field2.get(tenjinSDK);
                            }
                            bo.m980(m651(0, 22, (char) 57747).intern(), m651(168, 22, (char) 40849).intern(), m651(88, 6, (char) 53881).intern(), e, null);
                        }
                        type2 = null;
                        field2 = next;
                        if (type2.equals(type)) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        switch (c) {
                            case 1:
                                break;
                            default:
                                i = f788 + 101;
                                f786 = i % 128;
                                if (i % 2 != 0) {
                                }
                                return (Map) field2.get(tenjinSDK);
                        }
                        bo.m980(m651(0, 22, (char) 57747).intern(), m651(168, 22, (char) 40849).intern(), m651(88, 6, (char) 53881).intern(), e, null);
                        break;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            bo.m980(m651(0, 22, (char) 57747).intern(), m651(168, 22, (char) 40849).intern(), m651(88, 6, (char) 53881).intern(), e, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m659(ag agVar, Context context, final v vVar) {
        final String str;
        Map mapM653;
        boolean z;
        char c;
        char c2;
        boolean z2 = true;
        final TenjinSDK tenjinSDKM658 = agVar.m658();
        SharedPreferences sharedPreferences = context.getSharedPreferences(m651(233, 24, (char) 5417).intern(), 0);
        switch (sharedPreferences != null ? ';' : ' ') {
            case ';':
                String string = sharedPreferences.getString(m651(216, 17, (char) 32348).intern(), null);
                int i = f786 + 123;
                f788 = i % 128;
                str = i % 2 != 0 ? string : string;
                break;
            default:
                str = null;
                break;
        }
        if (tenjinSDKM658 != null) {
            int i2 = f786 + 73;
            f788 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 26 / 0;
                if (str != null) {
                    mapM653 = m653(tenjinSDKM658, Long.class);
                    if (mapM653 == null) {
                        if (mapM653.containsKey(m651(257, 7, (char) 32261).intern())) {
                            c2 = '\n';
                        } else {
                            c2 = 28;
                        }
                        switch (c2) {
                            case 28:
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                    } else {
                        z = false;
                    }
                    if (!agVar.f791 && z) {
                        Log.d(m651(0, 22, (char) 57747).intern(), m651(264, 17, (char) 43966).intern());
                    }
                    agVar.f791 = z | agVar.f791;
                    if (!agVar.f791) {
                        if (m649(tenjinSDKM658) == null) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                        switch (c) {
                            case 0:
                                z2 = false;
                                break;
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        Log.d(m651(0, 22, (char) 57747).intern(), m651(22, 38, (char) 3322).intern());
                        new SafeRunnable() { // from class: com.soomla.traceback.i.ag.1

                            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                            private static int f793;

                            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                            private static char f794;

                            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                            private static char f795;

                            /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
                            private static int f796;

                            /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                            private static char f797;

                            /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                            private static char f798;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private int f803 = 2;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ag$1;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ag$1;-><clinit>()V");
                                    safedk_ag$1_clinit_efb3ac552a338332e66f7cd5ee9832d1();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ag$1;-><clinit>()V");
                                }
                            }

                            static void safedk_ag$1_clinit_efb3ac552a338332e66f7cd5ee9832d1() {
                                f793 = 0;
                                f796 = 1;
                                f798 = (char) 22028;
                                f797 = (char) 44063;
                                f795 = (char) 3659;
                                f794 = (char) 54323;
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
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() throws java.lang.Exception {
                                /*
                                    Method dump skipped, instruction units count: 238
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ag.AnonymousClass1.safeRun():void");
                            }

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static String m661(String str2) {
                                Object charArray;
                                switch (str2 != null ? (char) 24 : (char) 22) {
                                    case 24:
                                        charArray = str2.toCharArray();
                                        int i4 = f796 + 45;
                                        f793 = i4 % 128;
                                        if (i4 % 2 != 0) {
                                        }
                                        break;
                                    default:
                                        charArray = str2;
                                        break;
                                }
                                char[] cArr = (char[]) charArray;
                                char[] cArr2 = new char[cArr.length];
                                char[] cArr3 = new char[2];
                                int i5 = 0;
                                while (i5 < cArr.length) {
                                    int i6 = f796 + 23;
                                    f793 = i6 % 128;
                                    switch (i6 % 2 != 0 ? '#' : '/') {
                                        case '/':
                                            cArr3[0] = cArr[i5];
                                            cArr3[1] = cArr[i5 + 1];
                                            i.m1115(cArr3, f797, f798, f795, f794);
                                            cArr2[i5] = cArr3[0];
                                            cArr2[i5 + 1] = cArr3[1];
                                            i5 += 2;
                                            break;
                                        default:
                                            cArr3[1] = cArr[i5];
                                            cArr3[0] = cArr[i5 >> 0];
                                            i.m1115(cArr3, f797, f798, f795, f794);
                                            cArr2[i5] = cArr3[1];
                                            cArr2[i5 * 1] = cArr3[1];
                                            i5 += 111;
                                            break;
                                    }
                                }
                                String str3 = new String(cArr2, 1, (int) cArr2[0]);
                                int i7 = f793 + 17;
                                f796 = i7 % 128;
                                if (i7 % 2 == 0) {
                                }
                                return str3;
                            }
                        }.run();
                        return;
                    }
                }
            } else if (str != null) {
                mapM653 = m653(tenjinSDKM658, Long.class);
                if (mapM653 == null) {
                    if (mapM653.containsKey(m651(257, 7, (char) 32261).intern())) {
                        c2 = '\n';
                    } else {
                        c2 = 28;
                    }
                    switch (c2) {
                        case 28:
                            z = false;
                            break;
                        default:
                            z = true;
                            break;
                    }
                } else {
                    z = false;
                }
                if (!agVar.f791) {
                    Log.d(m651(0, 22, (char) 57747).intern(), m651(264, 17, (char) 43966).intern());
                }
                agVar.f791 = z | agVar.f791;
                if (!agVar.f791) {
                    if (m649(tenjinSDKM658) == null) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    switch (c) {
                        case 0:
                            z2 = false;
                            break;
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    Log.d(m651(0, 22, (char) 57747).intern(), m651(22, 38, (char) 3322).intern());
                    new SafeRunnable() { // from class: com.soomla.traceback.i.ag.1

                        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                        private static int f793;

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        private static char f794;

                        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                        private static char f795;

                        /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
                        private static int f796;

                        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                        private static char f797;

                        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                        private static char f798;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private int f803 = 2;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ag$1;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ag$1;-><clinit>()V");
                                safedk_ag$1_clinit_efb3ac552a338332e66f7cd5ee9832d1();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ag$1;-><clinit>()V");
                            }
                        }

                        static void safedk_ag$1_clinit_efb3ac552a338332e66f7cd5ee9832d1() {
                            f793 = 0;
                            f796 = 1;
                            f798 = (char) 22028;
                            f797 = (char) 44063;
                            f795 = (char) 3659;
                            f794 = (char) 54323;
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
                            */
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() throws java.lang.Exception {
                            /*
                                Method dump skipped, instruction units count: 238
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ag.AnonymousClass1.safeRun():void");
                        }

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static String m661(String str2) {
                            Object charArray;
                            switch (str2 != null ? (char) 24 : (char) 22) {
                                case 24:
                                    charArray = str2.toCharArray();
                                    int i4 = f796 + 45;
                                    f793 = i4 % 128;
                                    if (i4 % 2 != 0) {
                                    }
                                    break;
                                default:
                                    charArray = str2;
                                    break;
                            }
                            char[] cArr = (char[]) charArray;
                            char[] cArr2 = new char[cArr.length];
                            char[] cArr3 = new char[2];
                            int i5 = 0;
                            while (i5 < cArr.length) {
                                int i6 = f796 + 23;
                                f793 = i6 % 128;
                                switch (i6 % 2 != 0 ? '#' : '/') {
                                    case '/':
                                        cArr3[0] = cArr[i5];
                                        cArr3[1] = cArr[i5 + 1];
                                        i.m1115(cArr3, f797, f798, f795, f794);
                                        cArr2[i5] = cArr3[0];
                                        cArr2[i5 + 1] = cArr3[1];
                                        i5 += 2;
                                        break;
                                    default:
                                        cArr3[1] = cArr[i5];
                                        cArr3[0] = cArr[i5 >> 0];
                                        i.m1115(cArr3, f797, f798, f795, f794);
                                        cArr2[i5] = cArr3[1];
                                        cArr2[i5 * 1] = cArr3[1];
                                        i5 += 111;
                                        break;
                                }
                            }
                            String str3 = new String(cArr2, 1, (int) cArr2[0]);
                            int i7 = f793 + 17;
                            f796 = i7 % 128;
                            if (i7 % 2 == 0) {
                            }
                            return str3;
                        }
                    }.run();
                    return;
                }
            }
        }
        if (agVar.f790) {
            agVar.f789.postDelayed(agVar.f792, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m660(TenjinSDK tenjinSDK) {
        Map mapM653;
        int i = f788 + 109;
        f786 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                mapM653 = m653(tenjinSDK, Long.class);
                switch (mapM653 != null ? (char) 0 : (char) 1) {
                    case 0:
                        break;
                    default:
                        return false;
                }
                break;
            default:
                mapM653 = m653(tenjinSDK, Long.class);
                Object[] objArr = null;
                int length = objArr.length;
                if (mapM653 == null) {
                    return false;
                }
                break;
        }
        switch (mapM653.containsKey(m651(142, 16, (char) 51372).intern()) ? (char) 18 : '7') {
            case 18:
                int i2 = f788 + 7;
                f786 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Map m657(TenjinSDK tenjinSDK) {
        int i = f788 + 49;
        f786 = i % 128;
        switch (i % 2 != 0 ? ';' : '_') {
            case ';':
                Map mapM653 = m653(tenjinSDK, String.class);
                Object[] objArr = null;
                int length = objArr.length;
                return mapM653;
            default:
                return m653(tenjinSDK, String.class);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m648(Map map) {
        int i = f786 + 51;
        f788 = i % 128;
        if (i % 2 == 0) {
        }
        switch (!map.isEmpty() ? (char) 24 : (char) 16) {
            case 24:
                switch (map.containsKey(m651(158, 10, (char) 0).intern()) ? (char) 1 : (char) 0) {
                    case 1:
                        int i2 = f788 + 63;
                        f786 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        return true;
                }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m655(Map map, v vVar, String str) {
        boolean z;
        if (!m651(209, 7, (char) 0).intern().equals((String) map.get(m651(158, 10, (char) 0).intern()))) {
            int i = f788 + 125;
            f786 = i % 128;
            if (i % 2 != 0) {
            }
            int i2 = f786 + 47;
            f788 = i2 % 128;
            switch (i2 % 2 == 0 ? 'G' : (char) 18) {
                case 18:
                    z = true;
                    break;
                default:
                    z = true;
                    break;
            }
        } else {
            int i3 = f788 + 77;
            f786 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
        }
        map.put(m651(190, 19, (char) 0).intern(), String.valueOf(z));
        vVar.m1357(m651(108, 2, (char) 64518).intern(), (Map<String, String>) map, str);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b A[PHI: r0
      0x003b: PHI (r0v9 java.lang.reflect.Method) = (r0v8 java.lang.reflect.Method), (r0v18 java.lang.reflect.Method) binds: [B:27:0x009f, B:10:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Switch 'out' block B:3:0x000a for B:5:0x000e already processed. Defaulting to fallback option. */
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
    static /* synthetic */ void m654(com.soomla.traceback.i.ag r10, com.tenjin.android.TenjinSDK r11, final com.soomla.traceback.i.v r12, final java.lang.String r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ag.m654(com.soomla.traceback.i.ag, com.tenjin.android.TenjinSDK, com.soomla.traceback.i.v, java.lang.String):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ String m652(Map map) {
        StringBuilder sb = new StringBuilder("");
        switch (map != null ? (char) 0 : (char) 1) {
            case 0:
                int i = f786 + 97;
                f788 = i % 128;
                if (i % 2 == 0) {
                }
                for (String str : map.keySet()) {
                    String str2 = (String) map.get(str);
                    switch (sb.length() > 0 ? 'X' : '\"') {
                        case 'X':
                            sb.append(m651(106, 1, (char) 44829).intern());
                            int i2 = f786 + 57;
                            f788 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            break;
                    }
                    sb.append(Uri.encode(str));
                    sb.append(m651(107, 1, (char) 0).intern());
                    sb.append(Uri.encode(str2));
                }
                break;
        }
        String string = sb.toString();
        int i3 = f788 + 79;
        f786 = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            super.hashCode();
        }
        return string;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m651(int i, int i2, char c) {
        char[] cArr;
        int i3;
        int i4 = f788 + 11;
        f786 = i4 % 128;
        switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                cArr = new char[i2];
                i3 = 0;
                break;
            default:
                cArr = new char[i2];
                i3 = 1;
                break;
        }
        int i5 = f788 + 105;
        f786 = i5 % 128;
        if (i5 % 2 != 0) {
        }
        int i6 = i3;
        while (true) {
            switch (i6 < i2 ? (char) 0 : (char) 1) {
                case 1:
                    return new String(cArr);
                default:
                    cArr[i6] = (char) ((((long) f787[i + i6]) ^ (((long) i6) * f785)) ^ ((long) c));
                    i6++;
                    break;
            }
        }
    }
}
