package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.GoogleApiAvailabilityLight;

/* JADX INFO: loaded from: classes4.dex */
public final class zzav {
    public static final String VERSION = String.valueOf(GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE / 1000).replaceAll("(\\d+)(\\d)(\\d\\d)", "$1.$2.$3");
    public static final String zzwa;

    static {
        String strValueOf = String.valueOf(VERSION);
        zzwa = strValueOf.length() != 0 ? "ma".concat(strValueOf) : new String("ma");
    }
}
