package com.alphab.i;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ThreadPoolManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static final String a = c.class.getName();
    private static volatile c c;
    private WeakReference<Context> b;
    private b d;
    private a e;

    private c(Context context) {
        this.b = new WeakReference<>(context);
    }

    public static c a(Context context) {
        if (c == null) {
            synchronized (c.class) {
                if (c == null) {
                    c = new c(context);
                }
            }
        }
        return c;
    }

    public final synchronized b a() {
        if (this.d == null) {
            this.d = new b();
        }
        return this.d;
    }

    public final synchronized a b() {
        if (this.e == null) {
            this.e = new a();
        }
        return this.e;
    }

    /* JADX INFO: compiled from: ThreadPoolManager.java */
    public class a {
        private com.mintegral.msdk.base.common.e.b b;

        public static com.mintegral.msdk.base.common.e.b safedk_b_init_329d595eba8d3efa6f9e54e3802442a8(Context p0, int p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;I)V");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;I)V");
            com.mintegral.msdk.base.common.e.b bVar = new com.mintegral.msdk.base.common.e.b(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;I)V");
            return bVar;
        }

        public a() {
        }

        public final com.mintegral.msdk.base.common.e.b a() {
            Context context;
            if (this.b == null) {
                synchronized (a.class) {
                    if (this.b == null && (context = (Context) c.this.b.get()) != null) {
                        this.b = safedk_b_init_329d595eba8d3efa6f9e54e3802442a8(context, 5);
                    }
                }
            }
            return this.b;
        }
    }

    /* JADX INFO: compiled from: ThreadPoolManager.java */
    public class b {
        private com.mintegral.msdk.base.common.e.b b;

        public static void safedk_b_a_47da353dbca1b3450757a360def8c32c(com.mintegral.msdk.base.common.e.b p0, com.mintegral.msdk.base.common.e.a p1, com.mintegral.msdk.base.common.e.a.b p2) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/e/b;->a(Lcom/mintegral/msdk/base/common/e/a;Lcom/mintegral/msdk/base/common/e/a$b;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/b;->a(Lcom/mintegral/msdk/base/common/e/a;Lcom/mintegral/msdk/base/common/e/a$b;)V");
                p0.a(p1, p2);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/b;->a(Lcom/mintegral/msdk/base/common/e/a;Lcom/mintegral/msdk/base/common/e/a$b;)V");
            }
        }

        public static void safedk_b_b_c6bc85993eb0519e6fca1c54d454d8ad(com.mintegral.msdk.base.common.e.b p0, com.mintegral.msdk.base.common.e.a p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/e/b;->b(Lcom/mintegral/msdk/base/common/e/a;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/b;->b(Lcom/mintegral/msdk/base/common/e/a;)V");
                p0.b(p1);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/b;->b(Lcom/mintegral/msdk/base/common/e/a;)V");
            }
        }

        public static com.mintegral.msdk.base.common.e.b safedk_b_init_9ac81784bc2a66318ebb5dc40e6ea56f(Context p0, byte p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;B)V");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;B)V");
            com.mintegral.msdk.base.common.e.b bVar = new com.mintegral.msdk.base.common.e.b(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/b;-><init>(Landroid/content/Context;B)V");
            return bVar;
        }

        public b() {
        }

        public final synchronized void a(com.mintegral.msdk.base.common.e.a aVar) {
            Context context;
            try {
                if (this.b == null && (context = (Context) c.this.b.get()) != null) {
                    String str = c.a;
                    this.b = safedk_b_init_9ac81784bc2a66318ebb5dc40e6ea56f(context, (byte) 0);
                }
                safedk_b_b_c6bc85993eb0519e6fca1c54d454d8ad(this.b, aVar);
            } catch (NullPointerException e) {
                e.printStackTrace();
            }
        }

        public final synchronized void a(com.mintegral.msdk.base.common.e.a aVar, com.mintegral.msdk.base.common.e.a.b bVar) {
            Context context;
            try {
                if (this.b == null && (context = (Context) c.this.b.get()) != null) {
                    String str = c.a;
                    this.b = safedk_b_init_9ac81784bc2a66318ebb5dc40e6ea56f(context, (byte) 0);
                }
                safedk_b_a_47da353dbca1b3450757a360def8c32c(this.b, aVar, bVar);
            } catch (NullPointerException e) {
                e.printStackTrace();
            }
        }
    }
}
