package com.my.target.core.engines;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.my.target.ads.InterstitialAd;
import com.my.target.aq;
import com.my.target.br;
import com.my.target.ce;
import com.my.target.cl;
import com.my.target.common.MyTargetActivity;
import com.my.target.dv;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: InterstitialAdPromoEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends c {

    @NonNull
    private final dv e;

    @NonNull
    private final com.my.target.core.models.banners.h j;

    @Nullable
    private WeakReference<com.my.target.core.presenters.f> k;

    @NonNull
    public static f a(@NonNull InterstitialAd interstitialAd, @NonNull com.my.target.core.models.banners.h hVar, @NonNull dv dvVar) {
        return new f(interstitialAd, hVar, dvVar);
    }

    private f(@NonNull InterstitialAd interstitialAd, @NonNull com.my.target.core.models.banners.h hVar, @NonNull dv dvVar) {
        super(interstitialAd);
        this.j = hVar;
        this.e = dvVar;
    }

    @Override // com.my.target.core.engines.c, com.my.target.br.a
    public final void a(@NonNull br dialog, @NonNull FrameLayout rootLayout) {
        super.a(dialog, rootLayout);
        a((ViewGroup) rootLayout, true);
    }

    @Override // com.my.target.core.engines.c, com.my.target.br.a
    public final void i(boolean hasFocus) {
        com.my.target.core.presenters.f fVar;
        super.i(hasFocus);
        if (this.k != null && (fVar = this.k.get()) != null) {
            if (hasFocus) {
                fVar.resume();
            } else {
                fVar.pause();
            }
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.br.a
    public final void aU() {
        com.my.target.core.presenters.f fVar;
        super.aU();
        if (this.k != null && (fVar = this.k.get()) != null) {
            fVar.destroy();
        }
        this.k = null;
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityCreate(@NonNull MyTargetActivity activity, @NonNull Intent intent, @NonNull FrameLayout rootLayout) {
        super.onActivityCreate(activity, intent, rootLayout);
        a((ViewGroup) rootLayout, false);
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityPause() {
        com.my.target.core.presenters.f fVar;
        super.onActivityPause();
        if (this.k != null && (fVar = this.k.get()) != null) {
            fVar.pause();
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityResume() {
        com.my.target.core.presenters.f fVar;
        super.onActivityResume();
        if (this.k != null && (fVar = this.k.get()) != null) {
            fVar.resume();
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityStop() {
        com.my.target.core.presenters.f fVar;
        super.onActivityStop();
        if (this.k != null && (fVar = this.k.get()) != null) {
            fVar.stop();
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityDestroy() {
        com.my.target.core.presenters.f fVar;
        super.onActivityDestroy();
        if (this.k != null && (fVar = this.k.get()) != null) {
            fVar.destroy();
        }
        this.k = null;
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityBackPressed() {
        com.my.target.core.presenters.f fVar;
        if (this.k == null || (fVar = this.k.get()) == null) {
            return true;
        }
        return fVar.y();
    }

    private void a(@NonNull ViewGroup viewGroup, boolean z) {
        com.my.target.core.presenters.f fVarA = com.my.target.core.presenters.f.a(this.j, viewGroup.getContext());
        this.k = new WeakReference<>(fVarA);
        fVarA.c(z);
        fVarA.a(new a(this, (byte) 0));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View view = fVarA.getView();
        if (view != null) {
            viewGroup.addView(view, layoutParams);
        }
        cl.a(this.j.getStatHolder().w(aq.a.dn), viewGroup.getContext());
        cl.a(this.e.p("impression"), viewGroup.getContext());
    }

    /* JADX INFO: compiled from: InterstitialAdPromoEngine.java */
    /* JADX INFO: loaded from: classes4.dex */
    private class a implements com.my.target.core.presenters.f.a {
        private a() {
        }

        /* synthetic */ a(f fVar, byte b) {
            this();
        }

        @Override // com.my.target.core.presenters.f.a
        public final void a(com.my.target.core.models.banners.h hVar) {
            com.my.target.core.presenters.f fVar = null;
            if (f.this.k != null) {
                fVar = (com.my.target.core.presenters.f) f.this.k.get();
            }
            if (fVar != null) {
                ce.bw().a(hVar, fVar.getView().getContext());
                boolean z = hVar.getVideoBanner() == null && f.this.e.k();
                InterstitialAd.InterstitialAdListener listener = f.this.a.getListener();
                if (listener != null) {
                    listener.onClick(f.this.a);
                }
                if (z) {
                    f.this.dismiss();
                }
            }
        }

        @Override // com.my.target.core.presenters.f.a
        public final void a(com.my.target.core.models.banners.e eVar) {
            com.my.target.core.presenters.f fVar = null;
            if (f.this.k != null) {
                fVar = (com.my.target.core.presenters.f) f.this.k.get();
            }
            if (fVar != null) {
                Context context = fVar.getView().getContext();
                ce.bw().a(eVar, context);
                cl.a(f.this.j.getStatHolder().w("click"), context);
                InterstitialAd.InterstitialAdListener listener = f.this.a.getListener();
                if (listener != null) {
                    listener.onClick(f.this.a);
                }
                if (f.this.j.getVideoBanner() == null && f.this.e.k()) {
                    f.this.dismiss();
                }
            }
        }

        @Override // com.my.target.core.presenters.f.a
        public final void h() {
            InterstitialAd.InterstitialAdListener listener = f.this.a.getListener();
            if (listener != null) {
                listener.onVideoCompleted(f.this.a);
            }
        }

        @Override // com.my.target.core.presenters.f.a
        public final void bh() {
            f.this.dismiss();
        }
    }
}
