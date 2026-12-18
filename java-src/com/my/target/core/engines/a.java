package com.my.target.core.engines;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import com.my.target.ah;
import com.my.target.aq;
import com.my.target.ar;
import com.my.target.ce;
import com.my.target.ck;
import com.my.target.cl;
import com.my.target.nativeads.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NativeAdEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NonNull
    private final NativeAd H;

    @NonNull
    private final ArrayList<com.my.target.core.models.banners.b> I = new ArrayList<>();

    @NonNull
    private final RunnableC0149a J = new RunnableC0149a(this, 0);

    @NonNull
    private final ce K = ce.bw();

    @NonNull
    private final com.my.target.core.controllers.b L;
    private boolean M;

    @NonNull
    private final com.my.target.core.models.banners.a y;

    static /* synthetic */ boolean d(a aVar) {
        aVar.M = true;
        return true;
    }

    @NonNull
    public static a a(@NonNull NativeAd nativeAd, @NonNull com.my.target.core.models.banners.a aVar) {
        return new a(nativeAd, aVar);
    }

    private a(@NonNull NativeAd nativeAd, @NonNull com.my.target.core.models.banners.a aVar) {
        this.H = nativeAd;
        this.y = aVar;
        this.L = com.my.target.core.controllers.b.a(aVar, new b());
    }

    public final void registerView(@NonNull View view, @Nullable List<View> clickableViews) {
        unregisterView();
        this.L.registerView(view, clickableViews);
        ck.km.d(this.J);
        this.J.run();
    }

    public final void unregisterView() {
        this.L.unregisterView();
        ck.km.e(this.J);
    }

    /* JADX INFO: renamed from: com.my.target.core.engines.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NativeAdEngine.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class RunnableC0149a implements Runnable {
        private RunnableC0149a() {
        }

        /* synthetic */ RunnableC0149a(a aVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iR = a.this.L.r();
            Context context = a.this.L.getContext();
            if (iR == -1 || context == null) {
                ck.km.e(a.this.J);
                a.this.L.s();
                return;
            }
            if (a.this.M && a.this.L.q() != 1) {
                ck.km.e(a.this.J);
                return;
            }
            if (iR == 1) {
                if (!a.this.M) {
                    a.d(a.this);
                    a.a(a.this, context);
                }
                if (a.this.L.q() == 1) {
                    a.this.L.b(true);
                    return;
                } else {
                    ck.km.e(a.this.J);
                    return;
                }
            }
            if (a.this.L.q() == 1) {
                a.this.L.b(false);
            }
        }
    }

    /* JADX INFO: compiled from: NativeAdEngine.java */
    /* JADX INFO: loaded from: classes2.dex */
    public class b implements com.my.target.core.controllers.b.a {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@Nullable View v) {
            com.my.target.g.a("Click received by native ad");
            if (v != null) {
                a.a(a.this, a.this.y, v);
            }
        }

        @Override // com.my.target.core.controllers.a.c
        public final void n() {
            NativeAd.NativeAdListener listener = a.this.H.getListener();
            if (listener != null) {
                listener.onVideoPlay(a.this.H);
            }
        }

        @Override // com.my.target.core.controllers.a.c
        public final void o() {
            NativeAd.NativeAdListener listener = a.this.H.getListener();
            if (listener != null) {
                listener.onVideoPause(a.this.H);
            }
        }

        @Override // com.my.target.core.controllers.a.c
        public final void p() {
            NativeAd.NativeAdListener listener = a.this.H.getListener();
            if (listener != null) {
                listener.onVideoComplete(a.this.H);
            }
        }

        @Override // com.my.target.da.a
        public final void a(@NonNull View view, int i) {
            com.my.target.g.a("Click on native card received");
            List<com.my.target.core.models.banners.b> nativeAdCards = a.this.y.getNativeAdCards();
            if (i >= 0 && i < nativeAdCards.size()) {
                a.a(a.this, nativeAdCards.get(i), view);
            }
            ar statHolder = a.this.y.getStatHolder();
            Context context = view.getContext();
            if (context != null) {
                cl.a(statHolder.w("click"), context);
            }
        }

        @Override // com.my.target.da.a
        public final void a(@NonNull View view, @NonNull int[] iArr) {
            for (int i : iArr) {
                com.my.target.core.models.banners.b bVar = a.this.y.getNativeAdCards().get(i);
                if (a.this.M && !a.this.I.contains(bVar)) {
                    if (bVar != null) {
                        ar statHolder = bVar.getStatHolder();
                        Context context = view.getContext();
                        if (context != null) {
                            cl.a(statHolder.w(aq.a.dn), context);
                        }
                    }
                    a.this.I.add(bVar);
                }
            }
        }
    }

    static /* synthetic */ void a(a aVar, Context context) {
        int[] iArrT;
        cl.a(aVar.y.getStatHolder().w(aq.a.dn), context);
        NativeAd.NativeAdListener listener = aVar.H.getListener();
        if (listener != null) {
            listener.onShow(aVar.H);
        }
        int iQ = aVar.L.q();
        if ((iQ != 2 && iQ != 3) || (iArrT = aVar.L.t()) == null) {
            return;
        }
        for (int i : iArrT) {
            com.my.target.core.models.banners.b bVar = aVar.y.getNativeAdCards().get(i);
            if (aVar.M && !aVar.I.contains(bVar) && bVar != null) {
                cl.a(bVar.getStatHolder().w(aq.a.dn), context);
                aVar.I.add(bVar);
            }
        }
    }

    static /* synthetic */ void a(a aVar, ah ahVar, View view) {
        Context context;
        if (ahVar != null && (context = view.getContext()) != null) {
            aVar.K.a(ahVar, context);
        }
        NativeAd.NativeAdListener listener = aVar.H.getListener();
        if (listener == null) {
            return;
        }
        listener.onClick(aVar.H);
    }
}
