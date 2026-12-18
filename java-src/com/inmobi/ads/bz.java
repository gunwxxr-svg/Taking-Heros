package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ViewableNativeV2VideoAd.java */
/* JADX INFO: loaded from: classes.dex */
final class bz extends bw {

    @NonNull
    private final ba d;
    private boolean e;

    bz(@NonNull ba baVar) {
        super(baVar);
        this.e = false;
        this.d = baVar;
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.d.c;
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        Context contextJ;
        if (this.e || (contextJ = this.d.j()) == null) {
            return null;
        }
        this.b = new ap(contextJ, this.d.c, this.d, this.d.h());
        View viewA = this.b.a(view, viewGroup, false, null);
        a(viewA);
        this.d.t();
        return viewA;
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
    }

    @Override // com.inmobi.ads.bw
    public final void a(int i) {
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        if (!this.e) {
            this.e = true;
            if (this.b != null) {
                this.b.a();
            }
            super.e();
        }
    }
}
