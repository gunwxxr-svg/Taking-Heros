package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.plus.PlusShare;
import com.my.target.be;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzae extends com.google.android.gms.analytics.zzi<zzae> {
    private String category;
    private String label;
    private long value;
    private String zzul;

    public final String toString() {
        HashMap map = new HashMap();
        map.put(be.a.CATEGORY, this.category);
        map.put("action", this.zzul);
        map.put(PlusShare.KEY_CALL_TO_ACTION_LABEL, this.label);
        map.put("value", Long.valueOf(this.value));
        return zza((Object) map);
    }

    public final String zzbb() {
        return this.category;
    }

    public final String getAction() {
        return this.zzul;
    }

    public final String getLabel() {
        return this.label;
    }

    public final long getValue() {
        return this.value;
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzae zzaeVar = (zzae) zziVar;
        if (!TextUtils.isEmpty(this.category)) {
            zzaeVar.category = this.category;
        }
        if (!TextUtils.isEmpty(this.zzul)) {
            zzaeVar.zzul = this.zzul;
        }
        if (!TextUtils.isEmpty(this.label)) {
            zzaeVar.label = this.label;
        }
        if (this.value != 0) {
            zzaeVar.value = this.value;
        }
    }
}
