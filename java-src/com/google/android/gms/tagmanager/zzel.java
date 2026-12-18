package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
final class zzel extends zzfz {
    private static final String ID = com.google.android.gms.internal.measurement.zza.REGEX.toString();
    private static final String zzbec = com.google.android.gms.internal.measurement.zzb.IGNORE_CASE.toString();

    public zzel() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzfz
    protected final boolean zza(String str, String str2, Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        int i;
        if (!zzgj.zzg(map.get(zzbec)).booleanValue()) {
            i = 64;
        } else {
            i = 66;
        }
        try {
            return Pattern.compile(str2, i).matcher(str).find();
        } catch (PatternSyntaxException e) {
            return false;
        }
    }
}
