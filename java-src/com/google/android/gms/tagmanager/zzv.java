package com.google.android.gms.tagmanager;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class zzv implements ContainerHolder {
    private Status zzadg;
    private final Looper zzazn;
    private Container zzazo;
    private Container zzazp;
    private zzx zzazq;
    private zzw zzazr;
    private boolean zzazs;
    private TagManager zzazt;

    public zzv(Status status) {
        this.zzadg = status;
        this.zzazn = null;
    }

    public zzv(TagManager tagManager, Looper looper, Container container, zzw zzwVar) {
        this.zzazt = tagManager;
        this.zzazn = looper == null ? Looper.getMainLooper() : looper;
        this.zzazo = container;
        this.zzazr = zzwVar;
        this.zzadg = Status.RESULT_SUCCESS;
        tagManager.zza(this);
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zzadg;
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolder
    public final synchronized Container getContainer() {
        Container container = null;
        synchronized (this) {
            if (this.zzazs) {
                zzdi.e("ContainerHolder is released.");
            } else {
                if (this.zzazp != null) {
                    this.zzazo = this.zzazp;
                    this.zzazp = null;
                }
                container = this.zzazo;
            }
        }
        return container;
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolder
    public final synchronized void setContainerAvailableListener(ContainerHolder.ContainerAvailableListener containerAvailableListener) {
        if (this.zzazs) {
            zzdi.e("ContainerHolder is released.");
        } else if (containerAvailableListener == null) {
            this.zzazq = null;
        } else {
            this.zzazq = new zzx(this, containerAvailableListener, this.zzazn);
            if (this.zzazp != null) {
                zzni();
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolder
    public final synchronized void refresh() {
        if (this.zzazs) {
            zzdi.e("Refreshing a released ContainerHolder.");
        } else {
            this.zzazr.zznj();
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final synchronized void release() {
        if (this.zzazs) {
            zzdi.e("Releasing a released ContainerHolder.");
        } else {
            this.zzazs = true;
            this.zzazt.zzb(this);
            this.zzazo.release();
            this.zzazo = null;
            this.zzazp = null;
            this.zzazr = null;
            this.zzazq = null;
        }
    }

    public final synchronized void zza(Container container) {
        if (!this.zzazs) {
            this.zzazp = container;
            zzni();
        }
    }

    public final synchronized void zzda(String str) {
        if (!this.zzazs) {
            this.zzazo.zzda(str);
        }
    }

    final String getContainerId() {
        if (!this.zzazs) {
            return this.zzazo.getContainerId();
        }
        zzdi.e("getContainerId called on a released ContainerHolder.");
        return "";
    }

    final void zzdb(String str) {
        if (this.zzazs) {
            zzdi.e("setCtfeUrlPathAndQuery called on a released ContainerHolder.");
        } else {
            this.zzazr.zzdb(str);
        }
    }

    final String zznh() {
        if (!this.zzazs) {
            return this.zzazr.zznh();
        }
        zzdi.e("setCtfeUrlPathAndQuery called on a released ContainerHolder.");
        return "";
    }

    private final void zzni() {
        if (this.zzazq != null) {
            zzx zzxVar = this.zzazq;
            zzxVar.sendMessage(zzxVar.obtainMessage(1, this.zzazp.zznf()));
        }
    }
}
