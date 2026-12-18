package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzak;
import com.google.android.gms.internal.measurement.zzav;
import com.google.android.gms.internal.measurement.zzaz;
import com.google.android.gms.internal.measurement.zzck;
import com.google.android.gms.internal.measurement.zzdg;
import com.google.android.gms.internal.measurement.zzx;
import com.hyprmx.android.sdk.ApiHelperImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzp implements Runnable {
    private final /* synthetic */ Map zzte;
    private final /* synthetic */ boolean zztf;
    private final /* synthetic */ String zztg;
    private final /* synthetic */ long zzth;
    private final /* synthetic */ boolean zzti;
    private final /* synthetic */ boolean zztj;
    private final /* synthetic */ String zztk;
    private final /* synthetic */ Tracker zztl;

    zzp(Tracker tracker, Map map, boolean z, String str, long j, boolean z2, boolean z3, String str2) {
        this.zztl = tracker;
        this.zzte = map;
        this.zztf = z;
        this.zztg = str;
        this.zzth = j;
        this.zzti = z2;
        this.zztj = z3;
        this.zztk = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zztl.zztb.zzah()) {
            this.zzte.put("sc", "start");
        }
        Map map = this.zzte;
        GoogleAnalytics googleAnalyticsZzcb = this.zztl.zzcb();
        Preconditions.checkNotMainThread("getClientId can not be called from the main thread");
        zzdg.zzc(map, "cid", googleAnalyticsZzcb.zzl().zzcr().zzdr());
        String str = (String) this.zzte.get("sf");
        if (str != null) {
            double dZza = zzdg.zza(str, 100.0d);
            if (zzdg.zza(dZza, (String) this.zzte.get("cid"))) {
                this.zztl.zzb("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(dZza));
                return;
            }
        }
        zzak zzakVarZzch = this.zztl.zzch();
        if (this.zztf) {
            zzdg.zzb((Map<String, String>) this.zzte, "ate", zzakVarZzch.zzbg());
            zzdg.zzb((Map<String, String>) this.zzte, "adid", zzakVarZzch.zzbn());
        } else {
            this.zzte.remove("ate");
            this.zzte.remove("adid");
        }
        zzx zzxVarZzdf = this.zztl.zzci().zzdf();
        zzdg.zzb((Map<String, String>) this.zzte, "an", zzxVarZzdf.zzaj());
        zzdg.zzb((Map<String, String>) this.zzte, "av", zzxVarZzdf.zzak());
        zzdg.zzb((Map<String, String>) this.zzte, "aid", zzxVarZzdf.zzal());
        zzdg.zzb((Map<String, String>) this.zzte, "aiid", zzxVarZzdf.zzam());
        this.zzte.put("v", "1");
        this.zzte.put("_v", zzav.zzwa);
        zzdg.zzb((Map<String, String>) this.zzte, "ul", this.zztl.zzcj().zzek().getLanguage());
        zzdg.zzb((Map<String, String>) this.zzte, "sr", this.zztl.zzcj().zzel());
        if (!(this.zztg.equals("transaction") || this.zztg.equals("item")) && !this.zztl.zzta.zzew()) {
            this.zztl.zzby().zza(this.zzte, "Too many hits sent too quickly, rate limiting invoked");
            return;
        }
        long jZzaf = zzdg.zzaf((String) this.zzte.get("ht"));
        if (jZzaf == 0) {
            jZzaf = this.zzth;
        }
        if (this.zzti) {
            this.zztl.zzby().zzc("Dry run enabled. Would have sent hit", new zzck(this.zztl, this.zzte, jZzaf, this.zztj));
            return;
        }
        String str2 = (String) this.zzte.get("cid");
        HashMap map2 = new HashMap();
        zzdg.zza(map2, ApiHelperImpl.PARAM_UID, (Map<String, String>) this.zzte);
        zzdg.zza(map2, "an", (Map<String, String>) this.zzte);
        zzdg.zza(map2, "aid", (Map<String, String>) this.zzte);
        zzdg.zza(map2, "av", (Map<String, String>) this.zzte);
        zzdg.zza(map2, "aiid", (Map<String, String>) this.zzte);
        this.zzte.put("_s", String.valueOf(this.zztl.zzcc().zza(new zzaz(0L, str2, this.zztk, TextUtils.isEmpty((CharSequence) this.zzte.get("adid")) ? false : true, 0L, map2))));
        this.zztl.zzcc().zza(new zzck(this.zztl, this.zzte, jZzaf, this.zztj));
    }
}
