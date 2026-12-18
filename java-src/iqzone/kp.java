package iqzone;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.safedk.android.internal.partials.IQzoneThreadBridge;

/* JADX INFO: compiled from: Stats.java */
/* JADX INFO: loaded from: classes4.dex */
class kp {
    final HandlerThread a = new HandlerThread("Picasso-Stats", 10);
    final jr b;
    final Handler c;
    long d;
    long e;
    long f;
    long g;
    long h;
    long i;
    long j;
    long k;
    int l;
    int m;
    int n;

    kp(jr cache) {
        this.b = cache;
        IQzoneThreadBridge.threadStart(this.a);
        kt.a(this.a.getLooper());
        this.c = new a(this.a.getLooper(), this);
    }

    void a(Bitmap bitmap) {
        a(bitmap, 2);
    }

    void b(Bitmap bitmap) {
        a(bitmap, 3);
    }

    void a(long size) {
        this.c.sendMessage(this.c.obtainMessage(4, Long.valueOf(size)));
    }

    void a() {
        this.c.sendEmptyMessage(0);
    }

    void b() {
        this.c.sendEmptyMessage(1);
    }

    void c() {
        this.d++;
    }

    void d() {
        this.e++;
    }

    void a(Long size) {
        this.l++;
        this.f += size.longValue();
        this.i = a(this.l, this.f);
    }

    void b(long size) {
        this.m++;
        this.g += size;
        this.j = a(this.m, this.g);
    }

    void c(long size) {
        this.n++;
        this.h += size;
        this.k = a(this.m, this.h);
    }

    kq e() {
        return new kq(this.b.b(), this.b.a(), this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, System.currentTimeMillis());
    }

    private void a(Bitmap bitmap, int what) {
        int bitmapSize = kt.a(bitmap);
        this.c.sendMessage(this.c.obtainMessage(what, bitmapSize, 0));
    }

    private static long a(int count, long totalSize) {
        return totalSize / ((long) count);
    }

    /* JADX INFO: compiled from: Stats.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a extends Handler {
        private final kp a;

        public a(Looper looper, kp stats) {
            super(looper);
            this.a = stats;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message msg) {
            switch (msg.what) {
                case 0:
                    this.a.c();
                    break;
                case 1:
                    this.a.d();
                    break;
                case 2:
                    this.a.b(msg.arg1);
                    break;
                case 3:
                    this.a.c(msg.arg1);
                    break;
                case 4:
                    this.a.a((Long) msg.obj);
                    break;
                default:
                    ki.a.post(new Runnable() { // from class: iqzone.kp.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unhandled stats message." + msg.what);
                        }
                    });
                    break;
            }
        }
    }
}
