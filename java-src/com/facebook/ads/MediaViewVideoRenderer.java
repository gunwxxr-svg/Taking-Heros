package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.support.annotation.FloatRange;
import android.support.annotation.IntRange;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.ads.internal.view.i.b.c;
import com.facebook.ads.internal.view.i.b.d;
import com.facebook.ads.internal.view.i.b.e;
import com.facebook.ads.internal.view.i.b.f;
import com.facebook.ads.internal.view.i.b.i;
import com.facebook.ads.internal.view.i.b.j;
import com.facebook.ads.internal.view.i.b.k;
import com.facebook.ads.internal.view.i.b.l;
import com.facebook.ads.internal.view.i.b.m;
import com.facebook.ads.internal.view.i.b.n;
import com.facebook.ads.internal.view.i.b.q;
import com.facebook.ads.internal.view.i.b.r;
import com.facebook.ads.internal.view.i.b.w;
import com.facebook.ads.internal.view.i.b.x;
import com.facebook.ads.internal.view.p;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaViewVideoRenderer extends FrameLayout {
    private static final String d = null;

    @Nullable
    protected NativeAd a;
    protected VideoAutoplayBehavior b;
    final p c;
    private final n e;
    private final l f;
    private final j g;
    private final r h;
    private final d i;
    private final x j;
    private final f k;
    private boolean l;
    private boolean m;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;-><clinit>()V");
            safedk_MediaViewVideoRenderer_clinit_d40de6e94cd20d91eb3e1fef34786c7f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewVideoRenderer(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewVideoRenderer(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewVideoRenderer(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public MediaViewVideoRenderer(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRenderer(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.e = new n() { // from class: com.facebook.ads.MediaViewVideoRenderer.1
            @Override // com.facebook.ads.internal.o.f
            public void a(m mVar) {
                MediaViewVideoRenderer.this.onPrepared();
            }
        };
        this.f = new l() { // from class: com.facebook.ads.MediaViewVideoRenderer.2
            @Override // com.facebook.ads.internal.o.f
            public void a(k kVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(true, true);
                }
                MediaViewVideoRenderer.this.onPlayed();
            }
        };
        this.g = new j() { // from class: com.facebook.ads.MediaViewVideoRenderer.3
            @Override // com.facebook.ads.internal.o.f
            public void a(i iVar) {
                MediaViewVideoRenderer.this.onPaused();
            }
        };
        this.h = new r() { // from class: com.facebook.ads.MediaViewVideoRenderer.4
            @Override // com.facebook.ads.internal.o.f
            public void a(q qVar) {
                MediaViewVideoRenderer.this.onSeek();
            }
        };
        this.i = new d() { // from class: com.facebook.ads.MediaViewVideoRenderer.5
            @Override // com.facebook.ads.internal.o.f
            public void a(c cVar) {
                MediaViewVideoRenderer.this.onCompleted();
            }
        };
        this.j = new x() { // from class: com.facebook.ads.MediaViewVideoRenderer.6
            @Override // com.facebook.ads.internal.o.f
            public void a(w wVar) {
                MediaViewVideoRenderer.this.onVolumeChanged();
            }
        };
        this.k = new f() { // from class: com.facebook.ads.MediaViewVideoRenderer.7
            @Override // com.facebook.ads.internal.o.f
            public void a(e eVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(false, true);
                }
                MediaViewVideoRenderer.this.onError();
            }
        };
        this.c = new p(p1, p2, p3, p4);
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRenderer(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.e = new n() { // from class: com.facebook.ads.MediaViewVideoRenderer.1
            @Override // com.facebook.ads.internal.o.f
            public void a(m mVar) {
                MediaViewVideoRenderer.this.onPrepared();
            }
        };
        this.f = new l() { // from class: com.facebook.ads.MediaViewVideoRenderer.2
            @Override // com.facebook.ads.internal.o.f
            public void a(k kVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(true, true);
                }
                MediaViewVideoRenderer.this.onPlayed();
            }
        };
        this.g = new j() { // from class: com.facebook.ads.MediaViewVideoRenderer.3
            @Override // com.facebook.ads.internal.o.f
            public void a(i iVar) {
                MediaViewVideoRenderer.this.onPaused();
            }
        };
        this.h = new r() { // from class: com.facebook.ads.MediaViewVideoRenderer.4
            @Override // com.facebook.ads.internal.o.f
            public void a(q qVar) {
                MediaViewVideoRenderer.this.onSeek();
            }
        };
        this.i = new d() { // from class: com.facebook.ads.MediaViewVideoRenderer.5
            @Override // com.facebook.ads.internal.o.f
            public void a(c cVar) {
                MediaViewVideoRenderer.this.onCompleted();
            }
        };
        this.j = new x() { // from class: com.facebook.ads.MediaViewVideoRenderer.6
            @Override // com.facebook.ads.internal.o.f
            public void a(w wVar) {
                MediaViewVideoRenderer.this.onVolumeChanged();
            }
        };
        this.k = new f() { // from class: com.facebook.ads.MediaViewVideoRenderer.7
            @Override // com.facebook.ads.internal.o.f
            public void a(e eVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(false, true);
                }
                MediaViewVideoRenderer.this.onError();
            }
        };
        this.c = new p(p1, p2, p3);
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRenderer(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.e = new n() { // from class: com.facebook.ads.MediaViewVideoRenderer.1
            @Override // com.facebook.ads.internal.o.f
            public void a(m mVar) {
                MediaViewVideoRenderer.this.onPrepared();
            }
        };
        this.f = new l() { // from class: com.facebook.ads.MediaViewVideoRenderer.2
            @Override // com.facebook.ads.internal.o.f
            public void a(k kVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(true, true);
                }
                MediaViewVideoRenderer.this.onPlayed();
            }
        };
        this.g = new j() { // from class: com.facebook.ads.MediaViewVideoRenderer.3
            @Override // com.facebook.ads.internal.o.f
            public void a(i iVar) {
                MediaViewVideoRenderer.this.onPaused();
            }
        };
        this.h = new r() { // from class: com.facebook.ads.MediaViewVideoRenderer.4
            @Override // com.facebook.ads.internal.o.f
            public void a(q qVar) {
                MediaViewVideoRenderer.this.onSeek();
            }
        };
        this.i = new d() { // from class: com.facebook.ads.MediaViewVideoRenderer.5
            @Override // com.facebook.ads.internal.o.f
            public void a(c cVar) {
                MediaViewVideoRenderer.this.onCompleted();
            }
        };
        this.j = new x() { // from class: com.facebook.ads.MediaViewVideoRenderer.6
            @Override // com.facebook.ads.internal.o.f
            public void a(w wVar) {
                MediaViewVideoRenderer.this.onVolumeChanged();
            }
        };
        this.k = new f() { // from class: com.facebook.ads.MediaViewVideoRenderer.7
            @Override // com.facebook.ads.internal.o.f
            public void a(e eVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(false, true);
                }
                MediaViewVideoRenderer.this.onError();
            }
        };
        this.c = new p(p1, p2);
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRenderer(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRenderer;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = new n() { // from class: com.facebook.ads.MediaViewVideoRenderer.1
            @Override // com.facebook.ads.internal.o.f
            public void a(m mVar) {
                MediaViewVideoRenderer.this.onPrepared();
            }
        };
        this.f = new l() { // from class: com.facebook.ads.MediaViewVideoRenderer.2
            @Override // com.facebook.ads.internal.o.f
            public void a(k kVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(true, true);
                }
                MediaViewVideoRenderer.this.onPlayed();
            }
        };
        this.g = new j() { // from class: com.facebook.ads.MediaViewVideoRenderer.3
            @Override // com.facebook.ads.internal.o.f
            public void a(i iVar) {
                MediaViewVideoRenderer.this.onPaused();
            }
        };
        this.h = new r() { // from class: com.facebook.ads.MediaViewVideoRenderer.4
            @Override // com.facebook.ads.internal.o.f
            public void a(q qVar) {
                MediaViewVideoRenderer.this.onSeek();
            }
        };
        this.i = new d() { // from class: com.facebook.ads.MediaViewVideoRenderer.5
            @Override // com.facebook.ads.internal.o.f
            public void a(c cVar) {
                MediaViewVideoRenderer.this.onCompleted();
            }
        };
        this.j = new x() { // from class: com.facebook.ads.MediaViewVideoRenderer.6
            @Override // com.facebook.ads.internal.o.f
            public void a(w wVar) {
                MediaViewVideoRenderer.this.onVolumeChanged();
            }
        };
        this.k = new f() { // from class: com.facebook.ads.MediaViewVideoRenderer.7
            @Override // com.facebook.ads.internal.o.f
            public void a(e eVar) {
                if (MediaViewVideoRenderer.this.a != null) {
                    MediaViewVideoRenderer.this.a.f().a(false, true);
                }
                MediaViewVideoRenderer.this.onError();
            }
        };
        this.c = new p(p1);
        b();
    }

    private void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->b()V");
            safedk_MediaViewVideoRenderer_b_48fb958f67cd91b5ff4ed04c972c5ec4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->b()V");
        }
    }

    private void safedk_MediaViewVideoRenderer_b_48fb958f67cd91b5ff4ed04c972c5ec4() {
        this.c.setEnableBackgroundVideo(shouldAllowBackgroundPlayback());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.c.setLayoutParams(layoutParams);
        p pVar = this.c;
        if (pVar != null) {
            super.addView(pVar, -1, layoutParams);
        }
        com.facebook.ads.internal.w.b.j.a(this.c, com.facebook.ads.internal.w.b.j.n);
        this.c.getEventBus().a(this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    static void safedk_MediaViewVideoRenderer_clinit_d40de6e94cd20d91eb3e1fef34786c7f() {
        d = MediaViewVideoRenderer.class.getSimpleName();
    }

    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->a()V");
            safedk_MediaViewVideoRenderer_a_a54b626b4699a292ef6a88d725dd5d0f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->a()V");
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;)V");
        safedk_MediaViewVideoRenderer_addView_bf38d864febe11c7da05ad6898b18f51(view);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;I)V");
        safedk_MediaViewVideoRenderer_addView_fabd5941a64cd825dabebeaf7ce57bdb(view, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;I)V");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, i, i2);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;II)V");
        safedk_MediaViewVideoRenderer_addView_0f0ceace6af63a888e06fbdd19e9f77c(view, i, i2);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;II)V");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, i, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        safedk_MediaViewVideoRenderer_addView_b2cab9d9438ae809670f94bf8805a88a(view, i, layoutParams);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_MediaViewVideoRenderer_addView_2afa2ef207bbd536fa9ce63de0711713(view, layoutParams);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
    }

    public void destroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->destroy()V");
            safedk_MediaViewVideoRenderer_destroy_b4001bdcd174b995d09dd9e94a52cbc5();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->destroy()V");
        }
    }

    public final void disengageSeek(VideoStartReason videoStartReason) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->disengageSeek(Lcom/facebook/ads/VideoStartReason;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->disengageSeek(Lcom/facebook/ads/VideoStartReason;)V");
            safedk_MediaViewVideoRenderer_disengageSeek_a467810b1b0fc387f19f50ed7ef8531f(videoStartReason);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->disengageSeek(Lcom/facebook/ads/VideoStartReason;)V");
        }
    }

    public final void engageSeek() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->engageSeek()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->engageSeek()V");
            safedk_MediaViewVideoRenderer_engageSeek_eace328ccb5b57c5af395d74cd1bd810();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->engageSeek()V");
        }
    }

    @IntRange(from = 0)
    public final int getCurrentTimeMs() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->getCurrentTimeMs()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->getCurrentTimeMs()I");
        int iSafedk_MediaViewVideoRenderer_getCurrentTimeMs_ed1ca1ffb818e284b77e45b1d104d66b = safedk_MediaViewVideoRenderer_getCurrentTimeMs_ed1ca1ffb818e284b77e45b1d104d66b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->getCurrentTimeMs()I");
        return iSafedk_MediaViewVideoRenderer_getCurrentTimeMs_ed1ca1ffb818e284b77e45b1d104d66b;
    }

    @IntRange(from = 0)
    public final int getDuration() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->getDuration()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->getDuration()I");
        int iSafedk_MediaViewVideoRenderer_getDuration_2f3bd91c566413ccae691390c3d60395 = safedk_MediaViewVideoRenderer_getDuration_2f3bd91c566413ccae691390c3d60395();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->getDuration()I");
        return iSafedk_MediaViewVideoRenderer_getDuration_2f3bd91c566413ccae691390c3d60395;
    }

    final View getVideoView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->getVideoView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->getVideoView()Landroid/view/View;");
        View viewSafedk_MediaViewVideoRenderer_getVideoView_c100541cf0da3c285e73aca3b0f0fb5c = safedk_MediaViewVideoRenderer_getVideoView_c100541cf0da3c285e73aca3b0f0fb5c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->getVideoView()Landroid/view/View;");
        return viewSafedk_MediaViewVideoRenderer_getVideoView_c100541cf0da3c285e73aca3b0f0fb5c;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getVolume() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->getVolume()F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->getVolume()F");
        float fSafedk_MediaViewVideoRenderer_getVolume_5c4f6e207734e37e693f722ac6784b63 = safedk_MediaViewVideoRenderer_getVolume_5c4f6e207734e37e693f722ac6784b63();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->getVolume()F");
        return fSafedk_MediaViewVideoRenderer_getVolume_5c4f6e207734e37e693f722ac6784b63;
    }

    public void onCompleted() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onCompleted()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onCompleted()V");
            safedk_MediaViewVideoRenderer_onCompleted_c4737574d6e326f2bc91f0d9db7b53af();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onCompleted()V");
        }
    }

    public void onError() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onError()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onError()V");
            safedk_MediaViewVideoRenderer_onError_42a57f89bd36f1999647b7a7472f04d1();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onError()V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void onPaused() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onPaused()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onPaused()V");
            safedk_MediaViewVideoRenderer_onPaused_a496dbf9e45fb0420e6133a7d8010fbd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onPaused()V");
        }
    }

    public void onPlayed() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onPlayed()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onPlayed()V");
            safedk_MediaViewVideoRenderer_onPlayed_7070129fa39396a70cbdaa907b2d48df();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onPlayed()V");
        }
    }

    public void onPrepared() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onPrepared()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onPrepared()V");
            safedk_MediaViewVideoRenderer_onPrepared_18d7015a65f366637059be3d3bcbb18d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onPrepared()V");
        }
    }

    public void onSeek() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onSeek()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onSeek()V");
            safedk_MediaViewVideoRenderer_onSeek_8ca640954bc651285611a3c14833fcc5();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onSeek()V");
        }
    }

    public void onSeekDisengaged() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onSeekDisengaged()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onSeekDisengaged()V");
            safedk_MediaViewVideoRenderer_onSeekDisengaged_ae485c7a47d297bd576c1c7d4d2f851f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onSeekDisengaged()V");
        }
    }

    public void onSeekEngaged() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onSeekEngaged()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onSeekEngaged()V");
            safedk_MediaViewVideoRenderer_onSeekEngaged_8b3b929991ac1022e90638989ca3ebd8();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onSeekEngaged()V");
        }
    }

    public void onVolumeChanged() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->onVolumeChanged()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->onVolumeChanged()V");
            safedk_MediaViewVideoRenderer_onVolumeChanged_931bcad424bc18d84375c39f2e972e1e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->onVolumeChanged()V");
        }
    }

    public final void pause(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->pause(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->pause(Z)V");
            safedk_MediaViewVideoRenderer_pause_be0b6670eb619acc7e8d424a46a33b56(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->pause(Z)V");
        }
    }

    public final void play(VideoStartReason videoStartReason) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->play(Lcom/facebook/ads/VideoStartReason;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->play(Lcom/facebook/ads/VideoStartReason;)V");
            safedk_MediaViewVideoRenderer_play_042a0cd7664ee8db0aeb2439a2b85b0b(videoStartReason);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->play(Lcom/facebook/ads/VideoStartReason;)V");
        }
    }

    protected void safedk_MediaViewVideoRenderer_a_a54b626b4699a292ef6a88d725dd5d0f() {
        pause(false);
        this.c.setClientToken(null);
        this.c.setVideoMPD(null);
        this.c.setVideoURI((Uri) null);
        this.c.setVideoCTA(null);
        this.c.setNativeAd(null);
        this.b = VideoAutoplayBehavior.DEFAULT;
        if (this.a != null) {
            this.a.f().a(false, false);
        }
        this.a = null;
    }

    public void safedk_MediaViewVideoRenderer_addView_0f0ceace6af63a888e06fbdd19e9f77c(View p0, int p1, int p2) {
    }

    public void safedk_MediaViewVideoRenderer_addView_2afa2ef207bbd536fa9ce63de0711713(View p0, ViewGroup.LayoutParams p1) {
    }

    public void safedk_MediaViewVideoRenderer_addView_b2cab9d9438ae809670f94bf8805a88a(View p0, int p1, ViewGroup.LayoutParams p2) {
    }

    public void safedk_MediaViewVideoRenderer_addView_bf38d864febe11c7da05ad6898b18f51(View p0) {
    }

    public void safedk_MediaViewVideoRenderer_addView_fabd5941a64cd825dabebeaf7ce57bdb(View p0, int p1) {
    }

    public void safedk_MediaViewVideoRenderer_destroy_b4001bdcd174b995d09dd9e94a52cbc5() {
        this.c.l();
    }

    public void safedk_MediaViewVideoRenderer_disengageSeek_a467810b1b0fc387f19f50ed7ef8531f(VideoStartReason p0) {
        if (!this.l) {
            Log.w(d, "disengageSeek called without engageSeek.");
            return;
        }
        this.l = false;
        if (this.m) {
            this.c.a(p0.a());
        }
        onSeekDisengaged();
    }

    public void safedk_MediaViewVideoRenderer_engageSeek_eace328ccb5b57c5af395d74cd1bd810() {
        if (this.l) {
            Log.w(d, "engageSeek called without disengageSeek.");
            return;
        }
        this.l = true;
        this.m = com.facebook.ads.internal.view.i.d.d.d.equals(this.c.getState());
        this.c.a(false);
        onSeekEngaged();
    }

    @IntRange(from = 0)
    public int safedk_MediaViewVideoRenderer_getCurrentTimeMs_ed1ca1ffb818e284b77e45b1d104d66b() {
        return this.c.getCurrentPositionInMillis();
    }

    @IntRange(from = 0)
    public int safedk_MediaViewVideoRenderer_getDuration_2f3bd91c566413ccae691390c3d60395() {
        return this.c.getDuration();
    }

    View safedk_MediaViewVideoRenderer_getVideoView_c100541cf0da3c285e73aca3b0f0fb5c() {
        return this.c.getVideoView();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float safedk_MediaViewVideoRenderer_getVolume_5c4f6e207734e37e693f722ac6784b63() {
        return this.c.getVolume();
    }

    public void safedk_MediaViewVideoRenderer_onCompleted_c4737574d6e326f2bc91f0d9db7b53af() {
    }

    public void safedk_MediaViewVideoRenderer_onError_42a57f89bd36f1999647b7a7472f04d1() {
    }

    public void safedk_MediaViewVideoRenderer_onPaused_a496dbf9e45fb0420e6133a7d8010fbd() {
    }

    public void safedk_MediaViewVideoRenderer_onPlayed_7070129fa39396a70cbdaa907b2d48df() {
    }

    public void safedk_MediaViewVideoRenderer_onPrepared_18d7015a65f366637059be3d3bcbb18d() {
    }

    public void safedk_MediaViewVideoRenderer_onSeekDisengaged_ae485c7a47d297bd576c1c7d4d2f851f() {
    }

    public void safedk_MediaViewVideoRenderer_onSeekEngaged_8b3b929991ac1022e90638989ca3ebd8() {
    }

    public void safedk_MediaViewVideoRenderer_onSeek_8ca640954bc651285611a3c14833fcc5() {
    }

    public void safedk_MediaViewVideoRenderer_onVolumeChanged_931bcad424bc18d84375c39f2e972e1e() {
    }

    public void safedk_MediaViewVideoRenderer_pause_be0b6670eb619acc7e8d424a46a33b56(boolean p0) {
        this.c.a(p0);
    }

    public void safedk_MediaViewVideoRenderer_play_042a0cd7664ee8db0aeb2439a2b85b0b(VideoStartReason p0) {
        this.c.a(p0.a());
    }

    public void safedk_MediaViewVideoRenderer_seekTo_f7fe2339cdd684b16764334e1e644fa0(int p0) {
        if (this.l) {
            this.c.a(p0);
        } else {
            Log.w(d, "Seeking must be preceded by a call to engageSeek, and followed by a call to disengageSeek.");
        }
    }

    void safedk_MediaViewVideoRenderer_setAdEventManager_f26ef376016af71ec1c4585d179a2b3c(com.facebook.ads.internal.s.c p0) {
        this.c.setAdEventManager(p0);
    }

    void safedk_MediaViewVideoRenderer_setListener_dfa090f8ef612b339f4ca542f051a2fa(com.facebook.ads.internal.view.q p0) {
        this.c.setListener(p0);
    }

    protected void safedk_MediaViewVideoRenderer_setNativeAd_d265ca4445eaa3f5a0c43119ca4935d1(NativeAd p0) {
        this.a = p0;
        this.c.setClientToken(p0.h());
        this.c.setVideoMPD(p0.b());
        this.c.setVideoURI(p0.a());
        this.c.setVideoProgressReportIntervalMs(p0.g().w());
        this.c.setVideoCTA(p0.getAdCallToAction());
        this.c.setNativeAd(p0);
        this.b = p0.c();
    }

    public void safedk_MediaViewVideoRenderer_setVolume_f181058fc80206d6a0638f3e8cbf32fd(float p0) {
        this.c.setVolume(p0);
    }

    public boolean safedk_MediaViewVideoRenderer_shouldAllowBackgroundPlayback_54edfdff058912dfbded9b7d06b5df1b() {
        return false;
    }

    public boolean safedk_MediaViewVideoRenderer_shouldAutoplay_5aef26c950a266868decab7e08018b29() {
        return (this.c == null || this.c.getState() == com.facebook.ads.internal.view.i.d.d.g || this.b != VideoAutoplayBehavior.ON) ? false : true;
    }

    public final void seekTo(@IntRange(from = 0) int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->seekTo(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->seekTo(I)V");
            safedk_MediaViewVideoRenderer_seekTo_f7fe2339cdd684b16764334e1e644fa0(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->seekTo(I)V");
        }
    }

    final void setAdEventManager(com.facebook.ads.internal.s.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->setAdEventManager(Lcom/facebook/ads/internal/s/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->setAdEventManager(Lcom/facebook/ads/internal/s/c;)V");
            safedk_MediaViewVideoRenderer_setAdEventManager_f26ef376016af71ec1c4585d179a2b3c(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->setAdEventManager(Lcom/facebook/ads/internal/s/c;)V");
        }
    }

    final void setListener(com.facebook.ads.internal.view.q qVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->setListener(Lcom/facebook/ads/internal/view/q;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->setListener(Lcom/facebook/ads/internal/view/q;)V");
            safedk_MediaViewVideoRenderer_setListener_dfa090f8ef612b339f4ca542f051a2fa(qVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->setListener(Lcom/facebook/ads/internal/view/q;)V");
        }
    }

    protected void setNativeAd(NativeAd nativeAd) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
            safedk_MediaViewVideoRenderer_setNativeAd_d265ca4445eaa3f5a0c43119ca4935d1(nativeAd);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        }
    }

    public final void setVolume(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->setVolume(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->setVolume(F)V");
            safedk_MediaViewVideoRenderer_setVolume_f181058fc80206d6a0638f3e8cbf32fd(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->setVolume(F)V");
        }
    }

    public boolean shouldAllowBackgroundPlayback() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->shouldAllowBackgroundPlayback()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->shouldAllowBackgroundPlayback()Z");
        boolean zSafedk_MediaViewVideoRenderer_shouldAllowBackgroundPlayback_54edfdff058912dfbded9b7d06b5df1b = safedk_MediaViewVideoRenderer_shouldAllowBackgroundPlayback_54edfdff058912dfbded9b7d06b5df1b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->shouldAllowBackgroundPlayback()Z");
        return zSafedk_MediaViewVideoRenderer_shouldAllowBackgroundPlayback_54edfdff058912dfbded9b7d06b5df1b;
    }

    public final boolean shouldAutoplay() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRenderer;->shouldAutoplay()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRenderer;->shouldAutoplay()Z");
        boolean zSafedk_MediaViewVideoRenderer_shouldAutoplay_5aef26c950a266868decab7e08018b29 = safedk_MediaViewVideoRenderer_shouldAutoplay_5aef26c950a266868decab7e08018b29();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRenderer;->shouldAutoplay()Z");
        return zSafedk_MediaViewVideoRenderer_shouldAutoplay_5aef26c950a266868decab7e08018b29;
    }
}
