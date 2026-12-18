package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzag extends com.google.android.gms.analytics.zzi<zzag> {
    private String zzuo;
    private String zzup;
    private String zzuq;
    private String zzur;
    private boolean zzus;
    private String zzut;
    private boolean zzuu;
    private double zzuv;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("hitType", this.zzuo);
        map.put("clientId", this.zzup);
        map.put("userId", this.zzuq);
        map.put("androidAdId", this.zzur);
        map.put("AdTargetingEnabled", Boolean.valueOf(this.zzus));
        map.put("sessionControl", this.zzut);
        map.put("nonInteraction", Boolean.valueOf(this.zzuu));
        map.put("sampleRate", Double.valueOf(this.zzuv));
        return zza((Object) map);
    }

    public final String zzbc() {
        return this.zzuo;
    }

    public final void zzl(String str) {
        this.zzuo = str;
    }

    public final String zzbd() {
        return this.zzup;
    }

    public final void setClientId(String str) {
        this.zzup = str;
    }

    public final String zzbe() {
        return this.zzuq;
    }

    public final void setUserId(String str) {
        this.zzuq = str;
    }

    public final String zzbf() {
        return this.zzur;
    }

    public final void zzm(String str) {
        this.zzur = str;
    }

    public final boolean zzbg() {
        return this.zzus;
    }

    public final void zza(boolean z) {
        this.zzus = z;
    }

    public final String zzbh() {
        return this.zzut;
    }

    public final boolean zzbi() {
        return this.zzuu;
    }

    public final void zzb(boolean z) {
        this.zzuu = true;
    }

    public final double zzbj() {
        return this.zzuv;
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzag zzagVar = (zzag) zziVar;
        if (!TextUtils.isEmpty(this.zzuo)) {
            zzagVar.zzuo = this.zzuo;
        }
        if (!TextUtils.isEmpty(this.zzup)) {
            zzagVar.zzup = this.zzup;
        }
        if (!TextUtils.isEmpty(this.zzuq)) {
            zzagVar.zzuq = this.zzuq;
        }
        if (!TextUtils.isEmpty(this.zzur)) {
            zzagVar.zzur = this.zzur;
        }
        if (this.zzus) {
            zzagVar.zzus = true;
        }
        if (!TextUtils.isEmpty(this.zzut)) {
            zzagVar.zzut = this.zzut;
        }
        if (this.zzuu) {
            zzagVar.zzuu = this.zzuu;
        }
        if (this.zzuv != 0.0d) {
            double d = this.zzuv;
            Preconditions.checkArgument(d >= 0.0d && d <= 100.0d, "Sample rate must be between 0% and 100%");
            zzagVar.zzuv = d;
        }
    }
}
