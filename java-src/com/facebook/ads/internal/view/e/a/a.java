package com.facebook.ads.internal.view.e.a;

import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class a extends RecyclerView.OnScrollListener {
    private final LinearLayoutManager a;
    private final int b;
    private final RecyclerView.SmoothScroller c;
    private List<b> e;
    private final com.facebook.ads.internal.x.a f;
    private boolean g;

    @Nullable
    private c.a h;
    private boolean j;
    private boolean k;
    private float m;
    private final Set<Integer> d = new HashSet();
    private boolean i = true;
    private int l = -1;
    private final com.facebook.ads.internal.view.component.a.a.b.e n = new com.facebook.ads.internal.view.component.a.a.b.e() { // from class: com.facebook.ads.internal.view.e.a.a.1
        @Override // com.facebook.ads.internal.view.component.a.a.b.e
        public float a() {
            return a.this.m;
        }

        @Override // com.facebook.ads.internal.view.component.a.a.b.e
        public void a(float f) {
            a.this.m = f;
        }
    };
    private final com.facebook.ads.internal.view.component.a.a.b.c o = new com.facebook.ads.internal.view.component.a.a.b.c() { // from class: com.facebook.ads.internal.view.e.a.a.2
        @Override // com.facebook.ads.internal.view.component.a.a.b.c
        public void a(int i) {
            a.this.a(i, true);
            if (a.this.g()) {
                a.c(a.this);
            } else {
                a.a(a.this, i);
            }
        }
    };
    private final com.facebook.ads.internal.view.component.a.a.b.d p = new com.facebook.ads.internal.view.component.a.a.b.d() { // from class: com.facebook.ads.internal.view.e.a.a.3
        @Override // com.facebook.ads.internal.view.component.a.a.b.d
        public void a(View view) {
            com.facebook.ads.internal.view.component.a.a.b bVar = (com.facebook.ads.internal.view.component.a.a.b) view;
            bVar.j();
            if (a.this.k) {
                a.this.j = true;
            }
            if (a.this.f.b() && ((Integer) bVar.getTag(-1593835536)).intValue() == 0) {
                a.this.f.a();
            }
        }

        @Override // com.facebook.ads.internal.view.component.a.a.b.d
        public void b(View view) {
            if (a.this.k) {
                a.this.j = false;
            }
        }
    };

    a(com.facebook.ads.internal.view.d dVar, int i, List<b> list, com.facebook.ads.internal.x.a aVar, @Nullable Bundle bundle) {
        this.g = true;
        this.j = true;
        this.m = 0.0f;
        this.a = dVar.getLayoutManager();
        this.b = i;
        this.e = list;
        this.f = aVar;
        this.c = new LinearSmoothScroller(dVar.getContext());
        dVar.addOnScrollListener(this);
        if (bundle == null) {
            return;
        }
        this.m = bundle.getFloat("VOLUME_LEVEL_PARAM", 0.0f);
        this.j = bundle.getBoolean("AUTO_PLAY_ENABLED_PARAM", true);
        this.g = bundle.getBoolean("IS_FIRST_VIDEO_PARAM", true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    @Nullable
    private com.facebook.ads.internal.view.component.a.a.b a(int i, int i2, boolean z) {
        com.facebook.ads.internal.view.component.a.a.b bVar = null;
        while (i <= i2) {
            com.facebook.ads.internal.view.component.a.a.b bVar2 = (com.facebook.ads.internal.view.component.a.a.b) this.a.findViewByPosition(i);
            if (bVar2.g()) {
                return null;
            }
            boolean zA = a(bVar2);
            if (bVar == null && bVar2.f() && zA && !this.d.contains(Integer.valueOf(i))) {
                if (z) {
                    if (((int) (bVar2.getX() + ((float) bVar2.getWidth()))) <= ((int) (((float) bVar2.getWidth()) * 1.3f))) {
                        bVar = bVar2;
                    }
                } else {
                    bVar = bVar2;
                }
            }
            if (bVar2.f() && !zA) {
                a(i, false);
            }
            i++;
        }
        return bVar;
    }

    private void a(int i) {
        this.c.setTargetPosition(i);
        this.a.startSmoothScroll(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        if (z) {
            this.d.add(Integer.valueOf(i));
        } else {
            this.d.remove(Integer.valueOf(i));
        }
    }

    private void a(com.facebook.ads.internal.view.component.a.a.b bVar, boolean z) {
        if (g()) {
            bVar.setAlpha(z ? 1.0f : 0.5f);
        }
        if (z || !bVar.g()) {
            return;
        }
        bVar.i();
    }

    static /* synthetic */ void a(a aVar, int i) {
        com.facebook.ads.internal.view.component.a.a.b bVarA = aVar.a(i + 1, aVar.a.findLastVisibleItemPosition(), false);
        if (bVarA != null) {
            bVarA.h();
            aVar.a(((Integer) bVarA.getTag(-1593835536)).intValue());
        }
    }

    private static boolean a(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }

    private void b(int i) {
        com.facebook.ads.internal.view.component.a.a.b bVar = (com.facebook.ads.internal.view.component.a.a.b) this.a.findViewByPosition(i);
        if (a(bVar)) {
            return;
        }
        a(bVar, false);
    }

    static /* synthetic */ void c(a aVar) {
        int iFindFirstCompletelyVisibleItemPosition = aVar.a.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindFirstCompletelyVisibleItemPosition >= aVar.e.size() - 1) {
            return;
        }
        aVar.a(iFindFirstCompletelyVisibleItemPosition + 1);
    }

    private void f() {
        com.facebook.ads.internal.view.component.a.a.b bVarA;
        if (this.j && (bVarA = a(this.a.findFirstVisibleItemPosition(), this.a.findLastVisibleItemPosition(), true)) != null) {
            bVarA.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.b == 1;
    }

    public void a() {
        this.l = -1;
        int iFindFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.a.findLastVisibleItemPosition();
        for (int i = iFindFirstVisibleItemPosition; i <= iFindLastVisibleItemPosition && i >= 0; i++) {
            com.facebook.ads.internal.view.component.a.a.b bVar = (com.facebook.ads.internal.view.component.a.a.b) this.a.findViewByPosition(i);
            if (bVar != null && bVar.g()) {
                this.l = i;
                bVar.i();
                return;
            }
        }
    }

    void a(Bundle bundle) {
        bundle.putFloat("VOLUME_LEVEL_PARAM", this.m);
        bundle.putBoolean("AUTO_PLAY_ENABLED_PARAM", this.j);
        bundle.putBoolean("IS_FIRST_VIDEO_PARAM", this.g);
    }

    void a(c.a aVar) {
        this.h = aVar;
    }

    public void b() {
        com.facebook.ads.internal.view.component.a.a.b bVar = (com.facebook.ads.internal.view.component.a.a.b) this.a.findViewByPosition(this.l);
        if (this.l >= 0) {
            bVar.h();
        }
    }

    public com.facebook.ads.internal.view.component.a.a.b.e c() {
        return this.n;
    }

    public com.facebook.ads.internal.view.component.a.a.b.c d() {
        return this.o;
    }

    public com.facebook.ads.internal.view.component.a.a.b.d e() {
        return this.p;
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            this.k = true;
            f();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        super.onScrolled(recyclerView, i, i2);
        this.k = false;
        if (this.i) {
            this.k = true;
            f();
            this.i = false;
        }
        int iFindFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.a.findLastVisibleItemPosition();
        b(iFindFirstVisibleItemPosition);
        b(iFindLastVisibleItemPosition);
        for (int i3 = iFindFirstVisibleItemPosition; i3 <= iFindLastVisibleItemPosition; i3++) {
            com.facebook.ads.internal.view.component.a.a.b bVar = (com.facebook.ads.internal.view.component.a.a.b) this.a.findViewByPosition(i3);
            if (a(bVar)) {
                a(bVar, true);
            }
            if (this.g && bVar.f()) {
                this.g = false;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.n.a(this.e.get(((Integer) bVar.getTag(-1593835536)).intValue()).c().c().f() ? 0.0f : 1.0f);
            }
        }
        if (!g() || this.h == null) {
            return;
        }
        int iFindFirstCompletelyVisibleItemPosition = this.a.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition == -1) {
            iFindFirstCompletelyVisibleItemPosition = i < 0 ? iFindFirstVisibleItemPosition : iFindLastVisibleItemPosition;
        }
        this.h.a(iFindFirstCompletelyVisibleItemPosition);
    }
}
