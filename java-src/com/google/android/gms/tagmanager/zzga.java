package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzga implements DataLayer.zzb {
    private final /* synthetic */ TagManager zzbgh;

    zzga(TagManager tagManager) {
        this.zzbgh = tagManager;
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzb
    public final void zzf(Map<String, Object> map) {
        Object obj = map.get("event");
        if (obj != null) {
            this.zzbgh.zzdx(obj.toString());
        }
    }
}
