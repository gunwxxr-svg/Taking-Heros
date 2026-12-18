package com.my.target.core.engines;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.my.target.ads.MyTargetView;
import com.my.target.ah;
import com.my.target.ak;
import com.my.target.aq;
import com.my.target.ce;
import com.my.target.cl;
import com.my.target.cm;
import com.my.target.db;
import com.my.target.dh;
import com.my.target.di;
import com.tapjoy.TapjoyConstants;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: compiled from: StandardAdEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @NonNull
    private final MyTargetView a;

    @NonNull
    private final com.my.target.b adConfig;

    @NonNull
    private final com.my.target.c<dh> b;

    @NonNull
    private final com.my.target.core.presenters.b.a c;

    @NonNull
    private final Context context;

    @NonNull
    private final a d;

    @Nullable
    private com.my.target.core.presenters.b e;
    private boolean f;

    @NonNull
    public static b a(@NonNull MyTargetView myTargetView, @NonNull com.my.target.b bVar) {
        return new b(myTargetView, bVar);
    }

    private b(@NonNull MyTargetView myTargetView, @NonNull com.my.target.b bVar) {
        byte b = 0;
        this.a = myTargetView;
        this.adConfig = bVar;
        this.context = myTargetView.getContext();
        this.c = new C0150b(this, b);
        this.d = new a(this, b);
        this.b = db.newFactory(bVar);
    }

    public final void a(@NonNull dh dhVar) {
        this.f = dhVar.y();
        if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(dhVar.w().g())) {
            MyTargetView.MyTargetViewListener listener = this.a.getListener();
            if (listener == null) {
                return;
            }
            String format = this.adConfig.getFormat();
            this.e = com.my.target.core.presenters.a.a(format, this.context);
            this.e.a(this.c);
            a(this.e.C(), format);
            this.e.b(dhVar);
            listener.onLoad(this.a);
            return;
        }
        if (this.a.getListener() == null) {
            return;
        }
        String format2 = this.adConfig.getFormat();
        com.my.target.core.presenters.c cVarB = com.my.target.core.presenters.c.b(format2, this.context);
        this.e = cVarB;
        cVarB.a(this.c);
        cVarB.a(new com.my.target.core.presenters.c.b() { // from class: com.my.target.core.engines.b.1
            @Override // com.my.target.core.presenters.c.b
            public final void bA() {
                MyTargetView.MyTargetViewListener listener2 = b.this.a.getListener();
                if (listener2 != null) {
                    listener2.onLoad(b.this.a);
                }
            }

            @Override // com.my.target.core.presenters.c.b
            public final void onNoAd(@NonNull String reason) {
                MyTargetView.MyTargetViewListener listener2 = b.this.a.getListener();
                if (listener2 != null) {
                    listener2.onNoAd(reason, b.this.a);
                }
            }
        });
        a(cVarB.C(), format2);
        cVarB.b(dhVar);
    }

    public final void destroy() {
        this.a.removeAllViews();
        if (this.e != null) {
            this.e.destroy();
            this.e = null;
        }
    }

    public final void resume() {
        if (this.e != null) {
            this.e.resume();
        }
    }

    public final void pause() {
        if (this.e != null) {
            this.e.pause();
        }
    }

    public final void stop() {
        if (this.e != null) {
            this.e.stop();
        }
    }

    public final void start() {
        if (this.e != null) {
            this.e.start();
        }
    }

    private void a(@NonNull di diVar, @NonNull String str) {
        cm cmVarX = cm.x(diVar.getContext());
        switch (str) {
            case "standard_300x250":
                diVar.a(cmVarX.n(com.safedk.android.internal.c.a), cmVarX.n(250));
                break;
            case "standard_728x90":
                diVar.a(cmVarX.n(728), cmVarX.n(90));
                break;
            default:
                diVar.a(cmVarX.n(FetchService.ACTION_LOGGING), cmVarX.n(50));
                diVar.setFlexibleWidth(true);
                diVar.setMaxWidth(cmVarX.n(640));
                break;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        diVar.setLayoutParams(layoutParams);
        this.a.removeAllViews();
        MyTargetView myTargetView = this.a;
        if (diVar != null) {
            myTargetView.addView(diVar);
        }
    }

    /* JADX INFO: compiled from: StandardAdEngine.java */
    /* JADX INFO: loaded from: classes4.dex */
    private class a implements db.a {
        private a() {
        }

        /* synthetic */ a(b bVar, byte b) {
            this();
        }

        @Override // com.my.target.c.b
        public final /* synthetic */ void b(@Nullable ak akVar, @Nullable String str) {
            dh dhVar = (dh) akVar;
            if (dhVar != null) {
                if (b.this.e != null) {
                    b.this.f = dhVar.y();
                    b.this.e.c(dhVar);
                    return;
                }
                return;
            }
            com.my.target.g.a("No new ad");
        }
    }

    /* JADX INFO: renamed from: com.my.target.core.engines.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StandardAdEngine.java */
    /* JADX INFO: loaded from: classes4.dex */
    private class C0150b implements com.my.target.core.presenters.b.a {
        private C0150b() {
        }

        /* synthetic */ C0150b(b bVar, byte b) {
            this();
        }

        @Override // com.my.target.core.presenters.b.a
        public final void a(@NonNull ah ahVar, @Nullable String str) {
            MyTargetView.MyTargetViewListener listener = b.this.a.getListener();
            if (listener != null) {
                listener.onClick(b.this.a);
            }
            ce ceVarBw = ce.bw();
            if (TextUtils.isEmpty(str)) {
                ceVarBw.a(ahVar, b.this.context);
            } else {
                ceVarBw.a(ahVar, str, b.this.context);
            }
        }

        @Override // com.my.target.core.presenters.b.a
        public final void a(@NonNull ah ahVar) {
            cl.a(ahVar.getStatHolder().w(aq.a.dn), b.this.context);
        }

        @Override // com.my.target.core.presenters.b.a
        public final void f() {
            if (b.this.f && b.this.adConfig.isRefreshAd()) {
                com.my.target.g.a("load new standard ad");
                b.this.b.a(b.this.d).a(b.this.context);
            } else {
                com.my.target.g.a("not allowed to load new ad");
            }
        }
    }
}
