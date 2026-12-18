package com.google.obf;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.WindowManager;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class y {
    private final a a;
    private final boolean b;
    private final long c;
    private final long d;
    private long e;
    private long f;
    private long g;
    private boolean h;
    private long i;
    private long j;
    private long k;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a implements Handler.Callback, Choreographer.FrameCallback {
        private static final a b = new a();
        public volatile long a;
        private final Handler c;
        private final HandlerThread d = new HandlerThread("ChoreographerOwner:Handler");
        private Choreographer e;
        private int f;

        public static a a() {
            return b;
        }

        private a() {
            this.d.start();
            this.c = new Handler(this.d.getLooper(), this);
            this.c.sendEmptyMessage(0);
        }

        public void b() {
            this.c.sendEmptyMessage(1);
        }

        public void c() {
            this.c.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.a = j;
            this.e.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    d();
                    return true;
                case 1:
                    e();
                    return true;
                case 2:
                    f();
                    return true;
                default:
                    return false;
            }
        }

        private void d() {
            this.e = Choreographer.getInstance();
        }

        private void e() {
            this.f++;
            if (this.f == 1) {
                this.e.postFrameCallback(this);
            }
        }

        private void f() {
            this.f--;
            if (this.f == 0) {
                this.e.removeFrameCallback(this);
                this.a = 0L;
            }
        }
    }

    public y() {
        this(-1.0f, false);
    }

    public y(Context context) {
        this(a(context), true);
    }

    private y(float f, boolean z) {
        this.b = z;
        if (z) {
            this.a = a.a();
            this.c = (long) (1.0E9d / ((double) f));
            this.d = (this.c * 80) / 100;
        } else {
            this.a = null;
            this.c = -1L;
            this.d = -1L;
        }
    }

    public void a() {
        this.h = false;
        if (this.b) {
            this.a.b();
        }
    }

    public void b() {
        if (this.b) {
            this.a.c();
        }
    }

    public long a(long j, long j2) {
        long j3;
        long j4;
        long j5 = j * 1000;
        if (this.h) {
            if (j != this.e) {
                this.k++;
                this.f = this.g;
            }
            if (this.k >= 6) {
                j4 = this.f + ((j5 - this.j) / this.k);
                if (b(j4, j2)) {
                    this.h = false;
                    j3 = j2;
                    j4 = j5;
                } else {
                    j3 = (this.i + j4) - this.j;
                }
            } else {
                if (b(j5, j2)) {
                    this.h = false;
                }
                j3 = j2;
                j4 = j5;
            }
        } else {
            j3 = j2;
            j4 = j5;
        }
        if (!this.h) {
            this.j = j5;
            this.i = j2;
            this.k = 0L;
            this.h = true;
            c();
        }
        this.e = j;
        this.g = j4;
        return (this.a == null || this.a.a == 0) ? j3 : a(j3, this.a.a, this.c) - this.d;
    }

    protected void c() {
    }

    private boolean b(long j, long j2) {
        return Math.abs((j2 - this.i) - (j - this.j)) > 20000000;
    }

    private static long a(long j, long j2, long j3) {
        long j4;
        long j5;
        long j6 = j2 + (((j - j2) / j3) * j3);
        if (j <= j6) {
            j5 = j6 - j3;
            j4 = j6;
        } else {
            j4 = j6 + j3;
            j5 = j6;
        }
        return j4 - j < j - j5 ? j4 : j5;
    }

    private static float a(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRefreshRate();
    }
}
