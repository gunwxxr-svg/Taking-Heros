package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzai extends com.google.android.gms.analytics.zzi<zzai> {
    public String zzvd;
    public String zzve;
    public String zzvf;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("network", this.zzvd);
        map.put("action", this.zzve);
        map.put("target", this.zzvf);
        return zza((Object) map);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzai zzaiVar = (zzai) zziVar;
        if (!TextUtils.isEmpty(this.zzvd)) {
            zzaiVar.zzvd = this.zzvd;
        }
        if (!TextUtils.isEmpty(this.zzve)) {
            zzaiVar.zzve = this.zzve;
        }
        if (!TextUtils.isEmpty(this.zzvf)) {
            zzaiVar.zzvf = this.zzvf;
        }
    }
}
