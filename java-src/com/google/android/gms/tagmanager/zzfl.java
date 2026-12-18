package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes.dex */
final class zzfl implements zzej {
    private final long zzabb;
    private final int zzabc;
    private double zzabd;
    private final Object zzabf;
    private long zzbfm;
    private final Clock zzrz;

    private zzfl(int i, long j) {
        this.zzabf = new Object();
        this.zzabc = 60;
        this.zzabd = this.zzabc;
        this.zzabb = 2000L;
        this.zzrz = DefaultClock.getInstance();
    }

    public zzfl() {
        this(60, 2000L);
    }

    @Override // com.google.android.gms.tagmanager.zzej
    public final boolean zzew() {
        boolean z;
        synchronized (this.zzabf) {
            long jCurrentTimeMillis = this.zzrz.currentTimeMillis();
            if (this.zzabd < this.zzabc) {
                double d = (jCurrentTimeMillis - this.zzbfm) / this.zzabb;
                if (d > 0.0d) {
                    this.zzabd = Math.min(this.zzabc, d + this.zzabd);
                }
            }
            this.zzbfm = jCurrentTimeMillis;
            if (this.zzabd >= 1.0d) {
                this.zzabd -= 1.0d;
                z = true;
            } else {
                zzdi.zzab("No more tokens available.");
                z = false;
            }
        }
        return z;
    }
}
