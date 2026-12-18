package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class af {
    public static final af a = null;
    public static final af b = null;
    public static final af c = null;
    public static final af d = null;
    public static final af e = null;
    public static final af f = null;
    public static final af g = null;
    public static final af h = null;
    public static final af i = null;
    public static final af j = null;
    public static final af k = null;
    public static final af l = null;
    public static final af m = null;
    public static final af n = null;
    public static final af o = null;
    public static final af p = null;
    private static final /* synthetic */ af[] s = null;
    private final af q;
    private final af r;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/af;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/af;-><clinit>()V");
        safedk_af_clinit_c19cd3902d5e6bceb1119591f22b3b50();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/af;-><clinit>()V");
    }

    public static af valueOf(String name) {
        return (af) Enum.valueOf(af.class, name);
    }

    public static af[] values() {
        return (af[]) s.clone();
    }

    static void safedk_af_clinit_c19cd3902d5e6bceb1119591f22b3b50() {
        a = new af("UNSPECIFIED", 0);
        b = new af("PORTRAIT", 1);
        c = new af("LANDSCAPE", 2);
        d = new af("SQUARE", 3);
        e = new af("NATURAL_PORTRAIT", 4, b);
        f = new af("RIGHT_LANDSCAPE", 5, c, e);
        g = new af("REVERSE_PORTRAIT", 6, b, e);
        h = new af("LEFT_LANDSCAPE", 7, c, e);
        i = new af("NATURAL_LANDSCAPE", 8, c);
        j = new af("RIGHT_PORTRAIT", 9, b, i);
        k = new af("REVERSE_LANDSCAPE", 10, c, i);
        l = new af("LEFT_PORTRAIT", 11, b, i);
        m = new af("NATURAL_SQUARE", 12, d);
        n = new af("RIGHT_SQUARE", 13, d, m);
        o = new af("REVERSE_SQUARE", 14, d, m);
        p = new af("LEFT_SQUARE", 15, d, m);
        s = new af[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p};
    }

    private af(String str, int i2) {
        super(str, i2);
        this.q = this;
        this.r = null;
    }

    private af(String str, int i2, af afVar) {
        super(str, i2);
        this.q = afVar;
        this.r = this;
    }

    private af(String str, int i2, af afVar, af afVar2) {
        super(str, i2);
        this.q = afVar;
        this.r = afVar2;
    }

    public final boolean a() {
        return this == b || this.q == b;
    }

    public final boolean b() {
        return this == c || this.q == c;
    }

    public final int c() {
        if (this.r != null) {
            return ordinal() - this.r.ordinal();
        }
        return 0;
    }

    public static af a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int rotation = defaultDisplay.getRotation();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 13) {
            defaultDisplay.getSize(point);
        } else {
            point.x = defaultDisplay.getWidth();
            point.y = defaultDisplay.getHeight();
        }
        if (point.x < point.y) {
            switch (rotation & 3) {
                case 1:
                    return j;
                case 2:
                    return g;
                case 3:
                    return l;
                default:
                    return e;
            }
        }
        if (point.x > point.y) {
            switch (rotation & 3) {
                case 1:
                    return f;
                case 2:
                    return k;
                case 3:
                    return h;
                default:
                    return i;
            }
        }
        switch (rotation & 3) {
            case 1:
                return n;
            case 2:
                return o;
            case 3:
                return p;
            default:
                return m;
        }
    }

    public static af b(Context context) {
        switch (context.getResources().getConfiguration().orientation) {
            case 1:
                return b;
            case 2:
                return c;
            default:
                return a;
        }
    }
}
