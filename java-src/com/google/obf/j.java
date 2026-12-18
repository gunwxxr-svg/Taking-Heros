package com.google.obf;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class j implements Handler.Callback {
    private final Handler a;
    private final Handler c;
    private final List<x> f;
    private final q[][] g;
    private final int[] h;
    private final long i;
    private final long j;
    private x[] k;
    private x l;
    private k m;
    private boolean n;
    private boolean o;
    private boolean p;
    private long t;
    private long u;
    private volatile long w;
    private int r = 0;
    private int s = 0;
    private int q = 1;
    private volatile long v = -1;
    private volatile long x = -1;
    private final w d = new w();
    private final AtomicInteger e = new AtomicInteger();
    private final HandlerThread b = new dy("ExoPlayerImplInternal:Handler", -16);

    public j(Handler handler, boolean z, int[] iArr, int i, int i2) {
        this.c = handler;
        this.o = z;
        this.i = ((long) i) * 1000;
        this.j = ((long) i2) * 1000;
        this.h = Arrays.copyOf(iArr, iArr.length);
        this.f = new ArrayList(iArr.length);
        this.g = new q[iArr.length][];
        this.b.start();
        this.a = new Handler(this.b.getLooper(), this);
    }

    public long a() {
        return this.e.get() > 0 ? this.t : this.w / 1000;
    }

    public long b() {
        if (this.v == -1) {
            return -1L;
        }
        return this.v / 1000;
    }

    public void a(x... xVarArr) {
        this.a.obtainMessage(1, xVarArr).sendToTarget();
    }

    public void a(boolean z) {
        this.a.obtainMessage(3, z ? 1 : 0, 0).sendToTarget();
    }

    public void a(long j) {
        this.t = j;
        this.e.incrementAndGet();
        this.a.obtainMessage(6, ea.a(j), ea.b(j)).sendToTarget();
    }

    public void c() {
        this.a.sendEmptyMessage(4);
    }

    public void a(h.a aVar, int i, Object obj) {
        this.r++;
        this.a.obtainMessage(9, i, 0, Pair.create(aVar, obj)).sendToTarget();
    }

    public synchronized void b(h.a aVar, int i, Object obj) {
        try {
            if (this.n) {
                Log.w("ExoPlayerImplInternal", new StringBuilder(57).append("Sent message(").append(i).append(") after release. Message ignored.").toString());
            } else {
                int i2 = this.r;
                this.r = i2 + 1;
                this.a.obtainMessage(9, i, 0, Pair.create(aVar, obj)).sendToTarget();
                while (this.s <= i2) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        if (!this.n) {
            this.a.sendEmptyMessage(5);
            while (!this.n) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            this.b.quit();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        boolean z = false;
        try {
            switch (message.what) {
                case 1:
                    b((x[]) message.obj);
                    z = true;
                    break;
                case 2:
                    e();
                    z = true;
                    break;
                case 3:
                    b(message.arg1 != 0);
                    z = true;
                    break;
                case 4:
                    j();
                    z = true;
                    break;
                case 5:
                    k();
                    z = true;
                    break;
                case 6:
                    b(ea.b(message.arg1, message.arg2));
                    z = true;
                    break;
                case 7:
                    i();
                    z = true;
                    break;
                case 8:
                    a(message.arg1, message.arg2);
                    z = true;
                    break;
                case 9:
                    a(message.arg1, message.obj);
                    z = true;
                    break;
            }
            return z;
        } catch (g e) {
            Log.e("ExoPlayerImplInternal", "Internal track renderer error.", e);
            this.c.obtainMessage(4, e).sendToTarget();
            j();
            return true;
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", e2);
            this.c.obtainMessage(4, new g(e2, true)).sendToTarget();
            j();
            return true;
        }
    }

    private void a(int i) {
        if (this.q != i) {
            this.q = i;
            this.c.obtainMessage(2, i, 0).sendToTarget();
        }
    }

    private void b(x[] xVarArr) throws g {
        l();
        this.k = xVarArr;
        Arrays.fill(this.g, (Object) null);
        a(2);
        e();
    }

    private void e() throws g {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = true;
        for (int i = 0; i < this.k.length; i++) {
            x xVar = this.k[i];
            if (xVar.v() == 0 && xVar.f(this.w) == 0) {
                xVar.s();
                z = false;
            }
        }
        if (!z) {
            a(2, jElapsedRealtime, 10L);
            return;
        }
        long jMax = 0;
        boolean z2 = true;
        boolean z3 = true;
        for (int i2 = 0; i2 < this.k.length; i2++) {
            x xVar2 = this.k[i2];
            int iU = xVar2.u();
            q[] qVarArr = new q[iU];
            for (int i3 = 0; i3 < iU; i3++) {
                qVarArr[i3] = xVar2.b(i3);
            }
            this.g[i2] = qVarArr;
            if (iU > 0) {
                if (jMax != -1) {
                    long jR = xVar2.r();
                    if (jR == -1) {
                        jMax = -1;
                    } else if (jR != -2) {
                        jMax = Math.max(jMax, jR);
                    }
                }
                int i4 = this.h[i2];
                if (i4 >= 0 && i4 < qVarArr.length) {
                    a(xVar2, i4, false);
                    z2 = z2 && xVar2.e();
                    z3 = z3 && a(xVar2);
                }
            }
        }
        this.v = jMax;
        if (z2 && (jMax == -1 || jMax <= this.w)) {
            this.q = 5;
        } else {
            this.q = z3 ? 4 : 3;
        }
        this.c.obtainMessage(1, this.q, 0, this.g).sendToTarget();
        if (this.o && this.q == 4) {
            f();
        }
        this.a.sendEmptyMessage(7);
    }

    private void a(x xVar, int i, boolean z) throws g {
        xVar.b(i, this.w, z);
        this.f.add(xVar);
        k kVarB = xVar.b();
        if (kVarB != null) {
            dl.b(this.m == null);
            this.m = kVarB;
            this.l = xVar;
        }
    }

    private boolean a(x xVar) {
        boolean z = false;
        if (xVar.e()) {
            return true;
        }
        if (!xVar.f()) {
            return false;
        }
        if (this.q == 4) {
            return true;
        }
        long jR = xVar.r();
        long jQ = xVar.q();
        long j = this.p ? this.j : this.i;
        if (j <= 0 || jQ == -1 || jQ == -3 || jQ >= j + this.w || (jR != -1 && jR != -2 && jQ >= jR)) {
            z = true;
        }
        return z;
    }

    private void b(boolean z) throws g {
        try {
            this.p = false;
            this.o = z;
            if (!z) {
                g();
                h();
            } else if (this.q == 4) {
                f();
                this.a.sendEmptyMessage(7);
            } else if (this.q == 3) {
                this.a.sendEmptyMessage(7);
            }
        } finally {
            this.c.obtainMessage(3).sendToTarget();
        }
    }

    private void f() throws g {
        int i = 0;
        this.p = false;
        this.d.b();
        while (true) {
            int i2 = i;
            if (i2 < this.f.size()) {
                this.f.get(i2).w();
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    private void g() throws g {
        this.d.c();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.f.size()) {
                d(this.f.get(i2));
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    private void h() {
        if (this.m != null && this.f.contains(this.l) && !this.l.e()) {
            this.w = this.m.a();
            this.d.a(this.w);
        } else {
            this.w = this.d.a();
        }
        this.u = SystemClock.elapsedRealtime() * 1000;
    }

    private void i() throws g {
        dz.a("doSomeWork");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.v != -1 ? this.v : Long.MAX_VALUE;
        boolean z = true;
        boolean z2 = true;
        h();
        int i = 0;
        long jMin = j;
        while (i < this.f.size()) {
            x xVar = this.f.get(i);
            xVar.b(this.w, this.u);
            z = z && xVar.e();
            boolean zA = a(xVar);
            if (!zA) {
                xVar.s();
            }
            boolean z3 = z2 && zA;
            if (jMin != -1) {
                long jR = xVar.r();
                long jQ = xVar.q();
                if (jQ == -1) {
                    jMin = -1;
                } else if (jQ != -3 && (jR == -1 || jR == -2 || jQ < jR)) {
                    jMin = Math.min(jMin, jQ);
                }
            }
            i++;
            z2 = z3;
        }
        this.x = jMin;
        if (z && (this.v == -1 || this.v <= this.w)) {
            a(5);
            g();
        } else if (this.q == 3 && z2) {
            a(4);
            if (this.o) {
                f();
            }
        } else if (this.q == 4 && !z2) {
            this.p = this.o;
            a(3);
            g();
        }
        this.a.removeMessages(7);
        if ((this.o && this.q == 4) || this.q == 3) {
            a(7, jElapsedRealtime, 10L);
        } else if (!this.f.isEmpty()) {
            a(7, jElapsedRealtime, 1000L);
        }
        dz.a();
    }

    private void a(int i, long j, long j2) {
        long jElapsedRealtime = (j + j2) - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            this.a.sendEmptyMessage(i);
        } else {
            this.a.sendEmptyMessageDelayed(i, jElapsedRealtime);
        }
    }

    private void b(long j) throws g {
        try {
            if (j != this.w / 1000) {
                this.p = false;
                this.w = j * 1000;
                this.d.c();
                this.d.a(this.w);
                if (this.q != 1 && this.q != 2) {
                    for (int i = 0; i < this.f.size(); i++) {
                        x xVar = this.f.get(i);
                        d(xVar);
                        xVar.d(this.w);
                    }
                    a(3);
                    this.a.sendEmptyMessage(7);
                }
            }
        } finally {
            this.e.decrementAndGet();
        }
    }

    private void j() {
        l();
        a(1);
    }

    private void k() {
        l();
        a(1);
        synchronized (this) {
            this.n = true;
            notifyAll();
        }
    }

    private void l() {
        this.a.removeMessages(7);
        this.a.removeMessages(2);
        this.p = false;
        this.d.c();
        if (this.k != null) {
            for (int i = 0; i < this.k.length; i++) {
                x xVar = this.k[i];
                b(xVar);
                c(xVar);
            }
            this.k = null;
            this.m = null;
            this.l = null;
            this.f.clear();
        }
    }

    private void b(x xVar) {
        try {
            e(xVar);
        } catch (g e) {
            Log.e("ExoPlayerImplInternal", "Stop failed.", e);
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Stop failed.", e2);
        }
    }

    private void c(x xVar) {
        try {
            xVar.z();
        } catch (g e) {
            Log.e("ExoPlayerImplInternal", "Release failed.", e);
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Release failed.", e2);
        }
    }

    private <T> void a(int i, Object obj) throws g {
        try {
            Pair pair = (Pair) obj;
            ((h.a) pair.first).a(i, pair.second);
            if (this.q != 1 && this.q != 2) {
                this.a.sendEmptyMessage(7);
            }
            synchronized (this) {
                this.s++;
                notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.s++;
                notifyAll();
                throw th;
            }
        }
    }

    private void a(int i, int i2) throws g {
        x xVar;
        int iV;
        if (this.h[i] != i2) {
            this.h[i] = i2;
            if (this.q != 1 && this.q != 2 && (iV = (xVar = this.k[i]).v()) != 0 && iV != -1 && xVar.u() != 0) {
                boolean z = iV == 2 || iV == 3;
                boolean z2 = i2 >= 0 && i2 < this.g[i].length;
                if (z) {
                    if (!z2 && xVar == this.l) {
                        this.d.a(this.m.a());
                    }
                    e(xVar);
                    this.f.remove(xVar);
                }
                if (z2) {
                    boolean z3 = this.o && this.q == 4;
                    a(xVar, i2, !z && z3);
                    if (z3) {
                        xVar.w();
                    }
                    this.a.sendEmptyMessage(7);
                }
            }
        }
    }

    private void d(x xVar) throws g {
        if (xVar.v() == 3) {
            xVar.x();
        }
    }

    private void e(x xVar) throws g {
        d(xVar);
        if (xVar.v() == 2) {
            xVar.y();
            if (xVar == this.l) {
                this.m = null;
                this.l = null;
            }
        }
    }
}
