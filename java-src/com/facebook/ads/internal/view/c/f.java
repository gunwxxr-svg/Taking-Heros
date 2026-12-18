package com.facebook.ads.internal.view.c;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final f a = null;
    public static final f b = null;
    public static final f c = null;
    private static final /* synthetic */ f[] e = null;
    private int d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/f;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/f;-><clinit>()V");
        safedk_f_clinit_e61a21822e755ef3101588194bf3d669();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/f;-><clinit>()V");
    }

    private f(String str, int i, int i2) {
        super(str, i);
        this.d = i2;
    }

    public static f a(int i) {
        for (f fVar : values()) {
            if (fVar.d == i) {
                return fVar;
            }
        }
        return b;
    }

    static void safedk_f_clinit_e61a21822e755ef3101588194bf3d669() {
        a = new f("UNSPECIFIED", 0, 0);
        b = new f("PORTRAIT", 1, 1);
        c = new f("LANDSCAPE", 2, 2);
        e = new f[]{a, b, c};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) e.clone();
    }

    public int a() {
        return this.d;
    }
}
