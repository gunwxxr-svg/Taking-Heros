package com.mintegral.msdk.base.common.e;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CommonTask.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Runnable {
    public static long h;
    public int i = EnumC0110a.a;
    public b j;

    /* JADX INFO: compiled from: CommonTask.java */
    public interface b {
        void a(int i);
    }

    public abstract void a();

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.i == EnumC0110a.a) {
            a(EnumC0110a.b);
            a();
            a(EnumC0110a.e);
        }
    }

    public a() {
        h++;
    }

    public static long c() {
        return h;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.mintegral.msdk.base.common.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommonTask.java */
    public static final class EnumC0110a {
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = 0;
        public static final int d = 0;
        public static final int e = 0;
        private static final /* synthetic */ int[] f = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/e/a$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/a$a;-><clinit>()V");
                safedk_a$a_clinit_687ab055cc1bd97913fd2589adddb776();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/a$a;-><clinit>()V");
            }
        }

        static void safedk_a$a_clinit_687ab055cc1bd97913fd2589adddb776() {
            a = 1;
            b = 2;
            c = 3;
            d = 4;
            e = 5;
            f = new int[]{a, b, c, d, e};
        }
    }

    public final void d() {
        if (this.i != EnumC0110a.d) {
            a(EnumC0110a.d);
            b();
        }
    }

    private void a(int i) {
        this.i = i;
        if (this.j != null) {
            this.j.a(i);
        }
    }
}
