package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes2.dex */
final class zzca implements Runnable {
    private final /* synthetic */ zzby zzbcg;
    private final /* synthetic */ long zzbch;
    private final /* synthetic */ String zzbci;
    private final /* synthetic */ zzbz zzbcj;

    zzca(zzbz zzbzVar, zzby zzbyVar, long j, String str) {
        this.zzbcj = zzbzVar;
        this.zzbcg = zzbyVar;
        this.zzbch = j;
        this.zzbci = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzbcj.zzbcf == null) {
            zzfn zzfnVarZzpu = zzfn.zzpu();
            zzfnVarZzpu.zza(this.zzbcj.zzri, this.zzbcg);
            this.zzbcj.zzbcf = zzfnVarZzpu.zzpv();
        }
        this.zzbcj.zzbcf.zzb(this.zzbch, this.zzbci);
    }
}
