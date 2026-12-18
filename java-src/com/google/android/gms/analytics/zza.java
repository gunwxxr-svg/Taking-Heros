package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.internal.measurement.zzak;
import com.google.android.gms.internal.measurement.zzaw;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public class zza extends zzj<zza> {
    private final zzaw zzqx;
    private boolean zzqy;

    @VisibleForTesting
    public zza(zzaw zzawVar) {
        super(zzawVar.zzca(), zzawVar.zzbx());
        this.zzqx = zzawVar;
    }

    @VisibleForTesting
    final zzaw zzl() {
        return this.zzqx;
    }

    @Override // com.google.android.gms.analytics.zzj
    public final zzg zzm() {
        zzg zzgVarZzs = this.zzsk.zzs();
        zzgVarZzs.zza(this.zzqx.zzci().zzdf());
        zzgVarZzs.zza(this.zzqx.zzcj().zzek());
        zzd(zzgVarZzs);
        return zzgVarZzs;
    }

    @Override // com.google.android.gms.analytics.zzj
    protected final void zza(zzg zzgVar) {
        zzag zzagVar = (zzag) zzgVar.zzb(zzag.class);
        if (TextUtils.isEmpty(zzagVar.zzbd())) {
            zzagVar.setClientId(this.zzqx.zzcr().zzdr());
        }
        if (this.zzqy && TextUtils.isEmpty(zzagVar.zzbf())) {
            zzak zzakVarZzcq = this.zzqx.zzcq();
            zzagVar.zzm(zzakVarZzcq.zzbn());
            zzagVar.zza(zzakVarZzcq.zzbg());
        }
    }

    public final void enableAdvertisingIdCollection(boolean z) {
        this.zzqy = z;
    }

    public final void zza(String str) {
        Preconditions.checkNotEmpty(str);
        Uri uriZzb = zzb.zzb(str);
        ListIterator<zzo> listIterator = this.zzsk.zzu().listIterator();
        while (listIterator.hasNext()) {
            if (uriZzb.equals(listIterator.next().zzo())) {
                listIterator.remove();
            }
        }
        this.zzsk.zzu().add(new zzb(this.zzqx, str));
    }
}
