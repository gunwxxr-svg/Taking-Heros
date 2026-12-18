package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzy extends com.google.android.gms.analytics.zzi<zzy> {
    private String name;
    private String zzno;
    private String zztv;
    private String zztw;
    private String zztx;
    private String zzty;
    private String zztz;
    private String zzua;
    private String zzub;
    private String zzuc;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("name", this.name);
        map.put("source", this.zztv);
        map.put("medium", this.zztw);
        map.put("keyword", this.zztx);
        map.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.zzty);
        map.put("id", this.zzno);
        map.put("adNetworkId", this.zztz);
        map.put("gclid", this.zzua);
        map.put("dclid", this.zzub);
        map.put("aclid", this.zzuc);
        return zza((Object) map);
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getSource() {
        return this.zztv;
    }

    public final void zzc(String str) {
        this.zztv = str;
    }

    public final String zzan() {
        return this.zztw;
    }

    public final void zzd(String str) {
        this.zztw = str;
    }

    public final String zzao() {
        return this.zztx;
    }

    public final void zze(String str) {
        this.zztx = str;
    }

    public final String zzap() {
        return this.zzty;
    }

    public final void zzf(String str) {
        this.zzty = str;
    }

    public final String getId() {
        return this.zzno;
    }

    public final void zzg(String str) {
        this.zzno = str;
    }

    public final String zzaq() {
        return this.zztz;
    }

    public final void zzh(String str) {
        this.zztz = str;
    }

    public final String zzar() {
        return this.zzua;
    }

    public final void zzi(String str) {
        this.zzua = str;
    }

    public final String zzas() {
        return this.zzub;
    }

    public final void zzj(String str) {
        this.zzub = str;
    }

    public final String zzat() {
        return this.zzuc;
    }

    public final void zzk(String str) {
        this.zzuc = str;
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzy zzyVar = (zzy) zziVar;
        if (!TextUtils.isEmpty(this.name)) {
            zzyVar.name = this.name;
        }
        if (!TextUtils.isEmpty(this.zztv)) {
            zzyVar.zztv = this.zztv;
        }
        if (!TextUtils.isEmpty(this.zztw)) {
            zzyVar.zztw = this.zztw;
        }
        if (!TextUtils.isEmpty(this.zztx)) {
            zzyVar.zztx = this.zztx;
        }
        if (!TextUtils.isEmpty(this.zzty)) {
            zzyVar.zzty = this.zzty;
        }
        if (!TextUtils.isEmpty(this.zzno)) {
            zzyVar.zzno = this.zzno;
        }
        if (!TextUtils.isEmpty(this.zztz)) {
            zzyVar.zztz = this.zztz;
        }
        if (!TextUtils.isEmpty(this.zzua)) {
            zzyVar.zzua = this.zzua;
        }
        if (!TextUtils.isEmpty(this.zzub)) {
            zzyVar.zzub = this.zzub;
        }
        if (!TextUtils.isEmpty(this.zzuc)) {
            zzyVar.zzuc = this.zzuc;
        }
    }
}
