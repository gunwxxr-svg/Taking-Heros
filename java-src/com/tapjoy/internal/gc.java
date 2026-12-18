package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class gc implements fq {
    private static final gc a = null;
    private final fq b;
    private final bf c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gc;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gc;-><clinit>()V");
            safedk_gc_clinit_7c31ad1f77092f8f6f4f5f388724b360();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gc;-><clinit>()V");
        }
    }

    /* synthetic */ gc(byte b) {
        this();
    }

    static void safedk_gc_clinit_7c31ad1f77092f8f6f4f5f388724b360() {
        a = new gc() { // from class: com.tapjoy.internal.gc.1
            @Override // com.tapjoy.internal.gc, com.tapjoy.internal.fq
            public final void a(String str) {
            }

            @Override // com.tapjoy.internal.gc, com.tapjoy.internal.fq
            public final void b(String str) {
            }

            @Override // com.tapjoy.internal.gc, com.tapjoy.internal.fq
            public final void c(String str) {
            }

            @Override // com.tapjoy.internal.gc, com.tapjoy.internal.fq
            public final void d(String str) {
            }

            @Override // com.tapjoy.internal.gc, com.tapjoy.internal.fq
            public final void a(String str, fn fnVar) {
            }

            @Override // com.tapjoy.internal.gc, com.tapjoy.internal.fq
            public final void a(String str, String str2, fn fnVar) {
            }
        };
    }

    public static gc a(fq fqVar) {
        if (!(fqVar instanceof gc)) {
            return fqVar != null ? new gc(fqVar) : a;
        }
        throw new IllegalArgumentException();
    }

    private gc() {
        this.b = null;
        this.c = null;
    }

    private gc(fq fqVar) {
        Handler handlerA;
        this.b = fqVar;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            handlerA = null;
        } else {
            cs.a(looperMyLooper);
            handlerA = looperMyLooper == Looper.getMainLooper() ? x.a() : new Handler(looperMyLooper);
        }
        if (handlerA != null) {
            this.c = x.a(handlerA);
            new Object[1][0] = handlerA.getLooper();
        } else if (Thread.currentThread() == ft.b()) {
            this.c = ft.a;
        } else {
            this.c = x.a(x.a());
        }
    }

    @Override // com.tapjoy.internal.fq
    public void a(final String str) {
        this.c.a(new Runnable() { // from class: com.tapjoy.internal.gc.2
            @Override // java.lang.Runnable
            public final void run() {
                gc.this.b.a(str);
            }
        });
    }

    @Override // com.tapjoy.internal.fq
    public void b(final String str) {
        this.c.a(new Runnable() { // from class: com.tapjoy.internal.gc.3
            @Override // java.lang.Runnable
            public final void run() {
                gc.this.b.b(str);
            }
        });
    }

    @Override // com.tapjoy.internal.fq
    public void c(final String str) {
        this.c.a(new Runnable() { // from class: com.tapjoy.internal.gc.4
            @Override // java.lang.Runnable
            public final void run() {
                gc.this.b.c(str);
            }
        });
    }

    @Override // com.tapjoy.internal.fq
    public void d(final String str) {
        this.c.a(new Runnable() { // from class: com.tapjoy.internal.gc.5
            @Override // java.lang.Runnable
            public final void run() {
                gc.this.b.d(str);
            }
        });
    }

    @Override // com.tapjoy.internal.fq
    public void a(final String str, final fn fnVar) {
        this.c.a(new Runnable() { // from class: com.tapjoy.internal.gc.6
            @Override // java.lang.Runnable
            public final void run() {
                gc.this.b.a(str, fnVar);
            }
        });
    }

    @Override // com.tapjoy.internal.fq
    public void a(final String str, final String str2, final fn fnVar) {
        this.c.a(new Runnable() { // from class: com.tapjoy.internal.gc.7
            @Override // java.lang.Runnable
            public final void run() {
                gc.this.b.a(str, str2, fnVar);
            }
        });
    }
}
