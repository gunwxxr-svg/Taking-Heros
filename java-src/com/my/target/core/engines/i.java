package com.my.target.core.engines;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ae;
import com.my.target.ai;
import com.my.target.aj;
import com.my.target.ak;
import com.my.target.al;
import com.my.target.aq;
import com.my.target.ce;
import com.my.target.cl;
import com.my.target.common.models.AudioData;
import com.my.target.fj;
import com.my.target.fm;
import com.my.target.instreamads.InstreamAudioAd;
import com.my.target.instreamads.InstreamAudioAdPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InstreamAudioAdEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    private int A;
    private int B;
    private boolean C;

    @NonNull
    private final com.my.target.b adConfig;
    private int loadingTimeoutSeconds;

    @NonNull
    private final InstreamAudioAd q;

    @NonNull
    private final fm r;

    @NonNull
    private final ce t;

    @Nullable
    private al<AudioData> u;

    @Nullable
    private aj<AudioData> v;

    @Nullable
    private InstreamAudioAd.InstreamAudioAdBanner w;

    @Nullable
    private List<InstreamAudioAd.InstreamAdCompanionBanner> x;

    @Nullable
    private List<aj<AudioData>> y;
    private float z;

    @NonNull
    private float[] midpoints = new float[0];

    @NonNull
    private final com.my.target.core.controllers.c s = com.my.target.core.controllers.c.f();

    static /* synthetic */ boolean e(i iVar) {
        iVar.C = true;
        return true;
    }

    @NonNull
    public static i a(@NonNull InstreamAudioAd instreamAudioAd, @NonNull fm fmVar, @NonNull com.my.target.b bVar) {
        return new i(instreamAudioAd, fmVar, bVar);
    }

    private i(@NonNull InstreamAudioAd instreamAudioAd, @NonNull fm fmVar, @NonNull com.my.target.b bVar) {
        this.q = instreamAudioAd;
        this.r = fmVar;
        this.adConfig = bVar;
        this.s.a(new a(this, (byte) 0));
        this.t = ce.bw();
    }

    public final void setVolume(float volume) {
        this.s.setVolume(volume);
    }

    @Nullable
    public final InstreamAudioAdPlayer getPlayer() {
        return this.s.getPlayer();
    }

    public final void setPlayer(@Nullable InstreamAudioAdPlayer player) {
        this.s.setPlayer(player);
    }

    public final void setMidpoints(@NonNull float[] midpoints) {
        this.midpoints = midpoints;
    }

    public final void setLoadingTimeoutSeconds(int loadingTimeoutSeconds) {
        this.loadingTimeoutSeconds = loadingTimeoutSeconds;
    }

    public final void start(@NonNull String sectionName) {
        stop();
        this.u = this.r.a(sectionName);
        if (this.u != null) {
            this.s.setConnectionTimeout(this.u.P());
            this.C = false;
            this.B = this.u.Q();
            this.A = -1;
            this.y = this.u.R();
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
            this.u = this.r.a(al.a.db);
            if (this.u != null) {
                this.s.setConnectionTimeout(this.u.P());
                this.C = false;
                this.B = this.u.Q();
                this.A = -1;
                this.z = point;
                a(this.u, point);
                return;
            }
            return;
        }
        com.my.target.g.a("attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
    }

    public final void pause() {
        if (this.u != null) {
            this.s.pause();
        }
    }

    public final void resume() {
        if (this.u != null) {
            this.s.resume();
        }
    }

    public final void stop() {
        if (this.u != null) {
            this.s.stop();
            a(this.u);
        }
    }

    public final void skip() {
        a(this.v, aq.a.dr);
        stop();
    }

    public final void skipBanner() {
        a(this.v, aq.a.dr);
        this.s.stop();
        g();
    }

    public final void handleCompanionClick(@NonNull InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context context = this.s.getContext();
        if (context == null) {
            com.my.target.g.a("can't handle click: context is null");
            return;
        }
        ai aiVarA = a(instreamAdCompanionBanner);
        if (aiVarA == null) {
            com.my.target.g.a("can't handle click: companion banner not found");
        } else {
            this.t.a(aiVarA, context);
        }
    }

    public final void handleCompanionClick(@NonNull InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner, @NonNull Context context) {
        ai aiVarA = a(instreamAdCompanionBanner);
        if (aiVarA == null) {
            com.my.target.g.a("can't handle click: companion banner not found");
        } else {
            this.t.a(aiVarA, context);
        }
    }

    public final void handleCompanionShow(@NonNull InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context context = this.s.getContext();
        if (context == null) {
            com.my.target.g.a("can't handle show: context is null");
            return;
        }
        ai aiVarA = a(instreamAdCompanionBanner);
        if (aiVarA == null) {
            com.my.target.g.a("can't handle show: companion banner not found");
        } else {
            cl.a(aiVarA.getStatHolder().w(aq.a.dn), context);
        }
    }

    public final void destroy() {
        this.s.destroy();
    }

    public final float getVolume() {
        return this.s.getVolume();
    }

    private void a(@NonNull al<AudioData> alVar, float f) {
        ArrayList arrayList = new ArrayList();
        Iterator it = alVar.R().iterator();
        while (it.hasNext()) {
            aj ajVar = (aj) it.next();
            if (ajVar.getPoint() == f) {
                arrayList.add(ajVar);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.A < size - 1) {
            this.y = arrayList;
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
        while (this.u != null) {
            if (this.B == 0 || this.y == null) {
                b(this.u, this.z);
                return;
            }
            int i = this.A + 1;
            if (i < this.y.size()) {
                this.A = i;
                aj<AudioData> ajVar = this.y.get(i);
                if ("statistics".equals(ajVar.getType())) {
                    a(ajVar, aq.a.dn);
                } else {
                    if (this.B > 0) {
                        this.B--;
                    }
                    this.v = ajVar;
                    this.w = InstreamAudioAd.InstreamAudioAdBanner.newBanner(ajVar);
                    this.x = new ArrayList(this.w.companionBanners);
                    this.s.play(ajVar);
                    return;
                }
            } else {
                b(this.u, this.z);
                return;
            }
        }
    }

    private void b(@NonNull al<AudioData> alVar, float f) {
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

    private void a(@NonNull al<AudioData> alVar) {
        if (alVar == this.u) {
            if (al.a.db.equals(alVar.getName())) {
                this.u.f(this.B);
            }
            this.u = null;
            this.C = false;
            this.v = null;
            this.w = null;
            this.A = -1;
            InstreamAudioAd.InstreamAudioAdListener listener = this.q.getListener();
            if (listener != null) {
                listener.onComplete(alVar.getName(), this.q);
            }
        }
    }

    private void a(@NonNull ae aeVar, @NonNull final al<AudioData> alVar) {
        Context context = this.s.getContext();
        if (context == null) {
            com.my.target.g.a("can't load doAfter service: context is null");
        } else {
            com.my.target.g.a("loading doAfter service: " + aeVar.getUrl());
            fj.newFactoryForAdService(aeVar, this.adConfig, this.loadingTimeoutSeconds).a(new fj.b() { // from class: com.my.target.core.engines.i.1
                @Override // com.my.target.c.b
                public final /* synthetic */ void b(@Nullable ak akVar, @Nullable String str) {
                    i.a(i.this, alVar, (fm) akVar, str);
                }
            }).a(context);
        }
    }

    private void a(@NonNull ArrayList<ae> arrayList, @NonNull final al<AudioData> alVar, final float f) {
        Context context = this.s.getContext();
        if (context == null) {
            com.my.target.g.a("can't load midpoint services: context is null");
        } else {
            com.my.target.g.a("loading midpoint services for point: ".concat(String.valueOf(f)));
            fj.newFactoryForAdServices(arrayList, this.adConfig, this.loadingTimeoutSeconds).a(new fj.b() { // from class: com.my.target.core.engines.i.2
                @Override // com.my.target.c.b
                public final /* synthetic */ void b(@Nullable ak akVar, @Nullable String str) {
                    i.a(i.this, alVar, (fm) akVar, str, f);
                }
            }).a(context);
        }
    }

    private void a(@Nullable aj ajVar, @NonNull String str) {
        if (ajVar == null) {
            com.my.target.g.a("can't send stat: banner is null");
            return;
        }
        Context context = this.s.getContext();
        if (context == null) {
            com.my.target.g.a("can't send stat: context is null");
        } else {
            cl.a(ajVar.getStatHolder().w(str), context);
        }
    }

    @Nullable
    private ai a(@NonNull InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        if (this.x == null || this.w == null || this.v == null) {
            com.my.target.g.a("can't find companion banner: no playing banner");
            return null;
        }
        ArrayList<ai> companionBanners = this.v.getCompanionBanners();
        int iIndexOf = this.x.indexOf(instreamAdCompanionBanner);
        if (iIndexOf < 0 || iIndexOf >= companionBanners.size()) {
            com.my.target.g.a("can't find companion banner: provided instreamAdCompanionBanner not found in current playing banner");
            return null;
        }
        return companionBanners.get(iIndexOf);
    }

    /* JADX INFO: compiled from: InstreamAudioAdEngine.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class a implements com.my.target.core.controllers.c.b {
        private a() {
        }

        /* synthetic */ a(i iVar, byte b) {
            this();
        }

        @Override // com.my.target.core.controllers.c.b
        public final void onBannerStarted(@NonNull aj banner) {
            if (i.this.u != null && i.this.v == banner && i.this.w != null) {
                if (!i.this.C) {
                    i.e(i.this);
                    Context context = i.this.s.getContext();
                    if (context != null) {
                        cl.a(i.this.u.p("impression"), context);
                    } else {
                        com.my.target.g.a("can't send stat: context is null");
                    }
                }
                InstreamAudioAd.InstreamAudioAdListener listener = i.this.q.getListener();
                if (listener != null) {
                    listener.onBannerStart(i.this.q, i.this.w);
                }
            }
        }

        @Override // com.my.target.core.controllers.c.b
        public final void onBannerStopped(@NonNull aj banner) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            if (i.this.u != null && i.this.v == banner && i.this.w != null && (listener = i.this.q.getListener()) != null) {
                listener.onBannerComplete(i.this.q, i.this.w);
            }
        }

        @Override // com.my.target.core.controllers.c.b
        public final void onBannerCompleted(@NonNull aj banner) {
            if (i.this.u != null && i.this.v == banner && i.this.w != null) {
                InstreamAudioAd.InstreamAudioAdListener listener = i.this.q.getListener();
                if (listener != null) {
                    listener.onBannerComplete(i.this.q, i.this.w);
                }
                i.this.g();
            }
        }

        @Override // com.my.target.core.controllers.c.b
        public final void onBannerProgressChanged(float timeLeft, float duration, @NonNull aj banner) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            if (i.this.u != null && i.this.v == banner && i.this.w != null && (listener = i.this.q.getListener()) != null) {
                listener.onBannerTimeLeftChange(timeLeft, duration, i.this.q);
            }
        }

        @Override // com.my.target.core.controllers.c.b
        public final void onBannerError(@NonNull String error, @NonNull aj banner) {
            if (i.this.u != null && i.this.v == banner) {
                InstreamAudioAd.InstreamAudioAdListener listener = i.this.q.getListener();
                if (listener != null) {
                    listener.onError(error, i.this.q);
                }
                i.this.g();
            }
        }
    }

    static /* synthetic */ void a(i iVar, al alVar, fm fmVar, String str) {
        if (fmVar == null) {
            if (str != null) {
                com.my.target.g.a("loading doAfter service failed: ".concat(String.valueOf(str)));
            }
            if (alVar == iVar.u) {
                iVar.b(alVar, iVar.z);
                return;
            }
            return;
        }
        al<AudioData> alVarA = fmVar.a(alVar.getName());
        if (alVarA != null) {
            alVar.a(alVarA);
        }
        if (alVar != iVar.u) {
            return;
        }
        iVar.y = alVar.R();
        iVar.g();
    }

    static /* synthetic */ void a(i iVar, al alVar, fm fmVar, String str, float f) {
        if (fmVar == null) {
            if (str != null) {
                com.my.target.g.a("loading midpoint services failed: ".concat(String.valueOf(str)));
            }
            if (alVar == iVar.u && f == iVar.z) {
                iVar.b(alVar, f);
                return;
            }
            return;
        }
        al<AudioData> alVarA = fmVar.a(alVar.getName());
        if (alVarA != null) {
            alVar.a(alVarA);
        }
        if (alVar != iVar.u || f != iVar.z) {
            return;
        }
        iVar.a((al<AudioData>) alVar, f);
    }
}
