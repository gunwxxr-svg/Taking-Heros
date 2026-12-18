package com.soomla.traceback.i;

import android.media.MediaPlayer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class bh implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1292;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1293;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char[] f1294;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char f1295;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private MediaPlayer.OnCompletionListener f1296;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private MediaPlayer.OnCompletionListener f1297;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bh;-><clinit>()V");
            safedk_bh_clinit_f08f7d7cb0e5d213f858fa63ec18fcbf();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bh;-><clinit>()V");
        }
    }

    static void safedk_bh_clinit_f08f7d7cb0e5d213f858fa63ec18fcbf() {
        f1293 = 0;
        f1292 = 1;
        f1294 = new char[]{'S', 'O', 'M', 'L', 'A', ' ', 'T', 'B', 'n', 'C', 'o', 'm', 'p', 'l', 'e', 't', 'i', 's', 'r', 'b', 'U', 'V', 'W', 'X', 'Y'};
        f1295 = (char) 5;
    }

    public bh(MediaPlayer.OnCompletionListener onCompletionListener, MediaPlayer.OnCompletionListener onCompletionListener2) {
        this.f1297 = onCompletionListener;
        this.f1296 = onCompletionListener2;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        int i = f1293 + 111;
        f1292 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            this.f1296.onCompletion(mediaPlayer);
        } catch (Exception e) {
            bo.m976(m937("\u0001\u0002\u0002\u0003\u0004\u0000\u0006\u0007\u0006\u0002\t\u0005\u000b\f\r\u000e\n\u0013\u000f\u000b\r\b\u0011\u0012\u0013\n\t\râ", (byte) 112, 29).intern(), m937("\r\u0013\u000f\r\u000f\b\u0012\u0006\u0006\n\u0010\u000f\u0001\u0012\u0012\u0010\r\t\r\u0013\n\u000f\t\u0005\u000b\f\r\u000e\n\u0013\u000f\u000b½", (byte) 79, 33).intern(), e, false);
        }
        switch (this.f1297 != null ? 'I' : '2') {
            case 'I':
                int i2 = f1293 + 9;
                f1292 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        this.f1297.onCompletion(mediaPlayer);
                        break;
                    default:
                        this.f1297.onCompletion(mediaPlayer);
                        Object[] objArr = null;
                        int length = objArr.length;
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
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
    private static java.lang.String m937(java.lang.String r12, byte r13, int r14) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bh.m937(java.lang.String, byte, int):java.lang.String");
    }
}
