package com.facebook.ads.internal.view.e.a;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.b.w;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class f extends RecyclerView.ViewHolder {
    private final com.facebook.ads.internal.view.component.a.a.b a;
    private final SparseBooleanArray b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;

    @Nullable
    private com.facebook.ads.internal.x.a g;
    private com.facebook.ads.internal.x.a.AbstractC0070a h;
    private com.facebook.ads.internal.x.a i;

    f(com.facebook.ads.internal.view.component.a.a.b bVar, SparseBooleanArray sparseBooleanArray, com.facebook.ads.internal.x.a aVar, int i, int i2, int i3, int i4) {
        super(bVar);
        this.a = bVar;
        this.b = sparseBooleanArray;
        this.i = aVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    void a(final b bVar, final com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.h.b bVar2, final w wVar, final String str) {
        int iB = bVar.b();
        this.a.setTag(-1593835536, Integer.valueOf(iB));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.c, -2);
        marginLayoutParams.setMargins(iB == 0 ? this.d : this.e, 0, iB >= this.f + (-1) ? this.d : this.e, 0);
        String strG = bVar.c().c().g();
        String strA = bVar.c().c().a();
        this.a.setIsVideo(!TextUtils.isEmpty(strA));
        if (this.a.f()) {
            this.a.setVideoPlaceholderUrl(strG);
            com.facebook.ads.internal.view.component.a.a.b bVar3 = this.a;
            String strC = "";
            if (bVar2 != null && strA != null) {
                strC = bVar2.c(strA);
            }
            if (TextUtils.isEmpty(strC)) {
                strC = strA;
            }
            bVar3.setVideoUrl(strC);
        } else {
            this.a.setImageUrl(strG);
        }
        this.a.setLayoutParams(marginLayoutParams);
        this.a.a(bVar.c().a().a(), bVar.c().a().c());
        this.a.a(bVar.c().b(), bVar.a());
        this.a.a(bVar.a());
        if (this.b.get(bVar.b())) {
            return;
        }
        if (this.g != null) {
            this.g.c();
            this.g = null;
        }
        final Map<String, String> mapA = bVar.a();
        this.h = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.view.e.a.f.1
            @Override // com.facebook.ads.internal.x.a.AbstractC0070a
            public void a() {
                if (f.this.i.b() || TextUtils.isEmpty(str) || f.this.b.get(bVar.b())) {
                    return;
                }
                if (f.this.g != null) {
                    f.this.g.a(mapA);
                }
                mapA.put("touch", k.a(wVar.e()));
                cVar.a(str, mapA);
                f.this.b.put(bVar.b(), true);
            }
        };
        this.g = new com.facebook.ads.internal.x.a(this.a, 10, this.h);
        this.g.a(100);
        this.g.b(100);
        this.a.setOnAssetsLoadedListener(new com.facebook.ads.internal.view.component.a.a.b.a() { // from class: com.facebook.ads.internal.view.e.a.f.2
            @Override // com.facebook.ads.internal.view.component.a.a.b.a
            public void a() {
                if (bVar.b() == 0) {
                    f.this.i.a();
                }
                f.this.g.a();
            }
        });
    }
}
