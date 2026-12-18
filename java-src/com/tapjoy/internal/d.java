package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static Application a;
    private static int b;
    private static final cd c = null;
    private static final Set d = null;
    private static final cd e = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/d;-><clinit>()V");
            safedk_d_clinit_a1b7bd9842af9e503a3aec7179e4a939();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_a1b7bd9842af9e503a3aec7179e4a939() {
        c = new cd();
        d = Collections.synchronizedSet(new bd());
        e = new cd();
    }

    public static boolean b() {
        return b > 0;
    }

    public static Activity c() {
        Activity activity = (Activity) c.a();
        return activity != null ? activity : (Activity) cw.a(d.iterator());
    }

    public static void a(Activity activity) {
        c.a(activity);
    }

    public static synchronized void a(Application application) {
        if (a != application) {
            a = application;
        }
    }

    public static void b(Activity activity) {
        b++;
        c.a(activity);
        d.add(activity);
    }

    public static void c(Activity activity) {
        b--;
        c.a = null;
        d.remove(activity);
        if (b < 0) {
            b = 0;
        }
    }

    public static Activity a() {
        Activity activity = (Activity) e.a();
        if (activity == null) {
            return c();
        }
        return activity;
    }
}
