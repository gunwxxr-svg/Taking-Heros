package com.google.android.gms.internal.measurement;

import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzad extends com.google.android.gms.analytics.zzi<zzad> {
    private ProductAction zzrt;
    private final List<Product> zzrw = new ArrayList();
    private final List<Promotion> zzrv = new ArrayList();
    private final Map<String, List<Product>> zzru = new HashMap();

    public final ProductAction zzax() {
        return this.zzrt;
    }

    public final String toString() {
        HashMap map = new HashMap();
        if (!this.zzrw.isEmpty()) {
            map.put("products", this.zzrw);
        }
        if (!this.zzrv.isEmpty()) {
            map.put("promotions", this.zzrv);
        }
        if (!this.zzru.isEmpty()) {
            map.put("impressions", this.zzru);
        }
        map.put("productAction", this.zzrt);
        return zza((Object) map);
    }

    public final List<Product> zzay() {
        return Collections.unmodifiableList(this.zzrw);
    }

    public final Map<String, List<Product>> zzaz() {
        return this.zzru;
    }

    public final List<Promotion> zzba() {
        return Collections.unmodifiableList(this.zzrv);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzad zzadVar = (zzad) zziVar;
        zzadVar.zzrw.addAll(this.zzrw);
        zzadVar.zzrv.addAll(this.zzrv);
        for (Map.Entry<String, List<Product>> entry : this.zzru.entrySet()) {
            String key = entry.getKey();
            for (Product product : entry.getValue()) {
                if (product != null) {
                    String str = key == null ? "" : key;
                    if (!zzadVar.zzru.containsKey(str)) {
                        zzadVar.zzru.put(str, new ArrayList());
                    }
                    zzadVar.zzru.get(str).add(product);
                }
            }
        }
        if (this.zzrt != null) {
            zzadVar.zzrt = this.zzrt;
        }
    }
}
