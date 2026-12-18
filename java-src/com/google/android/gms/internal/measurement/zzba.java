package com.google.android.gms.internal.measurement;

import android.content.ComponentName;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzba extends zzau {
    private final zzbc zzww;
    private zzcl zzwx;
    private final zzbz zzwy;
    private final zzdc zzwz;

    protected zzba(zzaw zzawVar) {
        super(zzawVar);
        this.zzwz = new zzdc(zzawVar.zzbx());
        this.zzww = new zzbc(this);
        this.zzwy = new zzbb(this, zzawVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
    }

    public final boolean isConnected() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        return this.zzwx != null;
    }

    public final boolean zzb(zzck zzckVar) {
        String strZzee;
        Preconditions.checkNotNull(zzckVar);
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        zzcl zzclVar = this.zzwx;
        if (zzclVar == null) {
            return false;
        }
        if (zzckVar.zzet()) {
            strZzee = zzbx.zzed();
        } else {
            strZzee = zzbx.zzee();
        }
        try {
            zzclVar.zza(zzckVar.zzcw(), zzckVar.zzer(), strZzee, Collections.emptyList());
            zzcy();
            return true;
        } catch (RemoteException e) {
            zzq("Failed to send hits to AnalyticsService");
            return false;
        }
    }

    public final boolean zzcx() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        zzcl zzclVar = this.zzwx;
        if (zzclVar == null) {
            return false;
        }
        try {
            zzclVar.zzbr();
            zzcy();
            return true;
        } catch (RemoteException e) {
            zzq("Failed to clear hits from AnalyticsService");
            return false;
        }
    }

    private final void zzcy() {
        this.zzwz.start();
        this.zzwy.zzh(zzcf.zzaaf.get().longValue());
    }

    public final boolean connect() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (this.zzwx != null) {
            return true;
        }
        zzcl zzclVarZzda = this.zzww.zzda();
        if (zzclVarZzda != null) {
            this.zzwx = zzclVarZzda;
            zzcy();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzcl zzclVar) {
        com.google.android.gms.analytics.zzk.zzaf();
        this.zzwx = zzclVar;
        zzcy();
        zzcc().onServiceConnected();
    }

    public final void disconnect() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        try {
            ConnectionTracker.getInstance().unbindService(getContext(), this.zzww);
        } catch (IllegalArgumentException e) {
        } catch (IllegalStateException e2) {
        }
        if (this.zzwx != null) {
            this.zzwx = null;
            zzcc().zzbu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.analytics.zzk.zzaf();
        if (this.zzwx != null) {
            this.zzwx = null;
            zza("Disconnected from device AnalyticsService", componentName);
            zzcc().zzbu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzcz() {
        com.google.android.gms.analytics.zzk.zzaf();
        if (isConnected()) {
            zzq("Inactivity, disconnecting from device AnalyticsService");
            disconnect();
        }
    }
}
