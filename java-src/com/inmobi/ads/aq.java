package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.GravityCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NativeLayoutInflater.java */
/* JADX INFO: loaded from: classes.dex */
final class aq implements NativeScrollableContainer.a {
    private static final String e = null;
    private static Handler n;

    @Nullable
    bd a;
    NativeViewFactory d;

    @NonNull
    private final WeakReference<Context> f;

    @NonNull
    private final ak g;

    @NonNull
    private final ad h;

    @NonNull
    private final com.inmobi.ads.b i;

    @NonNull
    private c j;

    @NonNull
    private a k;

    @Nullable
    private b l;
    private au m;
    private RenderView p;
    int b = 0;
    private boolean o = false;
    final l c = new l();

    /* JADX INFO: compiled from: NativeLayoutInflater.java */
    /* JADX INFO: loaded from: classes3.dex */
    interface a {
        void a(View view, ag agVar);
    }

    /* JADX INFO: compiled from: NativeLayoutInflater.java */
    /* JADX INFO: loaded from: classes3.dex */
    interface b {
        void a(ay ayVar);
    }

    /* JADX INFO: compiled from: NativeLayoutInflater.java */
    /* JADX INFO: loaded from: classes3.dex */
    interface c {
        void a(int i, ag agVar);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/aq;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/aq;-><clinit>()V");
            safedk_aq_clinit_769d1505c629069f911ee99100015739();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/aq;-><clinit>()V");
        }
    }

    static void safedk_aq_clinit_769d1505c629069f911ee99100015739() {
        e = aq.class.getSimpleName();
        n = new Handler(Looper.getMainLooper());
    }

    aq(@NonNull Context context, @NonNull com.inmobi.ads.b bVar, @NonNull ad adVar, @NonNull ak akVar, @NonNull c cVar, @NonNull a aVar, @NonNull b bVar2) {
        this.f = new WeakReference<>(context);
        this.h = adVar;
        this.g = akVar;
        this.j = cVar;
        this.k = aVar;
        this.l = bVar2;
        this.i = bVar;
        this.d = NativeViewFactory.a(context);
    }

    public final Context a() {
        return this.f.get();
    }

    public final at a(@Nullable at atVar, @NonNull ViewGroup viewGroup, RenderView renderView) {
        this.p = renderView;
        at atVarA = a(atVar, viewGroup);
        if (!this.o) {
            b(atVarA, this.g.d);
        }
        return atVarA;
    }

    final at b(@Nullable at atVar, @NonNull final ViewGroup viewGroup, RenderView renderView) {
        this.p = renderView;
        final at atVarA = a(atVar, viewGroup);
        n.post(new Runnable() { // from class: com.inmobi.ads.aq.1
            @Override // java.lang.Runnable
            public final void run() {
                if (aq.this.o) {
                    return;
                }
                aq.this.b(atVarA, aq.this.g.d);
            }
        });
        return atVarA;
    }

    private at a(@Nullable at atVar, @NonNull ViewGroup viewGroup) {
        at atVar2 = atVar == null ? (at) this.d.a(a(), this.g.d, this.i) : atVar;
        if (atVar2 != null && atVar != null) {
            ViewParent parent = atVar2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(atVar2);
            }
            NativeViewFactory nativeViewFactory = this.d;
            for (int childCount = atVar2.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = atVar2.getChildAt(childCount);
                atVar2.removeViewAt(childCount);
                nativeViewFactory.a(childAt);
            }
            NativeViewFactory.a(atVar2, this.g.d.c);
        }
        NativeViewFactory.b(this.g.d.c.a.x);
        atVar2.setLayoutParams(NativeViewFactory.a(this.g.d, viewGroup));
        return atVar2;
    }

    public final ViewGroup a(@NonNull ViewGroup viewGroup, @NonNull ai aiVar) {
        ViewGroup viewGroup2 = (ViewGroup) this.d.a(a(), aiVar, this.i);
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(NativeViewFactory.a(aiVar, viewGroup));
        }
        return viewGroup2;
    }

    @Override // com.inmobi.ads.NativeScrollableContainer.a
    public final int a(int i) {
        this.b = i;
        this.j.a(i, this.g.a(i));
        return d();
    }

    private void a(View view, final ag agVar) {
        boolean z;
        final List<l.a> listA = this.c.a(view, agVar);
        if (listA == null) {
            NativeTracker.TrackerEventType trackerEventType = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW;
            Iterator<NativeTracker> it = agVar.u.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (trackerEventType == it.next().b) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z) {
                return;
            }
        }
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.inmobi.ads.aq.3
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                aq.this.c.a(listA);
                ad unused = aq.this.h;
                ag agVarA = ad.a(aq.this.h.h(), agVar);
                ag agVar2 = agVar;
                NativeTracker.TrackerEventType trackerEventType2 = NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW;
                ad adVar = aq.this.h;
                if (agVarA == null) {
                    agVarA = agVar;
                }
                agVar2.a(trackerEventType2, adVar.a(agVarA));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                l lVar = aq.this.c;
                List list = listA;
                if (list == null) {
                    return;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((l.a) it2.next()).a.cancel();
                }
                lVar.a.removeAll(list);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0327  */
    /* JADX WARN: Code duplicated, block: B:106:0x032c  */
    /* JADX WARN: Code duplicated, block: B:107:0x033f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0345  */
    /* JADX WARN: Code duplicated, block: B:113:0x036d A[Catch: Exception -> 0x0388, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0388, blocks: (B:78:0x0249, B:80:0x0295, B:81:0x02ac, B:113:0x036d), top: B:120:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:38:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:48:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Code duplicated, block: B:57:0x0192  */
    /* JADX WARN: Code duplicated, block: B:60:0x019d  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x0210  */
    /* JADX WARN: Code duplicated, block: B:80:0x0295 A[Catch: Exception -> 0x0388, TryCatch #1 {Exception -> 0x0388, blocks: (B:78:0x0249, B:80:0x0295, B:81:0x02ac, B:113:0x036d), top: B:120:0x0249 }] */
    final ViewGroup b(@NonNull ViewGroup viewGroup, ai aiVar) {
        final WeakReference weakReference;
        NativeVideoWrapper nativeVideoWrapper;
        bb bbVar;
        RelativeLayout.LayoutParams layoutParams;
        int iIntValue;
        int iIntValue2;
        Point point;
        double dC;
        double dC2;
        final bb bbVar2;
        NativeVideoView videoView;
        ai aiVar2;
        long jCurrentTimeMillis;
        ar arVarA;
        a(aiVar, viewGroup);
        for (ag agVar : aiVar) {
            if ("CONTAINER" == agVar.b) {
                if (agVar.d.equalsIgnoreCase("card_scrollable")) {
                    NativeScrollableContainer nativeScrollableContainer = (NativeScrollableContainer) this.d.a(a(), agVar, this.i);
                    if (nativeScrollableContainer != null) {
                        this.m = av.a(nativeScrollableContainer.getType(), this.g, this);
                        if (this.m != null) {
                            nativeScrollableContainer.a((ai) agVar, this.m, this.b, d(), this);
                            nativeScrollableContainer.setLayoutParams(NativeViewFactory.a(agVar, viewGroup));
                            a(nativeScrollableContainer, agVar);
                            if (nativeScrollableContainer != null) {
                                viewGroup.addView(nativeScrollableContainer);
                            }
                        }
                    }
                } else {
                    ViewGroup viewGroup2 = (ViewGroup) this.d.a(a(), agVar, this.i);
                    if (viewGroup2 != null) {
                        ViewGroup viewGroupB = b(viewGroup2, (ai) agVar);
                        viewGroupB.setLayoutParams(NativeViewFactory.a(agVar, viewGroup));
                        a(viewGroupB, agVar);
                        if (viewGroupB != null) {
                            viewGroup.addView(viewGroupB);
                        }
                    }
                }
            } else {
                View viewA = null;
                if ("WEBVIEW".equals(agVar.b)) {
                    if (((bc) agVar).A && this.p != null) {
                        viewA = this.p;
                        if (viewA.getParent() != null) {
                            ((ViewGroup) viewA.getParent()).removeView(viewA);
                        }
                        this.p = null;
                    } else if ("UNKNOWN".equals(((bc) agVar).z)) {
                    }
                    if (viewA == null) {
                        viewA = this.d.a(a(), agVar, this.i);
                    }
                    if (viewA != null) {
                        weakReference = new WeakReference(viewA);
                        if (agVar.o != -1) {
                            viewA.setVisibility(4);
                            n.postDelayed(new Runnable() { // from class: com.inmobi.ads.aq.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view = (View) weakReference.get();
                                    if (view != null) {
                                        view.setVisibility(0);
                                    }
                                }
                            }, agVar.o * 1000);
                        } else if (agVar.p != -1) {
                            n.postDelayed(new Runnable() { // from class: com.inmobi.ads.aq.5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view = (View) weakReference.get();
                                    if (view != null) {
                                        view.setVisibility(4);
                                    }
                                }
                            }, agVar.p * 1000);
                        }
                        viewA.setLayoutParams(NativeViewFactory.a(agVar, viewGroup));
                        a(viewA, agVar);
                        if (viewA != null) {
                            viewGroup.addView(viewA);
                        }
                        if (Build.VERSION.SDK_INT >= 15 && "VIDEO" == agVar.b) {
                            bbVar2 = (bb) agVar;
                            videoView = ((NativeVideoWrapper) viewA).getVideoView();
                            if (Build.VERSION.SDK_INT >= 15) {
                                aiVar2 = (ai) bbVar2.t;
                                jCurrentTimeMillis = System.currentTimeMillis();
                                if (aiVar2 != null && 0 != aiVar2.z) {
                                    jCurrentTimeMillis = aiVar2.z;
                                }
                                if (aiVar2 != null) {
                                    aiVar2.z = jCurrentTimeMillis;
                                }
                                videoView.setClickable(false);
                                videoView.setId(Integer.MAX_VALUE);
                                videoView.e = 0;
                                videoView.f = 0;
                                videoView.a = Uri.parse(((bu) bbVar2.e).b());
                                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == ((AdContainer.RenderingProperties.PlacementType) bbVar2.v.get("placementType"))) {
                                    arVarA = new ar();
                                } else {
                                    arVarA = ar.a();
                                }
                                videoView.c = arVarA;
                                if (videoView.d != 0) {
                                    videoView.c.setAudioSessionId(videoView.d);
                                } else {
                                    videoView.d = videoView.c.getAudioSessionId();
                                }
                                try {
                                    videoView.c.setDataSource(videoView.getContext().getApplicationContext(), videoView.a, videoView.b);
                                    videoView.setTag(bbVar2);
                                    videoView.g = new NativeVideoView.d(videoView);
                                    videoView.setSurfaceTextureListener(videoView.l);
                                    videoView.setFocusable(true);
                                    videoView.setFocusableInTouchMode(true);
                                    videoView.requestFocus();
                                } catch (IOException e2) {
                                    videoView.c.a = -1;
                                    videoView.c.b = -1;
                                }
                                if (bbVar2.y != null) {
                                    bbVar2.a((bb) bbVar2.y);
                                }
                                videoView.setQuartileCompletedListener(new NativeVideoView.c() { // from class: com.inmobi.ads.aq.7
                                    @Override // com.inmobi.ads.NativeVideoView.c
                                    public final void a(int i) {
                                        if (aq.this.a != null) {
                                            aq.this.a.b(bbVar2, i);
                                            if (3 == i) {
                                                try {
                                                    aq.this.a.d(bbVar2);
                                                } catch (Exception e3) {
                                                    String unused = aq.e;
                                                    new StringBuilder("SDK encountered unexpected error in handling the onVideoCompleted event; ").append(e3.getMessage());
                                                }
                                            }
                                        }
                                    }
                                });
                                videoView.setPlaybackEventListener(new NativeVideoView.b() { // from class: com.inmobi.ads.aq.8
                                    @Override // com.inmobi.ads.NativeVideoView.b
                                    @SuppressLint({"SwitchIntDef"})
                                    public final void a(int i) {
                                        if (aq.this.a != null) {
                                            switch (i) {
                                                case 0:
                                                    try {
                                                        aq.this.a.a();
                                                    } catch (Exception e3) {
                                                        String unused = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoPrepared event; ").append(e3.getMessage());
                                                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
                                                        return;
                                                    }
                                                    break;
                                                case 1:
                                                    try {
                                                        aq.this.a.a(bbVar2);
                                                    } catch (Exception e4) {
                                                        String unused2 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoPlayed event; ").append(e4.getMessage());
                                                        return;
                                                    }
                                                    break;
                                                case 2:
                                                    try {
                                                        aq.this.a.b(bbVar2);
                                                    } catch (Exception e5) {
                                                        String unused3 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoPaused event; ").append(e5.getMessage());
                                                        return;
                                                    }
                                                    break;
                                                case 3:
                                                    try {
                                                        aq.this.a.c(bbVar2);
                                                    } catch (Exception e6) {
                                                        String unused4 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoResumed event; ").append(e6.getMessage());
                                                        return;
                                                    }
                                                    break;
                                                case 5:
                                                    try {
                                                        aq.this.a.e(bbVar2);
                                                    } catch (Exception e7) {
                                                        String unused5 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling fireVideoQ4Beacons event; ").append(e7.getMessage());
                                                        return;
                                                    }
                                                    break;
                                            }
                                        }
                                    }
                                });
                                videoView.setMediaErrorListener(new NativeVideoView.a() { // from class: com.inmobi.ads.aq.9
                                    @Override // com.inmobi.ads.NativeVideoView.a
                                    public final void a(int i) {
                                        if (aq.this.a != null) {
                                            try {
                                                aq.this.a.a(bbVar2, i);
                                            } catch (Exception e3) {
                                                String unused = aq.e;
                                                new StringBuilder("SDK encountered unexpected error in handling the onVideoError event; ").append(e3.getMessage());
                                            }
                                        }
                                    }
                                });
                                if (this.a != null) {
                                    try {
                                        this.a.a(videoView);
                                    } catch (Exception e3) {
                                        new StringBuilder("SDK encountered unexpected error in handling the onVideoViewCreated event; ").append(e3.getMessage());
                                    }
                                }
                            }
                        }
                        a(agVar, viewA);
                        if ("TIMER" == agVar.b) {
                            viewA.setTag("timerView");
                            final ay ayVar = (ay) agVar;
                            ((NativeTimerView) viewA).setTimerEventsListener(new NativeTimerView.b() { // from class: com.inmobi.ads.aq.2
                                @Override // com.inmobi.ads.NativeTimerView.b
                                public final void a() {
                                    if (aq.this.l != null) {
                                        aq.this.l.a(ayVar);
                                    }
                                }
                            });
                        }
                        if (Build.VERSION.SDK_INT >= 15 && "VIDEO" == agVar.b) {
                            ((NativeVideoWrapper) viewA).setVideoEventListener(this.a);
                            nativeVideoWrapper = (NativeVideoWrapper) viewA;
                            bbVar = (bb) nativeVideoWrapper.a.getTag();
                            if (bbVar != null) {
                                try {
                                    String strB = bbVar.b().b();
                                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                    mediaMetadataRetriever.setDataSource(strB);
                                    iIntValue = Integer.valueOf(mediaMetadataRetriever.extractMetadata(18)).intValue();
                                    iIntValue2 = Integer.valueOf(mediaMetadataRetriever.extractMetadata(19)).intValue();
                                    mediaMetadataRetriever.release();
                                    point = bbVar.c.a;
                                    if (((double) NativeViewFactory.c(point.x)) / ((double) NativeViewFactory.c(point.y)) > ((double) iIntValue) / ((double) iIntValue2)) {
                                        dC = ((double) iIntValue) * ((((double) NativeViewFactory.c(point.y)) * 1.0d) / ((double) iIntValue2));
                                        dC2 = NativeViewFactory.c(point.y);
                                    } else {
                                        dC = NativeViewFactory.c(point.x);
                                        dC2 = ((double) iIntValue2) * ((((double) NativeViewFactory.c(point.x)) * 1.0d) / ((double) iIntValue));
                                    }
                                    layoutParams = new RelativeLayout.LayoutParams((int) dC, (int) dC2);
                                } catch (Exception e4) {
                                    layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e4));
                                }
                                layoutParams.addRule(13);
                                nativeVideoWrapper.a.setLayoutParams(layoutParams);
                            }
                        }
                        if ("WEBVIEW" != agVar.b && (viewA instanceof RenderView)) {
                            ((RenderView) viewA).setScrollable(((bc) agVar).B);
                            ((RenderView) viewA).setReferenceContainer(this.h.k);
                            ((RenderView) viewA).setRenderViewEventListener(this.h.u());
                            if (!((bc) agVar).A) {
                                ad adVar = this.h;
                                RenderView renderView = (RenderView) viewA;
                                if (adVar.v == 0 && adVar.u == null && adVar.t == null) {
                                    adVar.u = renderView;
                                }
                            }
                        }
                    }
                } else if (!"IMAGE".equals(agVar.b) || agVar.e != null) {
                    if (viewA == null) {
                        viewA = this.d.a(a(), agVar, this.i);
                    }
                    if (viewA != null) {
                        weakReference = new WeakReference(viewA);
                        if (agVar.o != -1) {
                            viewA.setVisibility(4);
                            n.postDelayed(new Runnable() { // from class: com.inmobi.ads.aq.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view = (View) weakReference.get();
                                    if (view != null) {
                                        view.setVisibility(0);
                                    }
                                }
                            }, agVar.o * 1000);
                        } else if (agVar.p != -1) {
                            n.postDelayed(new Runnable() { // from class: com.inmobi.ads.aq.5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view = (View) weakReference.get();
                                    if (view != null) {
                                        view.setVisibility(4);
                                    }
                                }
                            }, agVar.p * 1000);
                        }
                        viewA.setLayoutParams(NativeViewFactory.a(agVar, viewGroup));
                        a(viewA, agVar);
                        if (viewA != null) {
                            viewGroup.addView(viewA);
                        }
                        if (Build.VERSION.SDK_INT >= 15) {
                            bbVar2 = (bb) agVar;
                            videoView = ((NativeVideoWrapper) viewA).getVideoView();
                            if (Build.VERSION.SDK_INT >= 15) {
                                aiVar2 = (ai) bbVar2.t;
                                jCurrentTimeMillis = System.currentTimeMillis();
                                if (aiVar2 != null) {
                                    jCurrentTimeMillis = aiVar2.z;
                                }
                                if (aiVar2 != null) {
                                    aiVar2.z = jCurrentTimeMillis;
                                }
                                videoView.setClickable(false);
                                videoView.setId(Integer.MAX_VALUE);
                                videoView.e = 0;
                                videoView.f = 0;
                                videoView.a = Uri.parse(((bu) bbVar2.e).b());
                                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == ((AdContainer.RenderingProperties.PlacementType) bbVar2.v.get("placementType"))) {
                                    arVarA = new ar();
                                } else {
                                    arVarA = ar.a();
                                }
                                videoView.c = arVarA;
                                if (videoView.d != 0) {
                                    videoView.c.setAudioSessionId(videoView.d);
                                } else {
                                    videoView.d = videoView.c.getAudioSessionId();
                                }
                                videoView.c.setDataSource(videoView.getContext().getApplicationContext(), videoView.a, videoView.b);
                                videoView.setTag(bbVar2);
                                videoView.g = new NativeVideoView.d(videoView);
                                videoView.setSurfaceTextureListener(videoView.l);
                                videoView.setFocusable(true);
                                videoView.setFocusableInTouchMode(true);
                                videoView.requestFocus();
                                if (bbVar2.y != null) {
                                    bbVar2.a((bb) bbVar2.y);
                                }
                                videoView.setQuartileCompletedListener(new NativeVideoView.c() { // from class: com.inmobi.ads.aq.7
                                    @Override // com.inmobi.ads.NativeVideoView.c
                                    public final void a(int i) {
                                        if (aq.this.a != null) {
                                            aq.this.a.b(bbVar2, i);
                                            if (3 == i) {
                                                try {
                                                    aq.this.a.d(bbVar2);
                                                } catch (Exception e5) {
                                                    String unused = aq.e;
                                                    new StringBuilder("SDK encountered unexpected error in handling the onVideoCompleted event; ").append(e5.getMessage());
                                                }
                                            }
                                        }
                                    }
                                });
                                videoView.setPlaybackEventListener(new NativeVideoView.b() { // from class: com.inmobi.ads.aq.8
                                    @Override // com.inmobi.ads.NativeVideoView.b
                                    @SuppressLint({"SwitchIntDef"})
                                    public final void a(int i) {
                                        if (aq.this.a != null) {
                                            switch (i) {
                                                case 0:
                                                    try {
                                                        aq.this.a.a();
                                                    } catch (Exception e5) {
                                                        String unused = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoPrepared event; ").append(e5.getMessage());
                                                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e5));
                                                        return;
                                                    }
                                                    break;
                                                case 1:
                                                    try {
                                                        aq.this.a.a(bbVar2);
                                                    } catch (Exception e6) {
                                                        String unused2 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoPlayed event; ").append(e6.getMessage());
                                                        return;
                                                    }
                                                    break;
                                                case 2:
                                                    try {
                                                        aq.this.a.b(bbVar2);
                                                    } catch (Exception e7) {
                                                        String unused3 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoPaused event; ").append(e7.getMessage());
                                                        return;
                                                    }
                                                    break;
                                                case 3:
                                                    try {
                                                        aq.this.a.c(bbVar2);
                                                    } catch (Exception e8) {
                                                        String unused4 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling onVideoResumed event; ").append(e8.getMessage());
                                                        return;
                                                    }
                                                    break;
                                                case 5:
                                                    try {
                                                        aq.this.a.e(bbVar2);
                                                    } catch (Exception e9) {
                                                        String unused5 = aq.e;
                                                        new StringBuilder("SDK encountered unexpected error in handling fireVideoQ4Beacons event; ").append(e9.getMessage());
                                                        return;
                                                    }
                                                    break;
                                            }
                                        }
                                    }
                                });
                                videoView.setMediaErrorListener(new NativeVideoView.a() { // from class: com.inmobi.ads.aq.9
                                    @Override // com.inmobi.ads.NativeVideoView.a
                                    public final void a(int i) {
                                        if (aq.this.a != null) {
                                            try {
                                                aq.this.a.a(bbVar2, i);
                                            } catch (Exception e5) {
                                                String unused = aq.e;
                                                new StringBuilder("SDK encountered unexpected error in handling the onVideoError event; ").append(e5.getMessage());
                                            }
                                        }
                                    }
                                });
                                if (this.a != null) {
                                    this.a.a(videoView);
                                }
                            }
                        }
                        a(agVar, viewA);
                        if ("TIMER" == agVar.b) {
                            viewA.setTag("timerView");
                            final ay ayVar2 = (ay) agVar;
                            ((NativeTimerView) viewA).setTimerEventsListener(new NativeTimerView.b() { // from class: com.inmobi.ads.aq.2
                                @Override // com.inmobi.ads.NativeTimerView.b
                                public final void a() {
                                    if (aq.this.l != null) {
                                        aq.this.l.a(ayVar2);
                                    }
                                }
                            });
                        }
                        if (Build.VERSION.SDK_INT >= 15) {
                            ((NativeVideoWrapper) viewA).setVideoEventListener(this.a);
                            nativeVideoWrapper = (NativeVideoWrapper) viewA;
                            bbVar = (bb) nativeVideoWrapper.a.getTag();
                            if (bbVar != null) {
                                String strB2 = bbVar.b().b();
                                MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                                mediaMetadataRetriever2.setDataSource(strB2);
                                iIntValue = Integer.valueOf(mediaMetadataRetriever2.extractMetadata(18)).intValue();
                                iIntValue2 = Integer.valueOf(mediaMetadataRetriever2.extractMetadata(19)).intValue();
                                mediaMetadataRetriever2.release();
                                point = bbVar.c.a;
                                if (((double) NativeViewFactory.c(point.x)) / ((double) NativeViewFactory.c(point.y)) > ((double) iIntValue) / ((double) iIntValue2)) {
                                    dC = ((double) iIntValue) * ((((double) NativeViewFactory.c(point.y)) * 1.0d) / ((double) iIntValue2));
                                    dC2 = NativeViewFactory.c(point.y);
                                } else {
                                    dC = NativeViewFactory.c(point.x);
                                    dC2 = ((double) iIntValue2) * ((((double) NativeViewFactory.c(point.x)) * 1.0d) / ((double) iIntValue));
                                }
                                layoutParams = new RelativeLayout.LayoutParams((int) dC, (int) dC2);
                                layoutParams.addRule(13);
                                nativeVideoWrapper.a.setLayoutParams(layoutParams);
                            }
                        }
                        if ("WEBVIEW" != agVar.b) {
                        }
                    }
                }
            }
        }
        return viewGroup;
    }

    private int d() {
        if (this.b == 0) {
            return GravityCompat.START;
        }
        if (this.g.b() - 1 == this.b) {
            return GravityCompat.END;
        }
        return 1;
    }

    final void b() {
        this.o = true;
        this.f.clear();
        if (this.m != null) {
            this.m.destroy();
        }
    }

    private void a(final ag agVar, View view) {
        if (agVar.h) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.ads.aq.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    aq.this.k.a(view2, agVar);
                }
            });
        }
    }
}
