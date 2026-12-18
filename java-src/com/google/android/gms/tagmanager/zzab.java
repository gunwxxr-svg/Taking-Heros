package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes2.dex */
final class zzab implements zzac {
    private final /* synthetic */ zzy zzbai;
    private Long zzbaj;
    private final /* synthetic */ boolean zzbak;

    zzab(zzy zzyVar, boolean z) {
        this.zzbai = zzyVar;
        this.zzbak = z;
    }

    @Override // com.google.android.gms.tagmanager.zzac
    public final boolean zzb(Container container) {
        if (!this.zzbak) {
            return !container.isDefault();
        }
        long lastRefreshTime = container.getLastRefreshTime();
        if (this.zzbaj == null) {
            this.zzbaj = Long.valueOf(this.zzbai.zzazz.zznq());
        }
        return lastRefreshTime + this.zzbaj.longValue() >= this.zzbai.zzrz.currentTimeMillis();
    }
}
