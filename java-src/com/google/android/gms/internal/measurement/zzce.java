package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class zzce {
    public static int version() {
        try {
            return Integer.parseInt(Build.VERSION.SDK);
        } catch (NumberFormatException e) {
            zzco.zzf("Invalid version number", Build.VERSION.SDK);
            return 0;
        }
    }
}
