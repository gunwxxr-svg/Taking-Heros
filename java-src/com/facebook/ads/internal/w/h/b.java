package com.facebook.ads.internal.w.h;

import android.support.v4.view.PointerIconCompat;
import com.google.android.gms.drive.DriveStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static int A;
    public static int B;
    public static int C;
    public static int D;
    public static int E;
    public static int F;
    public static int G;
    public static int H;
    public static int I;
    public static int J;
    public static int K;
    public static int L;
    public static int M;
    public static int N;
    public static int O;
    public static int P;
    public static int Q;
    public static int R;
    public static int S;
    public static int T;
    public static int U;
    public static int V;
    public static int W;

    @Deprecated
    public static int X;

    @Deprecated
    public static int Y;
    public static int Z;
    public static int a;
    public static int aa;
    public static int ab;
    public static int ac;
    public static int ad;
    public static int ae;
    public static int af;
    public static int ag;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static int z;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/h/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/h/b;-><clinit>()V");
            safedk_b_clinit_476ad75f2d75e7f924780b83c57e2063();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/h/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_476ad75f2d75e7f924780b83c57e2063() {
        a = 0;
        b = 1001;
        c = 1002;
        d = PointerIconCompat.TYPE_HELP;
        e = PointerIconCompat.TYPE_WAIT;
        f = 1005;
        g = PointerIconCompat.TYPE_CELL;
        h = PointerIconCompat.TYPE_CROSSHAIR;
        i = PointerIconCompat.TYPE_TEXT;
        j = PointerIconCompat.TYPE_VERTICAL_TEXT;
        k = PointerIconCompat.TYPE_ALIAS;
        l = PointerIconCompat.TYPE_COPY;
        m = PointerIconCompat.TYPE_NO_DROP;
        n = PointerIconCompat.TYPE_ALL_SCROLL;
        o = PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW;
        p = PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW;
        q = PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW;
        r = PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW;
        s = PointerIconCompat.TYPE_ZOOM_IN;
        t = 1101;
        u = 1201;
        v = 1202;
        w = 1203;
        x = 1204;
        y = 1301;
        z = 1302;
        A = 1303;
        B = 1304;
        C = 1306;
        D = 1307;
        E = 1305;
        F = 1401;
        G = 1501;
        H = DriveStatusCodes.DRIVE_RESOURCE_NOT_AVAILABLE;
        I = 1601;
        J = 1602;
        K = 1701;
        L = 1801;
        M = 1802;
        N = 1803;
        O = 1804;
        P = 1805;
        Q = 1901;
        R = 1902;
        S = 2001;
        T = 2101;
        U = 2102;
        V = 2103;
        W = 2104;
        X = BuildConfig.VERSION_CODE;
        Y = 2202;
        Z = 2203;
        aa = 2204;
        ab = 2303;
        ac = 2304;
        ad = 2305;
        ae = 2306;
        af = 2307;
        ag = 2308;
    }
}
