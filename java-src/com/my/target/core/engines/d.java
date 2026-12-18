package com.my.target.core.engines;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.my.target.ads.InterstitialAd;
import com.my.target.ap;
import com.my.target.aq;
import com.my.target.br;
import com.my.target.ce;
import com.my.target.cl;
import com.my.target.common.MyTargetActivity;
import com.my.target.dv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: InterstitialAdHtmlEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {

    @NonNull
    private final com.my.target.core.models.banners.f d;

    @NonNull
    private final dv e;

    @Nullable
    private WeakReference<com.my.target.core.presenters.h> f;

    @NonNull
    static d a(@NonNull InterstitialAd interstitialAd, @NonNull com.my.target.core.models.banners.f fVar, @NonNull dv dvVar) {
        return new d(interstitialAd, fVar, dvVar);
    }

    private d(InterstitialAd interstitialAd, @NonNull com.my.target.core.models.banners.f fVar, @NonNull dv dvVar) {
        super(interstitialAd);
        this.d = fVar;
        this.e = dvVar;
    }

    @Override // com.my.target.core.engines.c, com.my.target.br.a
    public final void a(@NonNull br dialog, @NonNull FrameLayout rootLayout) {
        super.a(dialog, rootLayout);
        a(rootLayout);
    }

    @Override // com.my.target.core.engines.c, com.my.target.br.a
    public final void i(boolean hasFocus) {
        com.my.target.core.presenters.h hVar;
        super.i(hasFocus);
        if (this.f != null && (hVar = this.f.get()) != null) {
            if (hasFocus) {
                hVar.resume();
            } else {
                hVar.pause();
            }
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.br.a
    public final void aU() {
        com.my.target.core.presenters.h hVar;
        super.aU();
        if (this.f != null && (hVar = this.f.get()) != null) {
            hVar.destroy();
        }
        this.f = null;
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityCreate(@NonNull MyTargetActivity activity, @NonNull Intent intent, @NonNull FrameLayout rootLayout) {
        super.onActivityCreate(activity, intent, rootLayout);
        a(rootLayout);
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityPause() {
        com.my.target.core.presenters.h hVar;
        super.onActivityPause();
        if (this.f != null && (hVar = this.f.get()) != null) {
            hVar.pause();
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityResume() {
        com.my.target.core.presenters.h hVar;
        super.onActivityResume();
        if (this.f != null && (hVar = this.f.get()) != null) {
            hVar.resume();
        }
    }

    @Override // com.my.target.core.engines.c, com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityDestroy() {
        com.my.target.core.presenters.h hVar;
        super.onActivityDestroy();
        if (this.f != null && (hVar = this.f.get()) != null) {
            hVar.destroy();
        }
        this.f = null;
    }

    private void a(@NonNull ViewGroup viewGroup) {
        com.my.target.core.presenters.h hVarB;
        if ("mraid".equals(this.d.getType())) {
            hVarB = com.my.target.core.presenters.e.c(viewGroup.getContext());
        } else {
            hVarB = com.my.target.core.presenters.d.b(viewGroup.getContext());
        }
        hVarB.a(this.e, this.d);
        this.f = new WeakReference<>(hVarB);
        hVarB.a(new a(this, this.a, this.d));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View viewO = hVarB.o();
        if (viewO != null) {
            viewGroup.addView(viewO, layoutParams);
        }
    }

    /* JADX INFO: compiled from: InterstitialAdHtmlEngine.java */
    public static class a implements com.my.target.core.presenters.h.a {

        @NonNull
        private final InterstitialAd a;

        @NonNull
        private final com.my.target.core.models.banners.f d;

        @NonNull
        private final d g;

        a(@NonNull d dVar, @NonNull InterstitialAd interstitialAd, @NonNull com.my.target.core.models.banners.f fVar) {
            this.g = dVar;
            this.a = interstitialAd;
            this.d = fVar;
        }

        @Override // com.my.target.core.presenters.h.a
        public final void a(@Nullable String str, @NonNull Context context) {
            ce.bw().a(this.d, str, context);
            InterstitialAd.InterstitialAdListener listener = this.a.getListener();
            if (listener != null) {
                listener.onClick(this.a);
            }
        }

        @Override // com.my.target.core.presenters.h.a
        public final void g() {
            this.g.dismiss();
        }

        @Override // com.my.target.core.presenters.h.a
        public final void bh() {
            this.g.dismiss();
        }

        @Override // com.my.target.core.presenters.h.a
        public final void a(@NonNull Context context) {
            cl.a(this.d.getStatHolder().w(aq.a.dn), context);
        }

        @Override // com.my.target.core.presenters.h.a
        public final void b(@NonNull String str, @NonNull Context context) {
            cl.a(this.d.getStatHolder().w(str), context);
        }

        @Override // com.my.target.core.presenters.h.a
        public final void a(float f, float f2, @NonNull Context context) {
            Set<ap> setAe = this.d.getStatHolder().ae();
            if (!setAe.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (ap apVar : setAe) {
                    float f3 = f2 - f;
                    float fZ = apVar.Z();
                    if (fZ < 0.0f && apVar.aa() >= 0.0f) {
                        fZ = (f2 / 100.0f) * apVar.aa();
                    }
                    if (fZ >= 0.0f && fZ < f3) {
                        arrayList.add(apVar);
                    }
                }
                cl.a(arrayList, context);
            }
        }
    }
}
