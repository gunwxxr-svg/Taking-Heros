package com.facebook.ads.internal.view.e.a;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import com.facebook.ads.internal.adapters.b.h;
import com.facebook.ads.internal.w.b.w;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends RecyclerView.Adapter<f> {
    private final com.facebook.ads.internal.s.c a;

    @Nullable
    private final com.facebook.ads.internal.h.b b;
    private final com.facebook.ads.internal.x.a c;
    private final w d;
    private final h e;

    @Nullable
    private com.facebook.ads.internal.view.a.InterfaceC0055a f;
    private int g;
    private int h;
    private String i;
    private int j;
    private int k;
    private List<b> l;
    private final com.facebook.ads.internal.view.e.a.a m;
    private final SparseBooleanArray n = new SparseBooleanArray();

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    c(List<b> list, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.h.b bVar, com.facebook.ads.internal.x.a aVar, w wVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, h hVar, String str, int i, int i2, int i3, int i4, com.facebook.ads.internal.view.e.a.a aVar2) {
        this.a = cVar;
        this.b = bVar;
        this.c = aVar;
        this.d = wVar;
        this.f = interfaceC0055a;
        this.l = list;
        this.h = i;
        this.e = hVar;
        this.j = i4;
        this.i = str;
        this.g = i3;
        this.k = i2;
        this.m = aVar2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(com.facebook.ads.internal.view.component.a.a.c.a(new com.facebook.ads.internal.view.component.a.e.a(viewGroup.getContext(), this.a, this.f, null, null, this.c, this.d).a(), this.j, this.e, this.i, this.m), this.n, this.c, this.h, this.g, this.k, this.l.size());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(f fVar, int i) {
        fVar.a(this.l.get(i), this.a, this.b, this.d, this.i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.l.size();
    }
}
