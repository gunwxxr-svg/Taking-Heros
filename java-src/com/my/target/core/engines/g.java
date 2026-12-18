package com.my.target.core.engines;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import com.my.target.ads.InterstitialSliderAd;
import com.my.target.aq;
import com.my.target.br;
import com.my.target.ce;
import com.my.target.cl;
import com.my.target.common.MyTargetActivity;
import com.my.target.dw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: InterstitialSliderAdEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements br.a, MyTargetActivity.ActivityEngine {

    @Nullable
    private WeakReference<MyTargetActivity> b;

    @Nullable
    private WeakReference<br> c;

    @NonNull
    private final InterstitialSliderAd m;

    @NonNull
    private final dw n;

    @NonNull
    private final ArrayList<Object> o = new ArrayList<>();

    @Nullable
    private WeakReference<com.my.target.core.presenters.g> p;

    @NonNull
    public static g a(@NonNull InterstitialSliderAd interstitialSliderAd, @NonNull dw dwVar) {
        return new g(interstitialSliderAd, dwVar);
    }

    private g(@NonNull InterstitialSliderAd interstitialSliderAd, @NonNull dw dwVar) {
        this.m = interstitialSliderAd;
        this.n = dwVar;
    }

    public final void showDialog(@NonNull Context context) {
        br brVar = this.c == null ? null : this.c.get();
        if (brVar != null && brVar.isShowing()) {
            com.my.target.g.c("InterstitialSliderAdEngine.showDialog: dialog already showing");
        } else {
            br.a(this, context).show();
        }
    }

    public final void dismiss() {
        MyTargetActivity myTargetActivity = this.b == null ? null : this.b.get();
        if (myTargetActivity != null) {
            myTargetActivity.finish();
            return;
        }
        br brVar = this.c == null ? null : this.c.get();
        if (brVar != null && brVar.isShowing()) {
            brVar.dismiss();
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityCreate(@NonNull MyTargetActivity activity, @NonNull Intent intent, @NonNull FrameLayout rootLayout) {
        this.b = new WeakReference<>(activity);
        activity.setTheme(R.style.Theme.NoTitleBar);
        activity.getWindow().setFlags(1024, 1024);
        a(rootLayout);
        InterstitialSliderAd.InterstitialSliderAdListener listener = this.m.getListener();
        if (listener != null) {
            listener.onDisplay(this.m);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityStart() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityStop() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityPause() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityResume() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityDestroy() {
        this.p = null;
        this.b = null;
        InterstitialSliderAd.InterstitialSliderAdListener listener = this.m.getListener();
        if (listener != null) {
            listener.onDismiss(this.m);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityBackPressed() {
        return true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Override // com.my.target.br.a
    public final void a(@NonNull br dialog, @NonNull FrameLayout rootLayout) {
        this.c = new WeakReference<>(dialog);
        if (this.m.isHideStatusBarInDialog()) {
            dialog.aT();
        }
        a(rootLayout);
        InterstitialSliderAd.InterstitialSliderAdListener listener = this.m.getListener();
        if (listener != null) {
            listener.onDisplay(this.m);
        }
    }

    @Override // com.my.target.br.a
    public final void aU() {
        this.p = null;
        this.c = null;
        InterstitialSliderAd.InterstitialSliderAdListener listener = this.m.getListener();
        if (listener != null) {
            listener.onDismiss(this.m);
        }
    }

    @Override // com.my.target.br.a
    public final void i(boolean z) {
    }

    private void a(@NonNull FrameLayout frameLayout) {
        com.my.target.core.presenters.g gVarF = com.my.target.core.presenters.g.f(frameLayout.getContext());
        this.p = new WeakReference<>(gVarF);
        gVarF.a(new a(this, (byte) 0));
        gVarF.a(this.n);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View view = gVarF.getView();
        if (view != null) {
            frameLayout.addView(view, layoutParams);
        }
    }

    /* JADX INFO: compiled from: InterstitialSliderAdEngine.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class a implements com.my.target.core.presenters.g.a {
        private a() {
        }

        /* synthetic */ a(g gVar, byte b) {
            this();
        }

        @Override // com.my.target.core.presenters.g.a
        public final void a(@NonNull com.my.target.core.models.banners.g gVar) {
            com.my.target.core.presenters.g gVar2 = null;
            if (g.this.p != null) {
                gVar2 = (com.my.target.core.presenters.g) g.this.p.get();
            }
            if (gVar2 != null) {
                ce.bw().a(gVar, gVar2.getView().getContext());
                InterstitialSliderAd.InterstitialSliderAdListener listener = g.this.m.getListener();
                if (listener != null) {
                    listener.onClick(g.this.m);
                }
            }
        }

        @Override // com.my.target.core.presenters.g.a
        public final void bh() {
            g.this.dismiss();
        }

        @Override // com.my.target.core.presenters.g.a
        public final void b(@NonNull com.my.target.core.models.banners.g gVar) {
            com.my.target.core.presenters.g gVar2 = null;
            if (g.this.p != null) {
                gVar2 = (com.my.target.core.presenters.g) g.this.p.get();
            }
            if (gVar2 != null) {
                Context context = gVar2.getView().getContext();
                if (!g.this.o.contains(gVar)) {
                    g.this.o.add(gVar);
                    cl.a(gVar.getStatHolder().w(aq.a.dn), context);
                }
            }
        }
    }
}
