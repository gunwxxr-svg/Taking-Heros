package com.my.target.core.presenters;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.my.target.az;
import com.my.target.bq;
import com.my.target.bt;
import com.my.target.by;
import com.my.target.cl;
import com.my.target.cm;
import com.my.target.common.models.ImageData;
import com.my.target.dv;
import com.my.target.l;
import com.my.target.o;
import com.my.target.s;
import com.my.target.u;
import com.my.target.v;
import com.my.target.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialHtmlPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements bt.a, h {

    @NonNull
    private final b D = new b(0);

    @NonNull
    private final bt E;

    @NonNull
    private final by F;

    @NonNull
    private final RelativeLayout G;

    @Nullable
    private a H;
    private long I;

    @Nullable
    private h.a J;

    @Nullable
    private String K;

    @NonNull
    public static d b(@NonNull Context context) {
        return new d(context);
    }

    private d(@NonNull Context context) {
        this.E = new bt(context);
        this.F = new by(context);
        this.G = new RelativeLayout(context);
        this.F.setContentDescription("Close");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        this.F.setVisibility(8);
        this.F.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 1;
        this.E.setLayoutParams(layoutParams2);
        RelativeLayout relativeLayout = this.G;
        bt btVar = this.E;
        if (btVar != null) {
            relativeLayout.addView(btVar);
        }
        if (this.F.getParent() == null) {
            RelativeLayout relativeLayout2 = this.G;
            by byVar = this.F;
            if (byVar != null) {
                relativeLayout2.addView(byVar);
            }
        }
        Bitmap bitmapI = bq.i(cm.x(context).n(28));
        if (bitmapI != null) {
            this.F.b(bitmapI, false);
        }
    }

    @Override // com.my.target.core.presenters.h
    public final void a(@NonNull dv dvVar, @NonNull com.my.target.core.models.banners.f fVar) {
        this.H = new a(this, (byte) 0);
        JSONObject rawData = dvVar.getRawData();
        String html = dvVar.getHtml();
        if (rawData == null) {
            s();
            return;
        }
        if (html == null) {
            s();
            return;
        }
        this.K = fVar.getId();
        this.E.setBannerWebViewListener(this);
        this.E.a(rawData, html);
        ImageData closeIcon = fVar.getCloseIcon();
        if (closeIcon != null) {
            this.F.b(closeIcon.getBitmap(), false);
        }
        this.F.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.core.presenters.d.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (d.this.J != null) {
                    d.this.J.bh();
                }
            }
        });
        if (fVar.getAllowCloseDelay() > 0.0f) {
            com.my.target.g.a("banner will be allowed to close in " + fVar.getAllowCloseDelay() + " seconds");
            a((long) (fVar.getAllowCloseDelay() * 1000.0f));
        } else {
            com.my.target.g.a("banner is allowed to close");
            this.F.setVisibility(0);
        }
    }

    @Override // com.my.target.core.presenters.h
    public final void a(@Nullable h.a aVar) {
        this.J = aVar;
    }

    @Override // com.my.target.core.presenters.h
    public final void pause() {
        if (this.D.isStarted()) {
            if (!this.D.isPaused()) {
                try {
                    this.E.a(new l("pause"));
                    this.D.setPaused(true);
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

    @Override // com.my.target.core.presenters.h
    public final void resume() {
        if (this.D.isStarted()) {
            if (this.D.isPaused()) {
                try {
                    this.E.a(new l("resume"));
                    this.D.setPaused(false);
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            } else {
                com.my.target.g.a("already started");
            }
        } else {
            com.my.target.g.a("not started");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.I != -1) {
            if (jCurrentTimeMillis >= this.I) {
                this.F.setVisibility(0);
            } else {
                a(this.I - jCurrentTimeMillis);
            }
        }
    }

    @Override // com.my.target.core.presenters.h
    public final void destroy() {
        this.G.removeView(this.E);
        this.E.destroy();
    }

    @Override // com.my.target.core.presenters.h
    @NonNull
    public final View o() {
        return this.G;
    }

    /* JADX WARN: switch over string: strings are not added: [[onExpand], [onCollapse], [onCloseClick], [onAdStop], [onAdPause], [onAdResume], [onAdComplete], [onSizeChange], [onRequestNewAds]] */
    @Override // com.my.target.bt.a
    public final void a(@NonNull v event) {
        switch (event.getType()) {
            case "onReady":
                this.D.t();
                if (this.D.isReady()) {
                    if (this.D.isStarted()) {
                        com.my.target.g.a("already started");
                    } else {
                        try {
                            this.E.a(new o("fullscreen", null, this.G.getContext().getResources().getConfiguration().orientation));
                            this.D.setStarted(true);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    break;
                } else {
                    com.my.target.g.a("not ready");
                    break;
                }
                break;
            case "onError":
            case "onAdError":
                u uVar = (u) event;
                az.y(az.a.eb).z(uVar.j() != null ? az.a.eb + ": " + uVar.j() : az.a.eb).A(this.E.getUrl()).B(this.K).e(this.E.getContext());
                if (event.getType().equals(v.aG)) {
                    if (this.D.isReady()) {
                        s();
                    } else {
                        s();
                    }
                    break;
                }
                break;
            case "onComplete":
                this.D.setStarted(false);
                this.D.setPaused(false);
                s();
                break;
            case "onNoAd":
                if (this.D.isReady()) {
                    this.D.setStarted(false);
                    s();
                    break;
                } else {
                    this.D.reset();
                    s();
                    break;
                }
                break;
            case "onAdStart":
                if (this.J != null) {
                    this.J.a(this.G.getContext());
                    break;
                }
                break;
            case "onAdClick":
                s sVar = (s) event;
                if (this.J != null) {
                    this.J.a(sVar.getUrl(), this.G.getContext());
                    break;
                }
                break;
            case "onStat":
                cl.b(((z) event).k(), this.G.getContext());
                break;
        }
    }

    @Override // com.my.target.bt.a
    public final void onError(@NonNull String str) {
        s();
    }

    @Override // com.my.target.bt.a
    public final void J(@NonNull String url) {
        if (this.J != null) {
            this.J.a(url, this.G.getContext());
        }
    }

    private void a(long j) {
        this.E.removeCallbacks(this.H);
        this.I = System.currentTimeMillis() + j;
        this.E.postDelayed(this.H, j);
    }

    private void s() {
        if (this.J != null) {
            this.J.g();
        }
    }

    /* JADX INFO: compiled from: InterstitialHtmlPresenter.java */
    /* JADX INFO: loaded from: classes.dex */
    private static class b {
        private boolean M;
        private boolean N;
        private boolean O;

        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        final boolean isPaused() {
            return this.N;
        }

        final boolean isReady() {
            return this.O;
        }

        final boolean isStarted() {
            return this.M;
        }

        final void setPaused(boolean paused) {
            this.N = paused;
        }

        final void t() {
            this.O = true;
        }

        final void setStarted(boolean started) {
            this.M = started;
        }

        final void reset() {
            this.O = false;
            this.N = false;
            this.M = false;
        }
    }

    /* JADX INFO: compiled from: InterstitialHtmlPresenter.java */
    /* JADX INFO: loaded from: classes.dex */
    private class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(d dVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.my.target.g.a("banner became just closeable");
            d.this.F.setVisibility(0);
        }
    }
}
