package com.google.android.gms.tagmanager;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
final class zzek extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.REGEX_GROUP.toString();
    private static final String zzbea = com.google.android.gms.internal.measurement.zzb.ARG0.toString();
    private static final String zzbeb = com.google.android.gms.internal.measurement.zzb.ARG1.toString();
    private static final String zzbec = com.google.android.gms.internal.measurement.zzb.IGNORE_CASE.toString();
    private static final String zzbed = com.google.android.gms.internal.measurement.zzb.GROUP.toString();

    public zzek() {
        super(ID, zzbea, zzbeb);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        int iIntValue;
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbea);
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbeb);
        if (zzpVar == null || zzpVar == zzgj.zzqg() || zzpVar2 == null || zzpVar2 == zzgj.zzqg()) {
            return zzgj.zzqg();
        }
        int i = 64;
        if (zzgj.zzg(map.get(zzbec)).booleanValue()) {
            i = 66;
        }
        com.google.android.gms.internal.measurement.zzp zzpVar3 = map.get(zzbed);
        if (zzpVar3 == null) {
            iIntValue = 1;
        } else {
            Long lZze = zzgj.zze(zzpVar3);
            if (lZze == zzgj.zzqb()) {
                return zzgj.zzqg();
            }
            iIntValue = lZze.intValue();
            if (iIntValue < 0) {
                return zzgj.zzqg();
            }
        }
        try {
            String strZzc = zzgj.zzc(zzpVar);
            String strGroup = null;
            Matcher matcher = Pattern.compile(zzgj.zzc(zzpVar2), i).matcher(strZzc);
            if (matcher.find() && matcher.groupCount() >= iIntValue) {
                strGroup = matcher.group(iIntValue);
            }
            return strGroup == null ? zzgj.zzqg() : zzgj.zzj(strGroup);
        } catch (PatternSyntaxException e) {
            return zzgj.zzqg();
        }
    }
}
