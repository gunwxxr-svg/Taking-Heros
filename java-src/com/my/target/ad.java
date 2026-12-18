package com.my.target;

import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;

/* JADX INFO: compiled from: MraidScreenMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public class ad {

    @NonNull
    private final Context bJ;

    @NonNull
    private final Rect bK = new Rect();

    @NonNull
    private final Rect bL = new Rect();

    public static ad d(@NonNull Context context) {
        return new ad(context);
    }

    private ad(@NonNull Context context) {
        this.bJ = context.getApplicationContext();
    }

    public void a(int i, int i2) {
        this.bK.set(0, 0, i, i2);
        a(this.bK, this.bL);
    }

    @NonNull
    public Rect u() {
        return this.bL;
    }

    @NonNull
    public Rect v() {
        return this.bL;
    }

    @NonNull
    public Rect w() {
        return this.bL;
    }

    @NonNull
    Rect x() {
        return this.bL;
    }

    private void a(Rect rect, Rect rect2) {
        rect2.set(cm.a(rect.left, this.bJ), cm.a(rect.top, this.bJ), cm.a(rect.right, this.bJ), cm.a(rect.bottom, this.bJ));
    }
}
