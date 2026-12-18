package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.HashMap;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzac extends com.google.android.gms.analytics.zzi<zzac> {
    private String zzuf;
    public int zzug;
    public int zzuh;
    public int zzui;
    public int zzuj;
    public int zzuk;

    public final String toString() {
        HashMap map = new HashMap();
        map.put(SchemaSymbols.ATTVAL_LANGUAGE, this.zzuf);
        map.put("screenColors", Integer.valueOf(this.zzug));
        map.put(BrandSafetyEvent.o, Integer.valueOf(this.zzuh));
        map.put(BrandSafetyEvent.p, Integer.valueOf(this.zzui));
        map.put("viewportWidth", Integer.valueOf(this.zzuj));
        map.put("viewportHeight", Integer.valueOf(this.zzuk));
        return zza((Object) map);
    }

    public final String getLanguage() {
        return this.zzuf;
    }

    public final void setLanguage(String str) {
        this.zzuf = str;
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzac zzacVar = (zzac) zziVar;
        if (this.zzug != 0) {
            zzacVar.zzug = this.zzug;
        }
        if (this.zzuh != 0) {
            zzacVar.zzuh = this.zzuh;
        }
        if (this.zzui != 0) {
            zzacVar.zzui = this.zzui;
        }
        if (this.zzuj != 0) {
            zzacVar.zzuj = this.zzuj;
        }
        if (this.zzuk != 0) {
            zzacVar.zzuk = this.zzuk;
        }
        if (!TextUtils.isEmpty(this.zzuf)) {
            zzacVar.zzuf = this.zzuf;
        }
    }
}
