package com.google.android.gms.analytics;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class zzf implements Comparator<zzi> {
    zzf(zze zzeVar) {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzi zziVar, zzi zziVar2) {
        return zziVar.getClass().getCanonicalName().compareTo(zziVar2.getClass().getCanonicalName());
    }
}
