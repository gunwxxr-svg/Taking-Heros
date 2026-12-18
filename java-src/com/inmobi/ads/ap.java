package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: NativeInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class ap extends bw.a implements aq.b {
    private static final String b = null;

    @NonNull
    final aq a;

    @NonNull
    private final ad c;
    private final aq.c d = new aq.c() { // from class: com.inmobi.ads.ap.1
        @Override // com.inmobi.ads.aq.c
        public final void a(int i, ag agVar) {
            if (!ap.this.b()) {
                ap.this.c.a(i, agVar);
            }
        }
    };
    private final aq.a e = new aq.a() { // from class: com.inmobi.ads.ap.2
        @Override // com.inmobi.ads.aq.a
        public final void a(View view, ag agVar) {
            if (!ap.this.b()) {
                ap.this.c.a(view, agVar);
                ap.this.c.a(agVar, false);
            }
        }
    };
    private final bd f = new bd() { // from class: com.inmobi.ads.ap.3
        @Override // com.inmobi.ads.bd
        public final void a(NativeVideoView nativeVideoView) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ba baVar = (ba) ap.this.c;
                nativeVideoView.setIsLockScreen(baVar.r);
                NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) nativeVideoView.getParent();
                baVar.y = new WeakReference<>(nativeVideoWrapper);
                NativeVideoController mediaController = nativeVideoWrapper.getVideoView().getMediaController();
                if (mediaController == null) {
                    return;
                }
                mediaController.setVideoAd(baVar);
            }
        }

        @Override // com.inmobi.ads.bd
        public final void a(bb bbVar, int i) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ((ba) ap.this.c).a(bbVar, i);
            }
        }

        @Override // com.inmobi.ads.bd
        public final void a() {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ((ba) ap.this.c).w();
            }
        }

        @Override // com.inmobi.ads.bd
        public final void a(bb bbVar) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ba baVar = (ba) ap.this.c;
                if (!baVar.i) {
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == baVar.b.a) {
                        if (((Integer) bbVar.v.get("currentMediaVolume")).intValue() > 0 && ((Integer) bbVar.v.get("lastMediaVolume")).intValue() == 0) {
                            baVar.d(bbVar);
                        }
                        if (((Integer) bbVar.v.get("currentMediaVolume")).intValue() == 0 && ((Integer) bbVar.v.get("lastMediaVolume")).intValue() > 0) {
                            baVar.c(bbVar);
                        }
                    }
                    if (!((Boolean) bbVar.v.get("didStartPlaying")).booleanValue()) {
                        bbVar.v.put("didStartPlaying", true);
                        baVar.getViewableAd().a(6);
                        try {
                            HashMap map = new HashMap();
                            map.put("isCached", "1");
                            baVar.a("VideoPlayed", map);
                        } catch (Exception e) {
                            new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                        }
                    }
                }
            }
        }

        @Override // com.inmobi.ads.bd
        public final void b(bb bbVar) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ((ba) ap.this.c).a(bbVar);
            }
        }

        @Override // com.inmobi.ads.bd
        public final void c(bb bbVar) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ((ba) ap.this.c).b(bbVar);
            }
        }

        @Override // com.inmobi.ads.bd
        public final void d(bb bbVar) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ba baVar = (ba) ap.this.c;
                if (!((Boolean) bbVar.v.get("didSignalVideoCompleted")).booleanValue()) {
                    baVar.o();
                    ad.c cVarE = baVar.e();
                    if (cVarE != null) {
                        cVarE.h();
                    }
                }
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN != baVar.b.a) {
                    return;
                }
                baVar.c((ag) bbVar);
            }
        }

        @Override // com.inmobi.ads.bd
        public final void b(bb bbVar, int i) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ((ba) ap.this.c).b(bbVar, i);
            }
        }

        @Override // com.inmobi.ads.bd
        public final void e(bb bbVar) {
            if (!ap.this.b() && (ap.this.c instanceof ba)) {
                ((ba) ap.this.c).e(bbVar);
            }
        }
    };

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ap;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ap;-><clinit>()V");
            safedk_ap_clinit_102a064d673ef35823955a8d55f1dcab();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ap;-><clinit>()V");
        }
    }

    @Override // com.inmobi.ads.bw.a
    public final /* bridge */ /* synthetic */ boolean b() {
        return super.b();
    }

    static void safedk_ap_clinit_102a064d673ef35823955a8d55f1dcab() {
        b = ap.class.getSimpleName();
    }

    public ap(@NonNull Context context, @NonNull b bVar, @NonNull ad adVar, @NonNull ak akVar) {
        this.c = adVar;
        this.a = new aq(context, bVar, this.c, akVar, this.d, this.e, this);
        NativeViewFactory nativeViewFactory = this.a.d;
        NativeViewFactory.a(adVar.p);
        this.a.a = this.f;
    }

    @Override // com.inmobi.ads.bw.a
    public final View a(View view, ViewGroup viewGroup, boolean z, RenderView renderView) {
        at atVarA;
        if (view == null) {
            if (z) {
                atVarA = this.a.b(null, viewGroup, renderView);
            } else {
                atVarA = this.a.a(null, viewGroup, renderView);
            }
        } else {
            View viewFindViewWithTag = view.findViewWithTag("InMobiAdView");
            if (viewFindViewWithTag != null) {
                at atVar = (at) viewFindViewWithTag;
                if (z) {
                    atVarA = this.a.b(atVar, viewGroup, renderView);
                } else {
                    atVarA = this.a.a(atVar, viewGroup, renderView);
                }
            } else if (z) {
                atVarA = this.a.b(null, viewGroup, renderView);
            } else {
                atVarA = this.a.a(null, viewGroup, renderView);
            }
        }
        atVarA.a = new WeakReference<>(this.c);
        atVarA.setTag("InMobiAdView");
        return atVarA;
    }

    @Override // com.inmobi.ads.bw.a
    public final void a() {
        this.a.b();
        super.a();
    }

    @Override // com.inmobi.ads.aq.b
    public final void a(ay ayVar) {
        if (ayVar.k == 1) {
            this.c.b();
        }
    }
}
