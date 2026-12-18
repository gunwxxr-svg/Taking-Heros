package com.tapjoy.internal;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fv {
    protected static fv a;

    public abstract void a(Activity activity);

    public static void b(Activity activity) {
        if (a != null) {
            a.a(activity);
        }
    }
}
