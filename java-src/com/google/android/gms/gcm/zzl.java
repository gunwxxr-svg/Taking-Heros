package com.google.android.gms.gcm;

import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl {
    public static final zzl zzao = null;
    private static final zzl zzap = null;
    private final int zzaq;
    private final int zzar = 30;
    private final int zzas = 3600;

    static {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/zzl;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/zzl;-><clinit>()V");
        safedk_zzl_clinit_3e690b0cddc14374ec0df2267998b08f();
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/zzl;-><clinit>()V");
    }

    private zzl(int i, int i2, int i3) {
        this.zzaq = i;
    }

    static void safedk_zzl_clinit_3e690b0cddc14374ec0df2267998b08f() {
        zzao = new zzl(0, 30, 3600);
        zzap = new zzl(1, 30, 3600);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzl)) {
            return false;
        }
        zzl zzlVar = (zzl) obj;
        return zzlVar.zzaq == this.zzaq && zzlVar.zzar == this.zzar && zzlVar.zzas == this.zzas;
    }

    public final int hashCode() {
        return (((((this.zzaq + 1) ^ 1000003) * 1000003) ^ this.zzar) * 1000003) ^ this.zzas;
    }

    public final String toString() {
        int i = this.zzaq;
        int i2 = this.zzar;
        return new StringBuilder(74).append("policy=").append(i).append(" initial_backoff=").append(i2).append(" maximum_backoff=").append(this.zzas).toString();
    }

    public final Bundle zzf(Bundle bundle) {
        bundle.putInt("retry_policy", this.zzaq);
        bundle.putInt("initial_backoff_seconds", this.zzar);
        bundle.putInt("maximum_backoff_seconds", this.zzas);
        return bundle;
    }

    public final int zzh() {
        return this.zzaq;
    }

    public final int zzi() {
        return this.zzar;
    }

    public final int zzj() {
        return this.zzas;
    }
}
