package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.utilities.Logger;
import com.inmobi.rendering.RenderView;
import com.outfit7.talkingfriends.ad.BaseAdManager;

/* JADX INFO: compiled from: ViewableNativeV2DisplayAd.java */
/* JADX INFO: loaded from: classes.dex */
final class by extends bw {

    @NonNull
    private final ad d;
    private boolean e;

    @Nullable
    private RenderView f;

    by(@NonNull ad adVar, @Nullable RenderView renderView) {
        super(adVar);
        this.e = false;
        this.d = adVar;
        this.f = renderView;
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
        Logger.a(Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Ad markup loaded into the container will be inflated into a View.");
        View viewA = this.b.a(view, viewGroup, z, this.f);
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
            if (this.f != null) {
                this.f.destroy();
                this.f = null;
            }
            super.e();
        }
    }
}
