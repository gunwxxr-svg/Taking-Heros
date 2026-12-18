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

/* JADX INFO: compiled from: InMobiTrackedNativeV2VideoAd.java */
/* JADX INFO: loaded from: classes2.dex */
class w extends bv {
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
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/w;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/w;-><clinit>()V");
            safedk_w_clinit_aad38ad3c58db0fd4b517156d6988dff();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/w;-><clinit>()V");
        }
    }

    static void safedk_w_clinit_aad38ad3c58db0fd4b517156d6988dff() {
        d = w.class.getSimpleName();
    }

    w(@NonNull ba baVar, @NonNull bw bwVar) {
        super(baVar);
        this.e = new WeakReference<>(baVar.j());
        this.f = bwVar;
        this.h = baVar;
        this.g = new ae(0);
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
    public final void d() {
        try {
            Context context = this.e.get();
            ba baVar = (ba) this.a;
            if (!baVar.i && context != null) {
                this.g.a(context, baVar);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.d();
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
        this.g.a(this.e.get(), this.f.b(), this.h);
        super.e();
        this.e.clear();
        this.f.e();
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        View viewB = this.f.b();
        if (viewB != null) {
            this.g.a(this.e.get(), viewB, this.h);
        }
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            ba baVar = (ba) this.a;
            NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) baVar.getVideoContainerView();
            Context context = this.e.get();
            b.k kVar = this.f.c().o;
            if (context != null && nativeVideoWrapper != null && !baVar.i) {
                NativeVideoView videoView = nativeVideoWrapper.getVideoView();
                this.g.a(context, videoView, baVar, kVar);
                View viewB = this.f.b();
                if (videoView.getTag() != null && viewB != null) {
                    bb bbVar = (bb) videoView.getTag();
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == baVar.b.a && !((Boolean) bbVar.v.get("isFullScreen")).booleanValue()) {
                        this.g.a(context, viewB, this.h, ((ba) this.h).z, kVar);
                    }
                }
            }
        } catch (Exception e) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.a(viewArr);
        }
    }
}
