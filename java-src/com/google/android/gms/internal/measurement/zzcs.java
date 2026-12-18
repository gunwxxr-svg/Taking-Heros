package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzcs {
    private int zzabo;
    private ByteArrayOutputStream zzabp = new ByteArrayOutputStream();
    private final /* synthetic */ zzcr zzabq;

    public zzcs(zzcr zzcrVar) {
        this.zzabq = zzcrVar;
    }

    public final boolean zze(zzck zzckVar) {
        Preconditions.checkNotNull(zzckVar);
        if (this.zzabo + 1 > zzbx.zzec()) {
            return false;
        }
        String strZza = this.zzabq.zza(zzckVar, false);
        if (strZza == null) {
            this.zzabq.zzby().zza(zzckVar, "Error formatting hit");
            return true;
        }
        byte[] bytes = strZza.getBytes();
        int length = bytes.length;
        if (length > zzbx.zzdy()) {
            this.zzabq.zzby().zza(zzckVar, "Hit size exceeds the maximum size limit");
            return true;
        }
        if (this.zzabp.size() > 0) {
            length++;
        }
        if (this.zzabp.size() + length > zzcf.zzzv.get().intValue()) {
            return false;
        }
        try {
            if (this.zzabp.size() > 0) {
                this.zzabp.write(zzcr.zzabn);
            }
            this.zzabp.write(bytes);
            this.zzabo++;
            return true;
        } catch (IOException e) {
            this.zzabq.zze("Failed to write payload when batching hits", e);
            return true;
        }
    }

    public final int zzfe() {
        return this.zzabo;
    }

    public final byte[] getPayload() {
        return this.zzabp.toByteArray();
    }
}
