package com.soomla.traceback.i;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.support.annotation.AnyThread;
import android.text.TextUtils;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.talkingfriends.MainProxy;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f1703;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f1704;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private static int f1705;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static char[] f1706;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f1707;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ap f1708;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Context f1709;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private t f1710;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private aj f1711;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private bm f1712;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private ae f1713;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private int f1714;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/x;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/x;-><clinit>()V");
            safedk_x_clinit_4c626ab3534db25b9ef5816d5dbd69da();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/x;-><clinit>()V");
        }
    }

    static void safedk_x_clinit_4c626ab3534db25b9ef5816d5dbd69da() {
        f1704 = 0;
        f1705 = 1;
        f1703 = 768693369485884334L;
        f1706 = new char[]{57832, 39514, 5800, 37628, 3919, 35740, 1935, 32813, 15534, 47305, 13586, 45489, 11772, 42527, 8779, 57028, 23354, 55131, 21478, 52278, 18502, 50319, 25164, 6617, 38180, 4465, 36045, 2074, 33837, 943, 48902, 15143, 46757, 12812, 44610, 9659, 41405, 23880, 55436, 21732, 53329, 20380, 52204, 18303, 49823, 32478, 64056, 29074, 60880, 26928, 58725, 24719, 7192, 39010, 6061, 37663, 3936, 35489, 1601, 33386, 14751, 46551, 12553, 44200, 10471, 41987, 9091, 57322, 23340, 54942, 21212, 52772, 17809, 49622, 32051, 63807, 29914, 61470, 27771, 60354, 26453, 58221, 40638, 6683, 38429, 3515, 35307, 1368, 32947, 15610, 47173, 14234, 46057, 63981, 33407, 3712, 35475, 6002, 37818, 8159, 38925, 9376, 41156, 11536, 43491, 13817, 48654, 14926, 50859, 17207, 53080, 19441, 54387, 20547, 56474, 22824, 58741, 25033, 59940, 30330, 62093, 32471, 64358, 34746, 990, 35851, 2226, 38081, 'a', 31710, 63276, 29505, 61149, 27167, 'u', 31693, 't', 31700, 't', 31710, 63242, 29551, 61130, '3', 31616, 63341, 29476, 61064, 't', 'd', 31687, 63288, 'o', 31687, 63288, 'a', 31710, 63288, 29539, 61148, 45533, 51825, 18056, 49887, 24420, 52708, 46662, 15035, 48886, 9047, 42894, 11262, 44095, 4236, 38117, 6432, 40321, 'p', 31682, 63293, 29566, 61150, 27145, 58982, 25007, 'a', 31680, 63288, 29560, 61143, 27151, 58992, 38929, 58275, 28500, 63459, 35917, 'o', 31693, 63295, 7285, 26567, 60216, 11081, 20704, 56341, 's', 31687, 63288, 44963, 54284, 'e', 31680, 'l', 31695, 63279, 29566, 61164, 27145, 58977, 24993, 56600, 4674, 27099, 58665, 24930, 64717, 30785, 62576, 29623, 53010, 19320, 50879, 16916, 56897, 21942, 53667, 11600, 43153, 9452, 41045, 16281, 48082, 14116, 45703, 3780};
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ bm m1379(x xVar) {
        int i = f1704 + 107;
        f1705 = i % 128;
        if (i % 2 == 0) {
        }
        bm bmVar = xVar.f1712;
        int i2 = f1705 + 107;
        f1704 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return bmVar;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Context m1382(x xVar) {
        int i = f1705 + 47;
        f1704 = i % 128;
        if (i % 2 != 0) {
        }
        Context context = xVar.f1709;
        int i2 = f1704 + 27;
        f1705 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return context;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1383(x xVar, String str, r rVar, boolean z) {
        int i = f1705 + 125;
        f1704 = i % 128;
        if (i % 2 != 0) {
        }
        xVar.m1380(str, rVar, z);
        int i2 = f1704 + 99;
        f1705 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    public x(Context context, bm bmVar, t tVar, aj ajVar, ae aeVar, ap apVar) {
        this.f1709 = context;
        this.f1712 = bmVar;
        this.f1710 = tVar;
        this.f1711 = ajVar;
        this.f1713 = aeVar;
        this.f1708 = apVar;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final ae m1391() {
        int i = f1704 + 11;
        f1705 = i % 128;
        if (i % 2 == 0) {
        }
        ae aeVar = this.f1713;
        int i2 = f1705 + 33;
        f1704 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 9 / 0;
            case 1:
                return aeVar;
        }
    }

    @TargetApi(3)
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1390(String str, r rVar) {
        int i = f1705 + 35;
        f1704 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                m1380(str, rVar, true);
                break;
            default:
                m1380(str, rVar, true);
                break;
        }
        int i2 = f1705 + 57;
        f1704 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @TargetApi(3)
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1387(String str, r rVar) {
        int i = f1704 + 69;
        f1705 = i % 128;
        if (i % 2 == 0) {
        }
        m1380(str, rVar, false);
        int i2 = f1705 + 61;
        f1704 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m1380(final String str, final r rVar, final boolean z) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        switch (!TextUtils.isEmpty(str) ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i = f1705 + 55;
                f1704 = i % 128;
                switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        int length = (objArr2 == true ? 1 : 0).length;
                        switch (rVar == null ? (char) 0 : (char) 1) {
                            case 1:
                                bt.m1067(new AsyncTask<Object, Object, Object>() { // from class: com.soomla.traceback.i.x.2

                                    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                                    private static int f1715;

                                    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                    private static int f1716;

                                    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                                    private static int f1717;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/x$2;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/x$2;-><clinit>()V");
                                            safedk_x$2_clinit_94370c7e18e9310a1eb6c43f6fe76689();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/x$2;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_x$2_clinit_94370c7e18e9310a1eb6c43f6fe76689() {
                                        f1715 = 0;
                                        f1717 = 1;
                                        f1716 = 137;
                                    }

                                    @Override // android.os.AsyncTask
                                    protected final Object doInBackground(Object... objArr3) {
                                        bi biVarM951;
                                        bi biVarM953;
                                        int i2 = f1717 + 93;
                                        f1715 = i2 % 128;
                                        if (i2 % 2 != 0) {
                                        }
                                        r rVar2 = (r) objArr3[1];
                                        if (x.m1379(x.this).m969()) {
                                            try {
                                                JSONObject jSONObjectM1384 = x.this.m1384(x.m1378(x.this), true, false);
                                                switch (z ? 'c' : '!') {
                                                    case '!':
                                                        biVarM951 = bk.m951(str);
                                                        break;
                                                    default:
                                                        int i3 = f1717 + 103;
                                                        f1715 = i3 % 128;
                                                        switch (i3 % 2 != 0 ? 'W' : 'Y') {
                                                            case 'W':
                                                                biVarM953 = bk.m953(jSONObjectM1384, str);
                                                                Object obj = null;
                                                                super.hashCode();
                                                                break;
                                                            default:
                                                                biVarM953 = bk.m953(jSONObjectM1384, str);
                                                                break;
                                                        }
                                                        biVarM951 = biVarM953;
                                                        break;
                                                }
                                                switch (biVarM951 != null ? '6' : 'V') {
                                                    default:
                                                        if (biVarM951.m939().m940() == 200) {
                                                            String strM955 = bk.m955(biVarM951);
                                                            LogUtils.LogDebug(m1392(229, 7, false, 22, "\ufff1\u0005\u0012\u0005\u000b\t\u0016\ufff7\ufff3\ufff3\ufff1\ufff0￥ￄ\ufff8\t\u0010\t\u0014\u0013\u0016\u0018").intern(), new StringBuilder().append(m1392(230, 25, false, 46, "\bￃ\t\u0015\u0012\u0010ￃ\u0016\b\u0015\u0019\b\u0015ￃ\u001a\f\u0017\u000bￃ\u0007\u0004\u0017\u0004\uffddￃ￪\u0012\u0017ￃ\u0004ￃ\u0016\u0018\u0006\u0006\b\u0016\u0016ￃ\u0015\b\u0016\u0013\u0012\u0011\u0016").intern()).append(strM955).toString());
                                                            rVar2.mo645(new JSONObject(strM955));
                                                            break;
                                                        }
                                                    case 'V':
                                                        m1392(IronSourceConstants.INTERSTITIAL_AD_LOAD_FAILED, 42, false, 69, "\u0019ￆ\t\u0015\n\u000bￆ\n\u000f\f\f\u000b\u0018\u000b\u0014\u001aￆ\u001a\u000e\u0007\u0014ￆ\uffd8ￖￖￆ\u0015\u0018ￆ\u0014\u0015ￆ\u0018\u000b\u0019\u0016\u0015\u0014\u0019\u000b￠ￆ￭\u0015\u001aￆ\u0007ￆ\u0019\u000b\u0018\u001c\u000b\u0018ￆ\u000b\u0018\u0018\u0015\u0018ￆ\u0015\u0018ￆ\u0019\u001a\u0007\u001a\u001b").intern();
                                                        rVar2.mo646(biVarM951);
                                                        break;
                                                }
                                            } catch (Exception e) {
                                                m1392(232, 30, true, 30, "\uffc1\u0015\u0014\u0006\u0016\u0012\u0006\u0013\uffc1\u000e\u0010\u0015\u0014\u0016\u0004\uffc1\u0005\u000f\u0006\u0014\uffc1\u0010\u0015\uffc1\u0006\r\u0003\u0002\u000f\ufff6").intern();
                                                e.getLocalizedMessage();
                                                rVar2.mo646(null);
                                            }
                                        } else {
                                            final String str2 = str;
                                            final r rVar3 = rVar;
                                            bt.m1042(x.m1382(x.this), bb.f1207, new LocalEvent() { // from class: com.soomla.traceback.i.x.2.4
                                                @Override // com.soomla.traceback.LocalEvent
                                                public final void onEvent(JSONObject jSONObject, Object... objArr4) {
                                                    ax.m872(x.m1382(x.this)).m875(getBroadcastReceiver());
                                                    x.m1383(x.this, str2, rVar3, z);
                                                }
                                            });
                                        }
                                        int i4 = f1715 + 87;
                                        f1717 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                        }
                                        return null;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
                                    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                                        java.lang.StackOverflowError
                                        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                                        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
                                        */
                                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                    private static java.lang.String m1392(int r6, int r7, boolean r8, int r9, java.lang.String r10) {
                                        /*
                                            r2 = 0
                                            if (r10 == 0) goto L95
                                            r0 = 48
                                        L5:
                                            switch(r0) {
                                                case 58: goto L9b;
                                                default: goto L8;
                                            }
                                        L8:
                                            char[] r0 = r10.toCharArray()
                                        Lc:
                                            char[] r0 = (char[]) r0
                                            char[] r1 = new char[r9]
                                            r3 = r2
                                        L11:
                                            if (r3 >= r9) goto L30
                                            char r4 = r0[r3]
                                            int r4 = r4 + r6
                                            char r4 = (char) r4
                                            r1[r3] = r4
                                            char r4 = r1[r3]
                                            int r5 = com.soomla.traceback.i.x.AnonymousClass2.f1716
                                            int r4 = r4 - r5
                                            char r4 = (char) r4
                                            r1[r3] = r4
                                            int r3 = r3 + 1
                                            int r4 = com.soomla.traceback.i.x.AnonymousClass2.f1715
                                            int r4 = r4 + 123
                                            int r5 = r4 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1717 = r5
                                            int r4 = r4 % 2
                                            if (r4 != 0) goto L11
                                            goto L11
                                        L30:
                                            if (r7 <= 0) goto L99
                                            r0 = 2
                                        L33:
                                            switch(r0) {
                                                case 3: goto L56;
                                                default: goto L36;
                                            }
                                        L36:
                                            char[] r0 = new char[r9]
                                            java.lang.System.arraycopy(r1, r2, r0, r2, r9)
                                            int r3 = r9 - r7
                                            java.lang.System.arraycopy(r0, r2, r1, r3, r7)
                                            int r3 = r9 - r7
                                            java.lang.System.arraycopy(r0, r7, r1, r2, r3)
                                            int r0 = com.soomla.traceback.i.x.AnonymousClass2.f1717
                                            int r0 = r0 + 55
                                            int r3 = r0 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1715 = r3
                                            int r0 = r0 % 2
                                            if (r0 == 0) goto L8f
                                            r0 = 11
                                        L53:
                                            switch(r0) {
                                                case 14: goto L56;
                                                default: goto L56;
                                            }
                                        L56:
                                            if (r8 == 0) goto L86
                                            int r0 = com.soomla.traceback.i.x.AnonymousClass2.f1717
                                            int r0 = r0 + 5
                                            int r3 = r0 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1715 = r3
                                            int r0 = r0 % 2
                                            if (r0 == 0) goto L64
                                        L64:
                                            char[] r0 = new char[r9]
                                            int r3 = com.soomla.traceback.i.x.AnonymousClass2.f1717
                                            int r3 = r3 + 19
                                            int r4 = r3 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1715 = r4
                                            int r3 = r3 % 2
                                            if (r3 == 0) goto L8d
                                            r3 = r2
                                        L73:
                                            if (r3 >= r9) goto L92
                                            r2 = 49
                                        L77:
                                            switch(r2) {
                                                case 82: goto L87;
                                                default: goto L7a;
                                            }
                                        L7a:
                                            int r2 = r9 - r3
                                            int r2 = r2 + (-1)
                                            char r2 = r1[r2]
                                            r0[r3] = r2
                                            int r2 = r3 + 1
                                            r3 = r2
                                            goto L73
                                        L86:
                                            r0 = r1
                                        L87:
                                            java.lang.String r1 = new java.lang.String
                                            r1.<init>(r0)
                                            return r1
                                        L8d:
                                            r3 = r2
                                            goto L73
                                        L8f:
                                            r0 = 14
                                            goto L53
                                        L92:
                                            r2 = 82
                                            goto L77
                                        L95:
                                            r0 = 58
                                            goto L5
                                        L99:
                                            r0 = 3
                                            goto L33
                                        L9b:
                                            r0 = r10
                                            goto Lc
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.x.AnonymousClass2.m1392(int, int, boolean, int, java.lang.String):java.lang.String");
                                    }
                                }, str, rVar);
                                break;
                        }
                    default:
                        switch (rVar == null ? (char) 1 : (char) 0) {
                            case 1:
                                break;
                            default:
                                bt.m1067(new AsyncTask<Object, Object, Object>() { // from class: com.soomla.traceback.i.x.2

                                    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                                    private static int f1715;

                                    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                    private static int f1716;

                                    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                                    private static int f1717;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/x$2;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/x$2;-><clinit>()V");
                                            safedk_x$2_clinit_94370c7e18e9310a1eb6c43f6fe76689();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/x$2;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_x$2_clinit_94370c7e18e9310a1eb6c43f6fe76689() {
                                        f1715 = 0;
                                        f1717 = 1;
                                        f1716 = 137;
                                    }

                                    @Override // android.os.AsyncTask
                                    protected final Object doInBackground(Object... objArr3) {
                                        bi biVarM951;
                                        bi biVarM953;
                                        int i2 = f1717 + 93;
                                        f1715 = i2 % 128;
                                        if (i2 % 2 != 0) {
                                        }
                                        r rVar2 = (r) objArr3[1];
                                        if (x.m1379(x.this).m969()) {
                                            try {
                                                JSONObject jSONObjectM1384 = x.this.m1384(x.m1378(x.this), true, false);
                                                switch (z ? 'c' : '!') {
                                                    case '!':
                                                        biVarM951 = bk.m951(str);
                                                        break;
                                                    default:
                                                        int i3 = f1717 + 103;
                                                        f1715 = i3 % 128;
                                                        switch (i3 % 2 != 0 ? 'W' : 'Y') {
                                                            case 'W':
                                                                biVarM953 = bk.m953(jSONObjectM1384, str);
                                                                Object obj = null;
                                                                super.hashCode();
                                                                break;
                                                            default:
                                                                biVarM953 = bk.m953(jSONObjectM1384, str);
                                                                break;
                                                        }
                                                        biVarM951 = biVarM953;
                                                        break;
                                                }
                                                switch (biVarM951 != null ? '6' : 'V') {
                                                    default:
                                                        if (biVarM951.m939().m940() == 200) {
                                                            String strM955 = bk.m955(biVarM951);
                                                            LogUtils.LogDebug(m1392(229, 7, false, 22, "\ufff1\u0005\u0012\u0005\u000b\t\u0016\ufff7\ufff3\ufff3\ufff1\ufff0￥ￄ\ufff8\t\u0010\t\u0014\u0013\u0016\u0018").intern(), new StringBuilder().append(m1392(230, 25, false, 46, "\bￃ\t\u0015\u0012\u0010ￃ\u0016\b\u0015\u0019\b\u0015ￃ\u001a\f\u0017\u000bￃ\u0007\u0004\u0017\u0004\uffddￃ￪\u0012\u0017ￃ\u0004ￃ\u0016\u0018\u0006\u0006\b\u0016\u0016ￃ\u0015\b\u0016\u0013\u0012\u0011\u0016").intern()).append(strM955).toString());
                                                            rVar2.mo645(new JSONObject(strM955));
                                                            break;
                                                        }
                                                    case 'V':
                                                        m1392(IronSourceConstants.INTERSTITIAL_AD_LOAD_FAILED, 42, false, 69, "\u0019ￆ\t\u0015\n\u000bￆ\n\u000f\f\f\u000b\u0018\u000b\u0014\u001aￆ\u001a\u000e\u0007\u0014ￆ\uffd8ￖￖￆ\u0015\u0018ￆ\u0014\u0015ￆ\u0018\u000b\u0019\u0016\u0015\u0014\u0019\u000b￠ￆ￭\u0015\u001aￆ\u0007ￆ\u0019\u000b\u0018\u001c\u000b\u0018ￆ\u000b\u0018\u0018\u0015\u0018ￆ\u0015\u0018ￆ\u0019\u001a\u0007\u001a\u001b").intern();
                                                        rVar2.mo646(biVarM951);
                                                        break;
                                                }
                                            } catch (Exception e) {
                                                m1392(232, 30, true, 30, "\uffc1\u0015\u0014\u0006\u0016\u0012\u0006\u0013\uffc1\u000e\u0010\u0015\u0014\u0016\u0004\uffc1\u0005\u000f\u0006\u0014\uffc1\u0010\u0015\uffc1\u0006\r\u0003\u0002\u000f\ufff6").intern();
                                                e.getLocalizedMessage();
                                                rVar2.mo646(null);
                                            }
                                        } else {
                                            final String str2 = str;
                                            final r rVar3 = rVar;
                                            bt.m1042(x.m1382(x.this), bb.f1207, new LocalEvent() { // from class: com.soomla.traceback.i.x.2.4
                                                @Override // com.soomla.traceback.LocalEvent
                                                public final void onEvent(JSONObject jSONObject, Object... objArr4) {
                                                    ax.m872(x.m1382(x.this)).m875(getBroadcastReceiver());
                                                    x.m1383(x.this, str2, rVar3, z);
                                                }
                                            });
                                        }
                                        int i4 = f1715 + 87;
                                        f1717 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                        }
                                        return null;
                                    }

                                    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                                        java.lang.StackOverflowError
                                        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                                        */
                                    /* JADX INFO: renamed from: ˏ */
                                    private static java.lang.String m1392(int r6, int r7, boolean r8, int r9, java.lang.String r10) {
                                        /*
                                            r2 = 0
                                            if (r10 == 0) goto L95
                                            r0 = 48
                                        L5:
                                            switch(r0) {
                                                case 58: goto L9b;
                                                default: goto L8;
                                            }
                                        L8:
                                            char[] r0 = r10.toCharArray()
                                        Lc:
                                            char[] r0 = (char[]) r0
                                            char[] r1 = new char[r9]
                                            r3 = r2
                                        L11:
                                            if (r3 >= r9) goto L30
                                            char r4 = r0[r3]
                                            int r4 = r4 + r6
                                            char r4 = (char) r4
                                            r1[r3] = r4
                                            char r4 = r1[r3]
                                            int r5 = com.soomla.traceback.i.x.AnonymousClass2.f1716
                                            int r4 = r4 - r5
                                            char r4 = (char) r4
                                            r1[r3] = r4
                                            int r3 = r3 + 1
                                            int r4 = com.soomla.traceback.i.x.AnonymousClass2.f1715
                                            int r4 = r4 + 123
                                            int r5 = r4 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1717 = r5
                                            int r4 = r4 % 2
                                            if (r4 != 0) goto L11
                                            goto L11
                                        L30:
                                            if (r7 <= 0) goto L99
                                            r0 = 2
                                        L33:
                                            switch(r0) {
                                                case 3: goto L56;
                                                default: goto L36;
                                            }
                                        L36:
                                            char[] r0 = new char[r9]
                                            java.lang.System.arraycopy(r1, r2, r0, r2, r9)
                                            int r3 = r9 - r7
                                            java.lang.System.arraycopy(r0, r2, r1, r3, r7)
                                            int r3 = r9 - r7
                                            java.lang.System.arraycopy(r0, r7, r1, r2, r3)
                                            int r0 = com.soomla.traceback.i.x.AnonymousClass2.f1717
                                            int r0 = r0 + 55
                                            int r3 = r0 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1715 = r3
                                            int r0 = r0 % 2
                                            if (r0 == 0) goto L8f
                                            r0 = 11
                                        L53:
                                            switch(r0) {
                                                case 14: goto L56;
                                                default: goto L56;
                                            }
                                        L56:
                                            if (r8 == 0) goto L86
                                            int r0 = com.soomla.traceback.i.x.AnonymousClass2.f1717
                                            int r0 = r0 + 5
                                            int r3 = r0 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1715 = r3
                                            int r0 = r0 % 2
                                            if (r0 == 0) goto L64
                                        L64:
                                            char[] r0 = new char[r9]
                                            int r3 = com.soomla.traceback.i.x.AnonymousClass2.f1717
                                            int r3 = r3 + 19
                                            int r4 = r3 % 128
                                            com.soomla.traceback.i.x.AnonymousClass2.f1715 = r4
                                            int r3 = r3 % 2
                                            if (r3 == 0) goto L8d
                                            r3 = r2
                                        L73:
                                            if (r3 >= r9) goto L92
                                            r2 = 49
                                        L77:
                                            switch(r2) {
                                                case 82: goto L87;
                                                default: goto L7a;
                                            }
                                        L7a:
                                            int r2 = r9 - r3
                                            int r2 = r2 + (-1)
                                            char r2 = r1[r2]
                                            r0[r3] = r2
                                            int r2 = r3 + 1
                                            r3 = r2
                                            goto L73
                                        L86:
                                            r0 = r1
                                        L87:
                                            java.lang.String r1 = new java.lang.String
                                            r1.<init>(r0)
                                            return r1
                                        L8d:
                                            r3 = r2
                                            goto L73
                                        L8f:
                                            r0 = 14
                                            goto L53
                                        L92:
                                            r2 = 82
                                            goto L77
                                        L95:
                                            r0 = 58
                                            goto L5
                                        L99:
                                            r0 = 3
                                            goto L33
                                        L9b:
                                            r0 = r10
                                            goto Lc
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.x.AnonymousClass2.m1392(int, int, boolean, int, java.lang.String):java.lang.String");
                                    }
                                }, str, rVar);
                                break;
                        }
                }
        }
        LogUtils.LogError(m1377(22, 0, (char) 57787).intern(), m1377(71, 22, (char) 25113).intern());
        int i2 = f1704 + 95;
        f1705 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                int length2 = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final JSONObject m1384(JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
        if (!this.f1711.m680()) {
            int i = f1705 + 41;
            f1704 = i % 128;
            switch (i % 2 != 0 ? '\"' : 'T') {
                case 'T':
                    LogUtils.ExtLogError(m1377(22, 0, (char) 57787).intern(), m1377(35, 93, (char) 63929).intern());
                    return null;
                default:
                    LogUtils.ExtLogError(m1377(83, 1, (char) 57787).intern(), m1377(78, 118, (char) 63929).intern());
                    return null;
            }
        }
        JSONObject jSONObjectM1010 = br.m1010(jSONObject);
        jSONObjectM1010.put(m1377(6, 128, (char) 0).intern(), this.f1711.m681());
        if (z) {
            jSONObjectM1010.put(m1377(2, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, (char) 0).intern(), this.f1711.m685());
            jSONObjectM1010.put(m1377(2, 136, (char) 0).intern(), ((double) Calendar.getInstance().getTimeZone().getRawOffset()) / 3600000.0d);
            jSONObjectM1010.put(m1377(5, TsExtractor.TS_STREAM_TYPE_DTS, (char) 0).intern(), m1377(5, 143, (char) 0).intern());
            jSONObjectM1010.put(m1377(1, 148, (char) 0).intern(), bp.m984());
            switch (this.f1711.m678() ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    String strM985 = bq.m985(this.f1709);
                    jSONObjectM1010.put(m1377(3, 149, (char) 0).intern(), strM985);
                    switch (strM985 != null ? (char) 0 : (char) 1) {
                        case 1:
                            jSONObjectM1010.put(m1377(3, 152, (char) 0).intern(), bq.m993(this.f1709));
                            break;
                    }
                    break;
            }
            jSONObjectM1010.put(m1377(5, 155, (char) 0).intern(), bn.m972(this.f1709));
            jSONObjectM1010.put(m1377(5, GridNativeAdView.MIN_CELL_SIZE_IN_DP, (char) 45488).intern(), Build.MODEL);
            jSONObjectM1010.put(m1377(12, 165, (char) 52617).intern(), Build.MANUFACTURER);
            jSONObjectM1010.put(m1377(8, 177, (char) 0).intern(), m1377(7, 185, (char) 0).intern());
            jSONObjectM1010.put(m1377(3, PsExtractor.AUDIO_STREAM, (char) 39038).intern(), bq.m996());
            jSONObjectM1010.put(m1377(2, MainProxy.STORAGE_PERMISSION_REQUEST, (char) 63360).intern(), bq.m987(this.f1709));
            jSONObjectM1010.put(m1377(3, 197, (char) 0).intern(), this.f1711.m675());
            bp.m983(this.f1709, jSONObjectM1010);
            bq.m1003(this.f1709, jSONObjectM1010);
            bq.m999(this.f1709, jSONObjectM1010, z2);
            bq.m1005(jSONObjectM1010);
            bq.m1000(this.f1712, this.f1710, jSONObjectM1010);
            bq.m995(this.f1709, jSONObjectM1010);
            bq.m990(this.f1709, jSONObjectM1010);
            bq.m991(jSONObjectM1010);
        }
        int i2 = f1705 + 81;
        f1704 = i2 % 128;
        switch (i2 % 2 != 0 ? 'B' : '\b') {
            case '\b':
                return jSONObjectM1010;
            default:
                int i3 = 45 / 0;
                return jSONObjectM1010;
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final JSONObject m1385() {
        JSONObject jSONObjectM1381 = m1381(new JSONObject(), true);
        int i = f1704 + 7;
        f1705 = i % 128;
        switch (i % 2 == 0 ? '=' : '\\') {
            case '=':
                Object obj = null;
                super.hashCode();
            default:
                return jSONObjectM1381;
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final JSONObject m1389(JSONObject jSONObject) {
        JSONObject jSONObjectM1381;
        int i = f1705 + 13;
        f1704 = i % 128;
        switch (i % 2 != 0 ? 'I' : '\r') {
            case '\r':
                jSONObjectM1381 = m1381(jSONObject, false);
                break;
            default:
                jSONObjectM1381 = m1381(jSONObject, false);
                break;
        }
        int i2 = f1704 + 75;
        f1705 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObjectM1381;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0067 A[Catch: JSONException -> 0x0097, TryCatch #1 {JSONException -> 0x0097, blocks: (B:5:0x000d, B:6:0x001e, B:12:0x002e, B:14:0x003a, B:16:0x0067, B:18:0x0078, B:27:0x00bc, B:22:0x0095, B:23:0x0096, B:7:0x001f, B:9:0x0023, B:10:0x0029, B:11:0x002d), top: B:31:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0078 A[Catch: JSONException -> 0x0097, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0097, blocks: (B:5:0x000d, B:6:0x001e, B:12:0x002e, B:14:0x003a, B:16:0x0067, B:18:0x0078, B:27:0x00bc, B:22:0x0095, B:23:0x0096, B:7:0x001f, B:9:0x0023, B:10:0x0029, B:11:0x002d), top: B:31:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0023 A[Catch: all -> 0x0094, TryCatch #0 {, blocks: (B:7:0x001f, B:9:0x0023, B:10:0x0029, B:11:0x002d), top: B:29:0x001f, outer: #1 }] */
    @AnyThread
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m1381(JSONObject jSONObject, boolean z) {
        int i;
        long jM1070;
        long jOptLong;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            try {
                jSONObject2.put(m1377(3, 200, (char) 7168).intern(), this.f1711.m683());
                synchronized (this) {
                    i = this.f1707;
                    if (!z) {
                        this.f1707++;
                    }
                    jM1070 = bt.m1070();
                }
                jOptLong = jSONObject.optLong(bb.f1216);
                if (jOptLong != 0) {
                    jSONObject2.put(m1377(3, 203, (char) 11066).intern(), jM1070);
                    jM1070 = jOptLong;
                }
                jSONObject2.put(m1377(3, 206, (char) 0).intern(), this.f1714);
                jSONObject2.put(bb.f1216, jM1070);
                jSONObject2.put(m1377(2, 209, (char) 45014).intern(), bt.m1050());
                if (!z) {
                    jSONObject2.put(m1377(2, 211, (char) 0).intern(), i);
                }
                if (!z) {
                    jSONObject2.put(m1377(9, 213, (char) 0).intern(), this.f1708.m783());
                }
            } catch (JSONException e) {
                LogUtils.LogError(m1377(22, 0, (char) 57787).intern(), m1377(24, 222, (char) 4615).intern(), e);
            }
        } else {
            synchronized (this) {
                i = this.f1707;
                if (!z) {
                    this.f1707++;
                }
                jM1070 = bt.m1070();
                jOptLong = jSONObject.optLong(bb.f1216);
                if (jOptLong != 0) {
                    jSONObject2.put(m1377(3, 203, (char) 11066).intern(), jM1070);
                    jM1070 = jOptLong;
                }
                jSONObject2.put(m1377(3, 206, (char) 0).intern(), this.f1714);
                jSONObject2.put(bb.f1216, jM1070);
                jSONObject2.put(m1377(2, 209, (char) 45014).intern(), bt.m1050());
                if (!z) {
                    jSONObject2.put(m1377(2, 211, (char) 0).intern(), i);
                }
                if (!z) {
                    jSONObject2.put(m1377(9, 213, (char) 0).intern(), this.f1708.m783());
                }
            }
        }
        jSONObject.remove(bb.f1216);
        return jSONObject2;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1386(String str) {
        int i = f1705 + 55;
        f1704 = i % 128;
        if (i % 2 != 0) {
        }
        switch (!TextUtils.isEmpty(str) ? (char) 1 : (char) 0) {
            case 0:
                this.f1714 = 1;
                break;
            default:
                int i2 = f1704 + 45;
                f1705 = i2 % 128;
                switch (i2 % 2 == 0 ? 'Q' : 'c') {
                    case 'Q':
                        this.f1714 = Integer.parseInt(str) - 1;
                        break;
                    default:
                        this.f1714 = Integer.parseInt(str) + 1;
                        break;
                }
                break;
        }
        this.f1707 = 1;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final int m1388() {
        int i = f1705 + 117;
        f1704 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i2 = 16 / 0;
                break;
        }
        return this.f1714;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1378(x xVar) {
        JSONObject jSONObjectM1381 = xVar.m1381(new JSONObject(), false);
        int i = f1704 + 35;
        f1705 = i % 128;
        if (i % 2 == 0) {
        }
        return jSONObjectM1381;
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1377(int i, int i2, char c) {
        int i3 = f1704 + 97;
        f1705 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? 'H' : (char) 5) {
                case 'H':
                    cArr[i4] = (char) ((((long) f1706[i2 + i4]) ^ (((long) i4) * f1703)) ^ ((long) c));
                    int i5 = i4 + 1;
                    int i6 = f1704 + 29;
                    f1705 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    i4 = i5;
                    break;
            }
            return new String(cArr);
        }
    }
}
