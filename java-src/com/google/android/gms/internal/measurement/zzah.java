package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import android.util.Log;
import com.appnext.core.Ad;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzah extends com.google.android.gms.analytics.zzi<zzah> {
    private String zzuw;
    private int zzux;
    private int zzuy;
    private String zzuz;
    private String zzva;
    private boolean zzvb;
    private boolean zzvc;

    public zzah() {
        this(false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private zzah(boolean z) {
        UUID uuidRandomUUID = UUID.randomUUID();
        int leastSignificantBits = (int) (uuidRandomUUID.getLeastSignificantBits() & 2147483647L);
        if (leastSignificantBits == 0 && (leastSignificantBits = (int) (uuidRandomUUID.getMostSignificantBits() & 2147483647L)) == 0) {
            Log.e("GAv4", "UUID.randomUUID() returned 0.");
            leastSignificantBits = Integer.MAX_VALUE;
        }
        this(false, leastSignificantBits);
    }

    @VisibleForTesting
    private zzah(boolean z, int i) {
        Preconditions.checkNotZero(i);
        this.zzux = i;
        this.zzvc = false;
    }

    public final String zzbk() {
        return this.zzuw;
    }

    public final int zzbl() {
        return this.zzux;
    }

    public final String zzbm() {
        return this.zzva;
    }

    public final String toString() {
        HashMap map = new HashMap();
        map.put("screenName", this.zzuw);
        map.put("interstitial", Boolean.valueOf(this.zzvb));
        map.put(Ad.ORIENTATION_AUTO, Boolean.valueOf(this.zzvc));
        map.put("screenId", Integer.valueOf(this.zzux));
        map.put("referrerScreenId", Integer.valueOf(this.zzuy));
        map.put("referrerScreenName", this.zzuz);
        map.put("referrerUri", this.zzva);
        return zza((Object) map);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzah zzahVar = (zzah) zziVar;
        if (!TextUtils.isEmpty(this.zzuw)) {
            zzahVar.zzuw = this.zzuw;
        }
        if (this.zzux != 0) {
            zzahVar.zzux = this.zzux;
        }
        if (this.zzuy != 0) {
            zzahVar.zzuy = this.zzuy;
        }
        if (!TextUtils.isEmpty(this.zzuz)) {
            zzahVar.zzuz = this.zzuz;
        }
        if (!TextUtils.isEmpty(this.zzva)) {
            String str = this.zzva;
            if (TextUtils.isEmpty(str)) {
                zzahVar.zzva = null;
            } else {
                zzahVar.zzva = str;
            }
        }
        if (this.zzvb) {
            zzahVar.zzvb = this.zzvb;
        }
        if (this.zzvc) {
            zzahVar.zzvc = this.zzvc;
        }
    }
}
