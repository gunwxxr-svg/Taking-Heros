package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzck {
    private final List<zzbr> zzaav;
    private final long zzaaw;
    private final long zzaax;
    private final int zzaay;
    private final boolean zzaaz;
    private final String zzaba;
    private final Map<String, String> zzsy;

    public zzck(zzat zzatVar, Map<String, String> map, long j, boolean z) {
        this(zzatVar, map, j, z, 0L, 0, null);
    }

    public zzck(zzat zzatVar, Map<String, String> map, long j, boolean z, long j2, int i) {
        this(zzatVar, map, j, z, j2, i, null);
    }

    public zzck(zzat zzatVar, Map<String, String> map, long j, boolean z, long j2, int i, List<zzbr> list) {
        String value;
        String strZza;
        String strZza2;
        Preconditions.checkNotNull(zzatVar);
        Preconditions.checkNotNull(map);
        this.zzaax = j;
        this.zzaaz = z;
        this.zzaaw = j2;
        this.zzaay = i;
        this.zzaav = list != null ? list : Collections.emptyList();
        if (list == null) {
            value = null;
            break;
        }
        Iterator<zzbr> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            zzbr next = it.next();
            if ("appendVersion".equals(next.getId())) {
                value = next.getValue();
                break;
            }
        }
        this.zzaba = TextUtils.isEmpty(value) ? null : value;
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (zzc(entry.getKey()) && (strZza2 = zza(zzatVar, entry.getKey())) != null) {
                map2.put(strZza2, zzb(zzatVar, entry.getValue()));
            }
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            if (!zzc(entry2.getKey()) && (strZza = zza(zzatVar, entry2.getKey())) != null) {
                map2.put(strZza, zzb(zzatVar, entry2.getValue()));
            }
        }
        if (!TextUtils.isEmpty(this.zzaba)) {
            zzdg.zzb(map2, "_v", this.zzaba);
            if (this.zzaba.equals("ma4.0.0") || this.zzaba.equals("ma4.0.1")) {
                map2.remove("adid");
            }
        }
        this.zzsy = Collections.unmodifiableMap(map2);
    }

    private static boolean zzc(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj.toString().startsWith(Constants.RequestParameters.AMPERSAND);
    }

    private static String zza(zzat zzatVar, Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.startsWith(Constants.RequestParameters.AMPERSAND)) {
            string = string.substring(1);
        }
        int length = string.length();
        if (length > 256) {
            string = string.substring(0, 256);
            zzatVar.zzc("Hit param name is too long and will be trimmed", Integer.valueOf(length), string);
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    private static String zzb(zzat zzatVar, Object obj) {
        String string;
        if (obj == null) {
            string = "";
        } else {
            string = obj.toString();
        }
        int length = string.length();
        if (length > 8192) {
            String strSubstring = string.substring(0, 8192);
            zzatVar.zzc("Hit param value is too long and will be trimmed", Integer.valueOf(length), strSubstring);
            return strSubstring;
        }
        return string;
    }

    public final int zzep() {
        return this.zzaay;
    }

    public final Map<String, String> zzcw() {
        return this.zzsy;
    }

    public final long zzeq() {
        return this.zzaaw;
    }

    public final long zzer() {
        return this.zzaax;
    }

    public final List<zzbr> zzes() {
        return this.zzaav;
    }

    public final boolean zzet() {
        return this.zzaaz;
    }

    public final long zzeu() {
        return zzdg.zzaf(zzd("_s", "0"));
    }

    public final String zzev() {
        return zzd("_m", "");
    }

    private final String zzd(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkArgument(!str.startsWith(Constants.RequestParameters.AMPERSAND), "Short param name required");
        String str3 = this.zzsy.get(str);
        return str3 != null ? str3 : str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ht=").append(this.zzaax);
        if (this.zzaaw != 0) {
            sb.append(", dbId=").append(this.zzaaw);
        }
        if (this.zzaay != 0) {
            sb.append(", appUID=").append(this.zzaay);
        }
        ArrayList arrayList = new ArrayList(this.zzsy.keySet());
        Collections.sort(arrayList);
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            sb.append(", ");
            sb.append(str);
            sb.append(Constants.RequestParameters.EQUAL);
            sb.append(this.zzsy.get(str));
        }
        return sb.toString();
    }
}
