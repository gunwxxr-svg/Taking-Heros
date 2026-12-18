package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public interface di {
    dh e();

    a f();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        private static final /* synthetic */ a[] g = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/di$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/di$a;-><clinit>()V");
            safedk_di$a_clinit_760b38581c5af388084417a514a24907();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/di$a;-><clinit>()V");
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) g.clone();
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_di$a_clinit_760b38581c5af388084417a514a24907() {
            a = new a("NEW", 0);
            b = new a("STARTING", 1);
            c = new a("RUNNING", 2);
            d = new a("STOPPING", 3);
            e = new a("TERMINATED", 4);
            f = new a("FAILED", 5);
            g = new a[]{a, b, c, d, e, f};
        }
    }
}
