package com.tapjoy.internal;

import com.safedk.android.internal.partials.TapJoyThreadBridge;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class fz implements Runnable {
    final gn a;
    ci b;
    private final Object c;
    private final Thread d;
    private boolean e;

    public fz(File file) {
        this.a = new gn(file);
        this.c = this.a;
        new Object[1][0] = Integer.valueOf(this.a.b());
        this.d = new Thread(this, "5Rocks");
        TapJoyThreadBridge.threadStart(this.d);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        while (true) {
            long jMin = 0;
            while (this.b != null && this.a.b() > 0 && jMin <= 0) {
                try {
                    try {
                        if (this.a.b() > 10000) {
                            this.a.a(this.a.b() - 10000);
                        }
                        dy dyVarB = this.a.b(0);
                        if (dyVarB == null) {
                            break;
                        }
                        ek ekVar = dyVarB.w;
                        if (ekVar != null && ekVar.G == null) {
                            gp.c.await(3L, TimeUnit.SECONDS);
                        }
                        if (!y.c()) {
                            gp.b.await(3L, TimeUnit.SECONDS);
                        }
                        jMin = (this.e || dyVarB.n == eb.APP || this.a.b() >= 100 || dyVarB.p.longValue() > System.currentTimeMillis()) ? 0L : Math.min(Math.max((dyVarB.p.longValue() + 60000) - System.currentTimeMillis(), 0L), 60000L);
                        if (jMin <= 0) {
                            hm hmVar = new hm();
                            hmVar.a(dyVarB);
                            new Object[1][0] = dyVarB;
                            for (int i2 = 1; i2 < 100 && i2 < this.a.b(); i2++) {
                                dy dyVarB2 = this.a.b(i2);
                                if (dyVarB2 == null || !hmVar.a(dyVarB2)) {
                                    break;
                                }
                                new Object[1][0] = dyVarB2;
                            }
                            i++;
                            try {
                                Object[] objArr = {Integer.valueOf(hmVar.g()), Integer.valueOf(i)};
                                this.b.a(hmVar);
                                this.a.a(hmVar.g());
                                try {
                                    new Object[1][0] = Integer.valueOf(hmVar.g());
                                    i = 0;
                                } catch (Exception e) {
                                    e = e;
                                    i = 0;
                                    Object[] objArr2 = {Integer.valueOf(hmVar.g()), e};
                                    jMin = 300000;
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    } catch (Exception e3) {
                        return;
                    }
                } catch (InterruptedException e4) {
                    return;
                }
            }
            this.a.flush();
            if (jMin > 0) {
                synchronized (this.c) {
                    this.e = false;
                    new Object[1][0] = Long.valueOf(jMin);
                    this.c.wait(jMin);
                }
            } else {
                synchronized (this.c) {
                    this.e = false;
                    if (this.b == null || this.a.c()) {
                        this.c.wait();
                    }
                }
            }
        }
    }

    final void a(boolean z) {
        synchronized (this.c) {
            this.e = z;
            this.c.notify();
        }
    }

    public final void a() {
        if (this.b != null && !this.a.c()) {
            a(true);
        }
    }
}
