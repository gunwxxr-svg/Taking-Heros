package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.plus.PlusShare;
import com.my.target.be;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaj extends com.google.android.gms.analytics.zzi<zzaj> {
    public String mCategory;
    public String zzvg;
    public long zzvh;
    public String zzvi;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("variableName", this.zzvg);
        map.put("timeInMillis", Long.valueOf(this.zzvh));
        map.put(be.a.CATEGORY, this.mCategory);
        map.put(PlusShare.KEY_CALL_TO_ACTION_LABEL, this.zzvi);
        return zza((Object) map);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzaj zzajVar = (zzaj) zziVar;
        if (!TextUtils.isEmpty(this.zzvg)) {
            zzajVar.zzvg = this.zzvg;
        }
        if (this.zzvh != 0) {
            zzajVar.zzvh = this.zzvh;
        }
        if (!TextUtils.isEmpty(this.mCategory)) {
            zzajVar.mCategory = this.mCategory;
        }
        if (!TextUtils.isEmpty(this.zzvi)) {
            zzajVar.zzvi = this.zzvi;
        }
    }
}
