package com.google.android.gms.tagmanager;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzdg implements zzej {
    private long zzabe;
    private final Clock zzrz;
    private final String zzul;
    private final Object zzabf = new Object();
    private final int zzabc = 5;
    private double zzabd = Math.min(1, 5);
    private final long zzabb = TapjoyConstants.PAID_APP_TIME;
    private final long zzbdb = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    public zzdg(int i, int i2, long j, long j2, String str, Clock clock) {
        this.zzul = str;
        this.zzrz = clock;
    }

    @Override // com.google.android.gms.tagmanager.zzej
    public final boolean zzew() {
        boolean z = false;
        synchronized (this.zzabf) {
            long jCurrentTimeMillis = this.zzrz.currentTimeMillis();
            if (jCurrentTimeMillis - this.zzabe < this.zzbdb) {
                String str = this.zzul;
                zzdi.zzab(new StringBuilder(String.valueOf(str).length() + 34).append("Excessive ").append(str).append(" detected; call ignored.").toString());
            } else {
                if (this.zzabd < this.zzabc) {
                    double d = (jCurrentTimeMillis - this.zzabe) / this.zzabb;
                    if (d > 0.0d) {
                        this.zzabd = Math.min(this.zzabc, d + this.zzabd);
                    }
                }
                this.zzabe = jCurrentTimeMillis;
                if (this.zzabd >= 1.0d) {
                    this.zzabd -= 1.0d;
                    z = true;
                } else {
                    String str2 = this.zzul;
                    zzdi.zzab(new StringBuilder(String.valueOf(str2).length() + 34).append("Excessive ").append(str2).append(" detected; call ignored.").toString());
                }
            }
        }
        return z;
    }
}
