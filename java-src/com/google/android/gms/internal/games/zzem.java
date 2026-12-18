package com.google.android.gms.internal.games;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzem {
    private static final String[] zzmt = {c.b, "outcome"};
    private final int statusCode;
    private final HashMap<String, Integer> zzmu;

    private zzem(int i, HashMap<String, Integer> map) {
        this.statusCode = i;
        this.zzmu = map;
    }

    @VisibleForTesting
    public static zzem zzbd(DataHolder dataHolder) {
        zzeo zzeoVar = new zzeo();
        zzeoVar.zzo(dataHolder.getStatusCode());
        int count = dataHolder.getCount();
        for (int i = 0; i < count; i++) {
            int windowIndex = dataHolder.getWindowIndex(i);
            zzeoVar.zzh(dataHolder.getString(c.b, i, windowIndex), dataHolder.getInteger("outcome", i, windowIndex));
        }
        return zzeoVar.zzca();
    }

    @VisibleForTesting
    public final Set<String> getRequestIds() {
        return this.zzmu.keySet();
    }

    @VisibleForTesting
    public final int getRequestOutcome(String str) {
        Preconditions.checkArgument(this.zzmu.containsKey(str), new StringBuilder(String.valueOf(str).length() + 46).append("Request ").append(str).append(" was not part of the update operation!").toString());
        return this.zzmu.get(str).intValue();
    }
}
