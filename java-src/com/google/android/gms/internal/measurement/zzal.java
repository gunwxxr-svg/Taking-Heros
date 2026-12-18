package com.google.android.gms.internal.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzal extends zzau {
    private final zzbi zzvq;

    public zzal(zzaw zzawVar, zzay zzayVar) {
        super(zzawVar);
        Preconditions.checkNotNull(zzayVar);
        this.zzvq = new zzbi(zzawVar, zzayVar);
    }

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        this.zzvq.zzq();
    }

    public final void start() {
        this.zzvq.start();
    }

    public final void setLocalDispatchPeriod(int i) {
        zzcl();
        zzb("setLocalDispatchPeriod (sec)", Integer.valueOf(i));
        zzca().zza(new zzam(this, i));
    }

    public final long zza(zzaz zzazVar) {
        zzcl();
        Preconditions.checkNotNull(zzazVar);
        com.google.android.gms.analytics.zzk.zzaf();
        long jZza = this.zzvq.zza(zzazVar, true);
        if (jZza == 0) {
            this.zzvq.zzb(zzazVar);
        }
        return jZza;
    }

    public final void zza(zzck zzckVar) {
        Preconditions.checkNotNull(zzckVar);
        zzcl();
        zzb("Hit delivery requested", zzckVar);
        zzca().zza(new zzap(this, zzckVar));
    }

    public final void zzbr() {
        zzcl();
        zzca().zza(new zzaq(this));
    }

    public final void zza(zzcd zzcdVar) {
        zzcl();
        zzca().zza(new zzar(this, zzcdVar));
    }

    public final void zzbs() {
        zzcl();
        Context context = getContext();
        if (zzcw.zza(context) && zzcx.zze(context)) {
            Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
            intent.setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"));
            safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent);
            return;
        }
        zza((zzcd) null);
    }

    public final boolean zzbt() {
        zzcl();
        try {
            zzca().zza(new zzas(this)).get(4L, TimeUnit.SECONDS);
            return true;
        } catch (InterruptedException e) {
            zzd("syncDispatchLocalHits interrupted", e);
            return false;
        } catch (ExecutionException e2) {
            zze("syncDispatchLocalHits failed", e2);
            return false;
        } catch (TimeoutException e3) {
            zzd("syncDispatchLocalHits timed out", e3);
            return false;
        }
    }

    public final void zzbu() {
        zzcl();
        com.google.android.gms.analytics.zzk.zzaf();
        zzbi zzbiVar = this.zzvq;
        com.google.android.gms.analytics.zzk.zzaf();
        zzbiVar.zzcl();
        zzbiVar.zzq("Service disconnected");
    }

    final void onServiceConnected() {
        com.google.android.gms.analytics.zzk.zzaf();
        this.zzvq.onServiceConnected();
    }

    final void zzbv() {
        com.google.android.gms.analytics.zzk.zzaf();
        this.zzvq.zzbv();
    }

    public final void zza(String str, Runnable runnable) {
        Preconditions.checkNotEmpty(str, "campaign param can't be empty");
        zzca().zza(new zzao(this, str, runnable));
    }
}
