package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzx extends com.google.android.gms.analytics.zzi<zzx> {
    private String zztr;
    private String zzts;
    private String zztt;
    private String zztu;

    @Override // com.google.android.gms.analytics.zzi
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzx zzxVar) {
        if (!TextUtils.isEmpty(this.zztr)) {
            zzxVar.zztr = this.zztr;
        }
        if (!TextUtils.isEmpty(this.zzts)) {
            zzxVar.zzts = this.zzts;
        }
        if (!TextUtils.isEmpty(this.zztt)) {
            zzxVar.zztt = this.zztt;
        }
        if (TextUtils.isEmpty(this.zztu)) {
            return;
        }
        zzxVar.zztu = this.zztu;
    }

    public final String toString() {
        HashMap map = new HashMap();
        map.put("appName", this.zztr);
        map.put("appVersion", this.zzts);
        map.put("appId", this.zztt);
        map.put("appInstallerId", this.zztu);
        return zza((Object) map);
    }

    public final String zzaj() {
        return this.zztr;
    }

    public final void setAppName(String str) {
        this.zztr = str;
    }

    public final String zzak() {
        return this.zzts;
    }

    public final void setAppVersion(String str) {
        this.zzts = str;
    }

    public final String zzal() {
        return this.zztt;
    }

    public final void setAppId(String str) {
        this.zztt = str;
    }

    public final String zzam() {
        return this.zztu;
    }

    public final void setAppInstallerId(String str) {
        this.zztu = str;
    }
}
