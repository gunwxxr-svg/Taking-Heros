package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.sdk.constants.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzab extends com.google.android.gms.analytics.zzi<zzab> {
    private final Map<String, Object> zzsy = new HashMap();

    public final String toString() {
        return zza((Object) this.zzsy);
    }

    public final void set(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        if (str != null && str.startsWith(Constants.RequestParameters.AMPERSAND)) {
            str = str.substring(1);
        }
        Preconditions.checkNotEmpty(str, "Name can not be empty or \"&\"");
        this.zzsy.put(str, str2);
    }

    public final Map<String, Object> zzaw() {
        return Collections.unmodifiableMap(this.zzsy);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzab zzabVar = (zzab) zziVar;
        Preconditions.checkNotNull(zzabVar);
        zzabVar.zzsy.putAll(this.zzsy);
    }
}
