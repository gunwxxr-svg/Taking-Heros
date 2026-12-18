package com.facebook.ads.internal.b;

import android.content.Context;
import android.view.View;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.adapters.n;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends c {
    public d(Context context, a aVar) {
        super(context, aVar);
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a() {
        ((n) this.f).e();
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a(AdAdapter adAdapter, com.facebook.ads.internal.m.c cVar, com.facebook.ads.internal.m.a aVar, Map<String, Object> map) {
        ((com.facebook.ads.internal.adapters.f) adAdapter).a(this.b, new com.facebook.ads.a.a() { // from class: com.facebook.ads.internal.b.d.1
            @Override // com.facebook.ads.a.a
            public void a(n nVar) {
                d.this.f = nVar;
                d.this.a = false;
                d.this.c.a(nVar);
            }

            @Override // com.facebook.ads.a.a
            public void a(n nVar, View view) {
                d.this.c.a(view);
            }

            @Override // com.facebook.ads.a.a
            public void a(n nVar, AdError adError) {
                d.this.c.a(new com.facebook.ads.internal.protocol.a(adError.getErrorCode(), adError.getErrorMessage()));
            }

            @Override // com.facebook.ads.a.a
            public void b(n nVar) {
                d.this.c.a();
            }

            @Override // com.facebook.ads.a.a
            public void c(n nVar) {
                d.this.c.b();
            }

            @Override // com.facebook.ads.a.a
            public void d(n nVar) {
                d.this.c.c();
            }
        }, map, this.g, this.h.d);
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a(String str) {
        com.facebook.ads.internal.protocol.a aVarA = e.a(this.b, 0);
        if (aVarA != null) {
            a(aVarA);
        } else {
            super.a(str);
        }
    }
}
