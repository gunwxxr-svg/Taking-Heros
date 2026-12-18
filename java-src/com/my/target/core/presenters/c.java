package com.my.target.core.presenters;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.my.target.az;
import com.my.target.bt;
import com.my.target.cl;
import com.my.target.dh;
import com.my.target.di;
import com.my.target.l;
import com.my.target.m;
import com.my.target.o;
import com.my.target.p;
import com.my.target.s;
import com.my.target.t;
import com.my.target.u;
import com.my.target.v;
import com.my.target.z;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebViewPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements bt.a, com.my.target.core.presenters.b {

    @NonNull
    private final String R;

    @NonNull
    private final di T;

    @Nullable
    private List<com.my.target.core.models.banners.c> U;

    @Nullable
    private List<com.my.target.core.models.banners.c> V;

    @Nullable
    private com.my.target.core.presenters.b.a Z;

    @NonNull
    private final bt aj;

    @NonNull
    private final a ak = new a(0);

    @Nullable
    private b al;

    @Nullable
    private String am;

    @NonNull
    private final Context context;

    /* JADX INFO: compiled from: WebViewPresenter.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface b {
        void bA();

        void onNoAd(@NonNull String str);
    }

    @NonNull
    public static c b(@NonNull String str, @NonNull Context context) {
        return new c(str, context);
    }

    private c(@NonNull String str, @NonNull Context context) {
        this.context = context;
        this.R = str;
        this.T = new di(context);
        this.aj = new bt(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        di diVar = this.T;
        bt btVar = this.aj;
        if (btVar != null) {
            diVar.addView(btVar);
        }
        this.aj.setLayoutParams(layoutParams);
        this.aj.setBannerWebViewListener(this);
    }

    @Override // com.my.target.core.presenters.b
    public final void b(@NonNull dh dhVar) {
        this.U = dhVar.R();
        JSONObject rawData = dhVar.getRawData();
        String html = dhVar.getHtml();
        if (rawData == null) {
            b("failed to load, null raw data");
        } else if (html == null) {
            b("failed to load, null html");
        } else {
            this.aj.a(rawData, html);
        }
    }

    @Override // com.my.target.core.presenters.b
    public final void c(@NonNull dh dhVar) {
        this.V = dhVar.R();
        JSONObject rawData = dhVar.getRawData();
        if (rawData != null) {
            try {
                this.aj.a(new p(rawData));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.my.target.core.presenters.b
    public final void start() {
        if (this.ak.isReady()) {
            if (this.ak.isStarted()) {
                com.my.target.g.a("already started");
                return;
            }
            try {
                this.aj.a(new o(this.R, null, this.context.getResources().getConfiguration().orientation));
                this.ak.setStarted(true);
                return;
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }
        }
        com.my.target.g.a("not ready");
    }

    @Override // com.my.target.core.presenters.b
    public final void stop() {
        if (this.ak.isStarted()) {
            try {
                this.aj.a(new l(m.ax));
                this.ak.setPaused(false);
                this.ak.setStarted(false);
                return;
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }
        }
        com.my.target.g.a("not started");
    }

    @Override // com.my.target.core.presenters.b
    public final void pause() {
        if (this.ak.isStarted()) {
            if (!this.ak.isPaused()) {
                try {
                    this.aj.a(new l("pause"));
                    this.ak.setPaused(true);
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            com.my.target.g.a("already paused");
            return;
        }
        com.my.target.g.a("not started");
    }

    @Override // com.my.target.core.presenters.b
    public final void resume() {
        if (this.ak.isStarted()) {
            if (this.ak.isPaused()) {
                try {
                    this.aj.a(new l("resume"));
                    this.ak.setPaused(false);
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            com.my.target.g.a("already started");
            return;
        }
        com.my.target.g.a("not started");
    }

    @Override // com.my.target.core.presenters.b
    public final void destroy() {
        if (this.aj.getParent() != null) {
            ((ViewGroup) this.aj.getParent()).removeView(this.aj);
        }
        this.aj.destroy();
    }

    @Override // com.my.target.core.presenters.b
    @NonNull
    public final di C() {
        return this.T;
    }

    /* JADX WARN: switch over string: strings are not added: [[onExpand], [onCollapse], [onCloseClick], [onAdStop], [onAdPause], [onAdResume], [onAdComplete], [onSizeChange]] */
    @Override // com.my.target.bt.a
    public final void a(@NonNull v event) {
        switch (event.getType()) {
            case "onReady":
                this.ak.J();
                if (this.al != null) {
                    this.al.bA();
                }
                start();
                break;
            case "onError":
            case "onAdError":
                u uVar = (u) event;
                az.y(az.a.eb).z(uVar.j() != null ? az.a.eb + ": " + uVar.j() : az.a.eb).A(this.aj.getUrl()).B(this.am).e(this.context);
                if (event.getType().equals(v.aG)) {
                    if (this.ak.isReady()) {
                        b(az.a.eb);
                    } else {
                        b("JS init error");
                    }
                    break;
                }
                break;
            case "onComplete":
                this.ak.setStarted(false);
                this.ak.setPaused(false);
                b("Ad completed");
                break;
            case "onNoAd":
                if (this.ak.isReady()) {
                    this.ak.setStarted(false);
                    b("No ad");
                    break;
                } else {
                    this.ak.reset();
                    b("JS init error");
                    break;
                }
                break;
            case "onAdStart":
                if (this.V != null) {
                    this.U = this.V;
                }
                this.V = null;
                a(((t) event).i());
                if (this.U != null) {
                    this.am = this.U.get(0).getId();
                    break;
                }
                break;
            case "onAdClick":
                s sVar = (s) event;
                a(sVar.h(), sVar.getUrl());
                break;
            case "onStat":
                cl.b(((z) event).k(), this.context);
                break;
            case "onRequestNewAds":
                if (this.Z != null) {
                    this.Z.f();
                    break;
                }
                break;
        }
    }

    @Override // com.my.target.core.presenters.b
    public final void a(@Nullable com.my.target.core.presenters.b.a aVar) {
        this.Z = aVar;
    }

    public final void a(@Nullable b bVar) {
        this.al = bVar;
    }

    @Override // com.my.target.bt.a
    public final void onError(@NonNull String error) {
        b(error);
    }

    @Override // com.my.target.bt.a
    public final void J(@NonNull String url) {
        a(url, this.am);
    }

    private void a(@NonNull String str, @Nullable String str2) {
        if (this.Z != null && this.U != null) {
            for (com.my.target.core.models.banners.c cVar : this.U) {
                if (str.equals(cVar.getId())) {
                    this.Z.a(cVar, str2);
                }
            }
        }
    }

    private void a(@Nullable String[] strArr) {
        if (this.Z != null && this.U != null && strArr != null) {
            for (com.my.target.core.models.banners.c cVar : this.U) {
                for (String str : strArr) {
                    if (str.equals(cVar.getId())) {
                        this.Z.a(cVar);
                    }
                }
            }
        }
    }

    private void b(@NonNull String str) {
        if (this.al != null) {
            this.al.onNoAd(str);
        }
    }

    /* JADX INFO: compiled from: WebViewPresenter.java */
    /* JADX INFO: loaded from: classes4.dex */
    private static class a {
        private boolean an;
        private boolean ao;
        private boolean ap;

        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        final boolean isPaused() {
            return this.ao;
        }

        final boolean isReady() {
            return this.ap;
        }

        final boolean isStarted() {
            return this.an;
        }

        final void setPaused(boolean paused) {
            this.ao = paused;
        }

        final void J() {
            this.ap = true;
        }

        final void setStarted(boolean started) {
            this.an = started;
        }

        final void reset() {
            this.ap = false;
            this.ao = false;
            this.an = false;
        }
    }
}
