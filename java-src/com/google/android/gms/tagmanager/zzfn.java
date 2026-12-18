package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.IntentFilter;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
final class zzfn extends zzfm {
    private static final Object zzbfn = new Object();
    private static zzfn zzbfy;
    private Context zzbfo;
    private zzcb zzbfp;
    private volatile zzby zzbfq;
    private zzfq zzbfv;
    private zzdn zzbfw;
    private int zzbfr = 1800000;
    private boolean zzbfs = true;
    private boolean zzbft = false;
    private boolean connected = true;
    private boolean zzbfu = true;
    private zzcc zzbdh = new zzfo(this);
    private boolean zzbfx = false;

    public static zzfn zzpu() {
        if (zzbfy == null) {
            zzbfy = new zzfn();
        }
        return zzbfy;
    }

    private zzfn() {
    }

    final synchronized void zza(Context context, zzby zzbyVar) {
        if (this.zzbfo == null) {
            this.zzbfo = context.getApplicationContext();
            if (this.zzbfq == null) {
                this.zzbfq = zzbyVar;
            }
        }
    }

    final synchronized zzcb zzpv() {
        if (this.zzbfp == null) {
            if (this.zzbfo == null) {
                throw new IllegalStateException("Cant get a store unless we have a context");
            }
            this.zzbfp = new zzeb(this.zzbdh, this.zzbfo);
        }
        if (this.zzbfv == null) {
            this.zzbfv = new zzfr(this, null);
            if (this.zzbfr > 0) {
                this.zzbfv.zzh(this.zzbfr);
            }
        }
        this.zzbft = true;
        if (this.zzbfs) {
            dispatch();
            this.zzbfs = false;
        }
        if (this.zzbfw == null && this.zzbfu) {
            this.zzbfw = new zzdn(this);
            zzdn zzdnVar = this.zzbfw;
            Context context = this.zzbfo;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(zzdnVar, intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("com.google.analytics.RADIO_POWERED");
            intentFilter2.addCategory(context.getPackageName());
            context.registerReceiver(zzdnVar, intentFilter2);
        }
        return this.zzbfp;
    }

    @Override // com.google.android.gms.tagmanager.zzfm
    public final synchronized void dispatch() {
        if (!this.zzbft) {
            zzdi.v("Dispatch call queued. Dispatch will run once initialization is complete.");
            this.zzbfs = true;
        } else {
            this.zzbfq.zzh(new zzfp(this));
        }
    }

    @VisibleForTesting
    final synchronized void zza(boolean z, boolean z2) {
        boolean zIsPowerSaveMode = isPowerSaveMode();
        this.zzbfx = z;
        this.connected = z2;
        if (isPowerSaveMode() != zIsPowerSaveMode) {
            if (isPowerSaveMode()) {
                this.zzbfv.cancel();
                zzdi.v("PowerSaveMode initiated.");
            } else {
                this.zzbfv.zzh(this.zzbfr);
                zzdi.v("PowerSaveMode terminated.");
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzfm
    public final synchronized void zzr(boolean z) {
        zza(this.zzbfx, z);
    }

    @Override // com.google.android.gms.tagmanager.zzfm
    public final synchronized void zzpt() {
        if (!isPowerSaveMode()) {
            this.zzbfv.zzpx();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPowerSaveMode() {
        return this.zzbfx || !this.connected || this.zzbfr <= 0;
    }
}
