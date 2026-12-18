package com.google.android.gms.analytics;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzl implements Runnable {
    private final /* synthetic */ zzg zzss;
    private final /* synthetic */ zzk zzst;

    zzl(zzk zzkVar, zzg zzgVar) {
        this.zzst = zzkVar;
        this.zzss = zzgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzss.zzz().zza(this.zzss);
        Iterator it = this.zzst.zzsn.iterator();
        while (it.hasNext()) {
            ((zzn) it.next()).zza(this.zzss);
        }
        zzk zzkVar = this.zzst;
        zzk.zzb(this.zzss);
    }
}
