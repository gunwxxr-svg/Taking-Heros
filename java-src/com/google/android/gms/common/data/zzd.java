package com.google.android.gms.common.data;

/* JADX INFO: loaded from: classes2.dex */
final class zzd implements TextFilterable.StringFilter {
    zzd() {
    }

    @Override // com.google.android.gms.common.data.TextFilterable.StringFilter
    public final boolean matches(String str, String str2) {
        return str.startsWith(str2);
    }
}
