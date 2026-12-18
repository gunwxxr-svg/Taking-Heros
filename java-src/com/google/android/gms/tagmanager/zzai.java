package com.google.android.gms.tagmanager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.outfit7.funnetworks.grid.GridManager;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class zzai {
    private final String zzazf;
    private final Random zzbal;
    private final Context zzri;

    public zzai(Context context, String str) {
        this(context, str, new Random());
    }

    @VisibleForTesting
    private zzai(Context context, String str, Random random) {
        this.zzri = (Context) Preconditions.checkNotNull(context);
        this.zzazf = (String) Preconditions.checkNotNull(str);
        this.zzbal = random;
    }

    public final long zznq() {
        return 43200000 + zzd(7200000L, 259200000L);
    }

    public final long zznr() {
        return 3600000 + zzd(600000L, GridManager.GRID_CHECK_INTERVAL_MILLIS);
    }

    private final long zzd(long j, long j2) {
        SharedPreferences sharedPreferencesZznu = zznu();
        long jMax = Math.max(0L, sharedPreferencesZznu.getLong("FORBIDDEN_COUNT", 0L));
        return (long) ((((long) ((jMax / ((Math.max(0L, sharedPreferencesZznu.getLong("SUCCESSFUL_COUNT", 0L)) + jMax) + 1)) * (j2 - j))) + j) * this.zzbal.nextFloat());
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zzns() {
        long jMin;
        SharedPreferences sharedPreferencesZznu = zznu();
        long j = sharedPreferencesZznu.getLong("FORBIDDEN_COUNT", 0L);
        long j2 = sharedPreferencesZznu.getLong("SUCCESSFUL_COUNT", 0L);
        SharedPreferences.Editor editorEdit = sharedPreferencesZznu.edit();
        if (j == 0) {
            jMin = 3;
        } else {
            jMin = Math.min(10L, 1 + j);
        }
        long jMax = Math.max(0L, Math.min(j2, 10 - jMin));
        editorEdit.putLong("FORBIDDEN_COUNT", jMin);
        editorEdit.putLong("SUCCESSFUL_COUNT", jMax);
        editorEdit.apply();
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zznt() {
        SharedPreferences sharedPreferencesZznu = zznu();
        long j = sharedPreferencesZznu.getLong("SUCCESSFUL_COUNT", 0L);
        long j2 = sharedPreferencesZznu.getLong("FORBIDDEN_COUNT", 0L);
        long jMin = Math.min(10L, j + 1);
        long jMax = Math.max(0L, Math.min(j2, 10 - jMin));
        SharedPreferences.Editor editorEdit = sharedPreferencesZznu.edit();
        editorEdit.putLong("SUCCESSFUL_COUNT", jMin);
        editorEdit.putLong("FORBIDDEN_COUNT", jMax);
        editorEdit.apply();
    }

    private final SharedPreferences zznu() {
        Context context = this.zzri;
        String strValueOf = String.valueOf("_gtmContainerRefreshPolicy_");
        String strValueOf2 = String.valueOf(this.zzazf);
        return context.getSharedPreferences(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), 0);
    }
}
