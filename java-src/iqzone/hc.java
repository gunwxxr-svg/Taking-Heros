package iqzone;

import android.content.Context;
import android.graphics.Rect;

/* JADX INFO: compiled from: MraidScreenSizing.java */
/* JADX INFO: loaded from: classes4.dex */
public class hc {
    private final Context a;
    private final Rect b = new Rect();
    private final Rect c = new Rect();
    private final Rect d = new Rect();
    private final Rect e = new Rect();
    private final Rect f = new Rect();
    private final Rect g = new Rect();
    private final Rect h = new Rect();
    private final Rect i = new Rect();
    private final float j;

    public hc(Context context, float density) {
        this.a = context.getApplicationContext();
        this.j = density;
    }

    private static float a(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static float a(float dips, Context context) {
        return a(context) * dips;
    }

    public static int b(float dips, Context context) {
        return (int) (a(dips, context) + 0.5f);
    }

    public Rect a() {
        return this.d;
    }

    public Rect b() {
        return this.h;
    }
}
