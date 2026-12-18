package com.my.target.core.engines;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ae;
import com.my.target.aj;
import com.my.target.ak;
import com.my.target.al;
import com.my.target.aq;
import com.my.target.ce;
import com.my.target.cl;
import com.my.target.common.models.VideoData;
import com.my.target.fn;
import com.my.target.fq;
import com.my.target.instreamads.InstreamAd;
import com.my.target.instreamads.InstreamAdPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InstreamAdEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    @Nullable
    private InstreamAd.InstreamAdBanner A;

    @Nullable
    private List<aj<VideoData>> B;
    private float C;
    private int D;
    private int E;
    private boolean F;

    @NonNull
    private final com.my.target.b adConfig;
    private int loadingTimeoutSeconds;

    @NonNull
    private final InstreamAd u;

    @NonNull
    private final fq v;

    @NonNull
    private final ce x;

    @Nullable
    private al<VideoData> y;

    @Nullable
    private aj<VideoData> z;

    @NonNull
    private float[] midpoints = new float[0];

    @NonNull
    private final com.my.target.core.controllers.d w = com.my.target.core.controllers.d.f();

    static /* synthetic */ boolean e(j jVar) {
        jVar.F = true;
        return true;
    }

    @NonNull
    public static j a(@NonNull InstreamAd instreamAd, @NonNull fq fqVar, @NonNull com.my.target.b bVar) {
        return new j(instreamAd, fqVar, bVar);
    }

    private j(@NonNull InstreamAd instreamAd, @NonNull fq fqVar, @NonNull com.my.target.b bVar) {
        this.u = instreamAd;
        this.v = fqVar;
        this.adConfig = bVar;
        this.w.a(new a(this, (byte) 0));
        this.x = ce.bw();
    }

    public final void setVolume(float volume) {
        this.w.setVolume(volume);
    }

    @Nullable
    public final InstreamAdPlayer getPlayer() {
        return this.w.getPlayer();
    }

    public final void setPlayer(@Nullable InstreamAdPlayer player) {
        this.w.setPlayer(player);
    }

    public final void swapPlayer(@Nullable InstreamAdPlayer player) {
        this.w.swapPlayer(player);
    }

    public final void setMidpoints(@NonNull float[] midpoints) {
        this.midpoints = midpoints;
    }

    public final void setLoadingTimeoutSeconds(int loadingTimeoutSeconds) {
        this.loadingTimeoutSeconds = loadingTimeoutSeconds;
    }

    public final void setFullscreen(boolean fullscreen) {
        String str = aq.a.dt;
        if (fullscreen) {
            str = aq.a.ds;
        }
        a(this.z, str);
    }

    public final void start(@NonNull String sectionName) {
        stop();
        this.y = this.v.a(sectionName);
        if (this.y != null) {
            this.w.setConnectionTimeout(this.y.P());
            this.F = false;
            this.E = this.y.Q();
            this.D = -1;
            this.B = this.y.R();
            g();
            return;
        }
        com.my.target.g.a("no section with name ".concat(String.valueOf(sectionName)));
    }

    public final void startMidroll(float point) {
        boolean z;
        stop();
        float[] fArr = this.midpoints;
        int length = fArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (Float.compare(fArr[i], point) != 0) {
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            this.y = this.v.a(al.a.db);
            if (this.y != null) {
                this.w.setConnectionTimeout(this.y.P());
                this.F = false;
                this.E = this.y.Q();
                this.D = -1;
                this.C = point;
                a(this.y, point);
                return;
            }
            return;
        }
        com.my.target.g.a("attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
    }

    public final void pause() {
        if (this.y != null) {
            this.w.pause();
        }
    }

    public final void resume() {
        if (this.y != null) {
            this.w.resume();
        }
    }

    public final void stop() {
        if (this.y != null) {
            this.w.stop();
            a(this.y);
        }
    }

    public final void skip() {
        a(this.z, aq.a.dr);
        stop();
    }

    public final void skipBanner() {
        a(this.z, aq.a.dr);
        this.w.stop();
        g();
    }

    public final void handleClick() {
        if (this.z == null) {
            com.my.target.g.a("can't handle click: no playing banner");
            return;
        }
        Context context = this.w.getContext();
        if (context == null) {
            com.my.target.g.a("can't handle click: context is null");
        } else {
            this.x.a(this.z, context);
        }
    }

    public final void destroy() {
        this.w.destroy();
    }

    public final float getVolume() {
        return this.w.getVolume();
    }

    private void a(@NonNull al<VideoData> alVar, float f) {
        ArrayList arrayList = new ArrayList();
        Iterator it = alVar.R().iterator();
        while (it.hasNext()) {
            aj ajVar = (aj) it.next();
            if (ajVar.getPoint() == f) {
                arrayList.add(ajVar);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.D < size - 1) {
            this.B = arrayList;
            g();
            return;
        }
        ArrayList<ae> arrayListA = alVar.a(f);
        if (arrayListA.size() > 0) {
            a(arrayListA, alVar, f);
        } else {
            com.my.target.g.a("There is no one midpoint service for point: ".concat(String.valueOf(f)));
            b(alVar, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        while (this.y != null) {
            if (this.E == 0 || this.B == null) {
                b(this.y, this.C);
                return;
            }
            int i = this.D + 1;
            if (i < this.B.size()) {
                this.D = i;
                aj<VideoData> ajVar = this.B.get(i);
                if ("statistics".equals(ajVar.getType())) {
                    a(ajVar, aq.a.dn);
                } else {
                    if (this.E > 0) {
                        this.E--;
                    }
                    this.z = ajVar;
                    this.A = InstreamAd.InstreamAdBanner.newBanner(ajVar);
                    this.w.play(ajVar);
                    return;
                }
            } else {
                b(this.y, this.C);
                return;
            }
        }
    }

    private void b(@NonNull al<VideoData> alVar, float f) {
        ae aeVarT = alVar.T();
        if (aeVarT != null) {
            if (al.a.db.equals(alVar.getName())) {
                aeVarT.e(true);
                aeVarT.setPoint(f);
                ArrayList<ae> arrayList = new ArrayList<>();
                arrayList.add(aeVarT);
                com.my.target.g.a("using doAfter service for point: ".concat(String.valueOf(f)));
                a(arrayList, alVar, f);
                return;
            }
            a(aeVarT, alVar);
            return;
        }
        a(alVar);
    }

    private void a(@NonNull al alVar) {
        if (alVar == this.y) {
            if (al.a.db.equals(alVar.getName())) {
                this.y.f(this.E);
            }
            this.y = null;
            this.F = false;
            this.z = null;
            this.A = null;
            this.D = -1;
            InstreamAd.InstreamAdListener listener = this.u.getListener();
            if (listener != null) {
                listener.onComplete(alVar.getName(), this.u);
            }
        }
    }

    private void a(@NonNull ae aeVar, @NonNull final al<VideoData> alVar) {
        Context context = this.w.getContext();
        if (context == null) {
            com.my.target.g.a("can't load doAfter service: context is null");
        } else {
            com.my.target.g.a("loading doAfter service: " + aeVar.getUrl());
            fn.newFactoryForAdService(aeVar, this.adConfig, this.loadingTimeoutSeconds).a(new fn.b() { // from class: com.my.target.core.engines.j.1
                @Override // com.my.target.c.b
                public final /* synthetic */ void b(@Nullable ak akVar, @Nullable String str) {
                    j.a(j.this, alVar, (fq) akVar, str);
                }
            }).a(context);
        }
    }

    private void a(@NonNull ArrayList<ae> arrayList, @NonNull final al<VideoData> alVar, final float f) {
        Context context = this.w.getContext();
        if (context == null) {
            com.my.target.g.a("can't load midpoint services: context is null");
        } else {
            com.my.target.g.a("loading midpoint services for point: ".concat(String.valueOf(f)));
            fn.newFactoryForAdServices(arrayList, this.adConfig, this.loadingTimeoutSeconds).a(new fn.b() { // from class: com.my.target.core.engines.j.2
                @Override // com.my.target.c.b
                public final /* synthetic */ void b(@Nullable ak akVar, @Nullable String str) {
                    j.a(j.this, alVar, (fq) akVar, str, f);
                }
            }).a(context);
        }
    }

    private void a(@Nullable aj ajVar, @NonNull String str) {
        if (ajVar == null) {
            com.my.target.g.a("can't send stat: banner is null");
            return;
        }
        Context context = this.w.getContext();
        if (context == null) {
            com.my.target.g.a("can't send stat: context is null");
        } else {
            cl.a(ajVar.getStatHolder().w(str), context);
        }
    }

    /* JADX INFO: compiled from: InstreamAdEngine.java */
    private class a implements com.my.target.core.controllers.d.InterfaceC0148d {
        private a() {
        }

        /* synthetic */ a(j jVar, byte b) {
            this();
        }

        @Override // com.my.target.core.controllers.d.InterfaceC0148d
        public final void onBannerStarted(@NonNull aj banner) {
            if (j.this.y != null && j.this.z == banner && j.this.A != null) {
                if (!j.this.F) {
                    j.e(j.this);
                    Context context = j.this.w.getContext();
                    if (context != null) {
                        cl.a(j.this.y.p("impression"), context);
                    } else {
                        com.my.target.g.a("can't send stat: context is null");
                    }
                }
                InstreamAd.InstreamAdListener listener = j.this.u.getListener();
                if (listener != null) {
                    listener.onBannerStart(j.this.u, j.this.A);
                }
            }
        }

        @Override // com.my.target.core.controllers.d.InterfaceC0148d
        public final void onBannerStopped(@NonNull aj banner) {
            InstreamAd.InstreamAdListener listener;
            if (j.this.y != null && j.this.z == banner && j.this.A != null && (listener = j.this.u.getListener()) != null) {
                listener.onBannerComplete(j.this.u, j.this.A);
            }
        }

        @Override // com.my.target.core.controllers.d.InterfaceC0148d
        public final void onBannerCompleted(@NonNull aj banner) {
            if (j.this.y != null && j.this.z == banner && j.this.A != null) {
                InstreamAd.InstreamAdListener listener = j.this.u.getListener();
                if (listener != null) {
                    listener.onBannerComplete(j.this.u, j.this.A);
                }
                j.this.g();
            }
        }

        @Override // com.my.target.core.controllers.d.InterfaceC0148d
        public final void onBannerProgressChanged(float timeLeft, float duration, @NonNull aj banner) {
            InstreamAd.InstreamAdListener listener;
            if (j.this.y != null && j.this.z == banner && j.this.A != null && (listener = j.this.u.getListener()) != null) {
                listener.onBannerTimeLeftChange(timeLeft, duration, j.this.u);
            }
        }

        @Override // com.my.target.core.controllers.d.InterfaceC0148d
        public final void onBannerError(@NonNull String error, @NonNull aj banner) {
            if (j.this.y != null && j.this.z == banner) {
                InstreamAd.InstreamAdListener listener = j.this.u.getListener();
                if (listener != null) {
                    listener.onError(error, j.this.u);
                }
                j.this.g();
            }
        }
    }

    static /* synthetic */ void a(j jVar, al alVar, fq fqVar, String str) {
        if (fqVar == null) {
            if (str != null) {
                com.my.target.g.a("loading doAfter service failed: ".concat(String.valueOf(str)));
            }
            if (alVar == jVar.y) {
                jVar.b(alVar, jVar.C);
                return;
            }
            return;
        }
        al<VideoData> alVarA = fqVar.a(alVar.getName());
        if (alVarA != null) {
            alVar.a(alVarA);
        }
        if (alVar != jVar.y) {
            return;
        }
        jVar.B = alVar.R();
        jVar.g();
    }

    static /* synthetic */ void a(j jVar, al alVar, fq fqVar, String str, float f) {
        if (fqVar == null) {
            if (str != null) {
                com.my.target.g.a("loading midpoint services failed: ".concat(String.valueOf(str)));
            }
            if (alVar == jVar.y && f == jVar.C) {
                jVar.b(alVar, f);
                return;
            }
            return;
        }
        al<VideoData> alVarA = fqVar.a(alVar.getName());
        if (alVarA != null) {
            alVar.a(alVarA);
        }
        if (alVar != jVar.y || f != jVar.C) {
            return;
        }
        jVar.a((al<VideoData>) alVar, f);
    }
}
