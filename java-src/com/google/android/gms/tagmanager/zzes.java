package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzes implements zzag {
    private boolean closed;
    private final String zzazf;
    private String zzbaf;
    private zzdh<com.google.android.gms.internal.measurement.zzo> zzbeg;
    private zzal zzbeh;
    private final ScheduledExecutorService zzbej;
    private final zzev zzbek;
    private ScheduledFuture<?> zzbel;
    private final Context zzri;

    public zzes(Context context, String str, zzal zzalVar) {
        this(context, str, zzalVar, null, null);
    }

    @VisibleForTesting
    private zzes(Context context, String str, zzal zzalVar, zzew zzewVar, zzev zzevVar) {
        this.zzbeh = zzalVar;
        this.zzri = context;
        this.zzazf = str;
        this.zzbej = new zzet(this).zzpg();
        this.zzbek = new zzeu(this);
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final synchronized void release() {
        zzpf();
        if (this.zzbel != null) {
            this.zzbel.cancel(false);
        }
        this.zzbej.shutdown();
        this.closed = true;
    }

    @Override // com.google.android.gms.tagmanager.zzag
    public final synchronized void zza(zzdh<com.google.android.gms.internal.measurement.zzo> zzdhVar) {
        zzpf();
        this.zzbeg = zzdhVar;
    }

    @Override // com.google.android.gms.tagmanager.zzag
    public final synchronized void zza(long j, String str) {
        String str2 = this.zzazf;
        zzdi.v(new StringBuilder(String.valueOf(str2).length() + 55).append("loadAfterDelay: containerId=").append(str2).append(" delay=").append(j).toString());
        zzpf();
        if (this.zzbeg == null) {
            throw new IllegalStateException("callback must be set before loadAfterDelay() is called.");
        }
        if (this.zzbel != null) {
            this.zzbel.cancel(false);
        }
        ScheduledExecutorService scheduledExecutorService = this.zzbej;
        zzer zzerVarZza = this.zzbek.zza(this.zzbeh);
        zzerVarZza.zza(this.zzbeg);
        zzerVarZza.zzdc(this.zzbaf);
        zzerVarZza.zzdu(str);
        this.zzbel = scheduledExecutorService.schedule(zzerVarZza, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.tagmanager.zzag
    public final synchronized void zzdc(String str) {
        zzpf();
        this.zzbaf = str;
    }

    private final synchronized void zzpf() {
        if (this.closed) {
            throw new IllegalStateException("called method after closed");
        }
    }
}
