package com.google.android.gms.common.data;

import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
final class zze implements TextFilterable.StringFilter {
    zze() {
    }

    @Override // com.google.android.gms.common.data.TextFilterable.StringFilter
    public final boolean matches(String str, String str2) {
        if (!str.startsWith(str2)) {
            String strValueOf = String.valueOf(str2);
            if (!str.contains(strValueOf.length() != 0 ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.concat(strValueOf) : new String(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR))) {
                return false;
            }
        }
        return true;
    }
}
