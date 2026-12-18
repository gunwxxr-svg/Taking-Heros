package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAttribution;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements ad {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char[] f1585;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1586;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f1587;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Runnable f1589;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f1590 = true;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Handler f1588 = new Handler(Looper.getMainLooper());

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/u;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/u;-><clinit>()V");
            safedk_u_clinit_1d6d1c2de7db0ef4c68b1f1ddaa1345d();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/u;-><clinit>()V");
        }
    }

    static void safedk_u_clinit_1d6d1c2de7db0ef4c68b1f1ddaa1345d() {
        f1586 = 0;
        f1587 = 1;
        f1585 = new char[]{'7', 'i', 'd', 'k', 'q', 'p', 'b', 'Q', 'O', 'N', 'L', 'F', '0', '0', 'R', 'g', 'o', 't', 's', '[', 'Y', 'n', '\"', '[', 'r', 'p', 'p', 'I', 'C', 'f', 'l', 't', 'n', 'k', 'j', 'C', '0', 'R', 'g', 'o', 't', 's', 'J', 'J', 'o', 'f', '5', 'e'};
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1246() {
        String adid;
        Object obj = null;
        int i = f1587 + 93;
        f1586 = i % 128;
        try {
            switch (i % 2 != 0 ? '$' : ')') {
                case '$':
                    adid = Adjust.getAdid();
                    int i2 = 38 / 0;
                    break;
                default:
                    adid = Adjust.getAdid();
                    break;
            }
            int i3 = f1587 + 51;
            f1586 = i3 % 128;
            switch (i3 % 2 != 0 ? 'E' : '?') {
                case '?':
                    return adid;
                default:
                    super.hashCode();
                    return adid;
            }
        } catch (Throwable th) {
            LogUtils.LogError(m1245("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{0, 22, 0, 6}, false).intern(), m1245("\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", new int[]{22, 24, 0, 0}, false).intern(), th);
            return null;
        }
    }

    @Override // com.soomla.traceback.i.ad
    /* JADX INFO: renamed from: ˏ */
    public final void mo583(Context context, final v vVar) {
        this.f1589 = new SafeRunnable() { // from class: com.soomla.traceback.i.u.2
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                u.m1244(u.this, vVar);
            }
        };
        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.u.5
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                u.m1244(u.this, vVar);
            }
        });
        int i = f1586 + 61;
        f1587 = i % 128;
        if (i % 2 == 0) {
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
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static java.util.Map<java.lang.String, java.lang.String> m1243(java.lang.Object r8) {
        /*
            r2 = 0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.Class r0 = r8.getClass()
            java.lang.reflect.Field[] r4 = r0.getDeclaredFields()
            int r5 = r4.length
            r3 = r2
        L10:
            if (r3 >= r5) goto L57
            int r0 = com.soomla.traceback.i.u.f1587
            int r0 = r0 + 75
            int r6 = r0 % 128
            com.soomla.traceback.i.u.f1586 = r6
            int r0 = r0 % 2
            if (r0 == 0) goto L1e
        L1e:
            r6 = r4[r3]
            java.lang.Object r0 = r6.get(r8)     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L6f
            r0 = 73
        L28:
            switch(r0) {
                case 73: goto L3f;
                default: goto L2b;
            }
        L2b:
            int r0 = com.soomla.traceback.i.u.f1587
            int r0 = r0 + 73
            int r6 = r0 % 128
            com.soomla.traceback.i.u.f1586 = r6
            int r0 = r0 % 2
            if (r0 == 0) goto L6d
            r0 = 1
        L38:
            switch(r0) {
                case 0: goto L3b;
                default: goto L3b;
            }
        L3b:
            int r0 = r3 + 1
            r3 = r0
            goto L10
        L3f:
            java.lang.String r7 = r6.getName()     // Catch: java.lang.Exception -> L4d
            java.lang.Object r0 = r6.get(r8)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L4d
            r1.put(r7, r0)     // Catch: java.lang.Exception -> L4d
            goto L2b
        L4d:
            r0 = move-exception
            goto L3b
        L4f:
            r0 = 99
        L51:
            switch(r0) {
                case 86: goto L66;
                default: goto L55;
            }
        L55:
            r0 = r1
        L56:
            return r0
        L57:
            int r0 = com.soomla.traceback.i.u.f1587
            int r0 = r0 + 41
            int r2 = r0 % 128
            com.soomla.traceback.i.u.f1586 = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L4f
            r0 = 86
            goto L51
        L66:
            r0 = 0
            super.hashCode()
            r0 = r1
            goto L56
        L6d:
            r0 = r2
            goto L38
        L6f:
            r0 = 34
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.u.m1243(java.lang.Object):java.util.Map");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1244(u uVar, v vVar) {
        try {
            AdjustAttribution attribution = Adjust.getDefaultInstance().getAttribution();
            if (attribution != null) {
                if (attribution != null) {
                    vVar.m1357(m1245("\u0000\u0001", new int[]{46, 2, 0, 2}, true).intern(), m1243(attribution), m1246());
                }
                uVar.f1588 = null;
                uVar.f1589 = null;
                return;
            }
            synchronized (u.class) {
                if (uVar.f1590) {
                    uVar.f1588.postDelayed(uVar.f1589, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m1245(String str, int[] iArr, boolean z) throws UnsupportedEncodingException {
        byte[] bytes;
        char[] cArr;
        int i;
        if (str != null) {
            int i2 = f1586 + 33;
            f1587 = i2 % 128;
            if (i2 % 2 == 0) {
                bytes = str.getBytes("ISO-8859-1");
                int i3 = 35 / 0;
            } else {
                bytes = str.getBytes("ISO-8859-1");
            }
        } else {
            bytes = str;
        }
        byte[] bArr = bytes;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr2 = new char[i5];
        System.arraycopy(f1585, i4, cArr2, 0, i5);
        if (bArr != null) {
            char[] cArr3 = new char[i5];
            char c = 0;
            int i8 = 0;
            while (true) {
                switch (i8 < i5 ? '\r' : (char) 22) {
                    case '\r':
                        int i9 = f1587 + 123;
                        f1586 = i9 % 128;
                        if (i9 % 2 != 0) {
                            switch (bArr[i8] == 0 ? '+' : 'M') {
                                case 'M':
                                    cArr3[i8] = (char) ((cArr2[i8] << 1) - c);
                                    break;
                                default:
                                    i = f1586 + 73;
                                    f1587 = i % 128;
                                    if (i % 2 == 0) {
                                    }
                                    cArr3[i8] = (char) (((cArr2[i8] << 1) + 1) - c);
                                    break;
                            }
                        } else if (bArr[i8] == 1) {
                            i = f1586 + 73;
                            f1587 = i % 128;
                            if (i % 2 == 0) {
                            }
                            cArr3[i8] = (char) (((cArr2[i8] << 1) + 1) - c);
                        } else {
                            cArr3[i8] = (char) ((cArr2[i8] << 1) - c);
                        }
                        c = cArr3[i8];
                        i8++;
                        break;
                    default:
                        cArr = cArr3;
                        break;
                }
            }
        } else {
            cArr = cArr2;
        }
        if (i7 > 0) {
            int i10 = f1587 + 71;
            f1586 = i10 % 128;
            if (i10 % 2 != 0) {
            }
            char[] cArr4 = new char[i5];
            System.arraycopy(cArr, 0, cArr4, 0, i5);
            System.arraycopy(cArr4, 0, cArr, i5 - i7, i7);
            System.arraycopy(cArr4, i7, cArr, 0, i5 - i7);
        }
        switch (z ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                char[] cArr5 = new char[i5];
                for (int i11 = 0; i11 < i5; i11++) {
                    cArr5[i11] = cArr[(i5 - i11) - 1];
                }
                cArr = cArr5;
                break;
        }
        switch (i6 > 0 ? 'b' : (char) 22) {
            case 22:
                break;
            default:
                for (int i12 = 0; i12 < i5; i12++) {
                    cArr[i12] = (char) (cArr[i12] - iArr[2]);
                }
                break;
        }
        return new String(cArr);
    }
}
