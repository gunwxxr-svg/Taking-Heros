package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf extends com.google.android.gms.analytics.zzi<zzaf> {
    public String zzum;
    public boolean zzun;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("description", this.zzum);
        map.put("fatal", Boolean.valueOf(this.zzun));
        return zza((Object) map);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzaf zzafVar = (zzaf) zziVar;
        if (!TextUtils.isEmpty(this.zzum)) {
            zzafVar.zzum = this.zzum;
        }
        if (this.zzun) {
            zzafVar.zzun = this.zzun;
        }
    }
}
