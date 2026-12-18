package com.my.target;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ClickArea.java */
/* JADX INFO: loaded from: classes4.dex */
public class af {

    @NonNull
    public static final af cd = null;

    @NonNull
    public static final af ce = null;
    private static final int cf = 1;
    private static final int cg = 2;
    private static final int ch = 4;
    private static final int ci = 8;
    private static final int cj = 16;
    private static final int ck = 32;
    private static final int cl = 64;
    private static final int cm = 128;
    private static final int cn = 256;
    private static final int co = 512;
    private static final int cp = 1024;
    private static final int cq = 2048;
    private static final int cr = 4096;
    public final boolean cA;
    public final boolean cB;
    public final boolean cC;
    public final boolean cD;
    public final boolean cE;
    private final int cF;
    public final boolean cs;
    public final boolean ct;
    public final boolean cu;
    public final boolean cv;
    public final boolean cw;
    public final boolean cx;
    public final boolean cy;
    public final boolean cz;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/af;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/af;-><clinit>()V");
            safedk_af_clinit_2b19016f5d28710e7fca086bbbfc60ff();
            startTimeStats.stopMeasure("Lcom/my/target/af;-><clinit>()V");
        }
    }

    static void safedk_af_clinit_2b19016f5d28710e7fca086bbbfc60ff() {
        cd = new af(4096);
        ce = new af(64);
    }

    @NonNull
    public static af d(int i) {
        return new af(i);
    }

    private af(int i) {
        this.cF = i;
        this.cs = (i & 1) == 1;
        this.ct = (i & 2) == 2;
        this.cu = (i & 4) == 4;
        this.cv = (i & 8) == 8;
        this.cw = (i & 16) == 16;
        this.cx = (i & 32) == 32;
        this.cy = (i & 64) == 64;
        this.cz = (i & 128) == 128;
        this.cA = (i & 256) == 256;
        this.cB = (i & 512) == 512;
        this.cC = (i & 1024) == 1024;
        this.cD = (i & 2048) == 2048;
        this.cE = (i & 4096) == 4096;
    }

    public int O() {
        return this.cF;
    }
}
