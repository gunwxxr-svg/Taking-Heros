package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.rendering.RenderView;

/* JADX INFO: compiled from: ViewableHtmlAd.java */
/* JADX INFO: loaded from: classes.dex */
public final class bx extends bw {

    @NonNull
    private final RenderView d;

    public bx(@NonNull RenderView renderView) {
        super(renderView);
        this.d = renderView;
    }

    @Override // com.inmobi.ads.bw
    public final View a() {
        a(this.d);
        return this.d;
    }

    @Override // com.inmobi.ads.bw
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return a();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.d.getAdConfig();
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
}
