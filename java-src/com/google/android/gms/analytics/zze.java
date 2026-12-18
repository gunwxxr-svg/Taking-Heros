package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LogPrinter;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.UserDataEvent;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public final class zze implements zzo {
    private static final Uri zzrd = null;
    private final LogPrinter zzrx = new LogPrinter(4, "GA/LogCatTransport");

    static {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/zze;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/zze;-><clinit>()V");
        safedk_zze_clinit_41331b747b74660eb185d90f85c67595();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/zze;-><clinit>()V");
    }

    @Override // com.google.android.gms.analytics.zzo
    public final Uri zzo() {
        return zzrd;
    }

    @Override // com.google.android.gms.analytics.zzo
    public final void zzb(zzg zzgVar) {
        ArrayList arrayList = new ArrayList(zzgVar.zzt());
        Collections.sort(arrayList, new zzf(this));
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String string = ((zzi) obj).toString();
            if (!TextUtils.isEmpty(string)) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(string);
            }
        }
        this.zzrx.println(sb.toString());
    }

    static void safedk_zze_clinit_41331b747b74660eb185d90f85c67595() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(UserDataEvent.a);
        builder.authority(ImagesContract.LOCAL);
        zzrd = builder.build();
    }
}
