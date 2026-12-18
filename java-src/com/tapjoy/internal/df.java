package com.tapjoy.internal;

import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class df implements di {
    private final a b;
    private final a c;
    private final ReentrantLock a = new ReentrantLock();
    private di.a d = di.a.a;
    private boolean e = false;

    protected abstract void a();

    protected abstract void b();

    public df() {
        byte b = 0;
        this.b = new a(this, b);
        this.c = new a(this, b);
    }

    @Override // com.tapjoy.internal.di
    public final dh e() {
        this.a.lock();
        try {
            if (this.d == di.a.a) {
                this.d = di.a.b;
                a();
            }
        } catch (Throwable th) {
            a(th);
        } finally {
            this.a.unlock();
        }
        return this.b;
    }

    private dh g() {
        this.a.lock();
        try {
            if (this.d == di.a.a) {
                this.d = di.a.e;
                this.b.a(di.a.e);
                this.c.a(di.a.e);
            } else if (this.d == di.a.b) {
                this.e = true;
                this.b.a(di.a.d);
            } else if (this.d == di.a.c) {
                this.d = di.a.d;
                b();
            }
        } catch (Throwable th) {
            a(th);
        } finally {
            this.a.unlock();
        }
        return this.c;
    }

    protected final void c() {
        this.a.lock();
        try {
            if (this.d != di.a.b) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStarted() when the service is " + this.d);
                a(illegalStateException);
                throw illegalStateException;
            }
            this.d = di.a.c;
            if (this.e) {
                g();
            } else {
                this.b.a(di.a.c);
            }
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    protected final void d() {
        this.a.lock();
        try {
            if (this.d != di.a.d && this.d != di.a.c) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStopped() when the service is " + this.d);
                a(illegalStateException);
                throw illegalStateException;
            }
            this.d = di.a.e;
            this.c.a(di.a.e);
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    protected final void a(Throwable th) {
        cs.a(th);
        this.a.lock();
        try {
            if (this.d == di.a.b) {
                this.b.a(th);
                this.c.a((Throwable) new Exception("Service failed to start.", th));
            } else if (this.d == di.a.d) {
                this.c.a(th);
            } else if (this.d == di.a.c) {
                this.c.a((Throwable) new Exception("Service failed while running", th));
            } else if (this.d == di.a.a || this.d == di.a.e) {
                throw new IllegalStateException("Failed while in state:" + this.d, th);
            }
            this.d = di.a.f;
            this.a.unlock();
        } catch (Throwable th2) {
            this.a.unlock();
            throw th2;
        }
    }

    @Override // com.tapjoy.internal.di
    public final di.a f() {
        di.a aVar;
        this.a.lock();
        try {
            if (this.e && this.d == di.a.b) {
                aVar = di.a.d;
            } else {
                aVar = this.d;
            }
            return aVar;
        } finally {
            this.a.unlock();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + f() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    /* JADX INFO: loaded from: classes3.dex */
    class a extends de {
        private a() {
        }

        /* synthetic */ a(df dfVar, byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.tapjoy.internal.de, java.util.concurrent.Future
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public di.a get(long j, TimeUnit timeUnit) throws TimeoutException {
            try {
                return (di.a) super.get(j, timeUnit);
            } catch (TimeoutException e) {
                throw new TimeoutException(df.this.toString());
            }
        }
    }
}
