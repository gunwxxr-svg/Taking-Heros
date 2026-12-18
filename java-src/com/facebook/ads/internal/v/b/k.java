package com.facebook.ads.internal.v.b;

import android.util.Log;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class k {
    private final n a;
    private final com.facebook.ads.internal.v.b.a b;
    private volatile Thread f;
    private volatile boolean g;
    private final Object c = new Object();
    private final Object d = new Object();
    private volatile int h = -1;
    private final AtomicInteger e = new AtomicInteger();

    /* JADX INFO: loaded from: classes5.dex */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            k.a(k.this);
        }
    }

    public k(n nVar, com.facebook.ads.internal.v.b.a aVar) {
        this.a = (n) j.a(nVar);
        this.b = (com.facebook.ads.internal.v.b.a) j.a(aVar);
    }

    static /* synthetic */ void a(k kVar) throws Throwable {
        int iA;
        int iA2 = 0;
        try {
            try {
                iA2 = kVar.b.a();
                kVar.a.a(iA2);
                iA = kVar.a.a();
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int iA3 = kVar.a.a(bArr);
                        if (iA3 == -1) {
                            synchronized (kVar.d) {
                                if (!kVar.c() && kVar.b.a() == kVar.a.a()) {
                                    kVar.b.c();
                                }
                            }
                            kVar.d();
                            kVar.b(iA2, iA);
                            return;
                        }
                        synchronized (kVar.d) {
                            if (kVar.c()) {
                                kVar.d();
                                kVar.b(iA2, iA);
                                return;
                            }
                            kVar.b.a(bArr, iA3);
                        }
                        iA2 += iA3;
                        kVar.b(iA2, iA);
                    }
                } catch (Throwable th) {
                    th = th;
                    kVar.e.incrementAndGet();
                    kVar.a(th);
                    kVar.d();
                    kVar.b(iA2, iA);
                }
            } catch (Throwable th2) {
                th = th2;
                kVar.d();
                kVar.b(iA2, -1);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            kVar.d();
            kVar.b(iA2, -1);
            throw th;
        }
    }

    private synchronized void b() {
        boolean z = (this.f == null || this.f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.g && !this.b.d() && !z) {
            this.f = new Thread(new a(), "Source reader for " + this.a);
            FacebookAudienceNetworkThreadBridge.threadStart(this.f);
        }
    }

    private void b(long j, long j2) {
        a(j, j2);
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    private boolean c() {
        return Thread.currentThread().isInterrupted() || this.g;
    }

    private void d() {
        try {
            this.a.b();
        } catch (l | IllegalArgumentException e) {
            a(new l("Error closing source " + this.a, e));
        }
    }

    public int a(byte[] bArr, long j, int i) throws l {
        if (bArr == null) {
            throw new NullPointerException("Buffer must be not null!");
        }
        j.a(j >= 0, "Data offset must be positive!");
        j.a(i >= 0 && i <= bArr.length, "Length must be in range [0..buffer.length]");
        while (!this.b.d() && this.b.a() < ((long) i) + j && !this.g) {
            b();
            synchronized (this.c) {
                try {
                    this.c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new l("Waiting source data is interrupted!", e);
                }
            }
            int i2 = this.e.get();
            if (i2 >= 1) {
                this.e.set(0);
                throw new l("Error reading source " + i2 + " times");
            }
        }
        int iA = this.b.a(bArr, j, i);
        if (this.b.d() && this.h != 100) {
            this.h = 100;
            a(100);
        }
        return iA;
    }

    public void a() {
        synchronized (this.d) {
            Log.d("ProxyCache", "Shutdown proxy for " + this.a);
            try {
                this.g = true;
                if (this.f != null) {
                    this.f.interrupt();
                }
                this.b.b();
            } catch (l e) {
                a(e);
            }
        }
    }

    protected void a(int i) {
    }

    protected void a(long j, long j2) {
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((100 * j) / j2);
        boolean z = i != this.h;
        if ((j2 >= 0) && z) {
            a(i);
        }
        this.h = i;
    }

    protected final void a(Throwable th) {
        if (th instanceof i) {
            Log.d("ProxyCache", "ProxyCache is interrupted");
        } else {
            Log.e("ProxyCache", "ProxyCache error", th);
        }
    }
}
