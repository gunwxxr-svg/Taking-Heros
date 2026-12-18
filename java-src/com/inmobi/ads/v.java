package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: InMobiTrackedNativeV2DisplayAd.java */
/* JADX INFO: loaded from: classes2.dex */
class v extends bv {
    private static final String d = null;

    @NonNull
    private final WeakReference<Context> e;

    @NonNull
    private final bw f;

    @NonNull
    private final ae g;

    @NonNull
    private final ad h;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/v;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/v;-><clinit>()V");
            safedk_v_clinit_7ac72ab4535208583f400cb4f40c0fd7();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/v;-><clinit>()V");
        }
    }

    static void safedk_v_clinit_7ac72ab4535208583f400cb4f40c0fd7() {
        d = v.class.getSimpleName();
    }

    v(@NonNull Context context, @NonNull ad adVar, @NonNull bw bwVar) {
        super(adVar);
        this.e = new WeakReference<>(context);
        this.f = bwVar;
        this.h = adVar;
        this.g = new ae(1);
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.ads.bw
    public final bw.a f() {
        return this.f.f();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.f.c();
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            Context context = this.e.get();
            View viewB = this.f.b();
            b.k kVar = this.f.c().o;
            ad adVar = (ad) this.a;
            if (context != null && viewB != null && !adVar.i) {
                this.g.a(context, viewB, adVar, kVar);
                this.g.a(context, viewB, this.h, this.h.x, kVar);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.a(viewArr);
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(int i) {
        this.f.a(i);
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
        try {
            switch (i) {
                case 0:
                    ae.b(context);
                    break;
                case 1:
                    ae.c(context);
                    break;
                case 2:
                    this.g.a(context);
                    break;
                default:
                    this.f.a(context, i);
            }
            this.f.a(context, i);
        } catch (Exception e) {
            new StringBuilder("Exception in onActivityStateChanged with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.a(context, i);
        }
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        this.g.a(this.h.d(), this.f.b(), this.h);
        super.e();
        this.e.clear();
        this.f.e();
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        View viewB = this.f.b();
        if (viewB != null) {
            this.g.a(this.h.d(), viewB, this.h);
        }
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
        try {
            ad adVar = (ad) this.a;
            if (!adVar.i) {
                this.g.a(this.e.get(), adVar);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.d();
        }
    }
}
