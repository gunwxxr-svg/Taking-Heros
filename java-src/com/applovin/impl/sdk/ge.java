package com.applovin.impl.sdk;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class ge {
    private final AppLovinSdkImpl a;
    private Timer b;
    private long c;
    private long d;
    private final Runnable e;
    private long f;
    private final Object g = new Object();

    private ge(AppLovinSdkImpl appLovinSdkImpl, Runnable runnable) {
        this.a = appLovinSdkImpl;
        this.e = runnable;
    }

    public static ge a(long j, AppLovinSdkImpl appLovinSdkImpl, Runnable runnable) {
        if (j < 0) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Invalid fire time passed in: " + j + ".");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
        }
        ge geVar = new ge(appLovinSdkImpl, runnable);
        geVar.c = System.currentTimeMillis();
        geVar.d = j;
        geVar.b = new Timer();
        geVar.b.schedule(geVar.c(), j);
        return geVar;
    }

    private TimerTask c() {
        return new gf(this);
    }

    public void a() {
        synchronized (this.g) {
            if (this.b != null) {
                try {
                    try {
                        this.b.cancel();
                        this.f = System.currentTimeMillis() - this.c;
                        this.b = null;
                    } catch (Throwable th) {
                        if (this.a != null) {
                            this.a.getLogger().e("Timer", "Encountered error while pausing timer", th);
                        }
                        this.b = null;
                    }
                } catch (Throwable th2) {
                    this.b = null;
                    throw th2;
                }
            }
        }
    }

    public void b() {
        synchronized (this.g) {
            if (this.f > 0) {
                try {
                    try {
                        this.d -= this.f;
                        if (this.d < 0) {
                            this.d = 0L;
                        }
                        this.b = new Timer();
                        this.b.schedule(c(), this.d);
                        this.c = System.currentTimeMillis();
                        this.f = 0L;
                    } catch (Throwable th) {
                        if (this.a != null) {
                            this.a.getLogger().e("Timer", "Encountered error while resuming timer", th);
                        }
                        this.f = 0L;
                    }
                } catch (Throwable th2) {
                    this.f = 0L;
                    throw th2;
                }
            }
        }
    }
}
